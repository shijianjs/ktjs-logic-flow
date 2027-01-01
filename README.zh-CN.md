# ktjs-logic-flow

<p align="center"><img src="docs/src/jsMain/resources/static/img/ktjs-logic-flow-logo.svg" width="120" alt="ktjs-logic-flow"></p>

LogicFlow 的 Kotlin/JS 绑定 —— 流程图编辑器

两个发布模块分别封装两个 npm 包：

- `ktjs-logic-flow`（`io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1`）覆盖 `@logicflow/core` 2.2.5：`LogicFlow` 类及其选项、节点与连线编辑、元素操作、文本、编辑配置、完整 `LogicFlowTheme` 结构、图操作、历史、视口、连线动画、静态钩子、数据适配器与事件总线，另外还有数据的类型化 builder 与 `LogicFlowEvents` 事件名。
- `ktjs-logic-flow-extension`（`io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1`）覆盖 `@logicflow/extension` 2.3.1：菜单、控制栏、右键菜单、小地图、框选、拖拽面板、高亮、快照及其余插件构造函数与类型化选项。

两个 npm 包都是 CommonJS，因此模块绑成命名空间、经 typed shim 按名字取构造函数；联合类型（`background`、`grid`、`stopMoveGraph` 等）做成不透明类型 + 工厂。上游是 Apache-2.0，本仓库是 MIT，文档在每个该说明的地方都写清了。

- 上游包：[`@logicflow/core`](https://github.com/didi/LogicFlow) 2.2.5、`@logicflow/extension` 2.3.1
- 文档：https://shijianjs.github.io/ktjs-logic-flow/
- 演示：https://shijianjs.github.io/ktjs-logic-flow/demo/
- API：https://shijianjs.github.io/ktjs-logic-flow/api/
- 英文说明：[README.md](README.md)

## 用法

```kotlin
implementation("io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1")
// 可选：@logicflow/extension 的插件
implementation("io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1")
```

## 构建

```bash
./gradlew build
./gradlew :ktjs-logic-flow:jsBrowserTest
./gradlew :demo:e2eTest
./gradlew pagesSite
```

## 许可证

wrapper 是 MIT；上游 `@logicflow/core` 的许可证不同，见文档的「许可证」页。
