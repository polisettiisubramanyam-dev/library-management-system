package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateStudentRequest {
    @NotBlank(message="The college field was must....")
    private String college;

    @NotBlank(message="The branch was must....")
    private String branch;

    @NotNull(message = "The year was must...")
    private Integer year;

    @NotNull(message="The phone number was must....")
    private Long phoneNumber;
}
