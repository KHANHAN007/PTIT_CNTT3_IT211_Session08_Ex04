package com.ex04.repository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.ex04.model.Course;
import com.ex04.model.LessonVideo;

@Repository
public class LearningDataRepository {
    private final Map<Long, Course> courses = Map.of(
            1L, new Course(1L, "Java Web Service"),
            2L, new Course(2L, "Spring Boot Essentials"));

    private final Map<Long, LessonVideo> lessonVideos = Map.of(
            101L, new LessonVideo(101L, 1L, "https://test", true),
            105L, new LessonVideo(105L, 1L, "https://test1", false),
            201L, new LessonVideo(201L, 2L, "https://test2", false));

    private final Map<String, Set<Long>> purchasedCoursesByUser = Map.of(
            "alice", Set.of(1L),
            "bob", Set.of(2L),
            "premium", Set.of(1L, 2L));

    public Optional<LessonVideo> findLessonVideoById(Long lessonId) {
        return Optional.ofNullable(lessonVideos.get(lessonId));
    }

    public boolean existsCourseById(Long courseId) {
        return courses.containsKey(courseId);
    }

    public boolean hasPurchasedCourse(String username, Long courseId) {
        return purchasedCoursesByUser
                .getOrDefault(username.toLowerCase(), Set.of())
                .contains(courseId);
    }
}
