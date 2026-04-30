package com.snpp.market.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.market.crud.CompraCrudRepository;
import com.market.entity.Compra;
@Repository
public class CompraRepository {
private final CompraCrudRepository compraCrudRepository;
public CompraRepository(CompraCrudRepository compraCrudRepository) {
this.compraCrudRepository = compraCrudRepository;
}
public List<Compra> getAll() {
return (List<Compra>) compraCrudRepository.findAll();
}
public Optional<Compra> getCompra(int idCompra) {
return compraCrudRepository.findById(idCompra);
}
public List<Compra> getByCliente(String idCliente) {
return compraCrudRepository.findByIdClienteOrderByFechaDesc(idCliente);
}
public List<Compra> getByFechas(LocalDate inicio, LocalDate fin) {
return compraCrudRepository.findByFechaBetween(inicio, fin);
}
public List<Compra> getByEstado(String estado) {
return compraCrudRepository.findByEstado(estado);
}
public Compra save(Compra compra) {
return compraCrudRepository.save(compra);
}
public boolean delete(int idCompra) {
if (compraCrudRepository.existsById(idCompra)) {
compraCrudRepository.deleteById(idCompra);
return true;
}
return false;
}
}
