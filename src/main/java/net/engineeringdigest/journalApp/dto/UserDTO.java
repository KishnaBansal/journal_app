package net.engineeringdigest.journalApp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
//    @Indexed(unique = true)
//    @NonNull
    @NotEmpty
    @Schema(description = "User's username")
    private String userName;
    private String email;
    private boolean sentimentAnalysis;

//    @NonNull
    @NotEmpty
    private String password;
}
