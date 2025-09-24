package com.flashhammer.service.api

import io.micronaut.test.extensions.spock.annotation.MicronautTest
import jakarta.inject.Inject
import spock.lang.Specification

@MicronautTest
class SparkServiceSpec extends Specification {

    @Inject
    SparkService sparkService

    void "should throw IOException if spark-submit is missing"() {
        when:
        sparkService.run("fake.jar", "FakeMain", [:])

        then:
        thrown(java.io.IOException)
    }
}
