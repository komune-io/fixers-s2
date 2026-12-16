package s2.dsl.automate

import kotlin.js.JsExport
import kotlin.js.JsName

// A data class would export copy and componentN to JS, and print the cause this toString leaves out.
@Suppress("UseDataClass")
@JsExport
@JsName("S2ErrorBase")
class S2ErrorBase(
    override val type: String,
    override val description: String,
    override val date: String,
    override val payload: Map<String, String>,
    override val cause: Throwable? = null
) : S2Error {

    override fun toString(): String =
        "S2ErrorBase(type='$type', description='$description', date='$date', payload=$payload)"
}
