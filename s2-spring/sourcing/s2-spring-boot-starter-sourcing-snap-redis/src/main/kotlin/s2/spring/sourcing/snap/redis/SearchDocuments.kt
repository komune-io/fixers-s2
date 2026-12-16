package s2.spring.sourcing.snap.redis

/** A search's hits: each document with its key, and the keys of the hits that carried none. */
internal data class SearchDocuments(val documents: List<Pair<String, String>>, val missing: List<String>)
