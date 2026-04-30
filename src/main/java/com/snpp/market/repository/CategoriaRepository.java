package com.snpp.market.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.market.crud.CategoriaCrudRepository;
import com.market.entity.Categoria;
@Repository
public class CategoriaRepository {
private final CategoriaCrudRepository categoriaCrudRepository;
// Inyeccion de dependencias por constructor (mejor practica vs @Autowired en campo)
public CategoriaRepository(CategoriaCrudRepository categoriaCrudRepository) {
this.categoriaCrudRepository = categoriaCrudRepository;
}
// Retorna todas las categorias
public List<Categoria> getAll() {
return (List<Categoria>) categoriaCrudRepository.findAll();
}
// Retorna las categorias activas ordenadas alfabeticamente
public List<Categoria> getActivas() {
return categoriaCrudRepository.findByEstadoOrderByDescripcionAsc(true);
}
// Busca por ID; retorna Optional para manejo seguro de null
public Optional<Categoria> getCategoria(int idCategoria) {
return categoriaCrudRepository.findById(idCategoria);
}
// Busca categorias cuya descripcion contenga el texto
public List<Categoria> buscarPorDescripcion(String texto) {
return categoriaCrudRepository.findByDescripcionContainingIgnoreCase(texto);
}
// Guarda o actualiza (si idCategoria != null, actualiza; si es null, inserta)
public Categoria save(Categoria categoria) {
return categoriaCrudRepository.save(categoria);
}
// Elimina por ID
public boolean delete(int idCategoria) {
if (categoriaCrudRepository.existsById(idCategoria)) {
categoriaCrudRepository.deleteById(idCategoria);
return true;
}
return false;
}
}