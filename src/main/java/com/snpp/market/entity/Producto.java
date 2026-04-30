package com.snpp.market.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_producto")
private Integer idProducto;
// Campo simple: nombre del producto
private String nombre;
// Relacion N:1 con Categoria almacenada como Integer (no carga objeto completo)
// Si se necesita el objeto Categoria completo, se maneja en el Service/DTO
@Column(name = "id_categoria")
private Integer idCategoria;
// @Column: mapea el campo Java (camelCase) a la columna SQL (snake_case)
@Column(name = "codigo_barras")
private String codigoBarras;
@Column(name = "precio_ventas")
private Double precioVentas;
@Column(name = "cantidad_stock")
private Integer cantidadStock;
// Estado activo/inactivo del producto en el sistema
private Boolean estado;
public Integer getIdProducto() { return idProducto; }
public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }
public String getNombre() { return nombre; }
public void setNombre(String nombre) { this.nombre = nombre; }
public Integer getIdCategoria() { return idCategoria; }
public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }
public String getCodigoBarras() { return codigoBarras; }
public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }
public Double getPrecioVentas() { return precioVentas; }
public void setPrecioVentas(Double precioVentas) { this.precioVentas = precioVentas; }
public Integer getCantidadStock() { return cantidadStock; }
public void setCantidadStock(Integer cantidadStock) { this.cantidadStock = cantidadStock; }
public Boolean getEstado() { return estado; }
public void setEstado(Boolean estado) { this.estado = estado; }
}