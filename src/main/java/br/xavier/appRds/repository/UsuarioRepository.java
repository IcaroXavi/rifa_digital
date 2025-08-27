package br.xavier.appRds.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.xavier.appRds.model.Usuario;

public interface UsuarioRepository extends CrudRepository<Usuario, String> {

  Usuario findById(long id);

  @Query(value="select * from login_rds.Usuario where email = :email and senha = :senha", nativeQuery = true)
  public Usuario autenticar(String email, String senha);
}


