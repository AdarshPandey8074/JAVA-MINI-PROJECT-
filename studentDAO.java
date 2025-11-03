package com.sms.dao;

import java.util.List;
import com.sms.model.Student;

public interface StudentDAO {
    void saveStudent(Student student);
    Student getStudentById(int id);
    List<Student> getAllStudents();
    void updateStudent(Student student);
    void deleteStudent(int id);
}
