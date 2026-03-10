package com.bravasa.controller;

import com.bravasa.dtos.UserDTO;
import com.bravasa.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // POST /api/users
    @PostMapping
    public ResponseEntity<UserDTO.Response> criar(@Valid @RequestBody UserDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.criar(dto));
    }

    // GET /api/users
    @GetMapping
    public ResponseEntity<List<UserDTO.Response>> listarTodos() {
        return ResponseEntity.ok(userService.listarTodos());
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO.Response> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(userService.buscarPorId(id));
    }

    // GET /api/users/cpf/{cpf}
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<UserDTO.Response> buscarPorCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(userService.buscarPorCpf(cpf));
    }

    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO.Response> atualizar(@PathVariable Long id,
                                                      @Valid @RequestBody UserDTO.Request dto) {
        return ResponseEntity.ok(userService.atualizar(id, dto));
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        userService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}