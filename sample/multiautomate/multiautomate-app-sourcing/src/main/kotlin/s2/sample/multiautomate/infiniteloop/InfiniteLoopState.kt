package s2.sample.multiautomate.infiniteloop

import s2.dsl.automate.S2State

open class InfiniteLoopState(
    override val position: Int,
) : S2State {

    object Running : InfiniteLoopState(0)

    override fun toString(): String = this::class.simpleName ?: super.toString()
}
