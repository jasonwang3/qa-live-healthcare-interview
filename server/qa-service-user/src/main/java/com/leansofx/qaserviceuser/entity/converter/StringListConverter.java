package com.leansofx.qaserviceuser.entity.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * JPA 属性转换器：List&lt;String&gt; 与 JSON 字符串互转。
 * 避免空指针：读写均为非 null 列表。
 */
@Converter
public class StringListConverter implements AttributeConverter<List<String>, String> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final TypeReference<List<String>> TYPE_REF = new TypeReference<>() {};

    @Override
    @NonNull
    public String convertToDatabaseColumn(@Nullable List<String> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "[]";
        }
        try {
            return OBJECT_MAPPER.writeValueAsString(attribute);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to serialize specialties to JSON", e);
        }
    }

    @Override
    @NonNull
    public List<String> convertToEntityAttribute(@Nullable String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return new ArrayList<>();
        }
        try {
            List<String> list = OBJECT_MAPPER.readValue(dbData, TYPE_REF);
            return list != null ? list : new ArrayList<>();
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Failed to deserialize specialties from JSON: " + dbData, e);
        }
    }
}
