package avaliacao;

import java.util.UUID;

public class Receita {
    private UUID id;
    private String descricao;
    
        
    
    public Receita(UUID id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public Receita() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    
}
