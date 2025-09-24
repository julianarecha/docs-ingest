package com.flashhammer.controller

import com.flashhammer.service.IngestionService
import com.flashhammer.service.api.SparkService
import io.micronaut.http.MediaType
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Post
import jakarta.inject.Inject
import reactor.core.publisher.Mono
import reactor.core.scheduler.Schedulers


@Controller("/ingest")
class IngestionController {

    @Inject
    IngestionService ingestionService
    @Inject
    SparkService sparkService

    @Post(uri = "/run", consumes = MediaType.APPLICATION_JSON, produces = MediaType.APPLICATION_JSON)
    Mono<Map> run(@Body final Map body) {
        ingestionService.accept(body)
                .flatMap { def ctx ->
                    Mono.fromCallable {
                        sparkService.run(ctx.appJar, ctx.mainCls, ["--input": ctx.input, "--output": ctx.output])
                        [status: "completed", input: ctx.input, output: ctx.output]
                    }.subscribeOn(Schedulers.boundedElastic())
                }
    }
}
