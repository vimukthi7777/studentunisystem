package com.vimukthi.studentsys.service;

import com.vimukthi.studentsys.entity.Course;
import com.vimukthi.studentsys.entity.Student;
import com.vimukthi.studentsys.repository.CourseRepo;
import com.vimukthi.studentsys.repository.StudentRepo;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {
    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;

    public StudentService(StudentRepo studentRepo, CourseRepo courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public Student saveStudent(Student student) {
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);

        student.setName(studentDetails.getName());
        student.setPhoneNumber(studentDetails.getPhoneNumber());

        return studentRepo.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }

    public String enrollStudentToCourse(Long studentId, Long courseId) {
        Student student = getStudentById(studentId);
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getEnrolledCourses().add(course);
        studentRepo.save(student);

        return "Student " + student.getName() + " enrolled successfully!";
    }

    public Set<Student> getStudentsInCourse(Long courseId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return course.getStudents();
    }
}