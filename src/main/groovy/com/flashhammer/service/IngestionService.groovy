package com.flashhammer.service

import jakarta.inject.Singleton
import reactor.core.publisher.Mono

@Singleton
class IngestionService {
    Mono<Map> accept(Map req) {
        def input = (req.input ?: "/data/html/*.html") as String
        def output = (req.output ?: "/data/parquet/out") as String
        def appJar = "/opt/app/docs-ingest-job.jar"
        def mainCls = "com.flashhammer.ingest.Main"
        Mono.just([input: input, output: output, appJar: appJar, mainCls: mainCls])
    }

}
