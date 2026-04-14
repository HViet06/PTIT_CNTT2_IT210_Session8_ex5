package com.example.bai5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = FutureOrPresentValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface FutureOrPresentDate {

    String message() default "Ngày phải từ hôm nay trở đi";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}