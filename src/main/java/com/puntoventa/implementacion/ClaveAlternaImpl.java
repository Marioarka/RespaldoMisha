package com.puntoventa.implementacion;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.puntoventa.InterFac.IClaveAlterna;
import com.puntoventa.model.ClaveAlterna;

public class ClaveAlternaImpl implements IClaveAlterna{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	private static final class ClaveAlternaMapper implements RowMapper<ClaveAlterna> {

		@Override
		public ClaveAlterna mapRow(ResultSet rs, int rowNum) throws SQLException {
			ClaveAlterna clave = new ClaveAlterna();
            clave.setIdClaveAlterna(rs.getInt("ID_ClaveAlterna"));
            clave.setIdProducto(rs.getInt("ID_Producto"));
            clave.setCodigoAlterno(rs.getString("CodigoAlterno"));
            clave.setDescripcion(rs.getString("Descripcion"));
            return clave;
		}
		
	}
	
	

	@Override
	public List<ClaveAlterna> findByProductoId(int idProducto) {
		String sql = "SELECT * FROM ClaveAlterna WHERE ID_Producto = ? ORDER BY CodigoAlterno";
        return jdbcTemplate.query(sql, new ClaveAlternaMapper(), idProducto);
	}

	@Override
	public ClaveAlterna findById(int id) {
		String sql = "SELECT * FROM ClaveAlterna WHERE ID_ClaveAlterna = ?";
        return jdbcTemplate.queryForObject(sql, new ClaveAlternaMapper(), id);
	}

	@Override
	public int insert(ClaveAlterna claveAlterna) {
		 String sql = "INSERT INTO ClaveAlterna (ID_Producto, CodigoAlterno, Descripcion) VALUES (?, ?, ?)";
	        return jdbcTemplate.update(sql, 
	                claveAlterna.getIdProducto(),
	                claveAlterna.getCodigoAlterno(),
	                claveAlterna.getDescripcion());
	}

	@Override
	public int update(ClaveAlterna claveAlterna) {
		String sql = "UPDATE ClaveAlterna SET CodigoAlterno = ?, Descripcion = ? WHERE ID_ClaveAlterna = ?";
        return jdbcTemplate.update(sql,
                claveAlterna.getCodigoAlterno(),
                claveAlterna.getDescripcion(),
                claveAlterna.getIdClaveAlterna());
	}

	@Override
	public int delete(int id) {
		 String sql = "DELETE FROM ClaveAlterna WHERE ID_ClaveAlterna = ?";
	        return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean existsByCodigoAlterno(String codigoAlterno, Integer excludeId) {
		 String sql = "SELECT COUNT(*) FROM ClaveAlterna WHERE CodigoAlterno = ? AND ID_ClaveAlterna <> COALESCE(?, -1)";
	        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, codigoAlterno, excludeId);
	        return count != null && count > 0;
	}

	@Override
	public boolean existsById(int id) {
		 String sql = "SELECT COUNT(*) FROM ClaveAlterna WHERE ID_ClaveAlterna = ?";
	        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
	        return count != null && count > 0;
	}

}
