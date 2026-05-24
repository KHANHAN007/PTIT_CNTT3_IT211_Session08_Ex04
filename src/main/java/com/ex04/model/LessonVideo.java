package com.ex04.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LessonVideo {
    private Long id;
    private Long courseId;
    private String videoUrl;
    private Boolean isFree;
}
