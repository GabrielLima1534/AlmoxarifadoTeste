package Entities;

import jakarta.persistence.*;
import lombok.Data;

import javax.management.relation.Role;
import java.util.UUID;

@Table(name = "usuarios")
@Entity
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long usuario_id;

    private String nome;

    private String senha;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    @OneToMany
    @JoinColumn(name = "Operacao_id")
    private Operacao operacao;

}
