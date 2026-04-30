package com.snpp.market.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.market.domain.CompraDTO;
import com.snpp.market.service.CompraService;
@RestController
@RequestMapping("/api/v1/compras")
public class CompraController {
private final CompraService compraService;
public CompraController(CompraService compraService) {
this.compraService = compraService;
}
@GetMapping
public ResponseEntity<List<CompraDTO>> getAll() {
return ResponseEntity.ok(compraService.getAll());
}
@GetMapping("/{id}")
public ResponseEntity<CompraDTO> getById(@PathVariable int id) {
return compraService.getCompra(id)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
// GET /api/v1/compras/cliente/{idCliente} → compras de un cliente
@GetMapping("/cliente/{idCliente}")
public ResponseEntity<List<CompraDTO>> getByCliente(
@PathVariable String idCliente) {
return ResponseEntity.ok(compraService.getByCliente(idCliente));
}
//GET /api/v1/compras/fechas?inicio=2024-01-01&fin=2024-12-31
@GetMapping("/fechas")
public ResponseEntity<List<CompraDTO>> getByFechas(
@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
return ResponseEntity.ok(compraService.getByFechas(inicio, fin));
}
//POST: body { "idCliente":"123456","fecha":"2024-06-15",
//"medioPago":"Efectivo","comentario":"","estado":"Pendiente" }
@PostMapping
public ResponseEntity<CompraDTO> save(@RequestBody CompraDTO dto) {
return compraService.save(dto)
.map(c -> new ResponseEntity<>(c, HttpStatus.CREATED))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); // cliente no existe
}
@PutMapping("/{id}")
public ResponseEntity<CompraDTO> update(
@PathVariable int id, @RequestBody CompraDTO dto) {
return compraService.update(id, dto)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable int id) {
return compraService.delete(id)
? new ResponseEntity<>(HttpStatus.OK)
: new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
}