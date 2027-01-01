# ktjs-logic-flow

<p align="center"><img src="docs/src/jsMain/resources/static/img/ktjs-logic-flow-logo.svg" width="120" alt="ktjs-logic-flow"></p>

Kotlin/JS bindings for LogicFlow — flow-chart editor

Two published modules wrap two npm packages:

- `ktjs-logic-flow` (`io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1`) covers `@logicflow/core` 2.2.5: the `LogicFlow` class together with its options, node and edge editing, element operations, text, editing configuration, the full `LogicFlowTheme` structure, graph calls, history, viewport, edge animation, static hooks, adapters and the event bus, plus typed builders for the data and the `LogicFlowEvents` names.
- `ktjs-logic-flow-extension` (`io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1`) covers `@logicflow/extension` 2.3.1: menu, control bar, context menu, minimap, marquee selection, drag palette, highlight, snapshot and the remaining plugin constructors with typed option builders.

Both npm packages are CommonJS, so modules are bound as namespaces and constructors are read by name through typed shims; unions (`background`, `grid`, `stopMoveGraph`, …) become opaque types with factories. Upstream is Apache-2.0 while this repository is MIT, and the documentation says so on every surface that matters.

- Upstream packages: [`@logicflow/core`](https://github.com/didi/LogicFlow) 2.2.5 and `@logicflow/extension` 2.3.1
- Docs: https://shijianjs.github.io/ktjs-logic-flow/
- Demo: https://shijianjs.github.io/ktjs-logic-flow/demo/
- API: https://shijianjs.github.io/ktjs-logic-flow/api/
- 中文说明：[README.zh-CN.md](README.zh-CN.md)

## Usage

```kotlin
implementation("io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1")
// Optional: plugins from @logicflow/extension
implementation("io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1")
```

## Build

```bash
./gradlew build
./gradlew :ktjs-logic-flow:jsBrowserTest
./gradlew :demo:e2eTest
./gradlew pagesSite
```

## License

The wrapper is MIT; the upstream `@logicflow/core` license differs — see the "License" page of the docs.
