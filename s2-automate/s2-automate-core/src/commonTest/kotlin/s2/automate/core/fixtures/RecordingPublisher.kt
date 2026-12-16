package s2.automate.core.fixtures

import s2.automate.core.appevent.publisher.AppEventPublisher

/** Collects every published app event so tests can assert on what the engine emitted. */
class RecordingPublisher : AppEventPublisher {
    val published = mutableListOf<Any>()
    override fun publish(event: Any) {
        published.add(event)
    }

    inline fun <reified EVENT : Any> eventsOf(): List<EVENT> = published.filterIsInstance<EVENT>()
}
