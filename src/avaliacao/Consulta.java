package avaliacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Consulta {
    private UUID id;
    private LocalDateTime data;
    private BigDecimal valor;
    private Medico medico;
    private Paciente paciente;
    private List <Receita> receitas;
    
    public Consulta(UUID id, LocalDateTime data, BigDecimal valor, Medico medico, Paciente paciente,
            List<Receita> receitas) {
        this.id = id;
        this.data = data;
        this.valor = valor;
        this.medico = medico;
        this.paciente = paciente;
        this.receitas = receitas;
    }
    public Consulta() {
    }
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public LocalDateTime getData() {
        return data;
    }
    public void setData(LocalDateTime data) {
        this.data = data;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    public Medico getMedico() {
        return medico;
    }
    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    public Paciente getPaciente() {
        return paciente;
    }
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
    public List<Receita> getReceitas() {
        return receitas;
    }
    public void setReceitas(List<Receita> receitas) {
        this.receitas = receitas;
    }
    
    
    
}
