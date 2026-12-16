package s2.spring.sourcing.snap.redis

/** RediSearch's Double Metaphone matchers, as `FT.CREATE … PHONETIC` takes them. */
enum class PhoneticMatcher(val value: String) {
    ENGLISH("dm:en"),
    FRENCH("dm:fr"),
    PORTUGUESE("dm:pt"),
    SPANISH("dm:es"),
}
