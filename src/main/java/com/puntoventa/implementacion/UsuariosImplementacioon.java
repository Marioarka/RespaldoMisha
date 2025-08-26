package com.puntoventa.implementacion;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;

import org.springframework.stereotype.Repository;

import com.puntoventa.InterFac.IUsuarios;
import com.puntoventa.model.Usuario;

@Repository
public class UsuariosImplementacioon  implements IUsuarios{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

	@Override
	public int crearUsuario(String username, String password, boolean esAdministrador) {
		 SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
		            .withProcedureName("sp_CrearUsuarioSeguro");
		            
		        SqlParameterSource in = new MapSqlParameterSource()
		            .addValue("username", username)
		            .addValue("password", password)
		            .addValue("es_administrador", esAdministrador ? "1" : "0");
		            
		        Map<String, Object> out = jdbcCall.execute(in);
		        
		        return (int) out.get("Resultado");
	}

	@Override
	public Map<String, Object> validarLogin(String username, String password) {
		 SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
		            .withProcedureName("sp_ValidarLoginSeguro")
		            .returningResultSet("result", (rs, rowNum) -> {
		                Map<String, Object> result = new HashMap<>();
		                result.put("Resultado", rs.getInt("Resultado"));
		                result.put("id_usuario", rs.getObject("id_usuario"));
		                result.put("es_administrador", rs.getObject("es_administrador"));
		                return result;
		            });
		            
		        SqlParameterSource in = new MapSqlParameterSource()
		            .addValue("username", username)
		            .addValue("passwordInput", password);
		            
		        return jdbcCall.execute(in);
	}

	@Override
	public int cambiarPassword(int idUsuario, String nuevaPassword) {
		SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
	            .withProcedureName("sp_ModificarPasswordSeguro");
	            
	        SqlParameterSource in = new MapSqlParameterSource()
	            .addValue("id_usuario", idUsuario)
	            .addValue("nueva_password", nuevaPassword);
	            
	        Map<String, Object> out = jdbcCall.execute(in);
	        
	        return (int) out.get("Resultado");
	}

	@SuppressWarnings("deprecation")
	@Override
	public Usuario obtenerPorId(int idUsuario) {
	      String sql = "SELECT id_usuario, username, password, salt, es_administrador FROM Usuario WHERE id_usuario = ?";
	        
	        return jdbcTemplate.queryForObject(sql, new Object[]{idUsuario}, (rs, rowNum) -> {
	            Usuario usuario = new Usuario();
	            usuario.setIdUsuario(rs.getInt("id_usuario"));
	            usuario.setUsername(rs.getString("username"));
	            usuario.setPassword(rs.getString("password"));
	            usuario.setSalt(rs.getString("salt"));
	            usuario.setEsAdministrador("1".equals(rs.getString("es_administrador")));
	            return usuario;
	        });
	}

}
