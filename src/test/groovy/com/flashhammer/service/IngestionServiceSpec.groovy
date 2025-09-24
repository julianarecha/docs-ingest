package com.flashhammer.service

import io.micronaut.test.extensions.spock.annotation.MicronautTest
import jakarta.inject.Inject
import spock.lang.Specification

@MicronautTest
class IngestionServiceSpec extends Specification {

    @Inject
    IngestionService ingestionService

    void "test accept method returns expected context"() {
        given:
        def req = [input: "/data/html/test.html", output: "/data/parquet/test"]

        when:
        def result = ingestionService.accept(req).block()

        then:
        result.input == "/data/html/test.html"
        result.output == "/data/parquet/test"
        result.appJar
        result.mainCls
    }
}
