package s2.dsl.automate

import kotlin.js.JsExport
import kotlinx.serialization.Serializable

// A data class would add copy and componentN to the exported JS surface.
@Suppress("UseDataClass")
@JsExport
@Serializable
class S2StateValue(
    val name: String,
    val position: Int
)
