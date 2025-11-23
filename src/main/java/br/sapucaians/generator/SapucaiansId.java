package br.sapucaians.generator;

import org.hibernate.annotations.IdGeneratorType;
import java.lang.annotation.*;


@IdGeneratorType(SapucaiansIdGenerator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD })
public @interface SapucaiansId {
}
