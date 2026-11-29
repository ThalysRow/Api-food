package com.api_food.Algaworks_Food.api.dto.input;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdatePasswordInput {
    @NotBlank(message = "The currentPassword field is required.")
    @Pattern(regexp = "^\\S*$", message = "Spaces are not allowed in the password field.")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Size(min = 8, max = 30, message = "The password field must contain between 8 and 30 characters.")
    private String currentPassword;
    @NotBlank(message = "The newPassword field is required.")
    @Pattern(regexp = "^\\S*$", message = "Spaces are not allowed in the password field.")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Size(min = 8, max = 30, message = "The password field must contain between 8 and 30 characters.")
    private String newPassword;
}
