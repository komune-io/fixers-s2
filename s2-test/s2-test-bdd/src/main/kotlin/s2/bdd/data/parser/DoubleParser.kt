package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class DoubleParser: EntryParser<Double>(
    output = Double::class,
    parseErrorMessage = "Expected Double value",
    parser = { it.toDoubleOrNull() }
)
