package io.github.shijianjs.ktjs.logicflow.extension

import io.github.shijianjs.ktjs.logicflow.createLogicFlow
import io.github.shijianjs.ktjs.logicflow.core.graphConfigData
import io.github.shijianjs.ktjs.logicflow.core.logicFlowOptions
import io.github.shijianjs.ktjs.logicflow.core.nodeConfig
import kotlin.js.JsAny
import kotlin.js.unsafeCast
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import web.cssom.px
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName

/** Runs the extension wrapper against the real `@logicflow/extension` package in Chromium. */
class ExtensionTest {
    private fun editor(vararg plugins: JsAny) = createLogicFlow(
        logicFlowOptions {
            container = host()
            width = 600.0
            height = 400.0
            if (plugins.isNotEmpty()) this.plugins = plugins as Array<JsAny>
        },
    )

    private fun host(): HTMLElement {
        val element = document.createElement(HtmlTagName.div).unsafeCast<HTMLElement>()
        element.style.width = 600.px
        element.style.height = 400.px
        document.body?.appendChild(element)
        return element
    }

    @Test
    fun pluginConstructorsAreExportedWithTheirUpstreamNames() {
        assertEquals("control", extensionPluginName(LogicFlowPluginConstructors.Control))
        assertEquals("menu", extensionPluginName(LogicFlowPluginConstructors.Menu))
        assertEquals("miniMap", extensionPluginName(LogicFlowPluginConstructors.MiniMap))
        assertEquals("selectionSelect", extensionPluginName(LogicFlowPluginConstructors.SelectionSelect))
        assertEquals("dndPanel", extensionPluginName(LogicFlowPluginConstructors.DndPanel))
        assertEquals("highlight", extensionPluginName(LogicFlowPluginConstructors.Highlight))
        assertEquals("snapshot", extensionPluginName(LogicFlowPluginConstructors.Snapshot))
        assertEquals("contextMenu", extensionPluginName(LogicFlowPluginConstructors.ContextMenu))
        assertEquals("flowPath", extensionPluginName(LogicFlowPluginConstructors.FlowPath))
    }

    @Test
    fun pluginsInstallThroughLogicFlowOptions() {
        val lf = editor(
            LogicFlowPluginConstructors.Control,
            LogicFlowPluginConstructors.SelectionSelect,
            LogicFlowPluginConstructors.Snapshot,
        )
        lf.render(
            graphConfigData {
                nodes = arrayOf(nodeConfig { id = "n1"; type = "rect"; x = 100.0; y = 100.0; text = "A" })
            },
        )
        assertNotNull(lf.getNodeDataById("n1"))
        lf.destroy()
    }

    @Test
    fun snapshotExtensionExposesTypedExportMethods() {
        val lf = editor()
        val snapshot = createSnapshotExtension(lf)
        assertNotNull(snapshot)
        assertEquals(true, snapshot.useGlobalRules)
        lf.destroy()
    }

    @Test
    fun selectionAndHighlightExtensionsExposeTypedControls() {
        val lf = editor()
        val selection = createSelectionSelectExtension(lf, selectionConfig { exclusiveMode = false })
        val highlight = createHighlightExtension(lf)
        selection.setSelectionSense(true, true)
        selection.closeSelectionSelect()
        highlight.setEnable(false)
        lf.destroy()
    }

    @Test
    fun optionBuildersLeaveUnsetFieldsAbsent() {
        val miniMap = miniMapOption { width = 200.0; showEdge = true }
        assertEquals(200.0, miniMap.width)
        assertEquals(true, miniMap.showEdge)
        assertEquals(null, miniMap.height)
        assertEquals("right-bottom", MiniMapPositions.RightBottom.unsafeCast<String>())
        assertEquals("path", HighlightModes.Path.unsafeCast<String>())
        assertEquals("nodeMenu", MenuTypes.NodeMenu.unsafeCast<String>())
    }
}
