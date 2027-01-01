package com.techforge.courseplatform.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CourseRequest(
    @NotBlank @Size(max = 150) String title,
    @NotBlank @Size(max = 2000) String description,
    @NotBlank @Size(max = 80) String category,
    @NotNull @Min(1) @Max(10000) Integer durationHours,
    @NotNull @DecimalMin("0.00") @Digits(integer = 8, fraction = 2) BigDecimal price,
    Boolean published
) {}
