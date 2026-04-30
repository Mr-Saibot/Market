package com.snpp.market.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.market.crud.ClienteCrudRepository;
import com.market.entity.Cliente;
@Repository
public class ClienteRepository {
private final ClienteCrudRepository clienteCrudRepository;
public ClienteRepository(ClienteCrudRepository clienteCrudRepository) {
this.clienteCrudRepository = clienteCrudRepository;
}
public List<Cliente> getAll() {
return (List<Cliente>) clienteCrudRepository.findAll();
}
public Optional<Cliente> getCliente(String id) {
return clienteCrudRepository.findById(id);
}
public List<Cliente> buscarPorNombre(String texto) {
// Pasa el mismo texto para nombre y apellidos
return clienteCrudRepository.findByNombreContainingOrApellidosContaining(texto, texto);
}
public Optional<Cliente> getByCorreo(String correo) {
return clienteCrudRepository.findByCorreoElectronico(correo);
}
public boolean existeCorreo(String correo) {
return clienteCrudRepository.existsByCorreoElectronico(correo);
}
public Cliente save(Cliente cliente) {
return clienteCrudRepository.save(cliente);
}
public boolean delete(String idCliente) {
if (clienteCrudRepository.existsById(idCliente)) {
clienteCrudRepository.deleteById(idCliente);
return true;
}
return false;
}
}

