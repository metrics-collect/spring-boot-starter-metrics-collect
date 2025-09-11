package team.kdhkgb

import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter

@RestController
open class MetricsEndpoint {
	@GetMapping(value = ["/sse/endpoint"], produces = [MediaType.TEXT_EVENT_STREAM_VALUE])
	fun stream(): SseEmitter {
		return SseEmitter()
	}
}