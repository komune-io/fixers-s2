package s2.sample.multiautomate.infiniteloop

import s2.dsl.automate.S2Role

sealed class InfiniteLoopRole : S2Role {
    class User : InfiniteLoopRole()

    override fun toString(): String = this::class.simpleName ?: super.toString()
}
