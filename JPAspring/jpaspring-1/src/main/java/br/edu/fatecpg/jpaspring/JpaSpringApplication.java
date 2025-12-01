package br.edu.fatecpg.jpaspring;

import br.edu.fatecpg.jpaspring.model.Aluno;
import br.edu.fatecpg.jpaspring.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class JpaSpringApplication implements CommandLineRunner {
    @Autowired
    private AlunoRepository repository;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("rodou");
        Aluno ale = new Aluno("Alessandro","123.456.789.10", "ale@gmail.com");
        repository.save(ale);

        List<Aluno> alunos = repository.findAll();
        alunos.forEach(System.out::println);
    }

    public static void main(String[] args) {
		SpringApplication.run(JpaSpringApplication.class, args);
	}

}
