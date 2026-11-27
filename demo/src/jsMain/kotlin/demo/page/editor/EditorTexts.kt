package demo.page.editor

import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class EditorTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val canvasHeading: String,
    val jsonHeading: String,
    val hint: String,
    val emptyJson: String,
    /** The action labels, in the order of [ACTIONS]. */
    val labels: List<String>,
    /** The status line's two nouns: `Nodes / edges: 4 / 3 · Zoom: 100%`. */
    val counts: String,
    val zoom: String,
    /** The event readout's two parts: the label and the "nothing happened yet" text. */
    val lastEvent: String,
    val noEvent: String,
    /** The node texts of the sample graph. */
    val sampleTexts: List<String>,
) : Localized
