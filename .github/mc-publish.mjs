import { execFileSync } from 'node:child_process'
import { appendFileSync } from 'node:fs'

const env = process.env
const tag = env.RELEASE_TAG
if (!/^v0\.\d+\.\d+$/.test(tag)) throw Error('Expected a stable v0.x.y release tag')
const version = tag.slice(1)
const preview = env.PREVIEW === 'true'
const report = text => appendFileSync(env.GITHUB_STEP_SUMMARY, text + '\n')
const output = (name, value) => appendFileSync(env.GITHUB_OUTPUT, name + '=' + value + '\n')
const api = path => JSON.parse(execFileSync('gh', ['api', 'repos/' + env.GITHUB_REPOSITORY + '/' + path], { encoding: 'utf8' }))

// Read data from the published tag, never execute code supplied by a manual tag input.
const release = api('releases/tags/' + tag)
if (release.draft || release.prerelease || release.tag_name !== tag) throw Error('Not a published stable release')
const config = api('contents/config/targets.json?ref=' + tag)
const data = JSON.parse(Buffer.from(config.content, 'base64').toString('utf8'))
const targets = data.releaseTargets.filter(key => !env.TARGET || key === env.TARGET)
if (!targets.length || new Set(targets).size !== targets.length) throw Error('Missing or duplicate release target')

const configured = {
  curseforge: env.HAS_CURSEFORGE === 'true',
  modrinth: env.HAS_MODRINTH === 'true' && env.HAS_MODRINTH_ID === 'true'
}
const platforms = Object.keys(configured).filter(p => env.PLATFORM === 'both' || env.PLATFORM === p)
if (!platforms.length) throw Error('Unknown destination')
report('## ' + tag + (preview ? ' preview' : ' distribution'))
for (const platform of platforms) {
  if (preview) console.log(platform + (configured[platform] ? ' configured' : ' missing configuration'))
  if (!configured[platform]) {
    report('- ' + platform + ' is not configured. Uploads skipped.')
    if (!preview && env.PLATFORM === platform)
      throw Error('Missing publishing configuration for ' + platform)
  }
}

const include = []
const seen = new Set()
for (const key of targets) {
  const spec = data.targets[key]
  const loader = spec.loader ?? 'neoforge'
  const minecraft = spec.minecraft ?? data.minecraft
  const java = spec.java ?? data.java
  const mtr = data.mtr[spec.mtr ?? spec.variant].version
  const loaderVersion = spec.loaderVersion ?? spec.neoForge
  const file = 'mtr-memory-saver-' + version + '-mtr' + mtr + '-mc' + minecraft + '-' + loader + loaderVersion + '.jar'
  if (spec.experimental || !['forge', 'fabric', 'neoforge'].includes(loader) ||
      !/^[A-Za-z0-9._+-]+$/.test(file) || seen.has(file)) throw Error('Invalid target ' + key)
  seen.add(file)
  const assets = release.assets.filter(a => a.name === file && a.state === 'uploaded')
  if (assets.length !== 1 || !/^sha256:[a-f0-9]{64}$/.test(assets[0].digest))
    throw Error('Expected one published JAR with SHA-256 for ' + key)
  const dependencies = ['mtr(required){modrinth:XKPAmI6u}{curseforge:266707}']
  if (loader === 'fabric') dependencies.push('fabric-api(required){modrinth:P7dR8mSH}{curseforge:306612}')
  for (const platform of platforms) {
    if (!preview && !configured[platform]) continue
    report('- ' + platform + ' / ' + key + ' / ' + file)
    include.push({ platform, target: key, version, minecraft, loader, java, mtr, file,
      sha256: assets[0].digest.slice(7), dependencies: dependencies.join('\n') })
  }
}
if (env.GITHUB_EVENT_NAME === 'workflow_dispatch' && !preview && !include.length)
  throw Error('No publishing platform configured')
output('matrix', JSON.stringify({ include }))
output('upload', !preview && include.length > 0)
