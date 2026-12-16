package s2.sample.multiautomate.endable

import s2.dsl.automate.S2State

open class EndableLoopState(
    override val position: Int,
) : S2State {
    object Running : EndableLoopState(0)
    object Ended : EndableLoopState(1)

    override fun toString(): String = this::class.simpleName ?: super.toString()
}
