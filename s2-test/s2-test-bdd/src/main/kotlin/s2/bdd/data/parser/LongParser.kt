package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class LongParser: EntryParser<Long>(
    output = Long::class,
    parseErrorMessage = "Expected Long value",
    parser = { it.toLongOrNull() }
)
