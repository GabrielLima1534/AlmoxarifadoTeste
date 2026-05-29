package Entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "Operacao")
@Data
public class Operacao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long operacao_Id;

    @OneToMany
    private Produtos produto_id;

    private Integer quantidade;

    private LocalDateTime data_operacao;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    private TipoOperacao TipoOperacao;
}
