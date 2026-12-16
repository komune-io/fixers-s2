package s2.automate.core.fixtures

import s2.dsl.automate.S2Command

data class DoCmd(override val id: String) : S2Command<String>
