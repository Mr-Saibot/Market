package com.market.domain;

public class ProductoDTO {
private Integer idProducto;
private String nombre;
private Integer idCategoria;
private String nombreCategoria; // campo calculado, no existe en la tabla
private String codigoBarras;
private Double precioVentas;
private Integer cantidadStock;
private Boolean estado;
// Constructor vacio necesario para deserializacion JSON (peticiones POST/PUT)
public ProductoDTO() {}
// Constructor completo para construir el DTO desde el Service
public ProductoDTO(Integer idProducto, String nombre, Integer idCategoria,
String nombreCategoria, String codigoBarras,
Double precioVentas, Integer cantidadStock, Boolean estado) {
this.idProducto = idProducto;
this.nombre = nombre;
this.idCategoria = idCategoria;
this.nombreCategoria = nombreCategoria;
this.codigoBarras = codigoBarras;
this.precioVentas = precioVentas;
this.cantidadStock = cantidadStock;
this.estado = estado;
}
public Integer getIdProducto() { return idProducto; }
public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }
public String getNombre() { return nombre; }
public void setNombre(String nombre) { this.nombre = nombre; }
public Integer getIdCategoria() { return idCategoria; }
public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }
public String getNombreCategoria() { return nombreCategoria; }
public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }
public String getCodigoBarras() { return codigoBarras; }
public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }
public Double getPrecioVentas() { return precioVentas; }
public void setPrecioVentas(Double precioVentas) { this.precioVentas = precioVentas; }
public Integer getCantidadStock() { return cantidadStock; }
public void setCantidadStock(Integer cantidadStock) { this.cantidadStock = cantidadStock; }
public Boolean getEstado() { return estado; }
public void setEstado(Boolean estado) { this.estado = estado; }
}
