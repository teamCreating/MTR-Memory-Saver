# MTR Memory Saver 0.4.10 · Minecraft 1.21.4 compatibility preview

## Downloads / 下载

Install one JAR for your loader in the Minecraft 1.21.4 instance's `mods`
folder. Both builds require Java 21 and the official MTR 4.1.0-beta.2 JAR for
the same Minecraft version and loader.

在 Minecraft 1.21.4 实例的 `mods` 目录中放入对应加载器的一份 JAR。两个构建
均需要 Java 21，以及同一 Minecraft 版本和加载器对应的官方 MTR 4.1.0-beta.2。

| Loader / 加载器 | Tested loader and dependencies / 实测环境 | Install / 安装 | SHA-256 |
| --- | --- | --- | --- |
| Fabric | Fabric Loader 0.20.1 + Fabric API 0.119.4+1.21.4 | [JAR](https://github.com/teamCreating/MTR-Memory-Saver/releases/download/compat-v0.4.10-mc1.21.4/mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.4-fabric0.20.1.jar) | [JAR SHA-256](https://github.com/teamCreating/MTR-Memory-Saver/releases/download/compat-v0.4.10-mc1.21.4/mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.4-fabric0.20.1.jar.sha256) |
| NeoForge | NeoForge 21.4.161 (required / 必须使用) | [JAR](https://github.com/teamCreating/MTR-Memory-Saver/releases/download/compat-v0.4.10-mc1.21.4/mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.4-neoforge21.4.161.jar) | [JAR SHA-256](https://github.com/teamCreating/MTR-Memory-Saver/releases/download/compat-v0.4.10-mc1.21.4/mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.4-neoforge21.4.161.jar.sha256) |

Official MTR downloads / 官方 MTR 下载
[Fabric](https://modrinth.com/mod/minecraft-transit-railway/version/XCtvQnaw) ·
[NeoForge](https://modrinth.com/mod/minecraft-transit-railway/version/uuC79bS1)

## Validation / 验证范围

The attached JARs each passed 69 packaged client checks on the base fixture
with a 3 GiB heap limit. Both rejected a modified MTR binary that still
reported the same version. Full 16-pack loading, repeated resource reloads,
routes, player interactions, audio, and comparative memory savings remain
untested on 1.21.4. [Compatibility evidence](https://github.com/teamCreating/MTR-Memory-Saver/blob/v0.4.10/evidence/engineering-059/minecraft-1.21.4/README.md)

两份附件 JAR 均在 3 GiB 堆上限下通过基础夹具的 69 项打包实机检查，并拒绝了对
同版本 MTR JAR 的字节修改。1.21.4 尚未验证全 16 个资源包、连续重载、线路、
玩家交互、音频和内存节省幅度。[实测记录](https://github.com/teamCreating/MTR-Memory-Saver/blob/v0.4.10/evidence/engineering-059/minecraft-1.21.4/README.md)

Minecraft 1.21.1 downloads / Minecraft 1.21.1 下载
[Stable 0.4.10 / 0.4.10 正式版](https://github.com/teamCreating/MTR-Memory-Saver/releases/tag/v0.4.10)
