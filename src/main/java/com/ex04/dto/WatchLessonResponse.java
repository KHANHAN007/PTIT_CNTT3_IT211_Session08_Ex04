package com.ex04.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WatchLessonResponse {
    private Long lessonId;
    private Long courseId;
    private String videoUrl;
}
