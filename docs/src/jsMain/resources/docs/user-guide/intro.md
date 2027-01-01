---
slug: /intro
sidebar_position: 1
title: Introduction
---

# Introduction

`ktjs-logic-flow` is a Kotlin/JS wrapper for [`@logicflow/core`](https://github.com/didi/LogicFlow) from [LogicFlow](https://github.com/didi/LogicFlow) 2.2.5: every type and member of
the upstream `.d.ts` files becomes an `external` declaration the compiler checks, with no
`dynamic` fallback.

The wrapper covers the `LogicFlow` class of `@logicflow/core` 2.2: the constructor and its options (`container`, `width`, `height`, `background`, `grid`, `keyboard`, `style`, `edgeType`, `history`, `snapline`, `partial`, `stopMoveGraph`, `isSilentMode`, `themeMode`, `plugins` …), node editing (`addNode`, `deleteNode`, `cloneNode`, `changeNodeId`, `changeNodeType`, the `getNode…` lookups), edge editing (`addEdge`, `deleteEdge`, `getEdgeDataById`, `getEdgeModelById`, `getNodeEdges`, `setDefaultEdgeType`), element operations (`addElements`, the selection calls, `setProperties` / `getProperties` / `deleteProperty`, `updateAttributes`, `setElementZIndex`), text (`editText`, `updateText`), the editing configuration, theming, the graph calls (`render`, `renderRawData`, `getGraphData`, `getGraphRawData`, `clearData`), history and viewport (`undo`, `redo`, `zoom`, `fitView`, `translate`, `getTransform` …), edge animation, and the event bus. It also declares the data types (`NodeConfig`, `NodeData`, `EdgeConfig`, `EdgeData`, `GraphConfigData`, `GraphData`, `TextConfig`, `RegisterConfig`) and the `LogicFlowEvents` names.

## What is wrapped

| Module | Gradle artifact | Upstream |
| --- | --- | --- |
| `ktjs-logic-flow` | `io.github.shijianjs:ktjs-logic-flow` | `@logicflow/core` 2.2.5 |
| `ktjs-logic-flow-extension` | `io.github.shijianjs:ktjs-logic-flow-extension` | `@logicflow/extension` 2.3.1 |

One Gradle module per npm package: `io.github.shijianjs.ktjs.logicflow` with a `core` sub-package for
the options, data types, theme and event names, and `io.github.shijianjs.ktjs.logicflow.extension`
for the official plugin collection.

```mermaid
flowchart TB
  LF["new LogicFlow(options)<br/>container / grid / history / edgeType …"] --> NODE["nodes<br/>addNode, deleteNode, changeNodeType"]
  LF --> EDGE["edges<br/>addEdge, getNodeEdges, setDefaultEdgeType"]
  LF --> SEL["elements<br/>addElements, selection, setProperties"]
  LF --> HIS["history + viewport<br/>undo, redo, zoom, fitView, translate"]
  LF --> EV["event bus<br/>LogicFlowEvents"]
  NODE --> GD["graph data<br/>NodeData / EdgeData / GraphData"]
  EDGE --> GD
  GD --> K["io.github.shijianjs.ktjs.logicflow<br/>(+ core sub-package)"]
```

Everything a page does goes through one `LogicFlow` instance: the graph is the library's own
rendering, and the wrapper only decides what you are allowed to ask it.

## License

The wrapper itself is MIT. Both upstream packages (`@logicflow/core` and `@logicflow/extension`) are
Apache-2.0 — read the [license notes](license.md) before shipping it commercially.

## Where to go next

- [Getting started](getting-started.md) — add the dependency, make the first call.
- [API overview](api-overview.md) — package layout, type mapping conventions, common patterns.
- [Demo](demo.md) — see it running in the browser.
