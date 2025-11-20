package com.example.springai10.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
public class HelloWebFluxController {

    // 1. 논블로킹 지연 테스트 (Mono)
    // 특징: 5초 지연이 발생하지만, 요청 스레드는 블로킹되지 않고 즉시 반환됨.
    @GetMapping("/mono-delay")
    public Mono<String> getDelayedResponse() {
        String threadName = Thread.currentThread().getName();
        System.out.println("요청 시작. 스레드: "+ threadName);

        // Mono.delay(Duration)은 논블로킹 방식으로 지연을 발생시킴
        // 스레드는 5초 동안 대기하지 않고 즉시 반환
        return Mono.delay(Duration.ofSeconds(5))
                .map(i -> {
                    String completionThread = Thread.currentThread().getName();
                    System.out.println("응답 완료. 스레드: "+ completionThread);
                    return "논블로킹 지연 후 응답 완료 (요청 스레드: " + threadName + ", 완료 스레드: " + completionThread + ")";
                });
    }

    // 2. 서버-센트 이벤트 스트림 테스트 (Flux/SSE)
    // 특징: 여러 데이터를 연속적으로 스트리밍하여 응답합니다 (Server-Sent Events).
    @GetMapping(value = "/flux-stream", produces = "text/event-stream")
    public Flux<String> streamEvents() {
        System.out.println("스트림 요청 시작.");

        // Flux.interval()은 1초 간격으로 무한 스트림을 생성
        // .take(10)으로 10개의 요소만 가져오도록 제한
        // .map()으로 현재 시간을 문자열로 변환하여 반환.
        return Flux.interval(Duration.ofSeconds(1))
                .take(10)
                .map(i -> "Event " + (i + 1) + ": " + System.currentTimeMillis());
    }
}
