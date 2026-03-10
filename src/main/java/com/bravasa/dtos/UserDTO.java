package com.bravasa.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

public class UserDTO {

    @Data
    @Builder
    public static class Request {

        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
        private String nome;

        @NotBlank(message = "Endereço é obrigatório")
        private String endereco;

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        private String email;

        @NotBlank(message = "CPF é obrigatório")
        @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos numéricos")
        private String cpf;
    }

    @Data
    @Builder
    public static class Response {
        private Long id;
        private String nome;
        private String endereco;
        private String email;
        private String cpf;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}