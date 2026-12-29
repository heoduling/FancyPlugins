# FancyNpcs 与 FancyNpcsModel 历史构建归档

本分支单独保存旧版 JAR 和归档时的版本快照。日常开发请使用下表中的源码分支。GitHub Releases 保持原有发布状态。

| 插件 | 归档时最新源码 | 持续维护的分支 |
| --- | --- | --- |
| FancyNpcs | [2.11.0+370-17](https://github.com/heoduling/FancyPlugins/commit/e5b183ef4cf1b3cb1c032055e35cc65e64f1967e) | [主插件源码](https://github.com/heoduling/FancyPlugins/tree/codex/fancynpcs-hotload-26.2/plugins/fancynpcs-v2) |
| FancyNpcsModel | [1.1.0+32](https://github.com/heoduling/FancyPlugins/commit/9b366d0575ed023eec9707218b8869d1c75d790d) | [模型附属源码](https://github.com/heoduling/FancyPlugins/tree/codex/fancynpcsmodel-26.2-lifecycle/plugins/fancynpcs-model) |

## 目录

- [主插件旧版](history/FancyNpcs) 和 [模型附属旧版](history/FancyNpcsModel) 按插件内版本号归档。同一版优先保留交付包，其次保留独立验收使用的包。部分旧版仅留有二进制文件。
- [实验构建](experimental/FancyNpcs) 包含主插件的三个热卸载验证版本，仅供历史比对。
- [本地构建](local-builds/FancyNpcsModel) 保存与已有 GitHub Release 校验值不同的模型附属 +10 和 +30。原始发布附件请查看 [早期发行版](https://github.com/heoduling/FancyPlugins/releases/tag/fancynpcs-folia-2026.08.09) 和 [+30 发行版](https://github.com/heoduling/FancyPlugins/releases/tag/fancynpcsmodel-folia-1.1.0-30)。
- [归档时的版本快照](source-snapshot) 保存上表所列两个版本的 JAR。后续更新请查看相应维护分支。

下载后可用 [SHA-256 清单](SHA256SUMS.txt) 校对文件。旧版仅用于回溯，不能据此认定适用于当前生产环境。
