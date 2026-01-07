package com.manka.LearningRest.service.imple;

import com.manka.LearningRest.dto.AddStudentRequestDto;
import com.manka.LearningRest.dto.StudentDto;
import com.manka.LearningRest.entity.Student;
import com.manka.LearningRest.repository.StudentRepository;
import com.manka.LearningRest.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class StudentServiceImple implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {

        List<Student> student= studentRepository.findAll();
        return student.stream().
                map(Student ->new StudentDto(Student.getId(), Student.getName(),Student.getEmail())).toList();
    }

    @Override
    public StudentDto findStudentById(long id) {
        Student student= studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id :" + id));
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent =modelMapper.map(addStudentRequestDto, Student.class);
        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student doesnt exist by id: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(long id, AddStudentRequestDto addStudentRequestDto) {
        Student student= studentRepository.
                findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id :" + id));
        modelMapper.map(addStudentRequestDto, student);
        student=studentRepository.save(student);

        return modelMapper.map(student, StudentDto.class);

    }

    @Override
    public StudentDto updatePartialStudent(long id, Map<String, Object> updates) {
        Student student = studentRepository.
                findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id :" + id));
        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setName((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supporeted");
            }
        });
        Student newstudent=studentRepository.save(student);

        return modelMapper.map(newstudent, StudentDto.class);
    }

}
