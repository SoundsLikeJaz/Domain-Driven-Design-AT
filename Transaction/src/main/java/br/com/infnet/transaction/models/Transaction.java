package br.com.infnet.transaction.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long cartaoId;
    private Double valor;
    private String comerciante;

    @CreationTimestamp
    @JsonIgnore
    private LocalDateTime dataHora;

    @JsonIgnore
    private Boolean aceita;

    @JsonIgnore
    @Enumerated(EnumType.STRING)
    private Violacao violacao;
}
