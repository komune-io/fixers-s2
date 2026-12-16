package s2.sample.multiautomate.endable

import s2.dsl.automate.S2Role

sealed class EndableLoopRole : S2Role {
    class User : EndableLoopRole()

    override fun toString(): String = this::class.simpleName ?: super.toString()
}
