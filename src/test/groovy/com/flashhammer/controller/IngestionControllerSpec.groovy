package com.flashhammer.controller

import com.flashhammer.service.api.SparkService
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.spock.annotation.MicronautTest
import jakarta.inject.Inject
import spock.lang.Specification

@MicronautTest
class IngestionControllerSpec extends Specification {

    @Inject
    @Client("/")
    HttpClient client

    @Inject
    SparkService sparkService

    void setup() {
        // Override the run method for this test only
        sparkService.metaClass.run = { String appJar, String mainClass, Map<String, String> args ->
            // no-op for test
        }
    }

    void "test ingestion run endpoint returns expected response"() {
        given:
        def body = [input: "/data/html/test.html", output: "/data/parquet/test"]
        def request = HttpRequest.POST("/ingest/run", body)

        when:
        HttpResponse<Map> response = client.toBlocking().exchange(request, Map)

        then:
        response.status.code == 200
        response.body().status == "completed"
    }
}
