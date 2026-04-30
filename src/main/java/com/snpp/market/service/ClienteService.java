package com.snpp.market.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.market.domain.ClienteDTO;
import com.market.domain.Mapper;
import com.snpp.market.repository.ClienteRepository;
@Service
public class ClienteService {
private final ClienteRepository clienteRepository;
public ClienteService(ClienteRepository clienteRepository) {
this.clienteRepository = clienteRepository;
}
public List<ClienteDTO> getAll() {
return clienteRepository.getAll().stream()
.map(Mapper::toClienteDTO)
.collect(Collectors.toList());
}
public Optional<ClienteDTO> getCliente(String id) {
return clienteRepository.getCliente(id).map(Mapper::toClienteDTO);
}
public List<ClienteDTO> buscarPorNombre(String texto) {
return clienteRepository.buscarPorNombre(texto).stream()
.map(Mapper::toClienteDTO).collect(Collectors.toList());
}
// Guarda; valida que el correo no este ya registrado
public Optional<ClienteDTO> save(ClienteDTO dto) {
if (clienteRepository.existeCorreo(dto.getCorreoElectronico())) {
return Optional.empty(); // correo duplicado → 409 Conflict
}
return Optional.of(Mapper.toClienteDTO(
clienteRepository.save(Mapper.toCliente(dto))));
}
//Actualiza cliente existente
public Optional<ClienteDTO> update(String id, ClienteDTO dto) {
if (!clienteRepository.getCliente(id).isPresent()) {
return Optional.empty();
}
dto.setId(id);
return Optional.of(Mapper.toClienteDTO(
clienteRepository.save(Mapper.toCliente(dto))));
}
public boolean delete(String id) {
return clienteRepository.delete(id);
}
}