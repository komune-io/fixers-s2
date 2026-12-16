package s2.dsl.automate.extention

import s2.dsl.automate.S2Command

data class CloseTicket(override val id: String) : S2Command<String>
