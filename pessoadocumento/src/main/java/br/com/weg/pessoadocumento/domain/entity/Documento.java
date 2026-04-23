package br.com.weg.pessoadocumento.domain.entity;


import br.com.weg.pessoadocumento.domain.entity.enums.Tipo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="documento")
public class Documento{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    private Tipo tipo;

    @OneToOne(mappedBy="documento")
    private Pessoa pessoa;

    public Documento(String numero, Tipo tipo){
        this.numero = numero;
        this.tipo = tipo;
    }

}