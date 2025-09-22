// AuthRequest.java
package com.pagam.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    @jakarta.validation.constraints.NotBlank(message = "L'email est obligatoire")
    @jakarta.validation.constraints.Email(message = "Format d'email invalide")
    private String email;

    @jakarta.validation.constraints.NotBlank(message = "Le mot de passe est obligatoire")
    private String motDePasse;
}
