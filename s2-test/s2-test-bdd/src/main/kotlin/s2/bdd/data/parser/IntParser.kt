package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class IntParser: EntryParser<Int>(
    output = Int::class,
    parseErrorMessage = "Expected Int value",
    parser = { it.toIntOrNull() }
)
