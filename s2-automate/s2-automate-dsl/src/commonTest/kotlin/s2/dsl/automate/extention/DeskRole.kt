package s2.dsl.automate.extention

import s2.dsl.automate.S2Role

enum class DeskRole : S2Role {
    Reception,
    Manager {
        override fun toString() = "manager"
    }
}
