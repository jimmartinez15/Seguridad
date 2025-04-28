package com.formulario.consultaParametrizada;

import com.formulario.consultaParametrizada.Usuario;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
    @Query("SELECT u FROM Usuario u WHERE u.id = :id")
    Usuario findUsuarioByIdParametrizado(@Param("id") Long id);
}