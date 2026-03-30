package com.backend.pix.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.backend.pix.application.model.PixPaymentModel;
import com.backend.pix.infrastructure.adapters.in.web.dto.PixPaymentRequest;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PixPaymentMapper {

    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "pixKey", expression = "java(java.util.UUID.nameUUIDFromBytes(request.pixKey().getBytes()))")
    PixPaymentModel toDomain(PixPaymentRequest request);
}