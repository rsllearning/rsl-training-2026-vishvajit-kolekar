package com.vishvajit.graphql.controller;

import com.vishvajit.graphql.dto.CourseDto;
import com.vishvajit.graphql.dto.EnrollmentDto;
import com.vishvajit.graphql.dto.InstructorDto;
import com.vishvajit.graphql.dto.StudentDto;
import com.vishvajit.graphql.dto.StudentInput;
import com.vishvajit.graphql.services.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class StudentCourseController {

    @Autowired
    private StudentCourseService studentCourseService;

    @QueryMapping
    public List<StudentDto> getStudents() {
        return studentCourseService.getStudents();
    }

    @QueryMapping
    public StudentDto getStudent(@Argument int id) {
        return studentCourseService.getStudent(id);
    }

    @QueryMapping
    public List<CourseDto> getCourses() {
        return studentCourseService.getCourses();
    }

    @QueryMapping
    public CourseDto getCourse(@Argument int id) {
        return studentCourseService.getCourse(id);
    }

    @QueryMapping
    public List<CourseDto> getCoursesByStudent(@Argument int studentId) {
        return studentCourseService.getCoursesByStudent(studentId);
    }

    @QueryMapping
    public List<EnrollmentDto> getEnrollments() {
        return studentCourseService.getEnrollments();
    }

    @QueryMapping
    public List<InstructorDto> getInstructors() {
        return studentCourseService.getInstructors();
    }

    @MutationMapping
    public StudentDto addStudent(@Argument StudentInput student) {
        return studentCourseService.addStudent(student);
    }

    @MutationMapping
    public StudentDto updateStudent(@Argument int id, @Argument StudentInput student) {
        return studentCourseService.updateStudent(id, student);
    }

    @MutationMapping
    public EnrollmentDto enrollStudent(@Argument int studentId, @Argument int courseId) {
        return studentCourseService.enrollStudent(studentId, courseId);
    }

    @MutationMapping
    public String removeEnrollment(@Argument Integer id,
                                   @Argument Integer studentId,
                                   @Argument Integer courseId) {
        return studentCourseService.removeEnrollment(id, studentId, courseId);
    }

    @SchemaMapping(typeName = "Student", field = "courses")
    public List<CourseDto> studentCourses(StudentDto student) {
        return studentCourseService.getCoursesByStudent(student.getId());
    }

    @SchemaMapping(typeName = "Student", field = "enrollments")
    public List<EnrollmentDto> studentEnrollments(StudentDto student) {
        return studentCourseService.getEnrollmentsByStudent(student.getId());
    }

    @SchemaMapping(typeName = "Course", field = "students")
    public List<StudentDto> courseStudents(CourseDto course) {
        return studentCourseService.getStudentsByCourse(course.getId());
    }

    @SchemaMapping(typeName = "Course", field = "instructor")
    public InstructorDto courseInstructor(CourseDto course) {
        return studentCourseService.getCourseInstructor(course.getInstructorId());
    }

    @SchemaMapping(typeName = "Enrollment", field = "student")
    public StudentDto enrollmentStudent(EnrollmentDto enrollment) {
        return studentCourseService.getEnrollmentStudent(enrollment.getStudentId());
    }

    @SchemaMapping(typeName = "Enrollment", field = "course")
    public CourseDto enrollmentCourse(EnrollmentDto enrollment) {
        return studentCourseService.getEnrollmentCourse(enrollment.getCourseId());
    }
}
