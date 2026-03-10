package com.bravasa.service;

import com.bravasa.dtos.UserDTO;
import com.bravasa.entity.User;
import com.bravasa.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // CREATE
    public UserDTO.Response criar(UserDTO.Request dto) {
        if (userRepository.existsByCpf(dto.getCpf()))
            throw new IllegalArgumentException("CPF já cadastrado: " + dto.getCpf());
        if (userRepository.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email já cadastrado: " + dto.getEmail());

        User user = User.builder()
                .nome(dto.getNome())
                .endereco(dto.getEndereco())
                .email(dto.getEmail())
                .cpf(dto.getCpf())
                .build();

        return toResponse(userRepository.save(user));
    }

    // READ - listar todos
    public List<UserDTO.Response> listarTodos() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ - buscar por ID
    public UserDTO.Response buscarPorId(Long id) {
        return toResponse(findById(id));
    }

    // READ - buscar por CPF
    public UserDTO.Response buscarPorCpf(String cpf) {
        return toResponse(userRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com CPF: " + cpf)));
    }

    // UPDATE
    public UserDTO.Response atualizar(Long id, UserDTO.Request dto) {
        User user = findById(id);

        if (!user.getCpf().equals(dto.getCpf()) && userRepository.existsByCpf(dto.getCpf()))
            throw new IllegalArgumentException("CPF já cadastrado: " + dto.getCpf());
        if (!user.getEmail().equals(dto.getEmail()) && userRepository.existsByEmail(dto.getEmail()))
            throw new IllegalArgumentException("Email já cadastrado: " + dto.getEmail());

        user.setNome(dto.getNome());
        user.setEndereco(dto.getEndereco());
        user.setEmail(dto.getEmail());
        user.setCpf(dto.getCpf());

        return toResponse(userRepository.save(user));
    }

    // DELETE
    public void deletar(Long id) {
        if (!userRepository.existsById(id))
            throw new RuntimeException("Usuário não encontrado com id: " + id);
        userRepository.deleteById(id);
    }

    // --- helpers ---

    private User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));
    }

    private UserDTO.Response toResponse(User user) {
        return UserDTO.Response.builder()
                .id(user.getId())
                .nome(user.getNome())
                .endereco(user.getEndereco())
                .email(user.getEmail())
                .cpf(user.getCpf())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}