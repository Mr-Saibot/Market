package com.snpp.market.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.market.crud.ProductoCrudRepository;
import com.market.entity.Producto;
@Repository
public class ProductoRepository {
private final ProductoCrudRepository productoCrudRepository;
public ProductoRepository(ProductoCrudRepository productoCrudRepository) {
this.productoCrudRepository = productoCrudRepository;
}
public List<Producto> getAll() {
return (List<Producto>) productoCrudRepository.findAll();
}
public Optional<Producto> getProducto(int idProducto) {
return productoCrudRepository.findById(idProducto);
}
public List<Producto> getByCategoria(int idCategoria) {
return productoCrudRepository.findByIdCategoriaOrderByNombreAsc(idCategoria);
}
// Productos con stock escaso: cantidad < parametro y estado activo
public Optional<List<Producto>> getEscasos(int cantidad) {
return productoCrudRepository.findByCantidadStockLessThanAndEstado(cantidad, true);
}
public Optional<Producto> getByCodigoBarras(String codigo) {
return productoCrudRepository.findByCodigoBarras(codigo);
}
public List<Producto> buscarPorNombre(String nombre) {
return productoCrudRepository.findByNombreContainingIgnoreCase(nombre);
}
public Producto save(Producto producto) {
return productoCrudRepository.save(producto);
}
public boolean delete(int idProducto) {
if (productoCrudRepository.existsById(idProducto)) {
productoCrudRepository.deleteById(idProducto);
return true;
}
return false;
}
}