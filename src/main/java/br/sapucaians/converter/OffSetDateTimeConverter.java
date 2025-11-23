package br.sapucaians.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.OffsetDateTime;

@Converter(autoApply = true)
public class OffSetDateTimeConverter implements AttributeConverter<OffsetDateTime, String> {
    @Override
    public String convertToDatabaseColumn(OffsetDateTime value) {
        return value != null ? value.toString() : null;
    }

    @Override
    public OffsetDateTime convertToEntityAttribute(String dbData) {
        return dbData != null ? OffsetDateTime.parse(dbData) : null;
    }
}
