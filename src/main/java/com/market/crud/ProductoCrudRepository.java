package com.market.crud;

import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.market.entity.Producto;
@Repository
public interface ProductoCrudRepository extends CrudRepository<Producto, Integer> {
// Query Method: productos de una categoria ordenados por nombre
// SQL: SELECT * FROM productos WHERE id_categoria=? ORDER BY nombre ASC
List<Producto> findByIdCategoriaOrderByNombreAsc(int idCategoria);
// Query Method: productos con stock menor a un valor Y con estado dado
// Util para alertas de stock escaso
Optional<List<Producto>> findByCantidadStockLessThanAndEstado(
int cantidadStock, boolean estado);
// Query Method: buscar producto por codigo de barras (debe ser unico)
Optional<Producto> findByCodigoBarras(String codigoBarras);
// Query Method: productos cuyo precio sea mayor a un valor
List<Producto> findByPrecioVentasGreaterThan(double precio);
// Query Method: todos los productos activos
List<Producto> findByEstado(boolean estado);
// Query Method: buscar por nombre (busqueda parcial)
List<Producto> findByNombreContainingIgnoreCase(String nombre);
// Verificar existencia por codigo de barras
boolean existsByCodigoBarras(String codigoBarras);
}