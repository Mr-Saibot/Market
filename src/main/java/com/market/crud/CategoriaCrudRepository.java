package com.market.crud;

import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.market.entity.Categoria;
@Repository
public interface CategoriaCrudRepository extends CrudRepository<Categoria, Integer> {
// Query Method: buscar categorias por estado (activo/inactivo)
List<Categoria> findByEstado(boolean estado);
// Query Method: buscar categorias cuya descripcion contenga el texto
// SQL generado: SELECT * FROM categorias WHERE descripcion LIKE '%texto%'
List<Categoria> findByDescripcionContainingIgnoreCase(String texto);
// Query Method: categorias activas ordenadas alfabeticamente
List<Categoria> findByEstadoOrderByDescripcionAsc(boolean estado);
//Query Method: verificar si ya existe una categoria con esa descripcion
boolean existsByDescripcionIgnoreCase(String descripcion);
}
