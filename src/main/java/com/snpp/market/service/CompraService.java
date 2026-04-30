package com.snpp.market.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.market.domain.CompraDTO;
import com.market.domain.Mapper;
import com.market.entity.Compra;
import com.snpp.market.repository.ClienteRepository;
import com.snpp.market.repository.CompraRepository;
@Service
public class CompraService {
private final CompraRepository compraRepository;
private final ClienteRepository clienteRepository;
public CompraService(CompraRepository compraRepository,
ClienteRepository clienteRepository) {
this.compraRepository = compraRepository;
this.clienteRepository = clienteRepository;
}
public List<CompraDTO> getAll() {
return compraRepository.getAll().stream()
.map(c -> {
String nomCli = clienteRepository.getCliente(c.getIdCliente())
.map(cli -> cli.getNombre() + " " + cli.getApellidos())
.orElse("Cliente no encontrado");
return Mapper.toCompraDTO(c, nomCli);
}).collect(Collectors.toList());
}
public Optional<CompraDTO> getCompra(int idCompra) {
return compraRepository.getCompra(idCompra).map(c -> {
String nomCli = clienteRepository.getCliente(c.getIdCliente())
.map(cli -> cli.getNombre() + " " + cli.getApellidos()).orElse("");
return Mapper.toCompraDTO(c, nomCli);
});
}
public List<CompraDTO> getByCliente(String idCliente) {
String nomCli = clienteRepository.getCliente(idCliente)
.map(c -> c.getNombre() + " " + c.getApellidos()).orElse("");
return compraRepository.getByCliente(idCliente).stream()
.map(c -> Mapper.toCompraDTO(c, nomCli))
.collect(Collectors.toList());
}
public List<CompraDTO> getByFechas(LocalDate inicio, LocalDate fin) {
return compraRepository.getByFechas(inicio, fin).stream()
.map(c -> {
String nomCli = clienteRepository.getCliente(c.getIdCliente())
.map(cli -> cli.getNombre() + " " + cli.getApellidos()).orElse("");
return Mapper.toCompraDTO(c, nomCli);
}).collect(Collectors.toList());
}
// Guarda una compra; valida que el cliente exista
public Optional<CompraDTO> save(CompraDTO dto) {
if (!clienteRepository.getCliente(dto.getIdCliente()).isPresent()) {
return Optional.empty(); // cliente no encontrado → 404
}
Compra guardada = compraRepository.save(Mapper.toCompra(dto));
String nomCli = clienteRepository.getCliente(guardada.getIdCliente())
.map(c -> c.getNombre() + " " + c.getApellidos()).orElse("");
return Optional.of(Mapper.toCompraDTO(guardada, nomCli));
}
public Optional<CompraDTO> update(int idCompra, CompraDTO dto) {
if (!compraRepository.getCompra(idCompra).isPresent()) {
return Optional.empty();
}
dto.setIdCompra(idCompra);
Compra actualizada = compraRepository.save(Mapper.toCompra(dto));
String nomCli = clienteRepository.getCliente(actualizada.getIdCliente())
.map(c -> c.getNombre() + " " + c.getApellidos()).orElse("");
return Optional.of(Mapper.toCompraDTO(actualizada, nomCli));
}
public boolean delete(int idCompra) {
return compraRepository.delete(idCompra);
}
}