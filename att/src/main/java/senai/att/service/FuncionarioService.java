package senai.att.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senai.att.dto.FuncionarioRequestDto;
import senai.att.dto.FuncionarioResposnseDto;
import senai.att.entity.FuncionarioEntity;
import senai.att.repository.FuncionarioRepository;

import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    // GET
    public List<FuncionarioResposnseDto> listTodosFuncionarios() {
        return repository.findAll()
                .stream()
                .map(f -> new FuncionarioResposnseDto(
                        f.getNome(),
                        f.getEmail(),
                        f.getCpf(),
                        f.getSetor(),
                        f.getCargo(),
                        f.getEndereco()
                ))
                .toList();
    }

    // POST
    public FuncionarioEntity salvarFuncionario(FuncionarioRequestDto dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Funcionario ja existe");
        }

        FuncionarioEntity novoFuncionario = new FuncionarioEntity();
        novoFuncionario.setNome(dto.getNome());
        novoFuncionario.setCpf(dto.getCpf());
        novoFuncionario.setEmail(dto.getEmail());
        novoFuncionario.setSetor(dto.getSetor());
        novoFuncionario.setCargo(dto.getCargo());
        novoFuncionario.setEndereco(dto.getEndereco());

        return repository.save(novoFuncionario);
    }

    // PUT
    public FuncionarioEntity atualizarFuncionario(Long id, FuncionarioRequestDto dto) {
        FuncionarioEntity funcionarioExistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Funcionario não encontrado"));

        funcionarioExistente.setNome(dto.getNome());
        funcionarioExistente.setCpf(dto.getCpf());
        funcionarioExistente.setEmail(dto.getEmail());
        funcionarioExistente.setSetor(dto.getSetor());
        funcionarioExistente.setCargo(dto.getCargo());
        funcionarioExistente.setEndereco(dto.getEndereco());

        return repository.save(funcionarioExistente);
    }

    // DELETE
    public void deletarFuncionario(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Funcionario não encontrado");
        }

        repository.deleteById(id);
    }
}
