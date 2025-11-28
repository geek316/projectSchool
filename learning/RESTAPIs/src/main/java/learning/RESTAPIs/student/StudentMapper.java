package learning.RESTAPIs.student;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    StudentEntity toEntity(StudentRequestDto dto);

    StudentResponseDto toResponse(StudentEntity entity);

    @Mapping(target = "id", ignore = true)
    StudentEntity mapToEntity(@MappingTarget StudentEntity entity, StudentRequestDto dto);

}
