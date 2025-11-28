package learning.RESTAPIs.student;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-27T17:17:22+0530",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.2.1.jar, environment: Java 25 (Oracle Corporation)"
)
@Component
public class StudentMapperImpl implements StudentMapper {

    @Override
    public StudentEntity toEntity(StudentRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        StudentEntity studentEntity = new StudentEntity();

        studentEntity.setName( dto.getName() );
        studentEntity.setEmail( dto.getEmail() );

        return studentEntity;
    }

    @Override
    public StudentResponseDto toResponse(StudentEntity entity) {
        if ( entity == null ) {
            return null;
        }

        StudentResponseDto studentResponseDto = new StudentResponseDto();

        studentResponseDto.setId( entity.getId() );
        studentResponseDto.setName( entity.getName() );
        studentResponseDto.setEmail( entity.getEmail() );

        return studentResponseDto;
    }

    @Override
    public StudentEntity mapToEntity(StudentEntity entity, StudentRequestDto dto) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }

        return entity;
    }
}
