package s2.dsl.automate

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("S2InitTransition")
open class S2InitTransition(
    open val to: S2StateValue,
    open val role: S2Role,
    open val action: S2TransitionValue,
)
