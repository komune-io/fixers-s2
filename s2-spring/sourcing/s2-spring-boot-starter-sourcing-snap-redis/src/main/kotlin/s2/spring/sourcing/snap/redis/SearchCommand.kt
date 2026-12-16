package s2.spring.sourcing.snap.redis

import io.lettuce.core.protocol.ProtocolKeyword

internal object SearchCommand {
    val FT_CREATE = cmd("FT.CREATE")
    val FT_DROPINDEX = cmd("FT.DROPINDEX")
    val FT_INFO = cmd("FT.INFO")

    fun cmd(name: String): ProtocolKeyword {
        val bytes = name.toByteArray(Charsets.US_ASCII)
        return object : ProtocolKeyword {
            override fun getBytes() = bytes

            @Deprecated("Deprecated in ProtocolKeyword")
            override fun name() = name
        }
    }
}
