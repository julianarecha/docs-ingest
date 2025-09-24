package com.flashhammer.service.api

import jakarta.inject.Singleton
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn
import org.slf4j.Logger
import org.slf4j.LoggerFactory

@Singleton
class SparkService {

    private static final Logger LOG = LoggerFactory.getLogger(SparkService)

    @ExecuteOn(TaskExecutors.IO)
    void run(final String appJar, final String mainClass, final Map<String, String> args) {
        def sparkHome = System.getenv("SPARK_HOME") ?: ""
        def sparkSubmit = sparkHome ? "${sparkHome}/bin/spark-submit" : "spark-submit"

        def cmd = [sparkSubmit, "--master", "local[*]", "--class", mainClass, appJar]
        args.each { def k, def v -> cmd << k; cmd << v }

        def p = new ProcessBuilder(cmd).redirectErrorStream(true).start()
        p.inputStream.withReader("UTF-8") { def reader ->
            reader.eachLine { def line ->
                LOG.info("[spark] {}", line)
            }
        }
        def code = p.waitFor()
        if (code != 0) {
            LOG.error("Spark job failed with exit code {}", code)
            throw new IllegalStateException("spark-submit terminó con código ${code}")
        }
    }
}
