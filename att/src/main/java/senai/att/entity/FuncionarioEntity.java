package senai.att.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tab_funcionario")
public class FuncionarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;


    @Column(nullable = false)
    public String nome;

    @Column(nullable = false)
    public String email;

    @Column(nullable = false)
    public String cpf;

    @Column(nullable = false)
    public String setor;

    @Column(nullable = false)
    public String cargo;

    @Column(nullable = false)
    public String endereco;
}
