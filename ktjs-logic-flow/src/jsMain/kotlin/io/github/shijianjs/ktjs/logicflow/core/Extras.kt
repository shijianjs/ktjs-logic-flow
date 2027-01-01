package io.github.shijianjs.ktjs.logicflow.core

import js.objects.unsafeJso
import kotlin.js.unsafeCast

/**
 * Parameter objects and small result types shared by the methods added to [io.github.shijianjs.ktjs.logicflow.LogicFlow].
 */

/** Filter selecting edges by source and/or target node, upstream `getEdgeModels` / `deleteEdgeByNodeId` argument. */
external interface EdgeFilter {
    /** Only edges starting at this node. */
    var sourceNodeId: String?

    /** Only edges ending at this node. */
    var targetNodeId: String?
}

/** Builds an [EdgeFilter]. */
inline fun edgeFilter(block: EdgeFilter.() -> Unit): EdgeFilter = unsafeJso(block)

/** The object form of `focusOn`, upstream `LogicFlow.FocusOnArgsType` (`FocusOnById | FocusOnByCoordinate`). */
external interface FocusOnArgs {
    /** Element id to centre on. */
    var id: String?

    /** Coordinate to centre on, overriding [id]. */
    var coordinate: Position?
}

/** Builds a [FocusOnArgs]. */
inline fun focusOnArgs(block: FocusOnArgs.() -> Unit): FocusOnArgs = unsafeJso(block)

/** The result of `getPointByClient`, upstream `ClientPosition`. */
external interface ClientPosition {
    /** Position in the HTML overlay layer. */
    val domOverlayPosition: Position

    /** Position in the SVG canvas layer. */
    val canvasOverlayPosition: Position
}

/** A `[x, y]` pair, upstream `PointTuple`. */
typealias PointTuple = Array<Double>

/** Builds a [PointTuple] from [x] and [y]. */
fun pointTuple(x: Double, y: Double): PointTuple = arrayOf(x, y)

/** Element stacking mode, upstream `OverlapMode` enum. */
external interface OverlapMode

/** Wraps an upstream overlap mode value. */
@Suppress("FunctionName")
fun OverlapMode(value: Double): OverlapMode = value.unsafeCast<OverlapMode>()

/** The four stacking modes upstream defines. */
object OverlapModes {
    /** Static: z-index never changes on click (`-1`). */
    val Static: OverlapMode get() = OverlapMode(-1.0)

    /** Default stacking (`0`). */
    val Default: OverlapMode get() = OverlapMode(0.0)

    /** Increasing: each clicked element gets a higher z-index (`1`). */
    val Increase: OverlapMode get() = OverlapMode(1.0)

    /** Edges always above nodes (`2`). */
    val EdgeTop: OverlapMode get() = OverlapMode(2.0)
}
