package io.github.shijianjs.ktjs.logicflow.core

import js.objects.unsafeJso
import js.reflect.Reflect
import kotlin.js.JsAny
import kotlin.js.unsafeCast

/**
 * The complete theme shape upstream declares as `LogicFlow.Theme`, plus its sub-records.
 *
 * Every field is optional in a builder even where upstream marks it required, because `setTheme`
 * and `LogicFlowOptions.style` take a `Partial<LogicFlow.Theme>` and merge over the built-in theme.
 * Extra SVG attributes on [CommonTheme] are legal upstream and can be set through
 * [CommonTheme.extra].
 */

/** SVG attributes shared by most theme records, upstream `CommonTheme`. */
external interface CommonTheme {
    /** Fill colour, or `"none"`. */
    var fill: String?
    /** Stroke colour, or `"none"`. */
    var stroke: String?
    /** Stroke width in pixels. */
    var strokeWidth: Double?
    /** Corner radius. */
    var radius: Double?
    /** Horizontal corner radius. */
    var rx: Double?
    /** Vertical corner radius. */
    var ry: Double?
    /** Width. */
    var width: Double?
    /** Height. */
    var height: Double?
    /** SVG path data. */
    var path: String?
}

/** Sets an extra SVG attribute on a [CommonTheme] (`[key: string]: unknown` upstream). */
fun CommonTheme.extra(name: String, value: JsAny) {
    Reflect.set(this, name, value)
}

/** Builds a [CommonTheme]. */
inline fun commonTheme(block: CommonTheme.() -> Unit): CommonTheme = unsafeJso(block)

/** Text styling, upstream `TextTheme`. */
external interface TextTheme : CommonTheme {
    /** Text colour. */
    var color: String?
    /** Font size in pixels (required when supplying a full text theme). */
    var fontSize: Double?
    /** Maximum text width. */
    var textWidth: Double?
    /** Line height. */
    var lineHeight: Double?
    /** SVG `text-anchor`. */
    var textAnchor: String?
    /** SVG `dominant-baseline`. */
    var dominantBaseline: String?
}

/** Text styling of a standalone text node, upstream `TextNodeTheme`. */
external interface TextNodeTheme : TextTheme {
    /** Background rectangle behind the text. */
    var background: CommonTheme?
}

/** Text styling attached to nodes, upstream `NodeTextTheme`. */
external interface NodeTextTheme : TextTheme {
    /** Overflow handling: `"default"`, `"autoWrap"` or `"ellipsis"`. */
    var overflowMode: String?
    /** Maximum text width. */
    override var textWidth: Double?
    /** Background rectangle behind the text. */
    var background: CommonTheme?
    /** Padding around the background, e.g. `"5px,10px"`. */
    var wrapPadding: String?
}

/** Text styling attached to edges, upstream `EdgeTextTheme`. */
external interface EdgeTextTheme : NodeTextTheme {
    /** Styling while hovered. */
    var hover: EdgeTextTheme?
}

/** Arrow head styling, upstream `ArrowTheme`. */
external interface ArrowTheme : CommonTheme {
    /** Arrow length along the edge. */
    var offset: Double?
    /** Horizontal reference point. */
    var refX: Double?
    /** Vertical reference point. */
    var refY: Double?
    /** Arrow height perpendicular to the edge. */
    var verticalLength: Double?
    /** End arrow shape: `"solid"`, `"hollow"`, `"diamond"`, `"circle"` or `"none"`. */
    var endArrowType: String?
    /** Start arrow shape. */
    var startArrowType: String?
    /** SVG `stroke-linecap`. */
    var strokeLinecap: String?
    /** SVG `stroke-linejoin`. */
    var strokeLinejoin: String?
}

/** Anchor handle styling, upstream `AnchorTheme`. */
external interface AnchorTheme : CommonTheme {
    /** Anchor radius. */
    var r: Double?
    /** Styling while hovered. */
    var hover: CommonTheme?
}

/** Bezier edge styling, upstream `EdgeBezierTheme`. */
external interface EdgeBezierTheme : CommonTheme {
    /** Control line styling. */
    var adjustLine: CommonTheme?
    /** Control handle styling. */
    var adjustAnchor: CommonTheme?
}

/** Dash animation styling, upstream `EdgeAnimation`. */
external interface EdgeAnimation {
    /** Dash colour. */
    var stroke: String?
    /** SVG `stroke-dasharray`. */
    var strokeDasharray: String?
    /** SVG `stroke-dashoffset`, a number or a percentage string. */
    var strokeDashoffset: JsAny?
    /** CSS animation name. */
    var animationName: String?
    /** CSS animation duration, e.g. `"2s"` or `"500ms"`. */
    var animationDuration: String?
    /** CSS iteration count, `"infinite"` or a number. */
    var animationIterationCount: JsAny?
    /** CSS timing function. */
    var animationTimingFunction: String?
    /** CSS animation direction. */
    var animationDirection: String?
}

/** Builds an [EdgeAnimation]. */
inline fun edgeAnimation(block: EdgeAnimation.() -> Unit): EdgeAnimation = unsafeJso(block)

/** Outline styling, upstream `OutlineTheme`. */
external interface OutlineTheme : CommonTheme, EdgeAnimation {
    /** Hover outline styling. */
    var hover: CommonTheme?
    /** Extra horizontal padding. */
    var widthOffset: Double?
    /** Extra vertical padding. */
    var heightOffset: Double?
}

/** Anchor line styling, upstream `AnchorLineTheme`. */
external interface AnchorLineTheme : CommonTheme, EdgeAnimation

/** Multi-selection padding, upstream `Theme.multiSelect`. */
external interface MultiSelectTheme {
    /** Horizontal padding. */
    var xPadding: Double?
    /** Vertical padding. */
    var yPadding: Double?
}

/** The complete theme, upstream `LogicFlow.Theme`. */
external interface LogicFlowTheme {
    /** Default node styling. */
    var baseNode: CommonTheme?
    /** Default edge styling. */
    var baseEdge: CommonTheme?
    /** Rectangle node. */
    var rect: CommonTheme?
    /** Circle node. */
    var circle: CommonTheme?
    /** Diamond node. */
    var diamond: CommonTheme?
    /** Ellipse node. */
    var ellipse: CommonTheme?
    /** Polygon node. */
    var polygon: CommonTheme?
    /** HTML node. */
    var html: CommonTheme?
    /** Straight line edge. */
    var line: CommonTheme?
    /** Polyline edge. */
    var polyline: CommonTheme?
    /** Bezier edge. */
    var bezier: EdgeBezierTheme?
    /** Anchor guideline. */
    var anchorLine: AnchorLineTheme?
    /** Standalone text node. */
    var text: TextNodeTheme?
    /** Node label. */
    var nodeText: NodeTextTheme?
    /** Edge label. */
    var edgeText: EdgeTextTheme?
    /** Inline text editor. */
    var inputText: CommonTheme?
    /** Anchors. */
    var anchor: AnchorTheme?
    /** Arrows. */
    var arrow: ArrowTheme?
    /** Snap lines. */
    var snapline: CommonTheme?
    /** Rotation control. */
    var rotateControl: CommonTheme?
    /** Resize control. */
    var resizeControl: CommonTheme?
    /** Resize outline. */
    var resizeOutline: CommonTheme?
    /** Multi-selection box. */
    var multiSelect: MultiSelectTheme?
    /** Edge adjustment handles. */
    var edgeAdjust: CommonTheme?
    /** Node hover outline. */
    var outline: OutlineTheme?
    /** Edge hover outline. */
    var edgeOutline: OutlineTheme?
    /** Edge dash animation. */
    var edgeAnimation: EdgeAnimation?
    /** Canvas background switch or configuration. */
    var background: LogicFlowBackground?
    /** Grid switch, size or configuration. */
    var grid: LogicFlowGrid?
}

/** Builds a [LogicFlowTheme] with only the fields you want to override. */
inline fun logicFlowTheme(block: LogicFlowTheme.() -> Unit): LogicFlowTheme = unsafeJso(block)

/** The four built-in theme modes, upstream `LogicFlow.ThemeMode`. */
object LogicFlowThemeModes {
    /** Default theme. */
    const val DEFAULT: String = "default"

    /** Retro theme. */
    const val RETRO: String = "retro"

    /** Dark theme. */
    const val DARK: String = "dark"

    /** Colourful theme. */
    const val COLORFUL: String = "colorful"
}

/** Wraps a theme-mode name as an opaque value accepted by [LogicFlowThemeMode]. */
fun LogicFlowThemeMode(value: String): LogicFlowThemeMode = value.unsafeCast<LogicFlowThemeMode>()

/** Upstream `themeMode` union: a built-in name or a custom registered mode. */
external interface LogicFlowThemeMode
