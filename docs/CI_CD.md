# CI/CD 与仓库维护

远端：[teamCreating/MTR-Memory-Saver](https://github.com/teamCreating/MTR-Memory-Saver)。
版本以 `gradle.properties` 为准，Java 和官方目标以 `config/targets.json` 为准。

## 每次提交

工作分支每次 commit 后自动 push 到 origin，首次使用 `git push --set-upstream origin <分支>`。
main 经 PR 合入；自动 push 更新工作分支。提交作者和 walkthrough 要求见根目录 AGENTS.md。

`build.yml` 在分支 push、指向 main 的 PR、merge group、手动运行或发布流程调用时执行：

- Linux、Windows Server 2022 分别运行 Python 工具测试。涉及 Python 的构建和发布步骤从 `.github/python-tools-revision` 指定的不可变提交恢复 Python 文件，再用当前检出的产品配置运行。
- 统一入口 `python -m minecraft_testkit verify` 校验历史脚本索引和样例来源，再由 `python -m minecraft_testkit test` 运行 `tests/` 回归；历史冻结脚本不会被批量执行。
- 常规 CI 依据 `buildTargets` 构建官方候选，在 Linux、Windows 分别运行 Java 测试和发行包校验。NeoForge 目标同时运行独立观察器检查。
- 发布流程依据 `releaseTargets` 选择同一构建流程的目标，校验的发行资产只来自该选择。
- Linux 生成按 `mtr-memory-saver-<version>-mtr<mtrVersion>-mc<mcVersion>-<loader><loaderVersion>` 命名的官方目标 `.zip`、直接可用 `.jar`、构建身份清单及对应 `.sha256`，作为 14 天保留的 Actions artifacts；各平台保留测试报告，包括失败报告。
- 固定名称 CI 汇总全部任务。任何失败、取消或跳过的必需任务都会使检查失败。

Windows runner 在 checkout 前启用其临时环境的 Git 长路径支持。实际原生进程身份读取仅在其已限定的平台运行；Windows Server CI 不继承 Windows 10 build19045 的运行资格，也不替代游戏验收。

完整工具测试安装 `requirements-test.txt` 的固定依赖，并使用仓库内两份已按 `config/legacy-baselines.json` 校验的原始0.3.0 JAR。它们是历史身份适配的测试输入，不属于当前发行产物。临时目录夹具先解析成真实路径，再生成日志头，避免 Windows 短路径别名破坏同实例校验。

## Python 工具版本

[脚本清单](https://github.com/teamCreating/MTR-Memory-Saver/blob/python-debugging-tools/PYTHON_DEBUGGING_TOOLS.md)保存在 `python-debugging-tools` 分支。CI 复用
`.github/actions/restore-python-tools`，仅从主分支记录的完整提交 ID 恢复 Python 路径。
这一步也将文件记入临时 runner 的 Git 索引，供历史清单的 `git ls-files` 校验使用。
更新工具时，先推送包含工具更新的提交，再用 PR 更新
[`.github/python-tools-revision`](../.github/python-tools-revision) 并通过 CI。
工具改动涉及新配置、样例或清单时，同步更新产品分支的相应文件。

## main 保护

版本化配置位于 `.github/main-ruleset.json`：

- 对 main 启用规则，管理员没有预设 bypass。
- 必须经 PR，所有讨论必须解决；当前不强制另一个人的批准，以适配单维护者流程。
- 必需检查 CI 来自 GitHub Actions，且基于最新 main。
- 禁止删除、非快进更新，保持线性历史；使用 squash 或 rebase 合入。

`.github/release-tags-ruleset.json` 禁止修改或删除 v* 标签。
这些 JSON 是可审查配置；服务端是否生效以 GitHub rulesets API 的实际回读为准。

## 发布

先将版本和代码通过 main 的 PR/CI，再创建与版本完全一致的标签，例如：

```powershell
git tag -a v0.4.9 -m "MTR Memory Saver v0.4.9"
git push origin v0.4.9
```

`release.yml` 检查标签等于 v + modVersion，且标签提交属于 main；随后重新执行完整 CI、验证全部官方 `.zip`/`.jar` 与清单、校验包内及独立 JAR 指纹。全部成功才创建 GitHub Release 并上传 `.zip`、`.jar` 与对应 `.sha256`（正式标签发布为 `Latest`，带 `-*` 后缀标签发布为 `pre-release`；若存在 `docs/releases/<tag>.md` 则以其作为发布说明）。既有 release 不自动覆盖。

手动运行 Release 是演练：只允许选择 main，执行相同构建和资产校验，不创建标签或 GitHub Release。因此可以测试 CD 而无需发布当前候选。

普通构建仅有 contents:read；仅最后的发布任务具有 contents:write。Actions 固定到完整提交 SHA，使用平台 GITHUB_TOKEN，无需长期发布密钥。自动发布是开发候选交付，不扩大 SUPPORT.md 中的运行支持声明。

初始化保留本地完整历史和远端初始提交。远端原始 MIT 声明另存为 `LICENSE.repository`；产品 LICENSE 原字节保持不变。

参考：[GitHub rulesets](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-rulesets/available-rules-for-rulesets)、[GITHUB_TOKEN 权限](https://docs.github.com/en/actions/tutorials/authenticate-with-github_token)。

## CurseForge 与 Modrinth 分发

正式标签的 GitHub Release 发布成功后，`release.yml` 直接调用 [Publish Minecraft mods](../.github/workflows/mc-publish.yml)。预发布、PR 和手动运行的 Release 演练均不会上传到外部平台。GitHub Release 仍只使用 GitHub 自带令牌。外部分发使用固定版本的 [mc-publish](https://github.com/Kira-NT/mc-publish/tree/v3.3.2)，不会重建或更新 GitHub Release。

在仓库 **Settings → Secrets and variables → Actions** 中按需启用平台。令牌仅填入 Secrets，不写进仓库、变量或工作流输入。

| 平台 | Repository secrets | Repository variables |
| --- | --- | --- |
| [CurseForge](https://www.curseforge.com/minecraft/mc-mods/mtr-memory-saver) | `CURSEFORGE_TOKEN` | 无，项目 ID 固定为 `1843922` |
| Modrinth | `MODRINTH_TOKEN` | `MODRINTH_ID`，填写本模组的项目 ID |

`MODRINTH_ID` 也可存入同名 Repository secret。两处都存在时优先使用变量。预览只报告配置是否齐全，不显示值或测试令牌有效性。

每个平台单独启用。自动分发跳过未配置的平台，运行摘要列出跳过原因。每个目标只下载发布标签对应的独立 JAR，上传前比对 GitHub 的 SHA-256。Minecraft、加载器、Java 和 MTR 版本取自该标签下的 `config/targets.json`。所有包声明 MTR 必需，Fabric 包另声明 Fabric API 必需。ZIP、校验文件和测试探针不会分发。

### 手动预览或补发

1. 进入 **Actions → Publish Minecraft mods → Run workflow**，选择 `main`，输入已发布的正式标签，例如 `v0.5.0`。
2. 选择 `curseforge`、`modrinth` 或 `both`。留空 target 会选中该版本全部发行目标。单包补发可填目标键，例如 `official-mtr405-forge-1201`。
3. 默认勾选 preview，查看任务摘要中的计划和缺失配置。预览只读取元数据，不测试令牌有效性。确认平台上尚无相同文件后，取消 preview 再运行即可上传。
4. 若只有部分上传失败，优先重跑失败的任务。若平台已接收文件，请勿重复提交。已创建的 GitHub Release 不受外部分发失败影响。

配置令牌不会自动补发旧标签。一次分发只处理一个稳定版本，各目标独立运行。
