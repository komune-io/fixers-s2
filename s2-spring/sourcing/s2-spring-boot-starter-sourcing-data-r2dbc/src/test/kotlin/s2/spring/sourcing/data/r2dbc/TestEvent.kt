package s2.spring.sourcing.data.r2dbc

import kotlinx.serialization.Serializable
import s2.dsl.automate.Evt
import s2.dsl.automate.model.WithS2Id

@Serializable
data class TestEvent(
    val id: String,
    val name: String,
    val timestamp: Long = System.currentTimeMillis()
) : Evt, WithS2Id<String> {
    override fun s2Id() = id
}
