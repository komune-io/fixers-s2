package s2.automate.core.fixtures

import s2.dsl.automate.S2State

enum class TestState(override val position: Int) : S2State {
    Created(0), Active(1)
}
