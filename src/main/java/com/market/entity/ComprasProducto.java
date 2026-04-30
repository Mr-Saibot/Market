package com.market.entity;
import com.snpp.market.entity.Producto;

import jakarta.persistence.*;
// Tabla intermedia modelada como entidad (patron recomendado para ManyToMany con atributos)
// Representa el detalle de una compra: que producto, cuanto y por cuanto total
@Entity
@Table(name = "compras_productos")
public class ComprasProducto {
// @EmbeddedId: clave primaria compuesta (id_compra + id_producto)
@EmbeddedId
private ComprasProductoPK id;
private Integer cantidad;
private Double total;
private Boolean estado;
// @ManyToOne: MUCHOS detalles pertenecen a UNA Compra (N:1)
@ManyToOne
@JoinColumn(name = "id_compra", insertable = false, updatable = false)
private Compra compra;
// @ManyToOne: MUCHOS detalles pueden tener UN mismo Producto (N:1)
@ManyToOne
@JoinColumn(name = "id_producto", insertable = false, updatable = false)
private Producto producto;
public ComprasProductoPK getId() { return id; }
public void setId(ComprasProductoPK id) { this.id = id; }
public Integer getCantidad() { return cantidad; }
public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
public Double getTotal() { return total; }
public void setTotal(Double total) { this.total = total; }
public Boolean getEstado() { return estado; }
public void setEstado(Boolean estado) { this.estado = estado; }
public Compra getCompra() { return compra; }
public void setCompra(Compra compra) { this.compra = compra; }
public Producto getProducto() { return producto; }
public void setProducto(Producto producto) { this.producto = producto; }
}

