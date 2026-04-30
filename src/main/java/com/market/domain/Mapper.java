package com.market.domain;

import com.market.entity.Categoria;
import com.market.entity.Cliente;
import com.market.entity.Compra;
import com.market.entity.Producto;
// Clase utilitaria con metodos estaticos para convertir Entidad <-> DTO
// No tiene anotaciones de Spring porque no es un bean: es una clase de conversion pura
public class Mapper {
// ■■■ Producto ■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■
// Entidad → DTO (para retornar al cliente de la API)
public static ProductoDTO toProductoDTO(Producto p, String nombreCategoria) {
return new ProductoDTO(
p.getIdProducto(), p.getNombre(), p.getIdCategoria(),
nombreCategoria, p.getCodigoBarras(),
p.getPrecioVentas(), p.getCantidadStock(), p.getEstado()
);
}
// DTO → Entidad (para guardar en la BD desde un POST/PUT)
public static Producto toProducto(ProductoDTO dto) {
Producto p = new Producto();
if (dto.getIdProducto() != null) p.setIdProducto(dto.getIdProducto());
p.setNombre(dto.getNombre());
p.setIdCategoria(dto.getIdCategoria());
p.setCodigoBarras(dto.getCodigoBarras());
p.setPrecioVentas(dto.getPrecioVentas());
p.setCantidadStock(dto.getCantidadStock());
p.setEstado(dto.getEstado() != null ? dto.getEstado() : true);
return p;
}
// ■■■ Cliente ■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■
public static ClienteDTO toClienteDTO(Cliente c) {
ClienteDTO dto = new ClienteDTO();
dto.setId(c.getId());
dto.setNombre(c.getNombre());
dto.setApellidos(c.getApellidos());
dto.setCelular(c.getCelular());
dto.setDireccion(c.getDireccion());
dto.setCorreoElectronico(c.getCorreoElectronico());
return dto;
}
public static Cliente toCliente(ClienteDTO dto) {
Cliente c = new Cliente();
c.setId(dto.getId());
c.setNombre(dto.getNombre());
c.setApellidos(dto.getApellidos());
c.setCelular(dto.getCelular());
c.setDireccion(dto.getDireccion());
c.setCorreoElectronico(dto.getCorreoElectronico());
return c;
}
//■■■ Compra ■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■
public static CompraDTO toCompraDTO(Compra comp, String nombreCliente) {
CompraDTO dto = new CompraDTO();
dto.setIdCompra(comp.getIdCompra());
dto.setIdCliente(comp.getIdCliente());
dto.setNombreCliente(nombreCliente);
dto.setFecha(comp.getFecha());
dto.setMedioPago(comp.getMedioPago());
dto.setComentario(comp.getComentario());
dto.setEstado(comp.getEstado());
return dto;
}
public static Compra toCompra(CompraDTO dto) {
Compra c = new Compra();
if (dto.getIdCompra() != null) c.setIdCompra(dto.getIdCompra());
c.setIdCliente(dto.getIdCliente());
c.setFecha(dto.getFecha());
c.setMedioPago(dto.getMedioPago());
c.setComentario(dto.getComentario());
c.setEstado(dto.getEstado() != null ? dto.getEstado() : "Pendiente");
return c;
}
}
