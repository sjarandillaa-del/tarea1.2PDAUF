package tarea1._api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tarea1._api.model.Producto;
public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
