package ru.fit231.lab5

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration

@SpringBootApplication(exclude = [UserDetailsServiceAutoConfiguration::class])
class Lab5Application

fun main(args: Array<String>) {
    runApplication<Lab5Application>(*args)
}
