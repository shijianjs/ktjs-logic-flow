package io.github.shijianjs.ktjs.logicflow.extension

import io.github.shijianjs.ktjs.logicflow.LogicFlow
import io.github.shijianjs.ktjs.logicflow.LogicFlowModule
import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.js.definedExternally
import kotlin.js.unsafeCast
import web.html.HTMLElement

/** Typed plugin instances returned by the `create*Extension` factories. */

/** Built-in toolbar controls, upstream `Control`. */
external class Control {
    /** The editor this plugin was created for. */
    val lf: LogicFlow

    /** Renders the control bar into [domContainer]. */
    fun render(lf: LogicFlow, domContainer: HTMLElement)

    /** Removes the control bar. */
    fun destroy()

    /** Adds a toolbar item. */
    fun addItem(item: ControlItem)

    /** Removes the item with [key] and returns it, or `null`. */
    fun removeItem(key: String): ControlItem?
}

/** Node/edge/graph context menu, upstream `Menu`. */
external class Menu {
    /** The editor this plugin was created for. */
    val lf: LogicFlow

    /** Renders the menu into [container]. */
    fun render(lf: LogicFlow, container: HTMLElement)

    /** Removes the menu. */
    fun destroy()

    /** Replaces the menu of [type] with [menu]. */
    fun setMenuByType(args: SetMenuByTypeArgs)

    /** Returns the current entries of [menuKey]. */
    fun getMenuConfig(menuKey: MenuType): Array<MenuItem>

    /** Resets one menu to its built-in entries. */
    fun resetMenuConfigByType(menuKey: MenuType)

    /** Resets every menu to its built-in entries. */
    fun resetAllMenuConfig()

    /** Replaces the menu configuration. */
    fun setMenuConfig(config: MenuConfig)

    /** Adds to the menu configuration. */
    fun addMenuConfig(config: MenuConfig)

    /** Enables or disables a menu item by its text. */
    fun changeMenuItemDisableStatus(menuKey: MenuType, text: String, disabled: Boolean)
}

/** Argument of [Menu.setMenuByType]. */
external interface SetMenuByTypeArgs {
    /** Element type. */
    var type: String
    /** Menu entries. */
    var menu: Array<MenuItem>
}

/** Right-click menu, upstream `ContextMenu`. */
external class ContextMenu {
    /** Renders the menu into [container]. */
    fun render(lf: LogicFlow, container: HTMLElement)

    /** Sets the menu entries for one element type. */
    fun setContextMenuByType(type: String, menus: Array<MenuItem>)

    /** Sets the default menu entries. */
    fun setContextMenuItems(menus: Array<MenuItem>)

    /** Hides the menu. */
    fun hideContextMenu()

    /** Shows the menu for [data] (node id, type and coordinates). */
    fun showContextMenu(data: JsAny)

    /** Keyboard delete listener. */
    fun listenDelete()
}

/** Minimap, upstream `MiniMap`. */
external class MiniMap {
    /** Shows the minimap, optionally at [left]/[top] offsets. */
    fun show(left: Double? = definedExternally, top: Double? = definedExternally)

    /** Hides the minimap. */
    fun hide()

    /** Moves the minimap to [position]. */
    fun updatePosition(position: MiniMapPosition)

    /** Resets the main canvas zoom and translation. */
    fun reset()

    /** Toggles edge rendering in the minimap. */
    fun setShowEdge(showEdge: Boolean)

    /** Recalculates the minimap after the canvas resized. */
    fun onGraphResize()

    /** Removes the minimap. */
    fun destroy()
}

/** Marquee selection, upstream `SelectionSelect`. */
external class SelectionSelect {
    /** Whether marquee selection is exclusive. */
    var exclusiveMode: Boolean

    /** Enables or disables exclusive mode. */
    fun setExclusiveMode(exclusive: Boolean? = definedExternally)

    /** Sets selection sensitivity: whether whole edges/nodes must fall inside the marquee. */
    fun setSelectionSense(isWholeEdge: Boolean? = definedExternally, isWholeNode: Boolean? = definedExternally)

    /** Enables marquee selection. */
    fun openSelectionSelect()

    /** Disables marquee selection. */
    fun closeSelectionSelect()

    /** Renders the selection overlay into [domContainer]. */
    fun render(lf: LogicFlow, domContainer: HTMLElement)
}

/** Drag-and-drop palette, upstream `DndPanel`. */
external class DndPanel {
    /** The editor this plugin was created for. */
    val lf: LogicFlow

    /** Current palette items. */
    val shapeList: Array<ShapeItem>?

    /** Renders the palette into [domContainer]. */
    fun render(lf: LogicFlow, domContainer: HTMLElement)

    /** Replaces the palette items. */
    fun setPatternItems(shapeList: Array<ShapeItem>)

    /** Removes the palette. */
    fun destroy()
}

/** Path/neighbour highlighting, upstream `Highlight`. */
external class Highlight {
    /** The editor this plugin was created for. */
    val lf: LogicFlow

    /** Current highlight mode. */
    var mode: HighlightMode

    /** Whether highlighting is enabled. */
    var enable: Boolean

    /** Sets the highlight mode. */
    fun setMode(mode: HighlightMode)

    /** Enables or disables highlighting. */
    fun setEnable(enable: Boolean)

    /** Highlights [id], optionally with a different [mode]. */
    fun highlight(id: String, mode: HighlightMode? = definedExternally)

    /** Restores the original styles. */
    fun restoreHighlight()

    /** Removes the plugin. */
    fun destroy()
}

/** Image export, upstream `Snapshot`. */
external class Snapshot {
    /** The editor this plugin was created for. */
    val lf: LogicFlow

    /** Horizontal export offset. */
    var offsetX: Double?

    /** Vertical export offset. */
    var offsetY: Double?

    /** Default file name for downloads. */
    var fileName: String?

    /** Custom CSS rules applied during export. */
    var customCssRules: String

    /** Whether to include global CSS rules. */
    var useGlobalRules: Boolean

    /** Exports and downloads an image of the graph. */
    fun getSnapshot(
        fileName: String? = definedExternally,
        toImageOptions: ToImageOptions? = definedExternally,
    ): Promise<Unit>

    /** Exports an image as a Blob, with its width and height. */
    fun getSnapshotBlob(
        backgroundColor: String? = definedExternally,
        fileType: String? = definedExternally,
        toImageOptions: ToImageOptions? = definedExternally,
    ): Promise<SnapshotResponse>

    /** Exports an image as a Base64 string, with its width and height. */
    fun getSnapshotBase64(
        backgroundColor: String? = definedExternally,
        fileType: String? = definedExternally,
        toImageOptions: ToImageOptions? = definedExternally,
    ): Promise<SnapshotResponse>
}

/** Reads the static `pluginName` property from a plugin constructor. */
fun extensionPluginName(constructor: JsAny): String = pluginNameImpl(constructor)

/** Constructs a [Control] plugin bound to [lf]. */
fun createControlExtension(lf: LogicFlow): Control =
    createExtension(LogicFlowExtensionModule.ControlClass, extensionProps(lf) {}).unsafeCast<Control>()

/** Constructs a [Menu] plugin bound to [lf]. */
fun createMenuExtension(lf: LogicFlow): Menu =
    createExtension(LogicFlowExtensionModule.MenuClass, extensionProps(lf) {}).unsafeCast<Menu>()

/** Constructs a [ContextMenu] plugin bound to [lf]. */
fun createContextMenuExtension(lf: LogicFlow): ContextMenu =
    createExtension(LogicFlowExtensionModule.ContextMenuClass, extensionProps(lf) {}).unsafeCast<ContextMenu>()

/** Constructs a [MiniMap] plugin bound to [lf]. */
fun createMiniMapExtension(lf: LogicFlow, options: MiniMapOption? = null): MiniMap =
    createExtension(LogicFlowExtensionModule.MiniMapClass, extensionProps(lf) {
        if (options != null) this.options = options
        this.LogicFlow = LogicFlowModule.LogicFlowClass
    }).unsafeCast<MiniMap>()

/** Constructs a [SelectionSelect] plugin bound to [lf]. */
fun createSelectionSelectExtension(lf: LogicFlow, options: SelectionConfig? = null): SelectionSelect =
    createExtension(LogicFlowExtensionModule.SelectionSelectClass, extensionProps(lf) {
        if (options != null) this.options = options
    }).unsafeCast<SelectionSelect>()

/** Constructs a [DndPanel] plugin bound to [lf]. */
fun createDndPanelExtension(lf: LogicFlow): DndPanel =
    createExtension(LogicFlowExtensionModule.DndPanelClass, extensionProps(lf) {}).unsafeCast<DndPanel>()

/** Constructs a [Highlight] plugin bound to [lf]; upstream requires an initial [HighlightOptions.mode]. */
fun createHighlightExtension(
    lf: LogicFlow,
    options: HighlightOptions = highlightOptions { mode = HighlightModes.Path },
): Highlight = createExtension(LogicFlowExtensionModule.HighlightClass, extensionProps(lf) {
    this.options = options
}).unsafeCast<Highlight>()

/** Constructs a [Snapshot] plugin bound to [lf]. */
fun createSnapshotExtension(lf: LogicFlow): Snapshot =
    createExtension(LogicFlowExtensionModule.SnapshotClass, extensionProps(lf) {}).unsafeCast<Snapshot>()

/** Returns the constructor of every additional plugin exported by `@logicflow/extension`. */
object LogicFlowPluginConstructors {
    /** Shortest-path tool. */
    val FlowPath: JsAny get() = LogicFlowExtensionModule.FlowPathClass

    /** Automatic layout. */
    val AutoLayout: JsAny get() = LogicFlowExtensionModule.AutoLayoutClass

    /** Proximity auto-connect. */
    val ProximityConnect: JsAny get() = LogicFlowExtensionModule.ProximityConnectClass

    /** Text label tool. */
    val Label: JsAny get() = LogicFlowExtensionModule.LabelClass

    /** Group node. */
    val Group: JsAny get() = LogicFlowExtensionModule.GroupClass

    /** Dynamic group. */
    val DynamicGroup: JsAny get() = LogicFlowExtensionModule.DynamicGroupClass

    /** Curved edge. */
    val CurvedEdge: JsAny get() = LogicFlowExtensionModule.CurvedEdgeClass

    /** Node selection material. */
    val NodeSelection: JsAny get() = LogicFlowExtensionModule.NodeSelectionClass

    /** BPMN adapter. */
    val BpmnAdapter: JsAny get() = LogicFlowExtensionModule.BpmnAdapterClass

    /** BPMN XML adapter. */
    val BpmnXmlAdapter: JsAny get() = LogicFlowExtensionModule.BpmnXmlAdapterClass

    /** BPMN pool elements. */
    val PoolElements: JsAny get() = LogicFlowExtensionModule.PoolElementsClass

    /** Insert node into polyline. */
    val InsertNodeInPolyline: JsAny get() = LogicFlowExtensionModule.InsertNodeInPolylineClass

    /** Built-in toolbar controls. */
    val Control: JsAny get() = LogicFlowExtensionModule.ControlClass

    /** Node/edge/graph menu. */
    val Menu: JsAny get() = LogicFlowExtensionModule.MenuClass

    /** Right-click menu. */
    val ContextMenu: JsAny get() = LogicFlowExtensionModule.ContextMenuClass

    /** Minimap. */
    val MiniMap: JsAny get() = LogicFlowExtensionModule.MiniMapClass

    /** Marquee selection. */
    val SelectionSelect: JsAny get() = LogicFlowExtensionModule.SelectionSelectClass

    /** Drag-and-drop palette. */
    val DndPanel: JsAny get() = LogicFlowExtensionModule.DndPanelClass

    /** Highlighting. */
    val Highlight: JsAny get() = LogicFlowExtensionModule.HighlightClass

    /** Image export. */
    val Snapshot: JsAny get() = LogicFlowExtensionModule.SnapshotClass
}

private val pluginNameImpl: (JsAny) -> String = js("(cls) => cls.pluginName")
