package com.puntoventa.implementacion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import com.puntoventa.InterFac.ILineasProducto;
import com.puntoventa.model.LineaProducto;

public class LineasProductoImplementacion implements ILineasProducto{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

	@Override
	public List<LineaProducto> getLineasProducto() {
		String sql = "SELECT * FROM LineaProducto ORDER BY nombre";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            LineaProducto lp = new LineaProducto();
            lp.setID_LineaProducto(rs.getInt("ID_LineaProducto"));
            lp.setNombre(rs.getString("nombre"));
            lp.setDescripcion(rs.getString("descripcion"));
            return lp;
        });
	}

	@Override
	public List<LineaProducto> findAllLineaProducto() {
		 String sql = "SELECT * FROM LineaProducto ORDER BY nombre";
	        
	        return jdbcTemplate.query(sql, (rs, rowNum) -> {
	            LineaProducto linea = new LineaProducto();
	            linea.setID_LineaProducto(rs.getInt("ID_LineaProducto"));
	            linea.setNombre(rs.getString("nombre"));
	            linea.setDescripcion(rs.getString("descripcion"));
	            return linea;
	        });
	}

	@Override
	public LineaProducto findByIdLineaProducto(Integer id) {
		 String sql = "SELECT * FROM LineaProducto WHERE ID_LineaProducto = ?";
	        
	        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {
	            LineaProducto linea = new LineaProducto();
	            linea.setID_LineaProducto(rs.getInt("ID_LineaProducto"));
	            linea.setNombre(rs.getString("nombre"));
	            linea.setDescripcion(rs.getString("descripcion"));
	            return linea;
	        });
	}

	@Override
	public int saveLineaProducto(LineaProducto linea) {
		 if (linea.getID_LineaProducto() == null) {
	            // Crear nueva línea
	            String sql = "INSERT INTO LineaProducto (nombre, descripcion) VALUES (?, ?)";
	            return jdbcTemplate.update(sql, linea.getNombre(), linea.getDescripcion());
	        } else {
	            // Actualizar línea existente
	            String sql = "UPDATE LineaProducto SET nombre = ?, descripcion = ? WHERE ID_LineaProducto = ?";
	            return jdbcTemplate.update(sql, linea.getNombre(), linea.getDescripcion(), linea.getID_LineaProducto());
	        }
	}

	@Override
	public int deleteByIdLineaProducto(Integer id) {
		String sql = "DELETE FROM LineaProducto WHERE ID_LineaProducto = ?";
        return jdbcTemplate.update(sql, id);
	}

	@Override
	public List<LineaProducto> findActive() {
		// TODO Auto-generated method stub
		return null;
	}

}
