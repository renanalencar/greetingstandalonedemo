package br.com.renanalencar.greetingstandalonedemo

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetGreetingUseCase @Inject constructor() {
    fun execute(): String {
        return "Hello from Use Case!"
    }
}