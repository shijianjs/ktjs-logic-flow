# ktjs-logic-flow-extension (module)

Kotlin/JS wrapper for [`@logicflow/extension`](https://www.npmjs.com/package/@logicflow/extension) 2.3.1 —
the official plugin collection for the LogicFlow flow-chart editor.

One npm package, one Gradle module, one Kotlin package (`io.github.shijianjs.ktjs.logicflow.extension`).
`@logicflow/extension` 2.3.1 declares `@logicflow/core: ^2.2.5` as its peer dependency, so it pairs with
`ktjs-logic-flow:2.2.5-kt.1`.

## Installation

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-logic-flow:2.2.5-kt.1")
    implementation("io.github.shijianjs:ktjs-logic-flow-extension:2.3.1-kt.1")
}
```

## Usage

Install plugins via `LogicFlowOptions.plugins` using the typed constructors:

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

Or construct a plugin instance directly for its typed methods (`createSnapshotExtension`,
`createMiniMapExtension`, `createMenuExtension`, `createControlExtension`, `createHighlightExtension`,
`createSelectionSelectExtension`, `createDndPanelExtension`, `createContextMenuExtension`).

## Upstream license

`@logicflow/extension` is Apache-2.0, while this wrapper is MIT:

> Copyright 2019-2020 didi
>
> Licensed under the Apache License, Version 2.0 (the "License");
> you may not use this file except in compliance with the License.
> You may obtain a copy of the License at
>
>     http://www.apache.org/licenses/LICENSE-2.0

`@logicflow/extension` is npm-installed unchanged, so you receive it under its own terms; the notice
above is reproduced to keep it alongside this wrapper. See
[docs/user-guide/license](https://shijianjs.github.io/ktjs-logic-flow/user-guide/license) for details.
