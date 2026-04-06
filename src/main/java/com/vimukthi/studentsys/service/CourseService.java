package com.vimukthi.studentsys.service;

import com.vimukthi.studentsys.entity.Course;
import com.vimukthi.studentsys.repository.CourseRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepo courseRepo;

    public CourseService(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }

    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Course updateCourse(Long id, Course courseDetails) {
        Course course = getCourseById(id); // Reuse your existing findById method

        course.setName(courseDetails.getName());
        course.setDuration(courseDetails.getDuration());
        course.setCreditCount(courseDetails.getCreditCount());

        return courseRepo.save(course);
    }

    public Course getCourseById(Long id) {
        return courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with ID: " + id));
    }

    public void deleteCourse(Long id) {
        courseRepo.deleteById(id);
    }
}