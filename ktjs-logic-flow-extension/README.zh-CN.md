# ktjs-logic-flow-extension（模块）

[`@logicflow/extension`](https://www.npmjs.com/package/@logicflow/extension) 2.3.1 的 Kotlin/JS 封装 ——
LogicFlow 流程图编辑器的官方插件集合。

一个 npm 包、一个 Gradle 模块、一个 Kotlin 包（`io.github.shijianjs.ktjs.logicflow.extension`）。
`@logicflow/extension` 2.3.1 的 peer 依赖是 `@logicflow/core: ^2.2.5`，与 `ktjs-logic-flow:2.2.5-kt.1` 配套。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1")
    implementation("io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1")
}
```

## 用法

通过 `LogicFlowOptions.plugins` 传入类型化构造函数：

```kotlin
import io.github.shijianjs.ktjs.logicflow.createLogicFlow
import io.github.shijianjs.ktjs.logicflow.core.logicFlowOptions
import io.github.shijianjs.ktjs.logicflow.extension.LogicFlowPluginConstructors

val lf = createLogicFlow(
    logicFlowOptions {
        container = host
        plugins = arrayOf(
            LogicFlowPluginConstructors.Control,
            LogicFlowPluginConstructors.SelectionSelect,
            LogicFlowPluginConstructors.Snapshot,
        )
    },
)
```

也可以直接用 `createSnapshotExtension`、`createMiniMapExtension`、`createMenuExtension`、
`createControlExtension`、`createHighlightExtension`、`createSelectionSelectExtension`、
`createDndPanelExtension`、`createContextMenuExtension` 构造插件实例，调用其类型化方法。

## 上游许可证

`@logicflow/extension` 采用 Apache-2.0，本 wrapper 采用 MIT：

> Copyright 2019-2020 didi
>
> Licensed under the Apache License, Version 2.0 (the "License");
> you may not use this file except in compliance with the License.
> You may obtain a copy of the License at
>
>     http://www.apache.org/licenses/LICENSE-2.0

`@logicflow/extension` 原样通过 npm 安装，仍按上游条款提供；此处保留版权声明以便与本 wrapper 并列查看。
详见文档「许可证」页。
