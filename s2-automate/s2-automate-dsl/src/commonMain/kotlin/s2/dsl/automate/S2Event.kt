package s2.dsl.automate

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("S2Event")
interface S2Event<out STATE : S2State, ID : Any> : Evt, WithId<ID> {
    override val id: ID
    val type: STATE
}
