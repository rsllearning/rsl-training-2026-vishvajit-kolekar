package com.vishvajit.graphql.services;

import com.vishvajit.graphql.dto.CourseDto;
import com.vishvajit.graphql.dto.EnrollmentDto;
import com.vishvajit.graphql.dto.InstructorDto;
import com.vishvajit.graphql.dto.StudentDto;
import com.vishvajit.graphql.dto.StudentInput;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentCourseService {

    private final List<StudentDto> students = new ArrayList<>();
    private final List<CourseDto> courses = new ArrayList<>();
    private final List<InstructorDto> instructors = new ArrayList<>();
    private final List<EnrollmentDto> enrollments = new ArrayList<>();

    @PostConstruct
    public void addMockData() {
        instructors.add(new InstructorDto(201, "Dr. Smith"));
        instructors.add(new InstructorDto(202, "Dr. Jones"));

        courses.add(new CourseDto(101, "GraphQL Basics", 201));
        courses.add(new CourseDto(102, "Spring Boot", 202));

        students.add(new StudentDto(1, "John Doe", "john@example.com"));
        students.add(new StudentDto(2, "Jane Doe", "jane@example.com"));

        enrollments.add(new EnrollmentDto(301, 1, 101));
        enrollments.add(new EnrollmentDto(302, 1, 102));
        enrollments.add(new EnrollmentDto(303, 2, 101));
    }

    public List<StudentDto> getStudents() {
        return students;
    }

    public StudentDto getStudent(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<CourseDto> getCourses() {
        return courses;
    }

    public CourseDto getCourse(int id) {
        return courses.stream()
                .filter(course -> course.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<InstructorDto> getInstructors() {
        return instructors;
    }

    public List<EnrollmentDto> getEnrollments() {
        return enrollments;
    }

    public StudentDto addStudent(StudentInput input) {
        int id = students.stream().mapToInt(StudentDto::getId).max().orElse(0) + 1;
        StudentDto student = new StudentDto(id, input.getName(), input.getEmail());
        students.add(student);
        return student;
    }

    public StudentDto updateStudent(int id, StudentInput input) {
        StudentDto student = getStudent(id);
        if (student == null) {
            return null;
        }
        student.setName(input.getName());
        student.setEmail(input.getEmail());
        return student;
    }

    public EnrollmentDto enrollStudent(int studentId, int courseId) {
        if (getStudent(studentId) == null || getCourse(courseId) == null) {
            return null;
        }
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(enrollment -> enrollment.getStudentId() == studentId
                        && enrollment.getCourseId() == courseId);
        if (alreadyEnrolled) {
            return null;
        }
        int id = enrollments.stream().mapToInt(EnrollmentDto::getId).max().orElse(300) + 1;
        EnrollmentDto enrollment = new EnrollmentDto(id, studentId, courseId);
        enrollments.add(enrollment);
        return enrollment;
    }

    public String removeEnrollment(Integer id, Integer studentId, Integer courseId) {
        EnrollmentDto enrollment = null;
        if (id != null) {
            enrollment = enrollments.stream()
                    .filter(item -> item.getId() == id)
                    .findFirst()
                    .orElse(null);
        } else if (studentId != null && courseId != null) {
            enrollment = enrollments.stream()
                    .filter(item -> item.getStudentId() == studentId
                            && item.getCourseId() == courseId)
                    .findFirst()
                    .orElse(null);
        }
        if (enrollment == null) {
            return "Enrollment not found";
        }
        enrollments.remove(enrollment);
        return "Enrollment removed successfully";
    }

    public List<CourseDto> getCoursesByStudent(int studentId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudentId() == studentId)
                .map(enrollment -> getCourse(enrollment.getCourseId()))
                .toList();
    }

    public List<EnrollmentDto> getEnrollmentsByStudent(int studentId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudentId() == studentId)
                .toList();
    }

    public List<StudentDto> getStudentsByCourse(int courseId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getCourseId() == courseId)
                .map(enrollment -> getStudent(enrollment.getStudentId()))
                .toList();
    }

    public StudentDto getEnrollmentStudent(int studentId) {
        return getStudent(studentId);
    }

    public CourseDto getEnrollmentCourse(int courseId) {
        return getCourse(courseId);
    }

    public InstructorDto getCourseInstructor(int instructorId) {
        return instructors.stream()
                .filter(instructor -> instructor.getId() == instructorId)
                .findFirst()
                .orElse(null);
    }
}
