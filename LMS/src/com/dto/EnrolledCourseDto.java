package com.dto;

import java.time.LocalDate;

public record EnrolledCourseDto(
        int courseId,
        String courseName,
        String instructorName,
        LocalDate dateOfEnroll,
        double amountPaid,
        String coupon,
        double discount
) {
}