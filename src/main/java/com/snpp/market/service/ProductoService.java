package com.snpp.market.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.market.domain.Mapper;
import com.market.domain.ProductoDTO;
import com.market.entity.Categoria;
import com.market.entity.Producto;
import com.snpp.market.repository.CategoriaRepository;
import com.snpp.market.repository.ProductoRepository;
@Service
public class ProductoService {
private final ProductoRepository productoRepository;
private final CategoriaRepository categoriaRepository;
// Se inyectan DOS repositories (patron orquestacion)
public ProductoService(ProductoRepository productoRepository,
CategoriaRepository categoriaRepository) {
this.productoRepository = productoRepository;
this.categoriaRepository = categoriaRepository;
}
// Retorna lista de ProductoDTO con el nombre de categoria incluido
public List<ProductoDTO> getAll() {
return productoRepository.getAll().stream()
.map(p -> {
// Para cada producto, busca el nombre de su categoria
String nomCat = categoriaRepository
.getCategoria(p.getIdCategoria())
.map(Categoria::getDescripcion)
.orElse("Sin categoria");
return Mapper.toProductoDTO(p, nomCat);
})
.collect(Collectors.toList());
}
public Optional<ProductoDTO> getProducto(int idProducto) {
return productoRepository.getProducto(idProducto).map(p -> {
String nomCat = categoriaRepository
.getCategoria(p.getIdCategoria())
.map(Categoria::getDescripcion)
.orElse("Sin categoria");
return Mapper.toProductoDTO(p, nomCat);
});
}
public List<ProductoDTO> getByCategoria(int idCategoria) {
String nomCat = categoriaRepository.getCategoria(idCategoria)
.map(Categoria::getDescripcion).orElse("Sin categoria");
return productoRepository.getByCategoria(idCategoria).stream()
.map(p -> Mapper.toProductoDTO(p, nomCat))
.collect(Collectors.toList());
}
public Optional<List<ProductoDTO>> getEscasos(int cantidad) {
return productoRepository.getEscasos(cantidad).map(lista ->
lista.stream().map(p -> {
String nomCat = categoriaRepository
.getCategoria(p.getIdCategoria())
.map(Categoria::getDescripcion).orElse("");
return Mapper.toProductoDTO(p, nomCat);
}).collect(Collectors.toList())
);
}
public List<ProductoDTO> buscarPorNombre(String nombre) {
return productoRepository.buscarPorNombre(nombre).stream()
.map(p -> {
String nomCat = categoriaRepository
.getCategoria(p.getIdCategoria())
.map(Categoria::getDescripcion).orElse("");
return Mapper.toProductoDTO(p, nomCat);
}).collect(Collectors.toList());
}
//Guarda desde DTO; valida codigo de barras unico
public Optional<ProductoDTO> save(ProductoDTO dto) {
if (productoRepository.getByCodigoBarras(dto.getCodigoBarras()).isPresent()) {
return Optional.empty(); // codigo de barras duplicado
}
Producto guardado = productoRepository.save(Mapper.toProducto(dto));
String nomCat = categoriaRepository.getCategoria(guardado.getIdCategoria())
.map(Categoria::getDescripcion).orElse("");
return Optional.of(Mapper.toProductoDTO(guardado, nomCat));
}
//Actualiza producto existente
public Optional<ProductoDTO> update(int idProducto, ProductoDTO dto) {
if (!productoRepository.getProducto(idProducto).isPresent()) {
return Optional.empty();
}
dto.setIdProducto(idProducto);
Producto actualizado = productoRepository.save(Mapper.toProducto(dto));
String nomCat = categoriaRepository.getCategoria(actualizado.getIdCategoria())
.map(Categoria::getDescripcion).orElse("");
return Optional.of(Mapper.toProductoDTO(actualizado, nomCat));
// Retorna Optional<ProductoDTO>
}
public boolean delete(int idProducto) {
return productoRepository.delete(idProducto);
}
}
