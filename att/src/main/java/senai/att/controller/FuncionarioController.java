package senai.att.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senai.att.dto.FuncionarioRequestDto;
import senai.att.dto.FuncionarioResposnseDto;
import senai.att.service.FuncionarioService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    // GET
    @GetMapping
    public ResponseEntity<List<FuncionarioResposnseDto>> listar() {
        return ResponseEntity
                .ok()
                .body(service.listTodosFuncionarios());
    }

    // POST
    @PostMapping
    public ResponseEntity<Map<String, Object>> salvar(@Valid @RequestBody FuncionarioRequestDto dto) {
        service.salvarFuncionario(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem", "Funcionario criado com sucesso"));
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizar(@PathVariable Long id, @Valid @RequestBody FuncionarioRequestDto dto) {
        service.atualizarFuncionario(id, dto);
        return ResponseEntity
                .ok()
                .body(Map.of("Mensagem", "Funcionario atualizado com sucesso"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletar(@PathVariable Long id) {
        service.deletarFuncionario(id);
        return ResponseEntity
                .ok()
                .body(Map.of("Mensagem", "Funcionario deletado com sucesso"));
    }
}
