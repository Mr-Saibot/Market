package com.market.crud;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.market.entity.Compra;
@Repository
public interface CompraCrudRepository extends CrudRepository<Compra, Integer> {
// Todas las compras de un cliente especifico
List<Compra> findByIdCliente(String idCliente);
// Compras en un rango de fechas (para reportes)
// SQL: WHERE fecha BETWEEN ? AND ?
List<Compra> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);
// Compras por estado (Pendiente, Completada, Cancelada)
List<Compra> findByEstado(String estado);
// Compras de un cliente con un estado especifico
List<Compra> findByIdClienteAndEstado(String idCliente, String estado);
// Compras por medio de pago (efectivo, tarjeta, transferencia)
List<Compra> findByMedioPago(String medioPago);
//Compras de un cliente ordenadas por fecha descendente (mas recientes primero)
List<Compra> findByIdClienteOrderByFechaDesc(String idCliente);
}