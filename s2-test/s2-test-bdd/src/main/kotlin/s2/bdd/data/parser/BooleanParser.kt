package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class BooleanParser: EntryParser<Boolean>(
    output = Boolean::class,
    parseErrorMessage = """Expected "true" or "false" """,
    parser = { it.toBooleanStrictOrNull() }
)
