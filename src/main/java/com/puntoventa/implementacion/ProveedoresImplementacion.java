package com.puntoventa.implementacion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.puntoventa.InterFac.IProveedores;
import com.puntoventa.model.Proveedor;

@Repository
public class ProveedoresImplementacion implements IProveedores {
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	 private static final class ProveedorMapper implements RowMapper<Proveedor>{

		@Override
		public Proveedor mapRow(ResultSet rs, int rowNum) throws SQLException {
			 Proveedor proveedor = new Proveedor();
	            proveedor.setIdProveedor(rs.getInt("ID_Proveedor"));
	            proveedor.setRazonSocial(rs.getString("RazonSocial"));
	            proveedor.setRfc(rs.getString("RFC"));
	            proveedor.setContactoPrincipal(rs.getString("ContactoPrincipal"));
	            proveedor.setTelefono(rs.getString("Telefono"));
	            proveedor.setEmail(rs.getString("Email"));
	            proveedor.setDireccion(rs.getString("Direccion"));
	            proveedor.setActivo(rs.getBoolean("Activo"));
	            return proveedor;
		}
		 
	 }
	
	
	
	

	@Override
	public List<Proveedor> findAll() {
		 String sql = "SELECT * FROM Proveedor ORDER BY RazonSocial";
	        return jdbcTemplate.query(sql, new ProveedorMapper());
	}

	@Override
	public Proveedor findById(int id) {
		 String sql = "SELECT * FROM Proveedor WHERE ID_Proveedor = ?";
	        return jdbcTemplate.queryForObject(sql, new ProveedorMapper(), id);
	}

	@Override
	public int insert(Proveedor proveedor) {
		 String sql = "INSERT INTO Proveedor (RazonSocial, RFC, ContactoPrincipal, Telefono, Email, Direccion, Activo) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?)";
    return jdbcTemplate.update(sql, 
            proveedor.getRazonSocial(),
            proveedor.getRfc(),
            proveedor.getContactoPrincipal(),
            proveedor.getTelefono(),
            proveedor.getEmail(),
            proveedor.getDireccion(),
            proveedor.getActivo());
	}

	@Override
	public int update(Proveedor proveedor) {
		String sql = "UPDATE Proveedor SET RazonSocial = ?, RFC = ?, ContactoPrincipal = ?, " +
                "Telefono = ?, Email = ?, Direccion = ?, Activo = ? WHERE ID_Proveedor = ?";
   return jdbcTemplate.update(sql,
           proveedor.getRazonSocial(),
           proveedor.getRfc(),
           proveedor.getContactoPrincipal(),
           proveedor.getTelefono(),
           proveedor.getEmail(),
           proveedor.getDireccion(),
           proveedor.getActivo(),
           proveedor.getIdProveedor());
	}

	@Override
	public int disable(int id) {
		 String sql = "UPDATE Proveedor SET Activo = 0 WHERE ID_Proveedor = ?";
	        return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean existsById(int id) {
		  String sql = "SELECT COUNT(*) FROM Proveedor WHERE ID_Proveedor = ?";
	        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
	        return count != null && count > 0;
	}

	@Override
	public List<Proveedor> findActive() {
		 String sql = "SELECT * FROM Proveedor WHERE Activo = 1 ORDER BY RazonSocial";
	        return jdbcTemplate.query(sql, new ProveedorMapper());
	}

	@Override
	public boolean proveedorExistsAndActive(Integer idProveedor) {
		 String sql = "SELECT COUNT(*) FROM Proveedor WHERE ID_Proveedor = ? AND Activo = 1";
		    Integer count = jdbcTemplate.queryForObject(sql, Integer.class, idProveedor);
		    return count != null && count > 0;
	}
	
	


	
	

}
