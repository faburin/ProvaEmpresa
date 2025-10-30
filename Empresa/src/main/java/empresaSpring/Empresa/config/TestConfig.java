package empresaSpring.Empresa.config;

import empresaSpring.Empresa.entities.Cargo;
import empresaSpring.Empresa.entities.Colaborador;
import empresaSpring.Empresa.entities.Setor;
import empresaSpring.Empresa.repositories.CargoRepository;
import empresaSpring.Empresa.repositories.ColaboradorRepository;
import empresaSpring.Empresa.repositories.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private SetorRepository setorRepository;


    public void run(String... args) throws Exception{

        Setor s1 = new Setor(null,"Comercial" );
        Setor s2 = new Setor(null,"Administrativo" );
        Setor s3 = new Setor(null,"Financeiro" );
        setorRepository.saveAll(Arrays.asList(s1,s2,s3));

        Cargo ca1 = new Cargo("Representante Comercial", "Vendedor externo", null, s1);
        Cargo ca2 = new Cargo("Gerente Geral", "Gerencia equipe de todos os setores", null, s2);
        Cargo ca3 = new Cargo("Gerente Financeiro", "Gerencia finanças da empresa", null, s3);
        cargoRepository.saveAll(Arrays.asList(ca1,ca2,ca3));

        Colaborador c1 = new Colaborador(null, "João Freitas", "235.541.486-58", LocalDate.parse("1987-01-26"), ca1);
        Colaborador c2 = new Colaborador(null, "Patrícia Almeida", "147.963.258-05", LocalDate.parse("1983-06-14"),ca2);
        Colaborador c3 = new Colaborador(null, "Suzane Gonçalves", "596.254.002-90", LocalDate.parse("1992-12-28"),ca3);
        colaboradorRepository.saveAll(Arrays.asList(c1,c2,c3));


    }

}
