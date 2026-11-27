package demo.page.overview

import demo.API_URL
import demo.DOCS_URL
import demo.SOURCE_URL
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.opensInNewTab
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.element.unaryPlus
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import web.html.HtmlTagName

/**
 * Landing page: what the library wraps, how it is consumed, where the reference lives.
 */
internal class OverviewPage : DemoPage() {

    init {
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = DOCS_URL; opensInNewTab() }) { textContent = it.docsLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = API_URL; opensInNewTab() }) { textContent = it.apiLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink })

        val purpose = SectionBlock.NAME { show() }
        overviewTexts.bind(purpose.heading) { textContent = it.purposeHeading }
        val bullets = HtmlTagName.ul {
            List(3) { index -> overviewTexts.bind(+HtmlTagName.li()) { textContent = it.bullets.getOrNull(index).orEmpty() } }
        }
        purpose.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.body }, bullets)

        val data = SectionBlock.NAME { show() }
        overviewTexts.bind(data.heading) { textContent = it.dataHeading }
        data.body.append(
            overviewTexts.bind(HtmlTagName.p()) { textContent = it.dataBody },
            Row.NAME { add(HtmlTagName.code { ink(); textContent = "graphConfigData { nodes = arrayOf(nodeConfig { … }); edges = arrayOf(edgeConfig { … }) }" }) },
        )

        val next = SectionBlock.NAME { show() }
        overviewTexts.bind(next.heading) { textContent = it.nextHeading }
        next.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.nextBody })

        body.append(purpose.root, data.root, next.root)
        overviewTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    companion object : OverviewPageDefaultReference() {

        private val overviewEnglish: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "A Kotlin/JS wrapper for the LogicFlow flow-chart editor: typed options, typed graph " +
                "data, and every interaction reachable from Kotlin.",
            docsLink = "Documentation",
            sourceLink = "Source repository",
            apiLink = "API reference",
            purposeHeading = "What it wraps",
            body = "LogicFlow keeps the graph and draws it with SVG; the wrapper makes its options and its " +
                "graph data typed objects. Instead of an untyped literal, `logicFlowOptions { container = …; " +
                "grid = LogicFlowGrid(gridConfig { size = 20.0 }) }` is checked, `graphConfigData { nodes = …; " +
                "edges = … }` describes the document, and `LogicFlowEvents` is a list of constants rather " +
                "than string literals.",
            bullets = listOf(
                "createLogicFlow(logicFlowOptions { … }) — one editor over one container.",
                "graphConfigData { nodes = arrayOf(nodeConfig { … }); edges = … } — the graph, as data.",
                "editor.on(LogicFlowEvents.NodeClick) { … } — events as constants, not strings.",
            ),
            dataHeading = "The graph is plain data",
            dataBody = "Nodes and edges are values, not widgets: `getGraphRawData()` hands back the same " +
                "structure the editor was given, so storing, diffing and reloading a page is the consumer's " +
                "decision — the demo exports it as JSON as an example.",
            nextHeading = "Reading order",
            nextBody = "The overview, then the editor: drag the nodes, connect them from an anchor, and " +
                "export the graph.",
        )
        private val overviewChinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "LogicFlow 流程图编辑器的 Kotlin/JS 封装：选项有类型、图数据有类型，每次交互都能从 Kotlin 发起。",
            docsLink = "使用文档",
            sourceLink = "源码仓库",
            apiLink = "API 文档",
            purposeHeading = "它封装了什么",
            body = "LogicFlow 持有图数据并用 SVG 画出来；封装把选项与图数据都变成有类型的对象：不再是字面量，" +
                "`logicFlowOptions { container = …; grid = LogicFlowGrid(gridConfig { size = 20.0 }) }` 会被检查，" +
                "`graphConfigData { nodes = …; edges = … }` 描述整张图，`LogicFlowEvents` 是一组常量而不是字符串字面量。",
            bullets = listOf(
                "createLogicFlow(logicFlowOptions { … }) —— 一个容器上的一个编辑器。",
                "graphConfigData { nodes = arrayOf(nodeConfig { … }); edges = … } —— 图数据本身。",
                "editor.on(LogicFlowEvents.NodeClick) { … } —— 事件是常量，不是字符串。",
            ),
            dataHeading = "图就是数据",
            dataBody = "节点与连线都是值，不是控件：`getGraphRawData()` 交回来的结构与给编辑器的是同一个，" +
                "存盘、比对、重载都归调用方决定——demo 里导出成 JSON 只是一个例子。",
            nextHeading = "建议顺序",
            nextBody = "先看概览，再看编辑器：拖动节点、从锚点连出线，然后把图导出。",
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(overviewEnglish, overviewChinese)
    }
}
