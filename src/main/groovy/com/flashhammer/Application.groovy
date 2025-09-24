package com.flashhammer

import groovy.transform.CompileStatic
import io.micronaut.runtime.Micronaut

@CompileStatic
class Application {

    static void main(final String[] args) {
        Micronaut.run(Application, args)
    }
}
