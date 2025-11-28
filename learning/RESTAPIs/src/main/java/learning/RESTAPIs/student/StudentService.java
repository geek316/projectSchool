package learning.RESTAPIs.student;

import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentResponseDto> getAllStudents();

    StudentResponseDto getStudentById(Long id);

    StudentResponseDto createNewStudent(StudentRequestDto studentRequestDto);

    void deleteStudentById(Long id);

    StudentResponseDto updateStudent(Long id, StudentRequestDto dto);

    StudentResponseDto updatePartialStudent(Long id, Map<String, Object> updates);
}
