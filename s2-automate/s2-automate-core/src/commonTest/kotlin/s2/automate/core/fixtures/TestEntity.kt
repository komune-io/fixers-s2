package s2.automate.core.fixtures

import s2.dsl.automate.model.WithS2Id
import s2.dsl.automate.model.WithS2State

data class TestEntity(
    val id: String,
    val state: TestState,
) : WithS2Id<String>, WithS2State<TestState> {
    override fun s2Id(): String = id
    override fun s2State(): TestState = state
}
