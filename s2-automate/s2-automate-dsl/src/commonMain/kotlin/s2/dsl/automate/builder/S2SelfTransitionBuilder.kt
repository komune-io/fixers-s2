package s2.dsl.automate.builder

import kotlin.properties.Delegates
import kotlin.reflect.KClass
import s2.dsl.automate.Evt
import s2.dsl.automate.S2Role
import s2.dsl.automate.S2State

class S2SelfTransitionBuilder {
    val states = mutableListOf<S2State>()
    var role: S2Role by Delegates.notNull()
    var evt: KClass<out Evt>? = null
}
