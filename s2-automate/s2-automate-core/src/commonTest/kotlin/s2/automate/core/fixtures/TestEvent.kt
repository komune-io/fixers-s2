package s2.automate.core.fixtures

import s2.dsl.automate.Evt

sealed interface TestEvent : Evt {
    val entityId: String
}
