package com.market.crud;

import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.market.entity.Cliente;
@Repository
public interface ClienteCrudRepository extends CrudRepository<Cliente, String> {
// Buscar cliente por correo (para validar duplicados)
Optional<Cliente> findByCorreoElectronico(String correoElectronico);
// Buscar por nombre O apellidos (para barra de busqueda)
// SQL: WHERE nombre LIKE '%n%' OR apellidos LIKE '%a%'
List<Cliente> findByNombreContainingOrApellidosContaining(
String nombre, String apellidos);
// Clientes de una direccion especifica
List<Cliente> findByDireccionContainingIgnoreCase(String direccion);
// Verificar si ya existe un cliente con ese correo
boolean existsByCorreoElectronico(String correoElectronico);
}
