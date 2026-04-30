package com.snpp.market.controller;

import java.util.List;
//import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.market.domain.ProductoDTO;
import com.snpp.market.service.ProductoService;
@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {
private final ProductoService productoService;
public ProductoController(ProductoService productoService) {
this.productoService = productoService;
}
@GetMapping
public ResponseEntity<List<ProductoDTO>> getAll() {
return ResponseEntity.ok(productoService.getAll());
}
@GetMapping("/{id}")
public ResponseEntity<ProductoDTO> getById(@PathVariable int id) {
return productoService.getProducto(id)
.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
// GET /api/v1/productos/categoria/{idCategoria}
@GetMapping("/categoria/{idCategoria}")
public ResponseEntity<List<ProductoDTO>> getByCategoria(
@PathVariable int idCategoria) {
return ResponseEntity.ok(productoService.getByCategoria(idCategoria));
}
// GET /api/v1/productos/escasos/{cantidad} → stock < cantidad y activos
@GetMapping("/escasos/{cantidad}")
public ResponseEntity<List<ProductoDTO>> getEscasos(@PathVariable int cantidad) {
return productoService.getEscasos(cantidad)
.map(lista -> new ResponseEntity<>(lista, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NO_CONTENT));
}
//GET /api/v1/productos/buscar?nombre=camisa
@GetMapping("/buscar")
public ResponseEntity<List<ProductoDTO>> buscar(@RequestParam String nombre) {
return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
}
//POST: body JSON con ProductoDTO (sin idProducto para nuevo)
@PostMapping
public ResponseEntity<ProductoDTO> save(@RequestBody ProductoDTO dto) {
return productoService.save(dto)
		.map(p -> new ResponseEntity<>(p, HttpStatus.CREATED))
		.orElse(new ResponseEntity<>(HttpStatus.CONFLICT)); // codigo barras duplicado
		}
		// PUT /api/v1/productos/{id}
		@PutMapping("/{id}")
		public ResponseEntity<ProductoDTO> update(
		@PathVariable int id, @RequestBody ProductoDTO dto) {
		return productoService.update(id, dto)
		.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
		.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
		}
		@DeleteMapping("/{id}")
		public ResponseEntity<Void> delete(@PathVariable int id) {
		return productoService.delete(id)
		? new ResponseEntity<>(HttpStatus.OK)
		: new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		}
