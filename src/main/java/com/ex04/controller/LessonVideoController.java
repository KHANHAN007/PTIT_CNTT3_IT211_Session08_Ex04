package com.ex04.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ex04.dto.WatchLessonResponse;
import com.ex04.service.LessonVideoService;

import jakarta.validation.constraints.Min;

@Validated
@RestController
@RequestMapping("/api/lessons")
public class LessonVideoController {
    private final LessonVideoService lessonVideoService;

    public LessonVideoController(LessonVideoService lessonVideoService) {
        this.lessonVideoService = lessonVideoService;
    }

    @GetMapping("/watch")
    public WatchLessonResponse watchLesson(
            @RequestHeader("X-User") String username,
            @RequestParam("lessonId") @Min(value = 1, message = "lessonId must be greater than or equal to 1") Long lessonId) {
        return lessonVideoService.watchLesson(lessonId, username);
    }
}
