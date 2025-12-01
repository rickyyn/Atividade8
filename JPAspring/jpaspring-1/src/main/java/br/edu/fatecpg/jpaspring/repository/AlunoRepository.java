package br.edu.fatecpg.jpaspring.repository;
import br.edu.fatecpg.jpaspring.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
