package demo

import io.github.shijianjs.ktjs.dom.attribute.Attribute
import io.github.shijianjs.ktjs.dom.attribute.dataAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataBooleanAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataIntAttribute
import web.html.HTMLElement

/**
 * The `data-*` hooks this demo writes, each declared once.
 *
 * A `dataset["name"]` call site spells the name again, where a typo compiles and silently
 * selects nothing. Here the name exists once and the call site is a typed assignment.
 */

/** How many edges the flow holds. */
val HTMLElement.dataEdgesAttr: Attribute<Int>
    get() = dataIntAttribute("edges")

/** The last event, as a short string. */
val HTMLElement.dataEventAttr: Attribute<String>
    get() = dataAttribute("event")

/** Marks the element holding the logic-flow json. */
val HTMLElement.dataJsonAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("json")

/** How many nodes the flow holds. */
val HTMLElement.dataNodesAttr: Attribute<Int>
    get() = dataIntAttribute("nodes")

/** How many nodes are selected. */
val HTMLElement.dataSelectAttr: Attribute<Int>
    get() = dataIntAttribute("select")
