package s2.spring.sourcing.snap.redis.config

import org.springframework.boot.context.properties.ConfigurationProperties
import s2.spring.sourcing.snap.redis.IndexSettings
import s2.spring.sourcing.snap.redis.MIN_PREFIX
import s2.spring.sourcing.snap.redis.PhoneticMatcher

/** `s2.snap.redis.*`: how the application's views read text. */
@ConfigurationProperties("s2.snap.redis")
data class RedisSnapProperties(
    /** The phonetic matcher of every TEXT attribute; none by default. */
    val phonetic: PhoneticMatcher? = null,
    /** See [IndexSettings.wildcardMinPrefix]. */
    val wildcardMinPrefix: Int = MIN_PREFIX,
)
