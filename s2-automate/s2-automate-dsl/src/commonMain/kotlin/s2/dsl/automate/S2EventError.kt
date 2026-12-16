package s2.dsl.automate

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("S2EventError")
class S2EventError<out STATE : S2State, out COMMAND : Cmd, ID : Any>(
    @JsName("id")
    val id: ID,
    val type: COMMAND,
    @JsName("from")
    val from: STATE,
    @JsName("to")
    val to: STATE,
    val error: S2Error,
) : Evt
