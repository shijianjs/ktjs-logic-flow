package demo

import demo.page.editor.EditorPage
import demo.page.overview.OverviewPage
import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.dom.element.invoke

object SiteMenu {

    /** The LogicFlow version this demo is built against; the navbar shows it under the site name. */
    const val VERSION: String = "2.2.5"

    /** The documentation site. */
    const val DOCS_URL: String = "https://shijianjs.github.io/ktjs-logic-flow/"

    /** Dokka reference assembled by `pagesSite` next to the demo. */
    const val API_URL: String = "https://shijianjs.github.io/ktjs-logic-flow/api/"

    /** Source repository, linked from the navbar's link menu. */
    const val SOURCE_URL: String = "https://github.com/shijianjs/ktjs-logic-flow"

    /** Group ids; `SiteTexts.groupTitles` is keyed by these. */
    object Groups {
        const val EXAMPLES: String = "examples"
        const val START: String = "start"
    }

    /** Page ids; the router keys pages by them, `SiteTexts.pageTitles` is keyed by these. */
    object Pages {
        const val EDITOR: String = "editor"
        const val OVERVIEW: String = "overview"
    }

    private val start: Group = Group(Groups.START, "lucide:sparkles")

    private val examples: Group = Group(Groups.EXAMPLES, "lucide:play")

    /**
     * The site: one entry per page. Adding a page means one entry here and its titles in
     * [SiteTexts]; the sidebar, the breadcrumb and the router all derive from this list.
     */
    val menu: DemoMenu = DemoMenu(
        listOf(
            Entry(Pages.OVERVIEW, start, "lucide:sparkles") { OverviewPage.NAME() },
            Entry(Pages.EDITOR, examples, "lucide:workflow") { EditorPage.NAME() },
        ),
    )
}
