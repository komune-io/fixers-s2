package s2.bdd.data.parser

import org.springframework.context.annotation.Configuration

@Configuration
class FloatParser: EntryParser<Float>(
    output = Float::class,
    parseErrorMessage = "Expected Float value",
    parser = { it.toFloatOrNull() }
)
