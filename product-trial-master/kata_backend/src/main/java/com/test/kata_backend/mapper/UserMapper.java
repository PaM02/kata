package com.test.kata_backend.mapper;

import com.test.kata_backend.document.UsersDocument;
import com.test.kata_backend.dto.request.UserRequest;
import com.test.kata_backend.dto.response.UserResponse;
import com.test.kata_backend.entity.UsersEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface UserMapper {

    /** Le mot de passe est encodé par le service, jamais copié en clair. */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    UsersEntity toEntity(UserRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "idSql", source = "id")
    UsersDocument toDocument(UsersEntity entity);

    @Mapping(target = "id", source = "idSql")
    UserResponse toResponse(UsersDocument document);

    List<UserResponse> toResponseList(List<UsersDocument> documents);
}
