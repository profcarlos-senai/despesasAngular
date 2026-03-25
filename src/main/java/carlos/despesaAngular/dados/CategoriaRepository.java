package carlos.despesaAngular.dados;

import carlos.despesaAngular.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    public Boolean existsByNome(String nome);
}
