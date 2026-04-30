package com.market.domain;

import java.time.LocalDate;
//DTO de Compra: incluye nombreCliente para no exponer el objeto Cliente completo
public class CompraDTO {
private Integer idCompra;
private String idCliente;
private String nombreCliente; // campo calculado
private LocalDate fecha;
private String medioPago;
private String comentario;
private String estado;
public CompraDTO() {}
public Integer getIdCompra() { return idCompra; }
public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }
public String getIdCliente() { return idCliente; }
public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
public String getNombreCliente() { return nombreCliente; }
public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
public LocalDate getFecha() { return fecha; }
public void setFecha(LocalDate fecha) { this.fecha = fecha; }
public String getMedioPago() { return medioPago; }
public void setMedioPago(String medioPago) { this.medioPago = medioPago; }
public String getComentario() { return comentario; }
public void setComentario(String comentario) { this.comentario = comentario; }
public String getEstado() { return estado; }
public void setEstado(String estado) { this.estado = estado; }
}

