package com.ex04.service;

import org.springframework.stereotype.Service;

import com.ex04.dto.WatchLessonResponse;
import com.ex04.exception.AccessDeniedException;
import com.ex04.exception.ResourceNotFoundException;
import com.ex04.model.LessonVideo;
import com.ex04.repository.LearningDataRepository;

@Service
public class LessonVideoService {
    private final LearningDataRepository learningDataRepository;

    public LessonVideoService(LearningDataRepository learningDataRepository) {
        this.learningDataRepository = learningDataRepository;
    }

    public WatchLessonResponse watchLesson(Long lessonId, String username) {
        LessonVideo lessonVideo = learningDataRepository.findLessonVideoById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson video not found."));

        if (!learningDataRepository.existsCourseById(lessonVideo.getCourseId())) {
            throw new ResourceNotFoundException("Course containing this lesson was not found.");
        }

        if (Boolean.FALSE.equals(lessonVideo.getIsFree())
                && !learningDataRepository.hasPurchasedCourse(username, lessonVideo.getCourseId())) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return new WatchLessonResponse(
                lessonVideo.getId(),
                lessonVideo.getCourseId(),
                lessonVideo.getVideoUrl());
    }
}
