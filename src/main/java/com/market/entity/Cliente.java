package com.market.entity;



import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class Cliente {
// Clave primaria de tipo String (ej: cedula de identidad "1234567")
// No usa @GeneratedValue porque el ID lo asigna el usuario
@Id
private String id;
private String nombre;
private String apellidos;
private Long celular;
private String direccion;
// @Column: la columna en BD se llama "correo_electronico"
@Column(name = "correo_electronico")
private String correoElectronico;
// @OneToMany: un Cliente tiene MUCHAS Compras (relacion 1:N)
// mappedBy="cliente": la FK esta en la entidad Compra, campo "cliente"
// Este campo NO genera columna en la tabla clientes; es solo una referencia
@OneToMany(mappedBy = "cliente")
private List<Compra> compras;
public String getId() { return id; }
public void setId(String id) { this.id = id; }
public String getNombre() { return nombre; }
public void setNombre(String nombre) { this.nombre = nombre; }
public String getApellidos() { return apellidos; }
public void setApellidos(String apellidos) { this.apellidos = apellidos; }
public Long getCelular() { return celular; }
public void setCelular(Long celular) { this.celular = celular; }
public String getDireccion() { return direccion; }
public void setDireccion(String direccion) { this.direccion = direccion; }
public String getCorreoElectronico() { return correoElectronico; }
public void setCorreoElectronico(String c) { this.correoElectronico = c; }
public List<Compra> getCompras() { return compras; }
public void setCompras(List<Compra> compras) { this.compras = compras; }
}
