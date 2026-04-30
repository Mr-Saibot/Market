
package com.market.entity;
import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
// @Embeddable: esta clase sera "incrustada" como clave primaria compuesta
// Implementa Serializable: requisito de JPA para claves compuestas
@Embeddable
public class ComprasProductoPK implements Serializable {
@Column(name = "id_compra")
private Integer idCompra;
@Column(name = "id_producto")
private Integer idProducto;
public Integer getIdCompra() { return idCompra; }
public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }
public Integer getIdProducto() { return idProducto; }
public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }
}