package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class StringParser: EntryParser<String>(
    output = String::class,
    parseErrorMessage = "",
    parser = { it }
)
