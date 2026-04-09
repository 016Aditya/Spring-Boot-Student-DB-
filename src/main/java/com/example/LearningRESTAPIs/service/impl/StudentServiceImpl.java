package com.example.LearningRESTAPIs.service.impl;

import com.example.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.example.LearningRESTAPIs.dto.StudentDto;
import com.example.LearningRESTAPIs.entity.Student;
import com.example.LearningRESTAPIs.repository.StudentRepository;
import com.example.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student -> modelMapper.map(student, StudentDto.class)).toList();
    }

    @Override
    public StudentDto getStudentById(Long id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not Found with ID : " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto){
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentbyId(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student doesn't by ID : " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public @Nullable StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not Found with ID : " + id));
        modelMapper.map(addStudentRequestDto, student);

        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public @Nullable StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not Found with ID : " + id));

        updates.forEach((field, value) -> {          // ✅ Fix 1: ( ) around field, value
            switch (field){
                case "name"  : student.setName((String) value);  break;
                case "email" : student.setEmail((String) value); break;  // ✅ Fix 2: email case
                default:
                    throw new IllegalArgumentException("Filed is not Supported!");
            }
        });                                          // ✅ Fix 3: ) to close forEach

        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);  // ✅ Fix 4: save + return
    }}