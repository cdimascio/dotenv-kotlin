package io.github.cdimascio.examples.dotenv

import io.github.cdimascio.dotenv.dotenv

object Main {
    @JvmStatic
    fun main(args: Array<String>) {
        val env = dotenv()
        println("MY_ENV: ${env["MY_ENV"]}")
        println("MY_ENV2: ${env["MY_ENV2", "Default Value"]}")
    }
}
