package learning.RESTAPIs.student;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentResponseDto> getAllStudents() {

        List<StudentEntity> studentEntities = studentRepository.findAll();
        return studentEntities.stream().map(studentMapper::toResponse).toList();
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        StudentEntity entity = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not found with id= " + id));
        return studentMapper.toResponse(entity);
    }

    @Override
    public StudentResponseDto createNewStudent(StudentRequestDto studentRequestDto) {
        StudentEntity entity = studentMapper.toEntity(studentRequestDto);
        StudentEntity savedEntity = studentRepository.save(entity);
        return studentMapper.toResponse(savedEntity);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exits by Id=" + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
        StudentEntity entity = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not found with id= " + id));
        studentMapper.mapToEntity(entity, dto);
        entity = studentRepository.save(entity);
        return studentMapper.toResponse(entity);
    }

    @Override
    public StudentResponseDto updatePartialStudent(Long id, Map<String, Object> updates) {
        StudentEntity entity = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not found with id= " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    entity.setName((String) value);
                    break;
                case "email":
                    entity.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        StudentEntity savedEntity = studentRepository.save(entity);
        return studentMapper.toResponse(savedEntity);
    }
}
