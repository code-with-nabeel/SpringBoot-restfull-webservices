package net.javaguides.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {


    private Long id;

    @NotEmpty(message = "Name is required")
    private String firstname;

    @NotEmpty(message = "LastName is required")
    private String lastname;

    @NotEmpty
    @Email(message = "Invalid email format")
    private String email;
}
