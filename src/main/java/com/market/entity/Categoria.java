package com.market.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// @Entity: indica a JPA que esta clase es una entidad (tabla en la BD)
// @Table(name="categorias"): nombre exacto de la tabla en MySQL
@Entity
@Table(name = "categorias")
public class Categoria {
// @Id: clave primaria de la tabla
// @GeneratedValue(IDENTITY): auto-incremento gestionado por MySQL
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_categoria")
private String  descripcion;
private Integer idCategoria;
// Columna simple: el nombre del campo se mapea al nombre de la columna
//Boolean: tipo boolean en Java mapea a tinyint(1) en MySQL
private Boolean estado;
public Integer getIdCategoria() { return idCategoria; }
public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }
public String getDescripcion() { return descripcion; }
public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
public Boolean getEstado() { return estado; }
public void setEstado(Boolean estado) { this.estado = estado; }
}
