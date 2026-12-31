# ktjs-logic-flow (module)

[`@logicflow/core`](https://www.npmjs.com/package/@logicflow/core) 2.2.5 的 Kotlin/JS wrapper ——
LogicFlow 流程图编辑器。

一个 npm 包、一个 Gradle 模块、一个 Kotlin 包（`io.github.shijianjs.ktjs.logicflow`），含
`core` 子包，放选项、数据类型与事件名。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1")
}
```

页面还需要 npm 包里自带的样式表（`@logicflow/core/dist/index.css`）。demo 通过 Gradle 的 `Copy`
任务从 `node_modules` 复制，而不是走 CDN。

## 用法

```kotlin
import io.github.shijianjs.ktjs.logicflow.createLogicFlow
import io.github.shijianjs.ktjs.logicflow.core.LogicFlowEvents
import io.github.shijianjs.ktjs.logicflow.core.LogicFlowGrid
import io.github.shijianjs.ktjs.logicflow.core.edgeConfig
import io.github.shijianjs.ktjs.logicflow.core.graphConfigData
import io.github.shijianjs.ktjs.logicflow.core.logicFlowOptions
import io.github.shijianjs.ktjs.logicflow.core.nodeConfig

val lf = createLogicFlow(logicFlowOptions {
    container = host          // 必填：编辑器绘制到的元素
    grid = LogicFlowGrid(true)
    history = true
    edgeType = "polyline"
})

lf.on(LogicFlowEvents.NodeAdd) { event -> println("added: ${event.type}") }

lf.render(graphConfigData {
    nodes = arrayOf(
        nodeConfig { id = "n1"; type = "rect"; x = 120.0; y = 80.0; text = "Start" },
        nodeConfig { id = "n2"; type = "circle"; x = 320.0; y = 80.0; text = "End" },
    )
    edges = arrayOf(
        edgeConfig { id = "e1"; type = "polyline"; sourceNodeId = "n1"; targetNodeId = "n2" },
    )
})
```

- 选项、图数据与元素配置都用 `unsafeJso` 构造器（`logicFlowOptions`、`graphConfigData`、
  `nodeConfig`、`edgeConfig`、`textConfig`）构建。代码块里没赋值的字段保持缺省，LogicFlow 读作
  “使用默认值”。
- `background`、`grid` 与 `stopMoveGraph` 在上游是联合类型；各自是一个不透明 Kotlin 类型加工厂：
  `LogicFlowBackground(...)`、`LogicFlowGrid(true)` / `LogicFlowGrid(20.0)` /
  `LogicFlowGrid(gridConfig { … })`、`LogicFlowMoveLock(…)`。
- `LogicFlowEvents` 收着事件名，拼错就是编译错误。载荷保持 `LogicFlowEvent`（`type` + `data`），
  因为每个事件携带的形状都不同。
- `getNodeModelById` / `getEdgeModelById` / `getModelById` 返回库的模型类，类型是 `JsAny?`；
  需要成员时用 `logicFlowModel<T>(model)` 转换。
- `zoom()` 返回百分比字符串（`"104%"`）；`getTransform().SCALE_X` 才是数字比例。
- `addNode` 这类 API 调用不会进入撤销栈——LogicFlow 只为用户交互记录历史。

## 构建与测试

```bash
./gradlew :ktjs-logic-flow:jsBrowserTest   # Chromium：渲染真实流程图、增删与事件
./gradlew :demo:e2eTest                    # 用 Playwright 跑 demo 页面
```

新增或升级 npm 依赖后，用官方源刷新共享锁文件（锁文件已入库，CI 没有镜像）：

```bash
./gradlew --stop
$env:npm_config_registry='https://registry.npmjs.org'
./gradlew kotlinUpgradePackageLock
```

## 许可证

本仓库是 MIT。被封装的包是 **Apache-2.0**，这是另一套许可：

> Copyright 2019-2020 didi
>
> Licensed under the Apache License, Version 2.0 (the "License");
> you may not use this file except in compliance with the License.
> You may obtain a copy of the License at
>
>     http://www.apache.org/licenses/LICENSE-2.0

`@logicflow/core` 原样从 npm 安装，按它自己的条款交付；上面的声明原样保留在本仓库里，让它与封装
放在一起。具体含义见
[许可证页](https://shijianjs.github.io/ktjs-logic-flow/zh-Hans/user-guide/license)。
