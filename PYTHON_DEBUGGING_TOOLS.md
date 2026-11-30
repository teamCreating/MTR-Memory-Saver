# MTR Memory Saver Python 脚本清单

此清单覆盖从 `main` 提取的全部 **750 个 Git 跟踪的 Python 文件**。统计基准为 `8e9622871b8502ad853ad7e08c7e6ff14280afd5`。在 `python-debugging-tools` 分支内打开下列相对链接。

| 位置 | 文件数 | 内容 |
| --- | ---: | --- |
| [`tools/`](#维护工具) | 34 | 构建入口、客户端工具、性能分析、原生诊断与验收工具 |
| [`minecraft_testkit/`](#测试工具包) | 10 | 测试入口、索引、样例验证和共用夹具 |
| [`tests/`](#回归测试) | 24 | 回归包和测试模块 |
| [`evidence/`](#历史证据源码) | 682 | 一次性采集、验证和按版本封存的源码 |
| **总计** | **750** | |

## 使用

在开发机检出 `python-debugging-tools` 后，从仓库根目录运行。测试说明见 [tests/README.md](tests/README.md)，Gradle 构建说明见 [BUILDING.md](BUILDING.md)。

~~~powershell
py -3 -m pip install -r requirements-test.txt
py -3 -m minecraft_testkit verify
py -3 -m minecraft_testkit test
py -3 tools/ci.py matrix
~~~

下面每一行对应一个源码路径。历史条目按原工程目录列出，右侧说明该文件在对应阶段承担的工作。同名条目可以是不同次运行锁定的版本。需要复现时，应取该次证据指定的输入、指纹及环境。历史索引验证只读取这些脚本的字节。

## 维护工具

| 源码路径 | 用途 |
| --- | --- |
| [`tools/acceptance/snapshot_abrupt_audit.py`](tools/acceptance/snapshot_abrupt_audit.py) | 在隔离临时目录触发受控 JVM 强制退出，记录实际打包快照读取器的溢写文件和退出后状态。 |
| [`tools/acceptance/snapshot_windows_audit.py`](tools/acceptance/snapshot_windows_audit.py) | 在 Windows 上对指定打包读取器运行真实文件删除锁审计，记录文件句柄共享行为。 |
| [`tools/analyze_native_model_trace.py`](tools/analyze_native_model_trace.py) | 读取捕获的原生无效模型事件，按源调用和因果链归因并保留其他错误。 |
| [`tools/analyze_performance_jfr.py`](tools/analyze_performance_jfr.py) | 按明确的 JFR 时间窗口汇总 CPU 帧间隔、Tick 事件跨度及 GC 暂停。 |
| [`tools/benchmark_sources.py`](tools/benchmark_sources.py) | 规划、执行和审计冻结的真实输入配对实验，比较各候选的资源文本工作量。 |
| [`tools/build_vehicle_memory_mod.py`](tools/build_vehicle_memory_mod.py) | 把稳定目标转发给 Gradle。仅显式指定 --legacy 时调用历史实例构建器。 |
| [`tools/capture_diagnostic_client.py`](tools/capture_diagnostic_client.py) | 管理已准备的诊断 JVM，采集从启动到退出的原生记录和输入指纹。 |
| [`tools/ci.py`](tools/ci.py) | 从仓库配置派生构建矩阵，验证发布标签及 main 祖先关系，生成校验和并复核发行包。 |
| [`tools/client_experiment.py`](tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`tools/client_experiment_analysis.py`](tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`tools/client_outlier_analysis.py`](tools/client_outlier_analysis.py) | 对试验级离群值做双向一致筛查，报告保留和筛除后的配对敏感性。 |
| [`tools/frame_diagnostics/__init__.py`](tools/frame_diagnostics/__init__.py) | 声明独立画面呈现诊断包。 |
| [`tools/frame_diagnostics/__main__.py`](tools/frame_diagnostics/__main__.py) | 提供呈现诊断的计划、采集和离线复核命令。 |
| [`tools/frame_diagnostics/contract.py`](tools/frame_diagnostics/contract.py) | 校验呈现证据的进程身份、时钟、窗口、CSV 和会话条件。 |
| [`tools/frame_diagnostics/etw_diagnostic.py`](tools/frame_diagnostics/etw_diagnostic.py) | 采集己方会话的原始 ETL，或从封存材料离线解码和复核。 |
| [`tools/legacy/build_vehicle_memory_mod.py`](tools/legacy/build_vehicle_memory_mod.py) | 构建版本锁定的历史内存伴随模组，并可按参数安装到测试实例。 |
| [`tools/legacy_identity.py`](tools/legacy_identity.py) | 按已审计的历史伴随模组指纹适配旧版本的制品身份。 |
| [`tools/native_diagnostic_review.py`](tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`tools/native_log_stream.py`](tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`tools/observe_packaged_client.py`](tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`tools/packaged_client.py`](tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`tools/practical_client_verification.py`](tools/practical_client_verification.py) | 执行并独立审计 12 个 JVM 的配对验证，包括探针对照与隔离实例复制。 |
| [`tools/reload_before_recorder.py`](tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`tools/render_pack_icon.py`](tools/render_pack_icon.py) | 用项目提供的源图生成资源包图标。 |
| [`tools/source_experiment_analysis.py`](tools/source_experiment_analysis.py) | 应用预声明的配对判定规则并计算分布无关的中位数区间。 |
| [`tools/spark_client_sampler.py`](tools/spark_client_sampler.py) | 协调本地 Spark 采样、检查落盘结果并独立验证采样文件和证据。 |
| [`tools/spark_operator.py`](tools/spark_operator.py) | 在独立本地窗口按计划操作 Spark 客户端采样命令并记录回应。 |
| [`tools/spark_profile_analysis.py`](tools/spark_profile_analysis.py) | 读取本地 Spark protobuf，按线程、调用栈和样本权重分析性能。 |
| [`tools/test_suite.py`](tools/test_suite.py) | 用 load_tests 将旧版 unittest 全量发现入口转发到当前测试集。 |
| [`tools/verify_admission_regression.py`](tools/verify_admission_regression.py) | 用历史与当前源码编译独立审计程序，验证资源准入行为的回归。 |
| [`tools/verify_namespace_relocation.py`](tools/verify_namespace_relocation.py) | 对比迁移命名空间后的伴随模组和历史基线，检查类文件对应内容。 |
| [`tools/wait_reload_ready.py`](tools/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`tools/windows_process_identity.py`](tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`tools/windows_snapshot_io.py`](tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |

## 测试工具包

| 源码路径 | 用途 |
| --- | --- |
| [`minecraft_testkit/__init__.py`](minecraft_testkit/__init__.py) | 定义本地测试包的仓库根目录与数据位置。 |
| [`minecraft_testkit/__main__.py`](minecraft_testkit/__main__.py) | 提供历史索引列表、证据校验及离线回归的统一命令行入口。 |
| [`minecraft_testkit/catalog.py`](minecraft_testkit/catalog.py) | 用 Git 跟踪清单核对历史 Python 证据及其指纹。 |
| [`minecraft_testkit/fixtures/__init__.py`](minecraft_testkit/fixtures/__init__.py) | 声明供回归测试使用的合成夹具包。 |
| [`minecraft_testkit/fixtures/clock.py`](minecraft_testkit/fixtures/clock.py) | 构造用于采样实验的显式逻辑时钟，线程同步仍使用事件。 |
| [`minecraft_testkit/fixtures/diagnostics.py`](minecraft_testkit/fixtures/diagnostics.py) | 构造并评估原生诊断归因的合成对照。 |
| [`minecraft_testkit/fixtures/log_stream.py`](minecraft_testkit/fixtures/log_stream.py) | 为真实日志流读取逻辑构造滚动顺序和头信息测试数据。 |
| [`minecraft_testkit/records.py`](minecraft_testkit/records.py) | 限制样例相对路径的范围并校验其大小和原始字节指纹。 |
| [`minecraft_testkit/samples.py`](minecraft_testkit/samples.py) | 加载样例清单，校验样例文件以及原始来源的指纹。 |
| [`minecraft_testkit/testing.py`](minecraft_testkit/testing.py) | 在独立 Python 解释器中发现并执行回归测试。 |

## 回归测试

| 源码路径 | 用途 |
| --- | --- |
| [`tests/__init__.py`](tests/__init__.py) | 声明当前 Python 回归包，供统一发现入口加载。 |
| [`tests/frame_diagnostics/__init__.py`](tests/frame_diagnostics/__init__.py) | 声明离线呈现诊断的回归测试子包。 |
| [`tests/frame_diagnostics/test_frame_contract.py`](tests/frame_diagnostics/test_frame_contract.py) | 检验呈现证据窗口、时钟和进程身份，覆盖无效 CSV、缺失事件及丢失计数。 |
| [`tests/frame_diagnostics/test_frame_diagnostic.py`](tests/frame_diagnostics/test_frame_diagnostic.py) | 检验 ETW 会话归属、失败清理、采集边界和封存后的独立解码。 |
| [`tests/test_ci.py`](tests/test_ci.py) | 检验发布矩阵、标签、保护分支祖先关系、发行包和 JAR 指纹。 |
| [`tests/test_client_experiment.py`](tests/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`tests/test_client_outlier_analysis.py`](tests/test_client_outlier_analysis.py) | 检验对称离群筛选、配对完整性和敏感性报告。 |
| [`tests/test_memory_build_classpath.py`](tests/test_memory_build_classpath.py) | 防止历史 NeoForge 客户端补丁混入其他版本的模组构建类路径。 |
| [`tests/test_minecraft_testkit.py`](tests/test_minecraft_testkit.py) | 检验历史索引、样例清单完整性和统一回归入口。 |
| [`tests/test_native_diagnostic_review.py`](tests/test_native_diagnostic_review.py) | 用合成控制检验原生诊断归因及实际错误保留规则。 |
| [`tests/test_native_log_stream.py`](tests/test_native_log_stream.py) | 检验滚动日志、原始字节保持、缺段和发布变更处理。 |
| [`tests/test_native_model_trace.py`](tests/test_native_model_trace.py) | 检验无效模型事件归因及相关调用关系。 |
| [`tests/test_neutral_reload_adapter.py`](tests/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`tests/test_observe_packaged_client.py`](tests/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`tests/test_packaged_client.py`](tests/test_packaged_client.py) | 检验打包及历史制品身份、JVM 启动参数、诊断配置和退出记录。 |
| [`tests/test_performance_analysis.py`](tests/test_performance_analysis.py) | 检验 JFR 时长换算、帧窗口、分位数及 GC 统计。 |
| [`tests/test_practical_client_verification.py`](tests/test_practical_client_verification.py) | 检验多 JVM 验证计划、成对运行结果、路线转向和硬链接隔离。 |
| [`tests/test_reload_before_recorder.py`](tests/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`tests/test_source_experiment.py`](tests/test_source_experiment.py) | 检验资源输入实验设计、重放及配对统计。 |
| [`tests/test_spark_client_sampler.py`](tests/test_spark_client_sampler.py) | 检验 Spark 采样协调、原始结果完整性与本地窗口操作接口。 |
| [`tests/test_spark_profile_analysis.py`](tests/test_spark_profile_analysis.py) | 检验 Spark protobuf 的样本权重、引用关系及归因报告。 |
| [`tests/test_wait_reload_ready.py`](tests/test_wait_reload_ready.py) | 用封存的第四次重载 OOM 及此前日志验证提早失败与就绪条件。 |
| [`tests/test_windows_process_identity.py`](tests/test_windows_process_identity.py) | 检验 Windows 进程句柄身份、命令行和被测子进程退出边界。 |
| [`tests/test_windows_snapshot_io.py`](tests/test_windows_snapshot_io.py) | 检验 Windows 实际替换语义与快照读写共享行为。 |

## 历史证据源码

| 工程目录 | 文件数 |
| --- | ---: |
| [`evidence/engineering-045/`](#engineering-045) | 2 |
| [`evidence/engineering-046/`](#engineering-046) | 27 |
| [`evidence/engineering-047/`](#engineering-047) | 17 |
| [`evidence/engineering-048/`](#engineering-048) | 112 |
| [`evidence/engineering-049/`](#engineering-049) | 134 |
| [`evidence/engineering-050/`](#engineering-050) | 180 |
| [`evidence/engineering-051/`](#engineering-051) | 56 |
| [`evidence/engineering-052/`](#engineering-052) | 100 |
| [`evidence/engineering-053/`](#engineering-053) | 8 |
| [`evidence/engineering-056/`](#engineering-056) | 46 |

### engineering-045

| 源码路径 | 用途 |
| --- | --- |
| [`full-catalogue-reference/reference.py`](evidence/engineering-045/full-catalogue-reference/reference.py) | 生成官方全目录资源包的静态参考和输入指纹。 |
| [`packaged-full-load-before-text-fix-nf248/preliminary-observation-startup/observer-source.py`](evidence/engineering-045/packaged-full-load-before-text-fix-nf248/preliminary-observation-startup/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |

### engineering-046

| 源码路径 | 用途 |
| --- | --- |
| [`audit_final_stage.py`](evidence/engineering-046/audit_final_stage.py) | 索引该次工程阶段的原始文件并校验已暂存 Git 对象。 |
| [`finalize_stage.py`](evidence/engineering-046/finalize_stage.py) | 记录该工程阶段的结果及其验收范围。 |
| [`full-load-initial-nf248/official-nf248-full-native-046-postload-settlement/observer-source.py`](evidence/engineering-046/full-load-initial-nf248/official-nf248-full-native-046-postload-settlement/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`full-load-initial-nf248/official-nf248-full-native-046-startup-observation/observer-source.py`](evidence/engineering-046/full-load-initial-nf248/official-nf248-full-native-046-startup-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`packaged-faults-nf248/launcher-source.py`](evidence/engineering-046/packaged-faults-nf248/launcher-source.py) | 该次实验使用的打包 NeoForge 客户端准备与启动器。 |
| [`packaged-faults-nf265/launcher-source.py`](evidence/engineering-046/packaged-faults-nf265/launcher-source.py) | 该次实验使用的打包 NeoForge 客户端准备与启动器。 |
| [`packaged-mismatch-nf248/audit-mismatch-evidence.py`](evidence/engineering-046/packaged-mismatch-nf248/audit-mismatch-evidence.py) | 核对实际错误二进制用例的 ZIP、注释和原始运行证据。 |
| [`packaged-mismatch-nf248/packaged-client-tool.py`](evidence/engineering-046/packaged-mismatch-nf248/packaged-client-tool.py) | 保存当时用于错误二进制用例的打包客户端准备与启动工具。 |
| [`python-tests/attempt-02/run.py`](evidence/engineering-046/python-tests/attempt-02/run.py) | 重新执行最终独立 Python 回归，另存此前轮次。 |
| [`python-tests/attempt-02/source-snapshots/observe_packaged_client.py`](evidence/engineering-046/python-tests/attempt-02/source-snapshots/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`python-tests/attempt-02/source-snapshots/test_observe_packaged_client.py`](evidence/engineering-046/python-tests/attempt-02/source-snapshots/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`python-tests/run.py`](evidence/engineering-046/python-tests/run.py) | 运行独立 Python 回归并保存实际输出及源码。 |
| [`python-tests/source-snapshots/observe_packaged_client.py`](evidence/engineering-046/python-tests/source-snapshots/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`python-tests/source-snapshots/test_observe_packaged_client.py`](evidence/engineering-046/python-tests/source-snapshots/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`reload-input-attempts/interrupted-observer/observer-source.py`](evidence/engineering-046/reload-input-attempts/interrupted-observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-01/capture-first-attempt.py`](evidence/engineering-046/route-attempt-01/capture-first-attempt.py) | 保留首次未完成观察在观察器中断前的快照。 |
| [`route-attempt-01/capture.py`](evidence/engineering-046/route-attempt-01/capture.py) | 保存首次路线尝试中断前的部分观察。 |
| [`route-attempt-01/completed-observation/observer-source.py`](evidence/engineering-046/route-attempt-01/completed-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-01/live-observation-checkpoint/observer-source.py`](evidence/engineering-046/route-attempt-01/live-observation-checkpoint/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-02-start/observer-source.py`](evidence/engineering-046/route-attempt-02-start/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-02/capture.py`](evidence/engineering-046/route-attempt-02/capture.py) | 保存第二次路线尝试中断前的部分观察。 |
| [`route-attempt-02/completed-observation/observer-source.py`](evidence/engineering-046/route-attempt-02/completed-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-02/live-observation-checkpoint/observer-source.py`](evidence/engineering-046/route-attempt-02/live-observation-checkpoint/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-03/observation/observer-source.py`](evidence/engineering-046/route-attempt-03/observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-03/run.py`](evidence/engineering-046/route-attempt-03/run.py) | 开始两小时路线观察，保留调用、失败及完整 JFR。 |
| [`text-workspace/run-first-attempt.py`](evidence/engineering-046/text-workspace/run-first-attempt.py) | 首轮匹配打包候选的源输入与输出等价性检查。 |
| [`text-workspace/run.py`](evidence/engineering-046/text-workspace/run.py) | 对比打包候选的源输入处理等价性，并保存执行回执。 |

### engineering-047

| 源码路径 | 用途 |
| --- | --- |
| [`delivery-audit/run.py`](evidence/engineering-047/delivery-audit/run.py) | 重建两个官方包，并审计源码身份和包内成员。 |
| [`integration/run.py`](evidence/engineering-047/integration/run.py) | 对冻结的工具执行一次集成回归并保存输出。 |
| [`launcher/intermediate-037/tool-snapshot/legacy_identity.py`](evidence/engineering-047/launcher/intermediate-037/tool-snapshot/legacy_identity.py) | 按已审计的历史伴随模组指纹适配旧版本的制品身份。 |
| [`launcher/intermediate-037/tool-snapshot/packaged_client.py`](evidence/engineering-047/launcher/intermediate-037/tool-snapshot/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`launcher/intermediate-037/tool-snapshot/test_packaged_client.py`](evidence/engineering-047/launcher/intermediate-037/tool-snapshot/test_packaged_client.py) | 检验打包及历史制品身份、JVM 启动参数、诊断配置和退出记录。 |
| [`launcher/tool-snapshot/legacy_identity.py`](evidence/engineering-047/launcher/tool-snapshot/legacy_identity.py) | 按已审计的历史伴随模组指纹适配旧版本的制品身份。 |
| [`launcher/tool-snapshot/packaged_client.py`](evidence/engineering-047/launcher/tool-snapshot/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`launcher/tool-snapshot/test_packaged_client.py`](evidence/engineering-047/launcher/tool-snapshot/test_packaged_client.py) | 检验打包及历史制品身份、JVM 启动参数、诊断配置和退出记录。 |
| [`native-invalid-model/attribute.py`](evidence/engineering-047/native-invalid-model/attribute.py) | 对官方 beta.2 无效模型日志作静态归因并输出本次证据。 |
| [`native-invalid-model/finalize.py`](evidence/engineering-047/native-invalid-model/finalize.py) | 汇总已保存的静态无效模型归因并绑定输出。 |
| [`native-invalid-model/legacy_directory_audit.py`](evidence/engineering-047/native-invalid-model/legacy_directory_audit.py) | 审查官方原生资源目录迁移的读取方及注册逻辑。 |
| [`native-invalid-model/rail_consumption.py`](evidence/engineering-047/native-invalid-model/rail_consumption.py) | 提取官方默认轨道消费方的字节码供静态审阅。 |
| [`route-attempt-03-first-window/capture.py`](evidence/engineering-047/route-attempt-03-first-window/capture.py) | 冻结第三次路线首个完成窗口，不改变运行中的观察器。 |
| [`route-attempt-03-first-window/observer-source.py`](evidence/engineering-047/route-attempt-03-first-window/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-03-start/observer-source.py`](evidence/engineering-047/route-attempt-03-start/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`route-attempt-03-start/run.py`](evidence/engineering-047/route-attempt-03-start/run.py) | 保存第三次两小时路线观察的启动、命令和 JFR 证据。 |
| [`snapshot-io/collect.py`](evidence/engineering-047/snapshot-io/collect.py) | 索引已经完成的快照 I/O 观测及对应源码字节。 |

### engineering-048

| 源码路径 | 用途 |
| --- | --- |
| [`candidate-artifact-review/audit.py`](evidence/engineering-048/candidate-artifact-review/audit.py) | 比较明确指定的候选制品，并离线重放已封存的审阅。 |
| [`candidate-artifact-review/run-01/audit.py`](evidence/engineering-048/candidate-artifact-review/run-01/audit.py) | 比较明确指定的候选制品，并离线重放已封存的审阅。 |
| [`candidate-artifact-review/run-01/inputs/evidence/engineering-048/snapshot-owned-channel/build_replay.py`](evidence/engineering-048/candidate-artifact-review/run-01/inputs/evidence/engineering-048/snapshot-owned-channel/build_replay.py) | 重跑指定候选构建并保留独立执行回执。 |
| [`candidate-artifact-review/verify_sealed.py`](evidence/engineering-048/candidate-artifact-review/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`diagnostic-consumer/final/source/evidence/engineering-048/diagnostic-consumer/run_review.py`](evidence/engineering-048/diagnostic-consumer/final/source/evidence/engineering-048/diagnostic-consumer/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`diagnostic-consumer/final/source/tools/client_experiment.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`diagnostic-consumer/final/source/tools/client_experiment_analysis.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`diagnostic-consumer/final/source/tools/native_diagnostic_review.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`diagnostic-consumer/final/source/tools/observe_packaged_client.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`diagnostic-consumer/final/source/tools/packaged_client.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`diagnostic-consumer/final/source/tools/test_client_experiment.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`diagnostic-consumer/final/source/tools/test_native_diagnostic_review.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/test_native_diagnostic_review.py) | 用合成控制检验原生诊断归因及实际错误保留规则。 |
| [`diagnostic-consumer/final/source/tools/test_packaged_client.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/test_packaged_client.py) | 检验打包及历史制品身份、JVM 启动参数、诊断配置和退出记录。 |
| [`diagnostic-consumer/final/source/tools/windows_snapshot_io.py`](evidence/engineering-048/diagnostic-consumer/final/source/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`diagnostic-consumer/run_review.py`](evidence/engineering-048/diagnostic-consumer/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`experiment/review-attempt01/source/evidence/engineering-048/experiment/run_review.py`](evidence/engineering-048/experiment/review-attempt01/source/evidence/engineering-048/experiment/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`experiment/review-attempt01/source/tools/client_experiment.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`experiment/review-attempt01/source/tools/client_experiment_analysis.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`experiment/review-attempt01/source/tools/observe_packaged_client.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`experiment/review-attempt01/source/tools/packaged_client.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`experiment/review-attempt01/source/tools/test_client_experiment.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`experiment/review-attempt01/source/tools/windows_snapshot_io.py`](evidence/engineering-048/experiment/review-attempt01/source/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`experiment/review-final/source/evidence/engineering-048/experiment/run_review.py`](evidence/engineering-048/experiment/review-final/source/evidence/engineering-048/experiment/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`experiment/review-final/source/tools/client_experiment.py`](evidence/engineering-048/experiment/review-final/source/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`experiment/review-final/source/tools/client_experiment_analysis.py`](evidence/engineering-048/experiment/review-final/source/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`experiment/review-final/source/tools/observe_packaged_client.py`](evidence/engineering-048/experiment/review-final/source/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`experiment/review-final/source/tools/packaged_client.py`](evidence/engineering-048/experiment/review-final/source/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`experiment/review-final/source/tools/test_client_experiment.py`](evidence/engineering-048/experiment/review-final/source/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`experiment/review-final/source/tools/windows_snapshot_io.py`](evidence/engineering-048/experiment/review-final/source/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`experiment/run_review.py`](evidence/engineering-048/experiment/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`native-invalid-model/audit_saved_rail_styles.py`](evidence/engineering-048/native-invalid-model/audit_saved_rail_styles.py) | 把隔离世界的保存轨道样式与此前原生分支审计对应。 |
| [`native-invalid-model/capture_startup.py`](evidence/engineering-048/native-invalid-model/capture_startup.py) | 保存首次诊断启动前缀和对应的早期探针代码。 |
| [`native-invalid-model/reproduce_early_classes.py`](evidence/engineering-048/native-invalid-model/reproduce_early_classes.py) | 重编译早期诊断源码并逐类核对实际启动字节。 |
| [`neutral-diagnostics/verify_artifacts.py`](evidence/engineering-048/neutral-diagnostics/verify_artifacts.py) | 核对存档的观察器身份、源输入及 JUnit 证据。 |
| [`neutral-runtime-01/archive-initial-source.py`](evidence/engineering-048/neutral-runtime-01/archive-initial-source.py) | 封存首轮实际原生观察器运行及其有限范围证据。 |
| [`neutral-runtime-01/archive.py`](evidence/engineering-048/neutral-runtime-01/archive.py) | 收集该轮已留存的运行结果、原始文件和哈希，供离线复核。 |
| [`neutral-runtime-01/source/capture_diagnostic_client.py`](evidence/engineering-048/neutral-runtime-01/source/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`neutral-runtime-01/source/packaged_client.py`](evidence/engineering-048/neutral-runtime-01/source/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-01/source/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-01/source/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-final/archive.py`](evidence/engineering-048/neutral-runtime-02-final/archive.py) | 收集该轮已留存的运行结果、原始文件和哈希，供离线复核。 |
| [`neutral-runtime-02-final/run_verification.py`](evidence/engineering-048/neutral-runtime-02-final/run_verification.py) | 记录一次独立验证的完整实际运行输出。 |
| [`neutral-runtime-02-final/sealed-01/archive-source.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/archive-source.py) | 封存第二轮中立观察器运行，读取已结束实例的证据。 |
| [`neutral-runtime-02-final/sealed-01/prefix/capture-script.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/prefix/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`neutral-runtime-02-final/sealed-01/prefix/sources/tools/client_experiment_analysis.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/prefix/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`neutral-runtime-02-final/sealed-01/prefix/sources/tools/native_diagnostic_review.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/prefix/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`neutral-runtime-02-final/sealed-01/prefix/sources/tools/packaged_client.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/prefix/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-02-final/sealed-01/prefix/sources/tools/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-01/prefix/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-final/sealed-02/archive.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/archive.py) | 收集该轮已留存的运行结果、原始文件和哈希，供离线复核。 |
| [`neutral-runtime-02-final/sealed-02/capture-sources/capture_diagnostic_client.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/capture-sources/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`neutral-runtime-02-final/sealed-02/capture-sources/packaged_client.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/capture-sources/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-02-final/sealed-02/capture-sources/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/capture-sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-final/sealed-02/prefix/capture-script.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/prefix/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`neutral-runtime-02-final/sealed-02/prefix/sources/tools/client_experiment_analysis.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/prefix/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`neutral-runtime-02-final/sealed-02/prefix/sources/tools/native_diagnostic_review.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/prefix/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`neutral-runtime-02-final/sealed-02/prefix/sources/tools/packaged_client.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/prefix/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-02-final/sealed-02/prefix/sources/tools/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-02-final/sealed-02/prefix/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-final/verify.py`](evidence/engineering-048/neutral-runtime-02-final/verify.py) | 离线独立复核已封存的第二次诊断运行。 |
| [`neutral-runtime-02-review/capture-01/capture-script.py`](evidence/engineering-048/neutral-runtime-02-review/capture-01/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`neutral-runtime-02-review/capture-01/sources/tools/client_experiment_analysis.py`](evidence/engineering-048/neutral-runtime-02-review/capture-01/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`neutral-runtime-02-review/capture-01/sources/tools/native_diagnostic_review.py`](evidence/engineering-048/neutral-runtime-02-review/capture-01/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`neutral-runtime-02-review/capture-01/sources/tools/packaged_client.py`](evidence/engineering-048/neutral-runtime-02-review/capture-01/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-02-review/capture-01/sources/tools/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-02-review/capture-01/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-review/capture-02/capture-script.py`](evidence/engineering-048/neutral-runtime-02-review/capture-02/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`neutral-runtime-02-review/capture-02/sources/tools/client_experiment_analysis.py`](evidence/engineering-048/neutral-runtime-02-review/capture-02/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`neutral-runtime-02-review/capture-02/sources/tools/native_diagnostic_review.py`](evidence/engineering-048/neutral-runtime-02-review/capture-02/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`neutral-runtime-02-review/capture-02/sources/tools/packaged_client.py`](evidence/engineering-048/neutral-runtime-02-review/capture-02/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`neutral-runtime-02-review/capture-02/sources/tools/windows_snapshot_io.py`](evidence/engineering-048/neutral-runtime-02-review/capture-02/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral-runtime-02-review/capture_review.py`](evidence/engineering-048/neutral-runtime-02-review/capture_review.py) | 从已运行的 JVM 获取只读归因证据。 |
| [`neutral-runtime-02-review/replay_review.py`](evidence/engineering-048/neutral-runtime-02-review/replay_review.py) | 用封存的消费端源码和运行数据重放诊断归因。 |
| [`packaged-owned-channel/assess.py`](evidence/engineering-048/packaged-owned-channel/assess.py) | 独立核对保留的打包客户端运行回执。 |
| [`packaged-owned-channel/capture_final_inputs.py`](evidence/engineering-048/packaged-owned-channel/capture_final_inputs.py) | 在进程退出后封存文件身份。 |
| [`packaged-owned-channel/negative_controls.py`](evidence/engineering-048/packaged-owned-channel/negative_controls.py) | 用实际回执副本检查审阅器能否拒绝被更改的输入。 |
| [`packaged-owned-channel/run_matrix.py`](evidence/engineering-048/packaged-owned-channel/run_matrix.py) | 针对冻结候选运行新打包客户端矩阵，记录每例真实准备和启动。 |
| [`packaged-owned-channel/seal.py`](evidence/engineering-048/packaged-owned-channel/seal.py) | 盘点并独立重新计算打包通道证据的文件指纹。 |
| [`packaged-owned-channel/sources/run_matrix-byte-log.py`](evidence/engineering-048/packaged-owned-channel/sources/run_matrix-byte-log.py) | 执行己方通道候选的打包客户端矩阵，并保留原始字节日志。 |
| [`packaged-owned-channel/sources/run_matrix.py`](evidence/engineering-048/packaged-owned-channel/sources/run_matrix.py) | 针对冻结候选运行新打包客户端矩阵，记录每例真实准备和启动。 |
| [`packaged-owned-channel/sources/tools/legacy_identity.py`](evidence/engineering-048/packaged-owned-channel/sources/tools/legacy_identity.py) | 按已审计的历史伴随模组指纹适配旧版本的制品身份。 |
| [`packaged-owned-channel/sources/tools/observe_packaged_client.py`](evidence/engineering-048/packaged-owned-channel/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`packaged-owned-channel/sources/tools/packaged_client.py`](evidence/engineering-048/packaged-owned-channel/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`packaged-owned-channel/sources/tools/windows_snapshot_io.py`](evidence/engineering-048/packaged-owned-channel/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`reload-before-recorder/live-readonly-01/sources/client_experiment_analysis.py`](evidence/engineering-048/reload-before-recorder/live-readonly-01/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`reload-before-recorder/live-readonly-01/sources/native_diagnostic_review.py`](evidence/engineering-048/reload-before-recorder/live-readonly-01/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`reload-before-recorder/live-readonly-01/sources/observe_packaged_client.py`](evidence/engineering-048/reload-before-recorder/live-readonly-01/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`reload-before-recorder/live-readonly-01/sources/reload_before_recorder.py`](evidence/engineering-048/reload-before-recorder/live-readonly-01/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`reload-before-recorder/live-readonly-01/sources/windows_snapshot_io.py`](evidence/engineering-048/reload-before-recorder/live-readonly-01/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`reload-before-recorder/source/client_experiment_analysis.py`](evidence/engineering-048/reload-before-recorder/source/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`reload-before-recorder/source/native_diagnostic_review.py`](evidence/engineering-048/reload-before-recorder/source/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`reload-before-recorder/source/observe_packaged_client.py`](evidence/engineering-048/reload-before-recorder/source/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`reload-before-recorder/source/reload_before_recorder.py`](evidence/engineering-048/reload-before-recorder/source/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`reload-before-recorder/source/test_reload_before_recorder.py`](evidence/engineering-048/reload-before-recorder/source/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`reload-before-recorder/source/test_windows_snapshot_io.py`](evidence/engineering-048/reload-before-recorder/source/test_windows_snapshot_io.py) | 检验 Windows 实际替换语义与快照读写共享行为。 |
| [`reload-before-recorder/source/windows_snapshot_io.py`](evidence/engineering-048/reload-before-recorder/source/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`route-recovery/assess.py`](evidence/engineering-048/route-recovery/assess.py) | 独立核对保留的打包客户端运行回执。 |
| [`route-recovery/capture.py`](evidence/engineering-048/route-recovery/capture.py) | 保存第三次路线失败的原始证据和日志，保留现场输入。 |
| [`route-recovery/sharing_probe.py`](evidence/engineering-048/route-recovery/sharing_probe.py) | 用 Windows 临时夹具复现文件共享及替换行为。 |
| [`route-recovery/source-inputs/tools/observe_packaged_client.py`](evidence/engineering-048/route-recovery/source-inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`route-recovery/source-inputs/tools/test_observe_packaged_client.py`](evidence/engineering-048/route-recovery/source-inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`route-recovery/source-inputs/tools/test_windows_snapshot_io.py`](evidence/engineering-048/route-recovery/source-inputs/tools/test_windows_snapshot_io.py) | 检验 Windows 实际替换语义与快照读写共享行为。 |
| [`route-recovery/source-inputs/tools/windows_snapshot_io.py`](evidence/engineering-048/route-recovery/source-inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`snapshot-abrupt/delete-on-close-control/initial-runner.py`](evidence/engineering-048/snapshot-abrupt/delete-on-close-control/initial-runner.py) | 首轮强制退出审计，验证临时溢写文件在 Runtime.halt 后的状态。 |
| [`snapshot-abrupt/delete_on_close_control.py`](evidence/engineering-048/snapshot-abrupt/delete_on_close_control.py) | 记录己方 JVM 强制退出时 JDK DELETE_ON_CLOSE 的实际表现。 |
| [`snapshot-abrupt/official-nf248/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-abrupt/official-nf248/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-abrupt/official-nf265/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-abrupt/official-nf265/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-abrupt/summarize.py`](evidence/engineering-048/snapshot-abrupt/summarize.py) | 核对实际强制退出回执，汇总审计结果和清理行为。 |
| [`snapshot-owned-channel/abrupt-nf248/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-owned-channel/abrupt-nf248/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-owned-channel/abrupt-nf265/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-owned-channel/abrupt-nf265/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-owned-channel/build_replay.py`](evidence/engineering-048/snapshot-owned-channel/build_replay.py) | 重跑指定候选构建并保留独立执行回执。 |
| [`snapshot-owned-channel/inputs/tools/acceptance/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-owned-channel/inputs/tools/acceptance/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-owned-channel/inputs/tools/windows_snapshot_io.py`](evidence/engineering-048/snapshot-owned-channel/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`snapshot-owned-channel/large_matrix.py`](evidence/engineering-048/snapshot-owned-channel/large_matrix.py) | 以两种字符串表示为对照，重放约 102 MB 真实源输入。 |
| [`snapshot-owned-channel/old-reader-control/snapshot_abrupt_audit.py`](evidence/engineering-048/snapshot-owned-channel/old-reader-control/snapshot_abrupt_audit.py) | 保存该次隔离 JVM 强制退出后的真实快照读取器行为审计。 |
| [`snapshot-owned-channel/seal_evidence.py`](evidence/engineering-048/snapshot-owned-channel/seal_evidence.py) | 交叉核对已完成的己方通道证据并封存实际文件。 |

### engineering-049

| 源码路径 | 用途 |
| --- | --- |
| [`consumer-contract/diagnose_realtime.py`](evidence/engineering-049/consumer-contract/diagnose_realtime.py) | 单独运行一个既有实时测试并在清理前保存输出。 |
| [`consumer-contract/run-01/runner-source.py`](evidence/engineering-049/consumer-contract/run-01/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`consumer-contract/run-01/sources/tools/client_experiment_analysis.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`consumer-contract/run-01/sources/tools/native_diagnostic_review.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`consumer-contract/run-01/sources/tools/observe_packaged_client.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`consumer-contract/run-01/sources/tools/reload_before_recorder.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`consumer-contract/run-01/sources/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`consumer-contract/run-01/sources/tools/test_observe_packaged_client.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`consumer-contract/run-01/sources/tools/test_reload_before_recorder.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`consumer-contract/run-01/sources/tools/test_windows_snapshot_io.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/test_windows_snapshot_io.py) | 检验 Windows 实际替换语义与快照读写共享行为。 |
| [`consumer-contract/run-01/sources/tools/windows_snapshot_io.py`](evidence/engineering-049/consumer-contract/run-01/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`consumer-contract/run-02-targeted/runner-source.py`](evidence/engineering-049/consumer-contract/run-02-targeted/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`consumer-contract/run-02-targeted/sources/tools/client_experiment_analysis.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`consumer-contract/run-02-targeted/sources/tools/native_diagnostic_review.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`consumer-contract/run-02-targeted/sources/tools/observe_packaged_client.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`consumer-contract/run-02-targeted/sources/tools/reload_before_recorder.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`consumer-contract/run-02-targeted/sources/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`consumer-contract/run-02-targeted/sources/tools/test_observe_packaged_client.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`consumer-contract/run-02-targeted/sources/tools/test_reload_before_recorder.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`consumer-contract/run-02-targeted/sources/tools/test_windows_snapshot_io.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/test_windows_snapshot_io.py) | 检验 Windows 实际替换语义与快照读写共享行为。 |
| [`consumer-contract/run-02-targeted/sources/tools/windows_snapshot_io.py`](evidence/engineering-049/consumer-contract/run-02-targeted/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`consumer-contract/run-03-diagnostic/completed-observation/observer-source.py`](evidence/engineering-049/consumer-contract/run-03-diagnostic/completed-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`consumer-contract/run-03-diagnostic/completed-observation/windows_snapshot_io.py`](evidence/engineering-049/consumer-contract/run-03-diagnostic/completed-observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`consumer-contract/run-03-diagnostic/runner-source.py`](evidence/engineering-049/consumer-contract/run-03-diagnostic/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`consumer-contract/run_review.py`](evidence/engineering-049/consumer-contract/run_review.py) | 离线驱动本次原生诊断消费端工程审阅。 |
| [`consumer-contract/seal_review.py`](evidence/engineering-049/consumer-contract/seal_review.py) | 复核已保留的专项运行，封存全部有效字节和哈希。 |
| [`full-load-startup-seal/run-01/runner-source.py`](evidence/engineering-049/full-load-startup-seal/run-01/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`full-load-startup-seal/run-01/verify_sealed.py`](evidence/engineering-049/full-load-startup-seal/run-01/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`full-load-startup-seal/seal_startup.py`](evidence/engineering-049/full-load-startup-seal/seal_startup.py) | 只用已封存输入补齐历史启动验证与索引。 |
| [`full-load-startup/assess_prefix.py`](evidence/engineering-049/full-load-startup/assess_prefix.py) | 校验启动前缀，并绑定实际客户端、输入和原生数据。 |
| [`full-load-startup/assessment-01/failed-script.py`](evidence/engineering-049/full-load-startup/assessment-01/failed-script.py) | 保留失败尝试中的启动前缀归属校验脚本。 |
| [`full-load-startup/assessment-01/sources/tools/client_experiment_analysis.py`](evidence/engineering-049/full-load-startup/assessment-01/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`full-load-startup/assessment-01/sources/tools/native_diagnostic_review.py`](evidence/engineering-049/full-load-startup/assessment-01/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`full-load-startup/assessment-01/sources/tools/packaged_client.py`](evidence/engineering-049/full-load-startup/assessment-01/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`full-load-startup/assessment-01/sources/tools/windows_snapshot_io.py`](evidence/engineering-049/full-load-startup/assessment-01/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`full-load-startup/assessment-02/collector-sources/capture_diagnostic_client.py`](evidence/engineering-049/full-load-startup/assessment-02/collector-sources/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`full-load-startup/assessment-02/collector-sources/packaged_client.py`](evidence/engineering-049/full-load-startup/assessment-02/collector-sources/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`full-load-startup/assessment-02/collector-sources/windows_snapshot_io.py`](evidence/engineering-049/full-load-startup/assessment-02/collector-sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`full-load-startup/assessment-02/failed-script.py`](evidence/engineering-049/full-load-startup/assessment-02/failed-script.py) | 保留失败尝试中的启动前缀归属校验脚本。 |
| [`full-load-startup/assessment-02/sources/tools/client_experiment_analysis.py`](evidence/engineering-049/full-load-startup/assessment-02/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`full-load-startup/assessment-02/sources/tools/native_diagnostic_review.py`](evidence/engineering-049/full-load-startup/assessment-02/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`full-load-startup/assessment-02/sources/tools/packaged_client.py`](evidence/engineering-049/full-load-startup/assessment-02/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`full-load-startup/assessment-02/sources/tools/windows_snapshot_io.py`](evidence/engineering-049/full-load-startup/assessment-02/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`full-load-startup/assessment-03/assess-prefix-script.py`](evidence/engineering-049/full-load-startup/assessment-03/assess-prefix-script.py) | 把不可变启动日志前缀与实际客户端、输入及原生证据关联。 |
| [`full-load-startup/assessment-03/collector-sources/capture_diagnostic_client.py`](evidence/engineering-049/full-load-startup/assessment-03/collector-sources/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`full-load-startup/assessment-03/collector-sources/packaged_client.py`](evidence/engineering-049/full-load-startup/assessment-03/collector-sources/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`full-load-startup/assessment-03/collector-sources/windows_snapshot_io.py`](evidence/engineering-049/full-load-startup/assessment-03/collector-sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`full-load-startup/assessment-03/sources/tools/client_experiment_analysis.py`](evidence/engineering-049/full-load-startup/assessment-03/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`full-load-startup/assessment-03/sources/tools/native_diagnostic_review.py`](evidence/engineering-049/full-load-startup/assessment-03/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`full-load-startup/assessment-03/sources/tools/packaged_client.py`](evidence/engineering-049/full-load-startup/assessment-03/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`full-load-startup/assessment-03/sources/tools/windows_snapshot_io.py`](evidence/engineering-049/full-load-startup/assessment-03/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`full-load-startup/bind_build_sources.py`](evidence/engineering-049/full-load-startup/bind_build_sources.py) | 记录观察工具 JAR 对应的准确构建来源、输入和回执。 |
| [`full-load-startup/build-bindings-02/bind-script.py`](evidence/engineering-049/full-load-startup/build-bindings-02/bind-script.py) | 冻结两份实机观察工具 JAR 的构建回执及输入。 |
| [`full-load-startup/build-bindings/failed-script.py`](evidence/engineering-049/full-load-startup/build-bindings/failed-script.py) | 保留失败尝试中的启动前缀归属校验脚本。 |
| [`full-load-startup/capture-01/freeze-script.py`](evidence/engineering-049/full-load-startup/capture-01/freeze-script.py) | 冻结后续重载前保留的启动证据。 |
| [`full-load-startup/freeze_prefix.py`](evidence/engineering-049/full-load-startup/freeze_prefix.py) | 冻结启动阶段已经产生的日志和观察证据。 |
| [`full-load-startup/verify_sealed.py`](evidence/engineering-049/full-load-startup/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/client_experiment_analysis.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/native_diagnostic_review.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`observer-stop-control/final-realtime-pair-01/inputs/tools/windows_snapshot_io.py`](evidence/engineering-049/observer-stop-control/final-realtime-pair-01/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observer-stop-control/regression-01/inputs/tools/client_experiment_analysis.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observer-stop-control/regression-01/inputs/tools/native_diagnostic_review.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observer-stop-control/regression-01/inputs/tools/observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observer-stop-control/regression-01/inputs/tools/reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observer-stop-control/regression-01/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`observer-stop-control/regression-01/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`observer-stop-control/regression-01/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`observer-stop-control/regression-01/inputs/tools/windows_snapshot_io.py`](evidence/engineering-049/observer-stop-control/regression-01/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observer-stop-control/run_head_control.py`](evidence/engineering-049/observer-stop-control/run_head_control.py) | 对当时 HEAD 源码运行工程回归对照。 |
| [`observer-stop-control/run_tests.py`](evidence/engineering-049/observer-stop-control/run_tests.py) | 运行当时选定的工程测试并记录真实退出及输出。 |
| [`observer-stop-control/source-before/tools/observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/source-before/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observer-stop-control/source-before/tools/test_observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/source-before/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`observer-stop-control/targeted-01/inputs/tools/client_experiment_analysis.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observer-stop-control/targeted-01/inputs/tools/native_diagnostic_review.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observer-stop-control/targeted-01/inputs/tools/observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observer-stop-control/targeted-01/inputs/tools/reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observer-stop-control/targeted-01/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`observer-stop-control/targeted-01/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`observer-stop-control/targeted-01/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`observer-stop-control/targeted-01/inputs/tools/windows_snapshot_io.py`](evidence/engineering-049/observer-stop-control/targeted-01/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/client_experiment_analysis.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/native_diagnostic_review.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`observer-stop-control/targeted-final-02/inputs/tools/windows_snapshot_io.py`](evidence/engineering-049/observer-stop-control/targeted-final-02/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`performance-preparation/audit_preparation.py`](evidence/engineering-049/performance-preparation/audit_preparation.py) | 离线复核试验模板和准备状态。 |
| [`performance-preparation/capture_context.py`](evidence/engineering-049/performance-preparation/capture_context.py) | 采集机器和后台进程上下文供方案资格检查。 |
| [`performance-preparation/complete_scenario.py`](evidence/engineering-049/performance-preparation/complete_scenario.py) | 用封存硬件信息及 powercfg 结果补齐测试场景声明。 |
| [`performance-preparation/prepare_templates.py`](evidence/engineering-049/performance-preparation/prepare_templates.py) | 准备四个不可变的配对性能试验模板。 |
| [`performance-preparation/seal_preparation.py`](evidence/engineering-049/performance-preparation/seal_preparation.py) | 为封闭的准备阶段生成和核对输入文件清单。 |
| [`performance-preparation/source/tools/client_experiment.py`](evidence/engineering-049/performance-preparation/source/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`performance-preparation/source/tools/client_experiment_analysis.py`](evidence/engineering-049/performance-preparation/source/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`performance-preparation/source/tools/legacy_identity.py`](evidence/engineering-049/performance-preparation/source/tools/legacy_identity.py) | 按已审计的历史伴随模组指纹适配旧版本的制品身份。 |
| [`performance-preparation/source/tools/native_diagnostic_review.py`](evidence/engineering-049/performance-preparation/source/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`performance-preparation/source/tools/packaged_client.py`](evidence/engineering-049/performance-preparation/source/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`performance-preparation/source/tools/windows_snapshot_io.py`](evidence/engineering-049/performance-preparation/source/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`publisher-race/build_and_seal.py`](evidence/engineering-049/publisher-race/build_and_seal.py) | 构建当时的候选制品并将回执和产物一起封存。 |
| [`publisher-race/failed-runtime/consumer/client_experiment_analysis.py`](evidence/engineering-049/publisher-race/failed-runtime/consumer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`publisher-race/failed-runtime/consumer/native_diagnostic_review.py`](evidence/engineering-049/publisher-race/failed-runtime/consumer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`publisher-race/failed-runtime/consumer/observer-source.py`](evidence/engineering-049/publisher-race/failed-runtime/consumer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`publisher-race/failed-runtime/consumer/reload_before_recorder.py`](evidence/engineering-049/publisher-race/failed-runtime/consumer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`publisher-race/failed-runtime/consumer/windows_snapshot_io.py`](evidence/engineering-049/publisher-race/failed-runtime/consumer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`publisher-race/failed-runtime/recorder/sources/client_experiment_analysis.py`](evidence/engineering-049/publisher-race/failed-runtime/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`publisher-race/failed-runtime/recorder/sources/native_diagnostic_review.py`](evidence/engineering-049/publisher-race/failed-runtime/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`publisher-race/failed-runtime/recorder/sources/observe_packaged_client.py`](evidence/engineering-049/publisher-race/failed-runtime/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`publisher-race/failed-runtime/recorder/sources/reload_before_recorder.py`](evidence/engineering-049/publisher-race/failed-runtime/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`publisher-race/failed-runtime/recorder/sources/windows_snapshot_io.py`](evidence/engineering-049/publisher-race/failed-runtime/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`publisher-race/old-sources/tools/observe_packaged_client.py`](evidence/engineering-049/publisher-race/old-sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`publisher-race/old-sources/tools/reload_before_recorder.py`](evidence/engineering-049/publisher-race/old-sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`publisher-race/old-sources/tools/windows_snapshot_io.py`](evidence/engineering-049/publisher-race/old-sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`publisher-race/reproduce_publication.py`](evidence/engineering-049/publisher-race/reproduce_publication.py) | 在 Windows 临时位置重现快照发布和替换语义。 |
| [`publisher-race/seal_completed.failed01.py`](evidence/engineering-049/publisher-race/seal_completed.failed01.py) | 保存第一次失败的探针构建封存脚本供复核。 |
| [`publisher-race/seal_completed.py`](evidence/engineering-049/publisher-race/seal_completed.py) | 封存已完成的仅探针构建的产物和输入证据。 |
| [`publisher-race/sealed-01/independent-posix-rename/reader-source.py`](evidence/engineering-049/publisher-race/sealed-01/independent-posix-rename/reader-source.py) | 保存允许发布方替换路径的历史 Windows 快照读取器。 |
| [`publisher-race/sealed-01/independent-posix-rename/reproducer-source.py`](evidence/engineering-049/publisher-race/sealed-01/independent-posix-rename/reproducer-source.py) | 保存用于复现 Windows 快照发布行为的临时测试代码。 |
| [`publisher-race/sealed-01/source/evidence/engineering-049/publisher-race/build_and_seal.py`](evidence/engineering-049/publisher-race/sealed-01/source/evidence/engineering-049/publisher-race/build_and_seal.py) | 构建当时的候选制品并将回执和产物一起封存。 |
| [`publisher-race/sealed-01/source/evidence/engineering-049/publisher-race/seal_completed.py`](evidence/engineering-049/publisher-race/sealed-01/source/evidence/engineering-049/publisher-race/seal_completed.py) | 封存已完成的仅探针构建的产物和输入证据。 |
| [`publisher-race/verify_index.py`](evidence/engineering-049/publisher-race/verify_index.py) | 独立复核已封存的发布工程证据索引。 |
| [`release/build_and_audit.py`](evidence/engineering-049/release/build_and_audit.py) | 构建指定官方候选包，并审计构建输出和成员指纹。 |
| [`release/verify_sealed.py`](evidence/engineering-049/release/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`unfinished-owned-049b/seal_unfinished.py`](evidence/engineering-049/unfinished-owned-049b/seal_unfinished.py) | 归档未完成的诊断运行并保留缺失的退出信息。 |
| [`unfinished-owned-049b/sealed-01/collector-sources/tools/capture_diagnostic_client.py`](evidence/engineering-049/unfinished-owned-049b/sealed-01/collector-sources/tools/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`unfinished-owned-049b/sealed-01/collector-sources/tools/packaged_client.py`](evidence/engineering-049/unfinished-owned-049b/sealed-01/collector-sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`unfinished-owned-049b/sealed-01/collector-sources/tools/windows_snapshot_io.py`](evidence/engineering-049/unfinished-owned-049b/sealed-01/collector-sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`unfinished-owned-049b/sealed-01/source/seal_unfinished.py`](evidence/engineering-049/unfinished-owned-049b/sealed-01/source/seal_unfinished.py) | 归档未完成的诊断运行并保留缺失的退出信息。 |
| [`unfinished-owned-049b/verify_sealed.py`](evidence/engineering-049/unfinished-owned-049b/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |

### engineering-050

| 源码路径 | 用途 |
| --- | --- |
| [`native-log-stream/actual-read-01/sources/tools/client_experiment.py`](evidence/engineering-050/native-log-stream/actual-read-01/sources/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-log-stream/actual-read-01/sources/tools/native_log_stream.py`](evidence/engineering-050/native-log-stream/actual-read-01/sources/tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`native-log-stream/actual-read-01/sources/tools/observe_packaged_client.py`](evidence/engineering-050/native-log-stream/actual-read-01/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-log-stream/actual-read-01/sources/tools/reload_before_recorder.py`](evidence/engineering-050/native-log-stream/actual-read-01/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-log-stream/actual-read-01/sources/tools/windows_process_identity.py`](evidence/engineering-050/native-log-stream/actual-read-01/sources/tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`native-log-stream/capture_actual_inputs.py`](evidence/engineering-050/native-log-stream/capture_actual_inputs.py) | 复制实际滚动日志输入的原始字节，供离线对照。 |
| [`native-log-stream/capture_release_proof.py`](evidence/engineering-050/native-log-stream/capture_release_proof.py) | 冻结两个实际加载器配置和已发布日志相关字节码。 |
| [`native-log-stream/engineering-run-01/runner-source.py`](evidence/engineering-050/native-log-stream/engineering-run-01/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`native-log-stream/engineering-run-01/sources/tools/client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-log-stream/engineering-run-01/sources/tools/log_stream_test_support.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/log_stream_test_support.py) | 构造离线滚动日志测试夹具。 |
| [`native-log-stream/engineering-run-01/sources/tools/native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`native-log-stream/engineering-run-01/sources/tools/observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-log-stream/engineering-run-01/sources/tools/reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-log-stream/engineering-run-01/sources/tools/test_client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-log-stream/engineering-run-01/sources/tools/test_native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/test_native_log_stream.py) | 检验滚动日志、原始字节保持、缺段和发布变更处理。 |
| [`native-log-stream/engineering-run-01/sources/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-log-stream/engineering-run-01/sources/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-log-stream/engineering-run-01/sources/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-01/sources/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-log-stream/engineering-run-02-targeted/runner-source.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/log_stream_test_support.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/log_stream_test_support.py) | 构造离线滚动日志测试夹具。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/test_client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/test_native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/test_native_log_stream.py) | 检验滚动日志、原始字节保持、缺段和发布变更处理。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-log-stream/engineering-run-02-targeted/sources/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-02-targeted/sources/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-log-stream/engineering-run-03-final/runner-source.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/log_stream_test_support.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/log_stream_test_support.py) | 构造离线滚动日志测试夹具。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/test_client_experiment.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/test_native_log_stream.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/test_native_log_stream.py) | 检验滚动日志、原始字节保持、缺段和发布变更处理。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-log-stream/engineering-run-03-final/sources/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-log-stream/engineering-run-03-final/sources/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-log-stream/release-proof-02/capture-script.py`](evidence/engineering-050/native-log-stream/release-proof-02/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`native-log-stream/release-proof/capture-script.py`](evidence/engineering-050/native-log-stream/release-proof/capture-script.py) | 采集该轮既有 JVM 的观察证据并记录归属。 |
| [`native-log-stream/run_engineering.py`](evidence/engineering-050/native-log-stream/run_engineering.py) | 以冻结输入执行范围明确的工程检查并保存子进程回执。 |
| [`native-log-stream/sealed-dependencies/client_experiment_analysis.py`](evidence/engineering-050/native-log-stream/sealed-dependencies/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`native-log-stream/sealed-dependencies/native_diagnostic_review.py`](evidence/engineering-050/native-log-stream/sealed-dependencies/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`native-log-stream/sealed-dependencies/windows_snapshot_io.py`](evidence/engineering-050/native-log-stream/sealed-dependencies/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`native-log-stream/verify_actual_read.py`](evidence/engineering-050/native-log-stream/verify_actual_read.py) | 读取己方 JVM 完整滚动日志并验证真实采集。 |
| [`native-log-stream/verify_sealed.py`](evidence/engineering-050/native-log-stream/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`native-process-identity/feasibility-01/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/feasibility-01/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/feasibility-01/source.py`](evidence/engineering-050/native-process-identity/feasibility-01/source.py) | 保存当时 Class 60 原生进程查询的可行性实现。 |
| [`native-process-identity/feasibility-02/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/feasibility-02/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/feasibility-02/source.py`](evidence/engineering-050/native-process-identity/feasibility-02/source.py) | 保存当时 Class 60 原生进程查询的可行性实现。 |
| [`native-process-identity/feasibility.py`](evidence/engineering-050/native-process-identity/feasibility.py) | 用自建的普通 Windows 子进程检查 Class 60 查询可行性。 |
| [`native-process-identity/native-tests-01/inputs/tools/client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-process-identity/native-tests-01/inputs/tools/observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-process-identity/native-tests-01/inputs/tools/reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-process-identity/native-tests-01/inputs/tools/test_client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-process-identity/native-tests-01/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-process-identity/native-tests-01/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-process-identity/native-tests-01/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-process-identity/native-tests-01/inputs/tools/test_windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/test_windows_process_identity.py) | 检验 Windows 进程句柄身份、命令行和被测子进程退出边界。 |
| [`native-process-identity/native-tests-01/inputs/tools/windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`native-process-identity/native-tests-01/inputs/tools/windows_snapshot_io.py`](evidence/engineering-050/native-process-identity/native-tests-01/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`native-process-identity/native-tests-01/owned-child/exit-during-query/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-01/owned-child/exit-during-query/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/native-tests-01/owned-child/positive/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-01/owned-child/positive/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/test_windows_process_identity.py) | 检验 Windows 进程句柄身份、命令行和被测子进程退出边界。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`native-process-identity/native-tests-byte-preserved-03/inputs/tools/windows_snapshot_io.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`native-process-identity/native-tests-byte-preserved-03/owned-child/exit-during-query/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/owned-child/exit-during-query/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/native-tests-byte-preserved-03/owned-child/positive/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-byte-preserved-03/owned-child/positive/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/client_experiment.py) | 资格检查、冻结输入、执行并审计官方整客户端实验。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/test_client_experiment.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/test_client_experiment.py) | 检验客户端实验策略、调度、观察区间、JFR 导出和配对判定。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/test_neutral_reload_adapter.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/test_neutral_reload_adapter.py) | 检验中立观察器的重载契约、期次和原生证据读取。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/test_observe_packaged_client.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/test_observe_packaged_client.py) | 检验打包客户端只读观察、辅助采样、进程退出和路线时间窗口。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/test_reload_before_recorder.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/test_reload_before_recorder.py) | 检验重载前录制器的稳定性、日志拥有者和封存日志。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/test_windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/test_windows_process_identity.py) | 检验 Windows 进程句柄身份、命令行和被测子进程退出边界。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/windows_process_identity.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`native-process-identity/native-tests-final-02/inputs/tools/windows_snapshot_io.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/inputs/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`native-process-identity/native-tests-final-02/owned-child/exit-during-query/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/owned-child/exit-during-query/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/native-tests-final-02/owned-child/positive/owned-child-列车-🚆.py`](evidence/engineering-050/native-process-identity/native-tests-final-02/owned-child/positive/owned-child-%E5%88%97%E8%BD%A6-%F0%9F%9A%86.py) | 用于 Windows 原生进程身份测试的己方短命子进程，文件名包含 Unicode。 |
| [`native-process-identity/run_tests.py`](evidence/engineering-050/native-process-identity/run_tests.py) | 运行当时选定的工程测试并记录真实退出及输出。 |
| [`neutral103-startup-verification/run-01/runner-source.py`](evidence/engineering-050/neutral103-startup-verification/run-01/runner-source.py) | 冻结消费端工程用例并运行范围明确的对照。 |
| [`neutral103-startup-verification/run-01/verifier-source.py`](evidence/engineering-050/neutral103-startup-verification/run-01/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`neutral103-startup-verification/run_verification.py`](evidence/engineering-050/neutral103-startup-verification/run_verification.py) | 记录一次独立验证的完整实际运行输出。 |
| [`neutral103-startup-verification/verify_startup.py`](evidence/engineering-050/neutral103-startup-verification/verify_startup.py) | 独立复核封存的启动记录和进程参数。 |
| [`neutral103-startup/capture-01/observation/client_experiment_analysis.py`](evidence/engineering-050/neutral103-startup/capture-01/observation/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`neutral103-startup/capture-01/observation/native_diagnostic_review.py`](evidence/engineering-050/neutral103-startup/capture-01/observation/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`neutral103-startup/capture-01/observation/observer-source.py`](evidence/engineering-050/neutral103-startup/capture-01/observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`neutral103-startup/capture-01/observation/reload_before_recorder.py`](evidence/engineering-050/neutral103-startup/capture-01/observation/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`neutral103-startup/capture-01/observation/windows_snapshot_io.py`](evidence/engineering-050/neutral103-startup/capture-01/observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`neutral103-startup/freeze_startup.py`](evidence/engineering-050/neutral103-startup/freeze_startup.py) | 封存既有的启动结果。 |
| [`observation-attempts-verification/independent-seal-review-20261116-a/run_verification.py`](evidence/engineering-050/observation-attempts-verification/independent-seal-review-20261116-a/run_verification.py) | 记录一次独立验证的完整实际运行输出。 |
| [`observation-attempts-verification/independent-seal-review-20261116-a/verify_sealed_attempts.py`](evidence/engineering-050/observation-attempts-verification/independent-seal-review-20261116-a/verify_sealed_attempts.py) | 只用标准库复核封存的尝试及其哈希，限制路径范围。 |
| [`observation-attempts/capture-01/attempts/reload-observation/observer-source.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`observation-attempts/capture-01/attempts/reload-observation/windows_snapshot_io.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observation-attempts/capture-01/attempts/reload-recorder/sources/client_experiment_analysis.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observation-attempts/capture-01/attempts/reload-recorder/sources/native_diagnostic_review.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observation-attempts/capture-01/attempts/reload-recorder/sources/observe_packaged_client.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`observation-attempts/capture-01/attempts/reload-recorder/sources/reload_before_recorder.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observation-attempts/capture-01/attempts/reload-recorder/sources/windows_snapshot_io.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/reload-recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observation-attempts/capture-01/attempts/startup/client_experiment_analysis.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/startup/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`observation-attempts/capture-01/attempts/startup/native_diagnostic_review.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/startup/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`observation-attempts/capture-01/attempts/startup/observer-source.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/startup/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`observation-attempts/capture-01/attempts/startup/reload_before_recorder.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/startup/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`observation-attempts/capture-01/attempts/startup/windows_snapshot_io.py`](evidence/engineering-050/observation-attempts/capture-01/attempts/startup/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observation-attempts/capture-01/collector-checkpoint/sources/capture_diagnostic_client.py`](evidence/engineering-050/observation-attempts/capture-01/collector-checkpoint/sources/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`observation-attempts/capture-01/collector-checkpoint/sources/packaged_client.py`](evidence/engineering-050/observation-attempts/capture-01/collector-checkpoint/sources/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`observation-attempts/capture-01/collector-checkpoint/sources/windows_snapshot_io.py`](evidence/engineering-050/observation-attempts/capture-01/collector-checkpoint/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`observation-attempts/capture_attempts.py`](evidence/engineering-050/observation-attempts/capture_attempts.py) | 保留三轮已结束尝试及当前采集器的只读日志前缀。 |
| [`owned049c-disposition/seal.py`](evidence/engineering-050/owned049c-disposition/seal.py) | 对旧 owned049c 试验做有限范围的只读保全。 |
| [`owned049d-reload-attempt01/capture-01/observer/client_experiment_analysis.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`owned049d-reload-attempt01/capture-01/observer/native_diagnostic_review.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`owned049d-reload-attempt01/capture-01/observer/native_log_stream.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`owned049d-reload-attempt01/capture-01/observer/observer-source.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`owned049d-reload-attempt01/capture-01/observer/reload_before_recorder.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`owned049d-reload-attempt01/capture-01/observer/windows_process_identity.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`owned049d-reload-attempt01/capture-01/observer/windows_snapshot_io.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/observer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/client_experiment_analysis.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/native_diagnostic_review.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/native_log_stream.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/observe_packaged_client.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/reload_before_recorder.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/windows_process_identity.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`owned049d-reload-attempt01/capture-01/recorder/sources/windows_snapshot_io.py`](evidence/engineering-050/owned049d-reload-attempt01/capture-01/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`owned049d-reload-attempt01/capture_minimal.py`](evidence/engineering-050/owned049d-reload-attempt01/capture_minimal.py) | 复制该次已结束尝试所需的证据依赖。 |
| [`owned049d-reload-attempt01/verify_sealed.py`](evidence/engineering-050/owned049d-reload-attempt01/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`owned049d-reload-attempt03-oom-verification/replay-01/verifier-source.py`](evidence/engineering-050/owned049d-reload-attempt03-oom-verification/replay-01/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`owned049d-reload-attempt03-oom-verification/replay-02/verifier-source.py`](evidence/engineering-050/owned049d-reload-attempt03-oom-verification/replay-02/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/client_experiment_analysis.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/native_diagnostic_review.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/native_log_stream.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/observer-source.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/reload_before_recorder.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/windows_process_identity.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`owned049d-reload-attempt03-oom/capture-01/observer/windows_snapshot_io.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/observer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`owned049d-reload-attempt03-oom/capture-01/operators/evaluate_once.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/operators/evaluate_once.py) | 只读评估既有 owned049d 第三次尝试的进度。 |
| [`owned049d-reload-attempt03-oom/capture-01/operators/wait_ready.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/operators/wait_ready.py) | 等待实际尝试的目标重载期次并复核生产者证据。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/client_experiment_analysis.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/native_diagnostic_review.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/native_log_stream.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/observe_packaged_client.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/reload_before_recorder.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/windows_process_identity.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`owned049d-reload-attempt03-oom/capture-01/recorder/sources/windows_snapshot_io.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`owned049d-reload-attempt03-oom/capture-01/waiter/deadline-four/wait-source.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/waiter/deadline-four/wait-source.py) | 等待指定第三次尝试的期次，并用其原生产者证据做严格重放。 |
| [`owned049d-reload-attempt03-oom/capture-01/waiter/ready-three/wait-source.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture-01/waiter/ready-three/wait-source.py) | 等待指定第三次尝试的期次，并用其原生产者证据做严格重放。 |
| [`owned049d-reload-attempt03-oom/capture_minimal.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture_minimal.py) | 复制该次已结束尝试所需的证据依赖。 |
| [`owned049d-reload-attempt03-oom/capture_product_sources.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/capture_product_sources.py) | 复制此前冻结的 0.4.7 Java 源码输入。 |
| [`owned049d-reload-attempt03-oom/verify_sealed.py`](evidence/engineering-050/owned049d-reload-attempt03-oom/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`presentmon-feasibility/assess_pilot.py`](evidence/engineering-050/presentmon-feasibility/assess_pilot.py) | 离线复核此前封存的试点采集及其结果。 |
| [`presentmon-feasibility/assessment-01-source.py`](evidence/engineering-050/presentmon-feasibility/assessment-01-source.py) | 首次试点的独立离线复核脚本。 |
| [`presentmon-feasibility/capture-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/capture-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/download_upstream.py`](evidence/engineering-050/presentmon-feasibility/download_upstream.py) | 下载并保存指定官方上游工具的发行资产。 |
| [`presentmon-feasibility/help-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/help-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/native_etw.py`](evidence/engineering-050/presentmon-feasibility/native_etw.py) | 读取当前 ETW 会话计数并核对采集进程身份。 |
| [`presentmon-feasibility/owned-child-control-01/native_etw-source.py`](evidence/engineering-050/presentmon-feasibility/owned-child-control-01/native_etw-source.py) | 只读采集指定 ETW 会话计数和自建子进程身份。 |
| [`presentmon-feasibility/owned-child-control-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/owned-child-control-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/owned-child-control-01/verify_owned_child-source.py`](evidence/engineering-050/presentmon-feasibility/owned-child-control-01/verify_owned_child-source.py) | 用自建普通 Python 子进程检查等待结果能否持久化。 |
| [`presentmon-feasibility/pilot.py`](evidence/engineering-050/presentmon-feasibility/pilot.py) | 执行限时的外部画面呈现可行性采集，保留原始记录和会话身份。 |
| [`presentmon-feasibility/recover_upstream.py`](evidence/engineering-050/presentmon-feasibility/recover_upstream.py) | 读取并保留失败的上游采集和已存在会话状态。 |
| [`presentmon-feasibility/upstream-capture-01/native-etw-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-capture-01/native-etw-source.py) | 只读采集指定 ETW 会话计数和自建子进程身份。 |
| [`presentmon-feasibility/upstream-capture-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-capture-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/upstream-capture-02/native-etw-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-capture-02/native-etw-source.py) | 只读采集指定 ETW 会话计数和自建子进程身份。 |
| [`presentmon-feasibility/upstream-capture-02/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-capture-02/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/upstream-help-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-help-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/upstream-recovery-01/native_etw-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-recovery-01/native_etw-source.py) | 只读采集指定 ETW 会话计数和自建子进程身份。 |
| [`presentmon-feasibility/upstream-recovery-01/pilot-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-recovery-01/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |
| [`presentmon-feasibility/upstream-recovery-01/recover_upstream-source.py`](evidence/engineering-050/presentmon-feasibility/upstream-recovery-01/recover_upstream-source.py) | 恢复失败采集包装器的既有 helper、会话与目标状态。 |
| [`presentmon-feasibility/verify_owned_child.py`](evidence/engineering-050/presentmon-feasibility/verify_owned_child.py) | 用自建普通 Python 子进程复核退出等待及其回执。 |
| [`presentmon-owned049d-capture03/native-etw-source.py`](evidence/engineering-050/presentmon-owned049d-capture03/native-etw-source.py) | 只读采集指定 ETW 会话计数和自建子进程身份。 |
| [`presentmon-owned049d-capture03/pilot-source.py`](evidence/engineering-050/presentmon-owned049d-capture03/pilot-source.py) | 保存该次限时外部画面呈现采集试点的执行源码。 |

### engineering-051

| 源码路径 | 用途 |
| --- | --- |
| [`packaged-client-checks/sources/tools/capture_diagnostic_client.py`](evidence/engineering-051/packaged-client-checks/sources/tools/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`packaged-client-checks/sources/tools/client_experiment_analysis.py`](evidence/engineering-051/packaged-client-checks/sources/tools/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`packaged-client-checks/sources/tools/native_diagnostic_review.py`](evidence/engineering-051/packaged-client-checks/sources/tools/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`packaged-client-checks/sources/tools/native_log_stream.py`](evidence/engineering-051/packaged-client-checks/sources/tools/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`packaged-client-checks/sources/tools/observe_packaged_client.py`](evidence/engineering-051/packaged-client-checks/sources/tools/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`packaged-client-checks/sources/tools/packaged_client.py`](evidence/engineering-051/packaged-client-checks/sources/tools/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`packaged-client-checks/sources/tools/reload_before_recorder.py`](evidence/engineering-051/packaged-client-checks/sources/tools/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`packaged-client-checks/sources/tools/windows_process_identity.py`](evidence/engineering-051/packaged-client-checks/sources/tools/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`packaged-client-checks/sources/tools/windows_snapshot_io.py`](evidence/engineering-051/packaged-client-checks/sources/tools/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`packaged-client-checks/verify_sealed.py`](evidence/engineering-051/packaged-client-checks/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`reload-wait-failfast/test-run-01/sources/tools/test_wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-01/sources/tools/test_wait_reload_ready.py) | 用封存的第四次重载 OOM 及此前日志验证提早失败与就绪条件。 |
| [`reload-wait-failfast/test-run-01/sources/tools/wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-01/sources/tools/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`reload-wait-failfast/test-run-02/sources/tools/test_wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-02/sources/tools/test_wait_reload_ready.py) | 用封存的第四次重载 OOM 及此前日志验证提早失败与就绪条件。 |
| [`reload-wait-failfast/test-run-02/sources/tools/wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-02/sources/tools/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`reload-wait-failfast/test-run-03/sources/tools/test_wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-03/sources/tools/test_wait_reload_ready.py) | 用封存的第四次重载 OOM 及此前日志验证提早失败与就绪条件。 |
| [`reload-wait-failfast/test-run-03/sources/tools/wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-03/sources/tools/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`reload-wait-failfast/test-run-04/test_wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-04/test_wait_reload_ready.py) | 用封存的第四次重载 OOM 及此前日志验证提早失败与就绪条件。 |
| [`reload-wait-failfast/test-run-04/wait_reload_ready.py`](evidence/engineering-051/reload-wait-failfast/test-run-04/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`streamed-blockbench-input/run-final-builds-after-test-correction.py`](evidence/engineering-051/streamed-blockbench-input/run-final-builds-after-test-correction.py) | 修正验证测试后重跑最终构建并保留回执。 |
| [`streamed-blockbench-input/run-final-builds.py`](evidence/engineering-051/streamed-blockbench-input/run-final-builds.py) | 执行此前的最终候选构建并保留回执。 |
| [`streamed-blockbench-input/runs/04/actual-runner.py`](evidence/engineering-051/streamed-blockbench-input/runs/04/actual-runner.py) | 保留当时实际运行的执行器及其版本绑定输入。 |
| [`streamed-blockbench-input/seal-evidence.py`](evidence/engineering-051/streamed-blockbench-input/seal-evidence.py) | 对该次已产生的证据及输入生成封存清单。 |
| [`streamed-obj-input/scripts/negative.py`](evidence/engineering-051/streamed-obj-input/scripts/negative.py) | 运行封存审阅中的反向对照。 |
| [`streamed-obj-input/scripts/run.py`](evidence/engineering-051/streamed-obj-input/scripts/run.py) | 运行流式 OBJ 输入的源码与候选验证，并保存指纹和子进程回执。 |
| [`streamed-obj-input/scripts/seal.py`](evidence/engineering-051/streamed-obj-input/scripts/seal.py) | 封存流式 OBJ 输入验证的结果、脚本及哈希。 |
| [`streamed-obj-input/verify.py`](evidence/engineering-051/streamed-obj-input/verify.py) | 核对流式 OBJ 输入调查保留的样本、产物和源码指纹。 |
| [`streamed051a-reload-oom-verification/replay-01/verifier-source.py`](evidence/engineering-051/streamed051a-reload-oom-verification/replay-01/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`streamed051a-reload-oom-verification/replay-02/verifier-source.py`](evidence/engineering-051/streamed051a-reload-oom-verification/replay-02/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`streamed051a-reload-oom-verification/replay-03-final/verifier-source.py`](evidence/engineering-051/streamed051a-reload-oom-verification/replay-03-final/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`streamed051a-reload-oom-verification/replay-04-sealed-only/verifier-source.py`](evidence/engineering-051/streamed051a-reload-oom-verification/replay-04-sealed-only/verifier-source.py) | 保存用于独立复核该次封存启动和进程身份的验证器。 |
| [`streamed051a-reload-oom/capture-01/collector-sources/capture_diagnostic_client.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/collector-sources/capture_diagnostic_client.py) | 历史诊断客户端采集器，负责诊断 JVM 和原生证据记录。 |
| [`streamed051a-reload-oom/capture-01/collector-sources/packaged_client.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/collector-sources/packaged_client.py) | 依据带指纹的打包 JAR 准备并启动独立 NeoForge 客户端。 |
| [`streamed051a-reload-oom/capture-01/collector-sources/windows_snapshot_io.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/collector-sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`streamed051a-reload-oom/capture-01/observer/client_experiment_analysis.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`streamed051a-reload-oom/capture-01/observer/native_diagnostic_review.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`streamed051a-reload-oom/capture-01/observer/native_log_stream.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`streamed051a-reload-oom/capture-01/observer/observer-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`streamed051a-reload-oom/capture-01/observer/reload_before_recorder.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`streamed051a-reload-oom/capture-01/observer/windows_process_identity.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`streamed051a-reload-oom/capture-01/observer/windows_snapshot_io.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/observer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`streamed051a-reload-oom/capture-01/operators/wait_reload_ready.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/operators/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/client_experiment_analysis.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/native_diagnostic_review.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/native_log_stream.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/observe_packaged_client.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/reload_before_recorder.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/windows_process_identity.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`streamed051a-reload-oom/capture-01/recorder/sources/windows_snapshot_io.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`streamed051a-reload-oom/capture-01/waiters/001/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/001/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/002/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/002/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/003/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/003/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/004/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/004/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/005/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/005/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/006/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/006/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/capture-01/waiters/007/waiter-source.py`](evidence/engineering-051/streamed051a-reload-oom/capture-01/waiters/007/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`streamed051a-reload-oom/verify_sealed.py`](evidence/engineering-051/streamed051a-reload-oom/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |

### engineering-052

| 源码路径 | 用途 |
| --- | --- |
| [`frame-source-diagnostics/current-source/tests/frame_diagnostics/__init__.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tests/frame_diagnostics/__init__.py) | 声明封存的诊断模块或回归包，供该阶段复现加载。 |
| [`frame-source-diagnostics/current-source/tests/frame_diagnostics/test_frame_contract.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tests/frame_diagnostics/test_frame_contract.py) | 检验呈现证据窗口、时钟和进程身份，覆盖无效 CSV、缺失事件及丢失计数。 |
| [`frame-source-diagnostics/current-source/tests/frame_diagnostics/test_frame_diagnostic.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tests/frame_diagnostics/test_frame_diagnostic.py) | 检验 ETW 会话归属、失败清理、采集边界和封存后的独立解码。 |
| [`frame-source-diagnostics/current-source/tools/frame_diagnostics/__init__.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tools/frame_diagnostics/__init__.py) | 声明封存的诊断模块或回归包，供该阶段复现加载。 |
| [`frame-source-diagnostics/current-source/tools/frame_diagnostics/__main__.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tools/frame_diagnostics/__main__.py) | 提供呈现诊断的计划、采集和离线复核命令。 |
| [`frame-source-diagnostics/current-source/tools/frame_diagnostics/contract.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tools/frame_diagnostics/contract.py) | 校验呈现证据的进程身份、时钟、窗口、CSV 和会话条件。 |
| [`frame-source-diagnostics/current-source/tools/frame_diagnostics/etw_diagnostic.py`](evidence/engineering-052/frame-source-diagnostics/current-source/tools/frame_diagnostics/etw_diagnostic.py) | 采集己方会话的原始 ETL，或从封存材料离线解码和复核。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/client_experiment_analysis.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/native_diagnostic_review.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/native_log_stream.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/observer-source.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/reload_before_recorder.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/windows_process_identity.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`input-route-calibration/readers/obj048-full01-reload-observation/windows_snapshot_io.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full01-reload-observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/client_experiment_analysis.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/native_diagnostic_review.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/native_log_stream.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/observer-source.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/reload_before_recorder.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/windows_process_identity.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation/windows_snapshot_io.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/client_experiment_analysis.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/native_diagnostic_review.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/native_log_stream.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/observer-source.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/reload_before_recorder.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/windows_process_identity.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`input-route-calibration/readers/obj048-full02-reload-observation03/windows_snapshot_io.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full02-reload-observation03/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/client_experiment_analysis.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/native_diagnostic_review.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/native_log_stream.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/observer-source.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/reload_before_recorder.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/windows_process_identity.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation/windows_snapshot_io.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/client_experiment_analysis.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/native_diagnostic_review.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/native_log_stream.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/observer-source.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/reload_before_recorder.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/windows_process_identity.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`input-route-calibration/readers/obj048-full03-reload-observation02/windows_snapshot_io.py`](evidence/engineering-052/input-route-calibration/readers/obj048-full03-reload-observation02/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`release-decision/final-bundle-runner.py`](evidence/engineering-052/release-decision/final-bundle-runner.py) | 构建并记录发布决定所选最终发行包和回执。 |
| [`release-decision/initial-bundle-runner.py`](evidence/engineering-052/release-decision/initial-bundle-runner.py) | 构建首轮发行包，保留命令及执行回执。 |
| [`release-decision/verify.py`](evidence/engineering-052/release-decision/verify.py) | 复核发布候选资产及性能项目是否维持未验收。 |
| [`revised048-packaged-delivery/build-runner.py`](evidence/engineering-052/revised048-packaged-delivery/build-runner.py) | 生成选定 0.4.8 修订交付包并记录实际构建回执。 |
| [`revised048-packaged-delivery/derive.py`](evidence/engineering-052/revised048-packaged-delivery/derive.py) | 从四个已封存 JVM 的证据推导打包校验范围。 |
| [`revised048-packaged-delivery/verify.py`](evidence/engineering-052/revised048-packaged-delivery/verify.py) | 离线复核选定的发包封存记录及四个 JVM 的原始证据。 |
| [`revised048-performance-preparation/attempts/perf-obj048-preparation/prepare.py`](evidence/engineering-052/revised048-performance-preparation/attempts/perf-obj048-preparation/prepare.py) | 为指定 obj048 性能试验尝试准备隔离实例与配套输入。 |
| [`revised048-performance-preparation/attempts/perf-obj048-preparation02/prepare.py`](evidence/engineering-052/revised048-performance-preparation/attempts/perf-obj048-preparation02/prepare.py) | 为指定 obj048 性能试验尝试准备隔离实例与配套输入。 |
| [`revised048-performance-preparation/attempts/perf-obj048-preparation03/prepare.py`](evidence/engineering-052/revised048-performance-preparation/attempts/perf-obj048-preparation03/prepare.py) | 为指定 obj048 性能试验尝试准备隔离实例与配套输入。 |
| [`revised048-reload20-verification/01/sealed_producer.py`](evidence/engineering-052/revised048-reload20-verification/01/sealed_producer.py) | 从封存的本地路径和文件构建离线重放生产者。 |
| [`revised048-reload20-verification/01/verify_sealed.py`](evidence/engineering-052/revised048-reload20-verification/01/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`revised048-reload20-verification/02/sealed_producer.py`](evidence/engineering-052/revised048-reload20-verification/02/sealed_producer.py) | 从封存的本地路径和文件构建离线重放生产者。 |
| [`revised048-reload20-verification/02/verify_sealed.py`](evidence/engineering-052/revised048-reload20-verification/02/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`revised048-reload20/observer/client_experiment_analysis.py`](evidence/engineering-052/revised048-reload20/observer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`revised048-reload20/observer/native_diagnostic_review.py`](evidence/engineering-052/revised048-reload20/observer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`revised048-reload20/observer/native_log_stream.py`](evidence/engineering-052/revised048-reload20/observer/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`revised048-reload20/observer/observer-source.py`](evidence/engineering-052/revised048-reload20/observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`revised048-reload20/observer/reload_before_recorder.py`](evidence/engineering-052/revised048-reload20/observer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`revised048-reload20/observer/windows_process_identity.py`](evidence/engineering-052/revised048-reload20/observer/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`revised048-reload20/observer/windows_snapshot_io.py`](evidence/engineering-052/revised048-reload20/observer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`revised048-reload20/operators/check-final-jfr.py`](evidence/engineering-052/revised048-reload20/operators/check-final-jfr.py) | 检查已结束运行的最终 JFR 录制。 |
| [`revised048-reload20/operators/seal.py`](evidence/engineering-052/revised048-reload20/operators/seal.py) | 从已关闭的运行证据选取并锁定二十次重载记录。 |
| [`revised048-reload20/operators/sealed_producer.py`](evidence/engineering-052/revised048-reload20/operators/sealed_producer.py) | 从封存的本地路径和文件构建离线重放生产者。 |
| [`revised048-reload20/operators/wait_reload_ready.py`](evidence/engineering-052/revised048-reload20/operators/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`revised048-reload20/post20/client_experiment_analysis.py`](evidence/engineering-052/revised048-reload20/post20/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`revised048-reload20/post20/native_diagnostic_review.py`](evidence/engineering-052/revised048-reload20/post20/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`revised048-reload20/post20/native_log_stream.py`](evidence/engineering-052/revised048-reload20/post20/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`revised048-reload20/post20/observer-source.py`](evidence/engineering-052/revised048-reload20/post20/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`revised048-reload20/post20/reload_before_recorder.py`](evidence/engineering-052/revised048-reload20/post20/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`revised048-reload20/post20/windows_process_identity.py`](evidence/engineering-052/revised048-reload20/post20/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`revised048-reload20/post20/windows_snapshot_io.py`](evidence/engineering-052/revised048-reload20/post20/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`revised048-reload20/recorder/sources/client_experiment_analysis.py`](evidence/engineering-052/revised048-reload20/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`revised048-reload20/recorder/sources/native_diagnostic_review.py`](evidence/engineering-052/revised048-reload20/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`revised048-reload20/recorder/sources/native_log_stream.py`](evidence/engineering-052/revised048-reload20/recorder/sources/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`revised048-reload20/recorder/sources/observe_packaged_client.py`](evidence/engineering-052/revised048-reload20/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`revised048-reload20/recorder/sources/reload_before_recorder.py`](evidence/engineering-052/revised048-reload20/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`revised048-reload20/recorder/sources/windows_process_identity.py`](evidence/engineering-052/revised048-reload20/recorder/sources/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`revised048-reload20/recorder/sources/windows_snapshot_io.py`](evidence/engineering-052/revised048-reload20/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`revised048-reload20/verify_sealed.py`](evidence/engineering-052/revised048-reload20/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`revised048-reload20/waiters/001/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/001/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/002/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/002/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/003/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/003/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/004/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/004/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/005/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/005/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/006/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/006/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/007/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/007/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/008/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/008/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/009/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/009/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/010/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/010/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/011/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/011/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/012/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/012/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/013/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/013/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/014/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/014/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/015/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/015/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/016/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/016/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/017/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/017/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/018/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/018/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`revised048-reload20/waiters/019/waiter-source.py`](evidence/engineering-052/revised048-reload20/waiters/019/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |

### engineering-053

| 源码路径 | 用途 |
| --- | --- |
| [`frame-permission-differential/etw-permission-probe-053.py`](evidence/engineering-053/frame-permission-differential/etw-permission-probe-053.py) | 在自己创建的独立会话中检查各 ETW 提供程序权限。 |
| [`frame-permission-differential/gl-positive-053/run.py`](evidence/engineering-053/frame-permission-differential/gl-positive-053/run.py) | 运行首轮 OpenGL 正对照，检查画面呈现采集可行性。 |
| [`frame-permission-differential/gl-positive-053b/run.py`](evidence/engineering-053/frame-permission-differential/gl-positive-053b/run.py) | 重跑 OpenGL 正对照，检查更新后的受控呈现采集。 |
| [`frame-permission-differential/post-fix-source/tests/frame_diagnostics/test_frame_diagnostic.py`](evidence/engineering-053/frame-permission-differential/post-fix-source/tests/frame_diagnostics/test_frame_diagnostic.py) | 检验 ETW 会话归属、失败清理、采集边界和封存后的独立解码。 |
| [`frame-permission-differential/post-fix-source/tools/frame_diagnostics/contract.py`](evidence/engineering-053/frame-permission-differential/post-fix-source/tools/frame_diagnostics/contract.py) | 校验呈现证据的进程身份、时钟、窗口、CSV 和会话条件。 |
| [`frame-permission-differential/post-fix-source/tools/frame_diagnostics/etw_diagnostic.py`](evidence/engineering-053/frame-permission-differential/post-fix-source/tools/frame_diagnostics/etw_diagnostic.py) | 采集己方会话的原始 ETL，或从封存材料离线解码和复核。 |
| [`spark-pilot/preparation/pilot.py`](evidence/engineering-053/spark-pilot/preparation/pilot.py) | 准备并执行 Spark 客户端采样可行性试点。 |
| [`spark-pilot/source/spark_profile_analysis.py`](evidence/engineering-053/spark-pilot/source/spark_profile_analysis.py) | 读取本地 Spark protobuf，按线程、调用栈和样本权重分析性能。 |

### engineering-056

| 源码路径 | 用途 |
| --- | --- |
| [`nf265-reload20/observer/client_experiment_analysis.py`](evidence/engineering-056/nf265-reload20/observer/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`nf265-reload20/observer/native_diagnostic_review.py`](evidence/engineering-056/nf265-reload20/observer/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`nf265-reload20/observer/native_log_stream.py`](evidence/engineering-056/nf265-reload20/observer/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`nf265-reload20/observer/observer-source.py`](evidence/engineering-056/nf265-reload20/observer/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`nf265-reload20/observer/reload_before_recorder.py`](evidence/engineering-056/nf265-reload20/observer/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`nf265-reload20/observer/windows_process_identity.py`](evidence/engineering-056/nf265-reload20/observer/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`nf265-reload20/observer/windows_snapshot_io.py`](evidence/engineering-056/nf265-reload20/observer/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`nf265-reload20/operators/finalize_runtime.py`](evidence/engineering-056/nf265-reload20/operators/finalize_runtime.py) | 对已结束的指定运行逐项读取并计算指纹。 |
| [`nf265-reload20/operators/prepare_seal.py`](evidence/engineering-056/nf265-reload20/operators/prepare_seal.py) | 将已有的二十次重载封存流程绑定到本次 NF265 会话。 |
| [`nf265-reload20/operators/seal.py`](evidence/engineering-056/nf265-reload20/operators/seal.py) | 从已关闭的 NF265 运行证据封存二十次实际重载。 |
| [`nf265-reload20/operators/sealed_producer.py`](evidence/engineering-056/nf265-reload20/operators/sealed_producer.py) | 从封存的本地路径和文件构建离线重放生产者。 |
| [`nf265-reload20/operators/wait_reload_ready.py`](evidence/engineering-056/nf265-reload20/operators/wait_reload_ready.py) | 只读等待原生重载就绪，及时报告已完成期次中的错误并检查稳定窗口。 |
| [`nf265-reload20/post20/client_experiment_analysis.py`](evidence/engineering-056/nf265-reload20/post20/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`nf265-reload20/post20/native_diagnostic_review.py`](evidence/engineering-056/nf265-reload20/post20/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`nf265-reload20/post20/native_log_stream.py`](evidence/engineering-056/nf265-reload20/post20/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`nf265-reload20/post20/observer-source.py`](evidence/engineering-056/nf265-reload20/post20/observer-source.py) | 保存该次运行所用的只读打包客户端观察器源码。 |
| [`nf265-reload20/post20/reload_before_recorder.py`](evidence/engineering-056/nf265-reload20/post20/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`nf265-reload20/post20/windows_process_identity.py`](evidence/engineering-056/nf265-reload20/post20/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`nf265-reload20/post20/windows_snapshot_io.py`](evidence/engineering-056/nf265-reload20/post20/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`nf265-reload20/recorder/sources/client_experiment_analysis.py`](evidence/engineering-056/nf265-reload20/recorder/sources/client_experiment_analysis.py) | 独立复核整客户端的日志、诊断和证据，按预先声明的配对标准分析结果。 |
| [`nf265-reload20/recorder/sources/native_diagnostic_review.py`](evidence/engineering-056/nf265-reload20/recorder/sources/native_diagnostic_review.py) | 验证原生诊断事件的归因链，保留每条实际错误。 |
| [`nf265-reload20/recorder/sources/native_log_stream.py`](evidence/engineering-056/nf265-reload20/recorder/sources/native_log_stream.py) | 将 NeoForge/FML 当前和滚动日志按字节接续，保存来源及连续性证据。 |
| [`nf265-reload20/recorder/sources/observe_packaged_client.py`](evidence/engineering-056/nf265-reload20/recorder/sources/observe_packaged_client.py) | 只读观察已冻结的打包客户端计划、进程、快照和原生日志。 |
| [`nf265-reload20/recorder/sources/reload_before_recorder.py`](evidence/engineering-056/nf265-reload20/recorder/sources/reload_before_recorder.py) | 在重载前持续封存原生观察数据、日志前缀和期次记录。 |
| [`nf265-reload20/recorder/sources/windows_process_identity.py`](evidence/engineering-056/nf265-reload20/recorder/sources/windows_process_identity.py) | 通过调用方持有的 Windows 进程句柄读取并校验进程身份及命令行。 |
| [`nf265-reload20/recorder/sources/windows_snapshot_io.py`](evidence/engineering-056/nf265-reload20/recorder/sources/windows_snapshot_io.py) | 以允许发布方替换路径的共享方式打开不可变快照，返回完整原始字节。 |
| [`nf265-reload20/verify_sealed.py`](evidence/engineering-056/nf265-reload20/verify_sealed.py) | 独立按封存清单核对该次审计或试验的文件与指纹。 |
| [`nf265-reload20/waiters/001/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/001/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/002/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/002/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/003/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/003/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/004/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/004/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/005/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/005/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/006/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/006/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/007/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/007/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/008/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/008/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/009/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/009/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/010/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/010/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/011/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/011/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/012/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/012/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/013/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/013/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/014/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/014/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/015/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/015/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/016/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/016/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/017/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/017/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/018/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/018/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
| [`nf265-reload20/waiters/019/waiter-source.py`](evidence/engineering-056/nf265-reload20/waiters/019/waiter-source.py) | 该次试验冻结的重载就绪观察器，核查原生错误、期次和稳定条件。 |
