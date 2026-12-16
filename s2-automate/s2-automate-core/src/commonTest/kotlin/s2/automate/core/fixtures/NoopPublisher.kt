package s2.automate.core.fixtures

import s2.automate.core.appevent.publisher.AppEventPublisher

class NoopPublisher : AppEventPublisher {
    override fun publish(event: Any) = Unit
}
