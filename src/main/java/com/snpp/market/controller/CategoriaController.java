package com.snpp.market.controller;

import java.util.List;
//import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.market.entity.Categoria;
import com.snpp.market.service.CategoriaService;
@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {
private final CategoriaService categoriaService;
public CategoriaController(CategoriaService categoriaService) {
this.categoriaService = categoriaService;
}
// GET /api/v1/categorias → lista de todas las categorias
@GetMapping
public ResponseEntity<List<Categoria>> getAll() {
return ResponseEntity.ok(categoriaService.getAll());
}
// GET /api/v1/categorias/activas → solo las activas
@GetMapping("/activas")
public ResponseEntity<List<Categoria>> getActivas() {
return ResponseEntity.ok(categoriaService.getActivas());
}
//GET /api/v1/categorias/{id} → una categoria por ID
@GetMapping("/{id}")
public ResponseEntity<Categoria> getById(@PathVariable int id) {
return categoriaService.getCategoria(id)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
//GET /api/v1/categorias/buscar?texto=electr → busqueda por descripcion
@GetMapping("/buscar")
public ResponseEntity<List<Categoria>> buscar(@RequestParam String texto) {
return ResponseEntity.ok(categoriaService.buscar(texto));
}
//POST /api/v1/categorias → crear nueva categoria
//Body JSON: { "descripcion": "Electronica", "estado": true }
@PostMapping
public ResponseEntity<Categoria> save(@RequestBody Categoria categoria) {
return categoriaService.save(categoria)
.map(c -> new ResponseEntity<>(c, HttpStatus.CREATED))
.orElse(new ResponseEntity<>(HttpStatus.CONFLICT)); // 409: descripcion duplicada
}
//PUT /api/v1/categorias/{id} → actualizar categoria
@PutMapping("/{id}")
public ResponseEntity<Categoria> update(
@PathVariable int id, @RequestBody Categoria categoria) {
return categoriaService.update(id, categoria)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
//DELETE /api/v1/categorias/{id} → eliminar categoria
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
return categoriaService.delete(id)
? new ResponseEntity<>(HttpStatus.OK)
: new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
}