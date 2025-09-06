package avaliacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Cadastro {
    public static void main(String[] args) {
        Paciente paciente = new Paciente();
        paciente.setId(UUID.randomUUID());
        paciente.setNome("Marivaldo");
        paciente.setCpf("123.456.789-89");
        paciente.setPlanoSaude("Hapvida");
        

        Medico medico = new Medico();
        medico.setId(UUID.randomUUID());
        medico.setNome("Dráuzio Varela");
        medico.setCrm("123456-SP");
        medico.setCpf("987.654.321-98");
        medico.setEspecialidade("Clinico Geral");
        
        Receita receita1 = new Receita();
        receita1.setId(UUID.randomUUID());
        receita1.setDescricao("Pondera XR 12,5 mg");
        
        Receita receita2 = new Receita();
        receita2.setId(UUID.randomUUID());
        receita2.setDescricao("Nimesulida 2,5 mg");

        Receita receita3 = new Receita();
        receita3.setId(UUID.randomUUID());
        receita3.setDescricao("Carpidiem 10mg mg");
        Consulta consulta = new Consulta();
        consulta.setData(LocalDateTime.now());
        consulta.setId(UUID.randomUUID());
        consulta.setMedico(medico);
        consulta.setPaciente(paciente);
        consulta.setValor(new BigDecimal(150));
        consulta.setReceitas(List.of(receita1,receita2, receita3));

        

        System.out.println("======== Consulta =========");
        System.out.println("ID: "+ consulta.getId());
        System.out.println("PACIENTE: "+ consulta.getPaciente().getNome());
        System.out.println("CPF PACIENTE: "+ consulta.getPaciente().getCpf());
        System.out.println("PLANO PACIENTE: "+ consulta.getPaciente().getPlanoSaude());
        System.out.println("MEDICO: "+ consulta.getMedico().getNome());
        System.out.println("CPF MEDICO : "+ consulta.getMedico().getCpf());
        System.out.println("CRM MEDICO : "+ consulta.getMedico().getCrm());
        System.out.println("ESPECIALIDADE MEDICO : "+ consulta.getMedico().getEspecialidade());
        System.out.println("DATA: "+ consulta.getData());
        System.out.println("CONSULTA valor: "+ consulta.getValor());
        
        for(Receita r: consulta.getReceitas()){
            System.out.println("ID: " + r.getId());
            System.out.println("Descrição: " + r.getDescricao());
           
        }


        















        




    }
}
