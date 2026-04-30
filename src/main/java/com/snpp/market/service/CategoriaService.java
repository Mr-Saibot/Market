package com.snpp.market.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.market.entity.Categoria;
import com.snpp.market.repository.CategoriaRepository;
@Service
public class CategoriaService {
private final CategoriaRepository categoriaRepository;
public CategoriaService(CategoriaRepository categoriaRepository) {
this.categoriaRepository = categoriaRepository;
}
// Retorna todas las categorias (en este caso la entidad es simple, no necesita DTO)
public List<Categoria> getAll() {
return categoriaRepository.getAll();
}
// Solo las categorias activas
public List<Categoria> getActivas() {
return categoriaRepository.getActivas();
}
// Retorna Optional: el Controller decide el codigo HTTP segun presencia/ausencia
public Optional<Categoria> getCategoria(int idCategoria) {
return categoriaRepository.getCategoria(idCategoria);
}
public List<Categoria> buscar(String texto) {
return categoriaRepository.buscarPorDescripcion(texto);
}
// Guarda nueva categoria; valida que la descripcion no este duplicada
public Optional<Categoria> save(Categoria categoria) {
if (categoriaRepository.getAll().stream()
.noneMatch(c -> c.getDescripcion()
.equalsIgnoreCase(categoria.getDescripcion()))) {
return Optional.of(categoriaRepository.save(categoria));
}
return Optional.empty(); // descripcion duplicada → Controller retorna 409 Conflict
}
//Actualiza categoria existente
public Optional<Categoria> update(int idCategoria, Categoria categoria) {
Optional<Categoria> existente = categoriaRepository.getCategoria(idCategoria);
if (existente.isPresent()) {
categoria.setIdCategoria(idCategoria);
return Optional.of(categoriaRepository.save(categoria));
}
return Optional.empty();
}
//Elimina; retorna true si existia
public boolean delete(int idCategoria) {
return categoriaRepository.delete(idCategoria);
}
}
