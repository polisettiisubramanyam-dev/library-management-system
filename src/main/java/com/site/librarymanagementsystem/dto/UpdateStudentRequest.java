package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateStudentRequest {

    @NotBlank(message = "The college name is must to update.")
    private String college;

    @NotBlank(message = "The branch name is must to update.")
    private String branch;

    @NotNull(message = "The present year is must to update..")
    private Integer year;

    @NotNull(message = "The phone number is must to update...")
    private Long phoneNumber;
}
