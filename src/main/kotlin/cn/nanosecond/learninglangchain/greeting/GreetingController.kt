package cn.nanosecond.learninglangchain.greeting

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/greeting")
class GreetingController {

    @GetMapping("/hello")
    fun hello(): String {
        return "hello"
    }
}