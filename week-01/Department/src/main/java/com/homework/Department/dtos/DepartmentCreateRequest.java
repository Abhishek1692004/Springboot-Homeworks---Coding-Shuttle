package com.homework.Department.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.homework.Department.annotations.PasswordValidator;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.CreditCardNumber;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentCreateRequest {
    @NotBlank
    @Size(min = 2, message = "Length of title should be atleast 2 characters")
    private String title;
    @JsonProperty("isActive")
    @NotNull
    private Boolean active;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @NotNull
    @PastOrPresent(message = "Department creation should be the present date or in the past")
    private LocalDateTime createdAt;
    @NotBlank
    @PasswordValidator
    private String password;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @URL
    private String url;
    @NotBlank
    @CreditCardNumber
    private String creditCardNumber;
}
