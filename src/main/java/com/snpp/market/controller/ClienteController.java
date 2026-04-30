package com.snpp.market.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.market.domain.ClienteDTO;
import com.snpp.market.service.ClienteService;
@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {
private final ClienteService clienteService;
public ClienteController(ClienteService clienteService) {
this.clienteService = clienteService;
}
@GetMapping
public ResponseEntity<List<ClienteDTO>> getAll() {
return ResponseEntity.ok(clienteService.getAll());
}
// El ID del cliente es String (cedula)
@GetMapping("/{id}")
public ResponseEntity<ClienteDTO> getById(@PathVariable String id) {
return clienteService.getCliente(id)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
// GET /api/v1/clientes/buscar?texto=Juan
@GetMapping("/buscar")
public ResponseEntity<List<ClienteDTO>> buscar(@RequestParam String texto) {
return ResponseEntity.ok(clienteService.buscarPorNombre(texto));
}
// POST: body { "id":"123456","nombre":"Juan","apellidos":"Perez",
// "celular":0981234567,"direccion":"Calle 1","correoElectronico":"j@m.com" }
@PostMapping
public ResponseEntity<ClienteDTO> save(@RequestBody ClienteDTO dto) {
return clienteService.save(dto)
.map(c -> new ResponseEntity<>(c, HttpStatus.CREATED))
.orElse(new ResponseEntity<>(HttpStatus.CONFLICT)); // correo duplicado
}
@PutMapping("/{id}")
public ResponseEntity<ClienteDTO> update(
@PathVariable String id, @RequestBody ClienteDTO dto) {
return clienteService.update(id, dto)
.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable String id) {
	return clienteService.delete(id)
			? new ResponseEntity<>(HttpStatus.OK)
			: new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
			}
