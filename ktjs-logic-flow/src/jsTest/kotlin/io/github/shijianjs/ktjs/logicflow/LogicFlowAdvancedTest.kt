package io.github.shijianjs.ktjs.logicflow

import io.github.shijianjs.ktjs.logicflow.core.OverlapModes
import io.github.shijianjs.ktjs.logicflow.core.commonTheme
import io.github.shijianjs.ktjs.logicflow.core.edgeConfig
import io.github.shijianjs.ktjs.logicflow.core.edgeFilter
import io.github.shijianjs.ktjs.logicflow.core.focusOnArgs
import io.github.shijianjs.ktjs.logicflow.core.graphConfigData
import io.github.shijianjs.ktjs.logicflow.core.logicFlowOptions
import io.github.shijianjs.ktjs.logicflow.core.logicFlowTheme
import io.github.shijianjs.ktjs.logicflow.core.nodeConfig
import io.github.shijianjs.ktjs.logicflow.core.pointTuple
import io.github.shijianjs.ktjs.logicflow.core.Position
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import web.cssom.px
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName

/** Covers the remaining `@logicflow/core` 2.2.5 API added after the first 76 items. */
class LogicFlowAdvancedTest {
    private fun editor(): LogicFlow {
        val host = document.createElement(HtmlTagName.div).unsafeCast<HTMLElement>()
        host.style.width = 600.px
        host.style.height = 400.px
        document.body?.appendChild(host)
        return createLogicFlow(logicFlowOptions { container = host; width = 600.0; height = 400.0 })
    }

    private fun sample(lf: LogicFlow) {
        lf.render(
            graphConfigData {
                nodes = arrayOf(
                    nodeConfig { id = "n1"; type = "rect"; x = 100.0; y = 100.0; text = "Start" },
                    nodeConfig { id = "n2"; type = "rect"; x = 300.0; y = 100.0; text = "End" },
                )
                edges = arrayOf(
                    edgeConfig { id = "e1"; type = "polyline"; sourceNodeId = "n1"; targetNodeId = "n2" },
                )
            },
        )
    }

    @Test
    fun edgeQueriesAndMutationsUseTypedFilters() {
        val lf = editor()
        sample(lf)

        val fromN1 = lf.getEdgeModels(edgeFilter { sourceNodeId = "n1" })
        assertEquals(1, fromN1.size, "getEdgeModels filters by sourceNodeId")
        assertEquals(0, lf.getEdgeModels(edgeFilter { sourceNodeId = "n2" }).size)

        assertEquals("e2", lf.changeEdgeId("e1", "e2"))
        assertNotNull(lf.getEdgeDataById("e2"))
        lf.changeEdgeType("e2", "bezier")
        assertEquals("bezier", lf.getEdgeDataById("e2")?.type)

        lf.deleteEdgeByNodeId(edgeFilter { sourceNodeId = "n1"; targetNodeId = "n2" })
        assertEquals(0, lf.getGraphRawData().edges.size, "deleteEdgeByNodeId removed the edge")
        lf.destroy()
    }

    @Test
    fun areaSelectionAndOverlapModeAreCallable() {
        val lf = editor()
        sample(lf)

        val inside = lf.getAreaElement(pointTuple(0.0, 0.0), pointTuple(600.0, 400.0))
        assertTrue(inside.isNotEmpty(), "the rectangle covers the rendered nodes")
        lf.setOverlapMode(OverlapModes.Increase)
        lf.destroy()
    }

    @Test
    fun focusOnObjectFormAndPointByClientPositionOverload() {
        val lf = editor()
        sample(lf)

        lf.focusOnArgs(focusOnArgs { id = "n1" })
        lf.focusOnArgs(focusOnArgs { coordinate = Position(100.0, 100.0) })
        val position = lf.getPointByClientPosition(Position(10.0, 10.0))
        assertNotNull(position.domOverlayPosition)
        assertNotNull(position.canvasOverlayPosition)
        lf.destroy()
    }

    @Test
    fun fakeNodeAndSnapLineHelpersAreCallable() {
        val lf = editor()
        sample(lf)

        val fake = lf.createFakeNode(nodeConfig { type = "rect"; x = 200.0; y = 100.0 })
        assertNotNull(fake, "createFakeNode returns a temporary model")
        val data = assertNotNull(lf.getNodeDataById("n1"))
        lf.setNodeSnapLine(data)
        lf.removeNodeSnapLine()
        lf.removeFakeNode()
        lf.destroy()
    }

    @Test
    fun themeAndStaticThemeModesAreTyped() {
        val lf = editor()
        val theme = logicFlowTheme {
            rect = commonTheme { fill = "#fef3c7"; stroke = "#d97706" }
        }
        lf.setTheme(theme)
        assertNotNull(lf.getTheme())
        assertEquals("#fef3c7", lf.getTheme().rect?.fill)

        addLogicFlowThemeMode("ktjs-test-mode", logicFlowTheme { rect = commonTheme { fill = "#eee" } })
        removeLogicFlowThemeMode("ktjs-test-mode")
        // Upstream's clearThemeMode() resets all built-in modes to `{}`, so calling it here would
        // break every other editor in the same browser test run; the wrapper still exposes it.
        lf.destroy()
    }

    @Test
    fun adaptersAndStaticExtensionRegistryAreAccessible() {
        val lf = editor()
        sample(lf)
        var adapted = false
        lf.adapterOut = { data, _ ->
            adapted = true
            data.unsafeCast<JsAny>()
        }
        lf.getGraphData()
        assertTrue(adapted, "adapterOut is invoked by getGraphData")
        assertNotNull(logicFlowExtensions)
        lf.destroy()
    }
}
