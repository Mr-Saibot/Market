package com.market.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "compras")
public class Compra {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_compra")
private Integer idCompra;
// Columna de FK: almacena el ID del cliente (String)
@Column(name = "id_cliente")
private String idCliente;
// LocalDate mapea a DATE en MySQL (sin hora)
private LocalDate fecha;
@Column(name = "medio_pago")
private String medioPago;
private String comentario;
private String estado;
// @ManyToOne: MUCHAS Compras pertenecen a UN Cliente (relacion N:1)
// @JoinColumn: la FK en esta tabla es "id_cliente"
// insertable=false, updatable=false: evita conflicto con el campo idCliente
// (el campo idCliente ya gestiona la FK; esta anotacion es solo para LEER el objeto)
@ManyToOne
@JoinColumn(name = "id_cliente", insertable = false, updatable = false)
private Cliente cliente;
// @OneToMany: una Compra tiene MUCHOS ComprasProducto (detalle de items)
@OneToMany(mappedBy = "compra")
private List<ComprasProducto> productos;
public Integer getIdCompra() { return idCompra; }
public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }
public String getIdCliente() { return idCliente; }
public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
public LocalDate getFecha() { return fecha; }
public void setFecha(LocalDate fecha) { this.fecha = fecha; }
public String getMedioPago() { return medioPago; }
public void setMedioPago(String medioPago) { this.medioPago = medioPago; }
public String getComentario() { return comentario; }
public void setComentario(String comentario) { this.comentario = comentario; }
public String getEstado() { return estado; }
public void setEstado(String estado) { this.estado = estado; }
public Cliente getCliente() { return cliente; }
public void setCliente(Cliente cliente) { this.cliente = cliente; }
public List<ComprasProducto> getProductos() { return productos; }
public void setProductos(List<ComprasProducto> productos) { this.productos = productos; }
}