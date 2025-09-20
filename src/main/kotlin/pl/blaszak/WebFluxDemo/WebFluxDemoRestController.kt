package pl.blaszak.WebFluxDemo

import org.springframework.http.MediaType
import org.springframework.http.codec.ServerSentEvent
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux
import java.time.Duration
import java.time.Instant

@RestController
@CrossOrigin(origins = ["*"])
class WebFluxDemoRestController(val contentService: ContentService) {

    @GetMapping("/eventsWww", produces = [MediaType.TEXT_EVENT_STREAM_VALUE])
    fun wwwContentSSE(): Flux<ServerSentEvent<String>> {
        val contentFlux = Flux.fromStream(contentService.getContent().stream())
            .map { line ->
                ServerSentEvent.builder<String>()
                    .id(Instant.now().toEpochMilli().toString())
                    .event("www-content")
                    .data(line)
                    .build()
            }

        val endEvent = ServerSentEvent.builder<String>()
            .id(Instant.now().toEpochMilli().toString())
            .event("www-content")
            .data("END")
            .build()

        return contentFlux.concatWith(Flux.just(endEvent))
            .delayElements(Duration.ofSeconds(1))
            .doOnSubscribe { println("SSE client connected") } // debug
            .doOnCancel { println("SSE client disconnected") } // debug
    }
}