package io.github.shijianjs.ktjs.logicflow.extension

import io.github.shijianjs.ktjs.logicflow.LogicFlow
import io.github.shijianjs.ktjs.logicflow.core.LogicFlowOptions
import kotlin.js.JsAny
import kotlin.js.JsModule
import kotlin.js.JsName
import web.html.HTMLElement

/**
 * The `@logicflow/extension` package is a CommonJS build with named exports (via `__exportStar`).
 *
 * Binding it as an external object compiles to a namespace import, so every plugin constructor is
 * read off the module by name. Passing a constructor through [LogicFlowOptions.plugins] or
 * `useLogicFlowExtension` is how LogicFlow installs plugins; calling a factory here constructs one
 * directly from its `ExtensionProps` (`{ lf, LogicFlow, options }`).
 */
@JsModule("@logicflow/extension")
external object LogicFlowExtensionModule {
    /** Built-in toolbar controls (`Control`). */
    @JsName("Control")
    val ControlClass: JsAny

    /** Node/edge/graph context menu (`Menu`). */
    @JsName("Menu")
    val MenuClass: JsAny

    /** Right-click menu (`ContextMenu`). */
    @JsName("ContextMenu")
    val ContextMenuClass: JsAny

    /** Minimap (`MiniMap`). */
    @JsName("MiniMap")
    val MiniMapClass: JsAny

    /** Marquee selection (`SelectionSelect`). */
    @JsName("SelectionSelect")
    val SelectionSelectClass: JsAny

    /** Drag-and-drop palette (`DndPanel`). */
    @JsName("DndPanel")
    val DndPanelClass: JsAny

    /** Path/neighbour highlighting (`Highlight`). */
    @JsName("Highlight")
    val HighlightClass: JsAny

    /** Image export (`Snapshot`). */
    @JsName("Snapshot")
    val SnapshotClass: JsAny

    /** Shortest-path calculation (`FlowPath`). */
    @JsName("FlowPath")
    val FlowPathClass: JsAny

    /** Automatic layout (`AutoLayout`). */
    @JsName("AutoLayout")
    val AutoLayoutClass: JsAny

    /** Proximity auto-connect (`ProximityConnect`). */
    @JsName("ProximityConnect")
    val ProximityConnectClass: JsAny

    /** Text label tool (`Label`). */
    @JsName("Label")
    val LabelClass: JsAny

    /** Group node (`Group`). */
    @JsName("Group")
    val GroupClass: JsAny

    /** Dynamic group (`DynamicGroup`). */
    @JsName("DynamicGroup")
    val DynamicGroupClass: JsAny

    /** Curved edge (`CurvedEdge`). */
    @JsName("CurvedEdge")
    val CurvedEdgeClass: JsAny

    /** Node selection material (`NodeSelection`). */
    @JsName("NodeSelection")
    val NodeSelectionClass: JsAny

    /** BPMN adapter (`BpmnAdapter`). */
    @JsName("BpmnAdapter")
    val BpmnAdapterClass: JsAny

    /** BPMN XML adapter (`BpmnXmlAdapter`). */
    @JsName("BpmnXmlAdapter")
    val BpmnXmlAdapterClass: JsAny

    /** BPMN pool elements (`PoolElements`). */
    @JsName("PoolElements")
    val PoolElementsClass: JsAny

    /** Insert a node into a polyline (`InsertNodeInPolyline`). */
    @JsName("InsertNodeInPolyline")
    val InsertNodeInPolylineClass: JsAny
}

/** The `ExtensionProps` object LogicFlow passes to every plugin constructor. */
external interface ExtensionProps {
    /** The editor instance. */
    var lf: LogicFlow

    /** The `LogicFlow` class itself, forwarded to plugins that construct nested editors. */
    var LogicFlow: JsAny?

    /** Plugin-specific options. */
    var options: JsAny?
}

/** Builds an [ExtensionProps] for constructing a plugin directly. */
inline fun extensionProps(
    lf: LogicFlow,
    block: ExtensionProps.() -> Unit,
): ExtensionProps = js.objects.unsafeJso {
    this.lf = lf
    block()
}

/** Upstream `render(lf, container)` signature shared by UI plugins. */
typealias ExtensionRenderFunc = (LogicFlow, HTMLElement) -> Unit

private val constructPlugin: (JsAny, ExtensionProps) -> JsAny =
    js("(cls, props) => new cls(props)")

/** Constructs a plugin instance from its class and [props]. */
fun createExtension(constructor: JsAny, props: ExtensionProps): JsAny =
    constructPlugin(constructor, props)
