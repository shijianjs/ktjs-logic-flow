package io.github.shijianjs.ktjs.logicflow.extension

import io.github.shijianjs.ktjs.logicflow.LogicFlow
import js.objects.Record
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import web.html.HTMLElement

/** Options and small data records of the `@logicflow/extension` plugins. */

/** One toolbar item of [Control], upstream `ControlItem`. */
external interface ControlItem {
    /** Unique item key, used by `removeItem`. */
    var key: String
    /** CSS class of the icon. */
    var iconClass: String
    /** Tooltip text. */
    var title: String
    /** Label text. */
    var text: String
    /** Hide the label text. */
    var hideText: Boolean?
    /** Click handler. */
    var onClick: ((LogicFlow, web.mouse.MouseEvent) -> Unit)?
    /** Mouse-enter handler. */
    var onMouseEnter: ((LogicFlow, web.mouse.MouseEvent) -> Unit)?
    /** Mouse-leave handler. */
    var onMouseLeave: ((LogicFlow, web.mouse.MouseEvent) -> Unit)?
}

/** Builds a [ControlItem]. */
inline fun controlItem(block: ControlItem.() -> Unit): ControlItem = unsafeJso(block)

/** One menu entry of [Menu], upstream `MenuItem`. */
external interface MenuItem {
    /** Displayed label. */
    var text: String?
    /** Extra CSS class. */
    var className: String?
    /** Icon flag or URL. */
    var icon: JsAny?
    /** Whether the item is disabled. */
    var disabled: Boolean?
    /** Callback receiving the clicked element. */
    var callback: (JsAny) -> Unit
}

/** Builds a [MenuItem]. */
inline fun menuItem(block: MenuItem.() -> Unit): MenuItem = unsafeJso(block)

/** Which menu a [Menu] configuration applies to, upstream `MenuType`. */
external interface MenuType

/** Named menu types. */
object MenuTypes {
    /** Context menu of a node. */
    val NodeMenu: MenuType get() = "nodeMenu".unsafeCast<MenuType>()

    /** Context menu of an edge. */
    val EdgeMenu: MenuType get() = "edgeMenu".unsafeCast<MenuType>()

    /** Menu of the empty canvas. */
    val GraphMenu: MenuType get() = "graphMenu".unsafeCast<MenuType>()

    /** Menu of a multi-selection. */
    val SelectionMenu: MenuType get() = "selectionMenu".unsafeCast<MenuType>()
}

/** Menu configuration, upstream `MenuConfig`; `false` disables a menu. */
external interface MenuConfig {
    /** Menu entries for nodes, or `false`. */
    var nodeMenu: JsAny?
    /** Menu entries for edges, or `false`. */
    var edgeMenu: JsAny?
    /** Menu entries for the canvas, or `false`. */
    var graphMenu: JsAny?
    /** Menu entries for a selection, or `false`. */
    var selectionMenu: JsAny?
}

/** Builds a [MenuConfig]. */
inline fun menuConfig(block: MenuConfig.() -> Unit): MenuConfig = unsafeJso(block)

/** Absolute `{ left, right, top, bottom }` position of a minimap, upstream `AbsolutePosition`. */
external interface MiniMapAbsolutePosition {
    /** Distance from the left edge. */
    var left: Double?
    /** Distance from the right edge. */
    var right: Double?
    /** Distance from the top edge. */
    var top: Double?
    /** Distance from the bottom edge. */
    var bottom: Double?
}

/** Builds a [MiniMapAbsolutePosition]. */
inline fun miniMapAbsolutePosition(block: MiniMapAbsolutePosition.() -> Unit): MiniMapAbsolutePosition =
    unsafeJso(block)

/** Upstream `MiniMap.MiniMapPosition`: a corner name or an absolute position. */
external interface MiniMapPosition

/** Wraps a corner name. */
fun MiniMapPosition(corner: String): MiniMapPosition = corner.unsafeCast<MiniMapPosition>()

/** Wraps an absolute position object. */
fun MiniMapPosition(position: MiniMapAbsolutePosition): MiniMapPosition = position.unsafeCast<MiniMapPosition>()

/** Named minimap corners. */
object MiniMapPositions {
    /** Top-left. */
    val LeftTop: MiniMapPosition get() = MiniMapPosition("left-top")

    /** Top-right. */
    val RightTop: MiniMapPosition get() = MiniMapPosition("right-top")

    /** Bottom-left. */
    val LeftBottom: MiniMapPosition get() = MiniMapPosition("left-bottom")

    /** Bottom-right. */
    val RightBottom: MiniMapPosition get() = MiniMapPosition("right-bottom")
}

/** Minimap options, upstream `MiniMap.MiniMapOption`. */
external interface MiniMapOption {
    /** Minimap canvas width. */
    var width: Double?
    /** Minimap canvas height. */
    var height: Double?
    /** Draw edges in the minimap. */
    var showEdge: Boolean?
    /** Show the title bar. */
    var isShowHeader: Boolean?
    /** Show the close button. */
    var isShowCloseIcon: Boolean?
    /** Title bar text. */
    var headerTitle: String?
    /** Distance from the left edge (higher priority than [rightPosition]). */
    var leftPosition: Double?
    /** Distance from the right edge. */
    var rightPosition: Double?
    /** Distance from the top edge (higher priority than [bottomPosition]). */
    var topPosition: Double?
    /** Distance from the bottom edge. */
    var bottomPosition: Double?
}

/** Builds a [MiniMapOption]. */
inline fun miniMapOption(block: MiniMapOption.() -> Unit): MiniMapOption = unsafeJso(block)

/** Selection-select options, upstream `SelectionConfig`. */
external interface SelectionConfig {
    /** Only marquee selection is active; other canvas gestures are disabled. */
    var exclusiveMode: Boolean?
}

/** Builds a [SelectionConfig]. */
inline fun selectionConfig(block: SelectionConfig.() -> Unit): SelectionConfig = unsafeJso(block)

/** One palette item of [DndPanel], upstream `ShapeItem`. */
external interface ShapeItem {
    /** Node type to create. */
    var type: String?
    /** Node text. */
    var text: String?
    /** Icon URL or CSS class. */
    var icon: String?
    /** Label shown under the icon. */
    var label: String?
    /** Extra CSS class. */
    var className: String?
    /** Whether the item is disabled. */
    var disabled: Boolean?
    /** Default properties of the created node. */
    var properties: Record<String, JsAny>?
    /** Custom drop callback. */
    var callback: ((LogicFlow, HTMLElement?) -> Unit)?
}

/** Builds a [ShapeItem]. */
inline fun shapeItem(block: ShapeItem.() -> Unit): ShapeItem = unsafeJso(block)

/** Highlight mode, upstream `Highlight`'s `IMode`. */
external interface HighlightMode

/** Named highlight modes. */
object HighlightModes {
    /** Highlight one element. */
    val Single: HighlightMode get() = "single".unsafeCast<HighlightMode>()

    /** Highlight the whole path. */
    val Path: HighlightMode get() = "path".unsafeCast<HighlightMode>()

    /** Highlight neighbouring elements. */
    val Neighbour: HighlightMode get() = "neighbour".unsafeCast<HighlightMode>()
}

/** Options for the [Highlight] plugin. */
external interface HighlightOptions {
    /** Initial highlight mode (required by upstream's constructor). */
    var mode: HighlightMode
    /** Whether highlighting starts enabled. */
    var enable: Boolean?
}

/** Builds a [HighlightOptions]. */
inline fun highlightOptions(block: HighlightOptions.() -> Unit): HighlightOptions = unsafeJso(block)

/** Options for [Snapshot.getSnapshot] and its Blob/Base64 variants, upstream `ToImageOptions`. */
external interface ToImageOptions {
    /** Image format: `"png"` (default), `"webp"`, `"jpeg"` or `"svg"`. */
    var fileType: String?
    /** Output width; usually omitted to avoid stretching. */
    var width: Double?
    /** Output height; usually omitted to avoid stretching. */
    var height: Double?
    /** Background colour; transparent by default. */
    var backgroundColor: String?
    /** Quality for JPEG/WebP, `0..1` (default `0.92`). */
    var quality: Double?
    /** Padding around the content in pixels (default `40`). */
    var padding: Double?
    /** Export only the visible viewport. */
    var partial: Boolean?
    /** Safety factor so all elements fit (default `1.1`). */
    var safetyFactor: Double?
    /** Safety margin in pixels (default `40`). */
    var safetyMargin: Double?
}

/** Builds a [ToImageOptions]. */
inline fun toImageOptions(block: ToImageOptions.() -> Unit): ToImageOptions = unsafeJso(block)

/** Result of `getSnapshotBlob` / `getSnapshotBase64`, upstream `SnapshotResponse`. */
external interface SnapshotResponse {
    /** The exported image, as a Blob or a Base64 string. */
    val data: JsAny

    /** Image width. */
    val width: Double

    /** Image height. */
    val height: Double
}
