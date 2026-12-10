package com.inkstone30.yomikata

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class YomikataApplication

fun main(args: Array<String>) {
	runApplication<YomikataApplication>(*args)
}
