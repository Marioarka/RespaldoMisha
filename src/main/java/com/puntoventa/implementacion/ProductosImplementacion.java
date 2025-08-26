package com.puntoventa.implementacion;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import com.puntoventa.InterFac.IProductos;
import com.puntoventa.model.LineaProducto;
import com.puntoventa.model.Producto;

@Repository
public class ProductosImplementacion implements IProductos{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	 private static final class ProductoMapper implements RowMapper<Producto> {
		@Override
		public Producto mapRow(ResultSet rs, int rowNum) throws SQLException {
			 Producto producto = new Producto();
	            producto.setIdProducto(rs.getInt("ID_Producto"));
	            producto.setCodigoBarras(rs.getString("CodigoBarras"));
	            producto.setDescripcion(rs.getString("Descripcion"));
	            producto.setIdLineaProducto(rs.getInt("ID_LineaProducto"));
	            producto.setUnidadMedida(rs.getString("UnidadMedida"));
	            producto.setPrecioCompra(rs.getBigDecimal("PrecioCompra"));
	            producto.setPrecioVenta(rs.getBigDecimal("PrecioVenta"));
	            producto.setStockActual(rs.getBigDecimal("StockActual"));
	            producto.setStockMinimo(rs.getBigDecimal("StockMinimo"));
	            producto.setUbicacion(rs.getString("Ubicacion"));
	            producto.setActivo(rs.getBoolean("Activo"));
	            
	            // Para mostrar en vistas
	            try {
	                producto.setLineaProductoNombre(rs.getString("LineaProductoNombre"));
	            } catch (SQLException e) {
	                // Columna no presente en algunos queries
	            }
	            
	            return producto;
		}
		 
	 }

	@Override
	public List<Producto> findAllWithLinea() {
		 String sql = "SELECT p.*, lp.Nombre AS LineaProductoNombre " +
                 "FROM Producto p " +
                 "JOIN LineaProducto lp ON p.ID_LineaProducto = lp.ID_LineaProducto " +
                 "ORDER BY p.Descripcion";
    return jdbcTemplate.query(sql, new ProductoMapper());
	}

	@Override
	public Producto findByIdWithLinea(int id) {
		  String sql = "SELECT p.*, lp.Nombre AS LineaProductoNombre " +
                  "FROM Producto p " +
                  "JOIN LineaProducto lp ON p.ID_LineaProducto = lp.ID_LineaProducto " +
                  "WHERE p.ID_Producto = ?";
     return jdbcTemplate.queryForObject(sql, new ProductoMapper(), id);
	}

	@Override
	public int insert(Producto producto) {
		 String sql = "INSERT INTO Producto (" +
                 "CodigoBarras, Descripcion, ID_LineaProducto, UnidadMedida, " +
                 "PrecioCompra, PrecioVenta, StockActual, StockMinimo, Ubicacion, Activo) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    return jdbcTemplate.update(sql,
            producto.getCodigoBarras(),
            producto.getDescripcion(),
            producto.getIdLineaProducto(),
            producto.getUnidadMedida(),
            producto.getPrecioCompra(),
            producto.getPrecioVenta(),
            producto.getStockActual(),
            producto.getStockMinimo(),
            producto.getUbicacion(),
            producto.getActivo());
	}

	@Override
	public int update(Producto producto) {
		  String sql = "UPDATE Producto SET " +
                  "CodigoBarras = ?, Descripcion = ?, ID_LineaProducto = ?, " +
                  "UnidadMedida = ?, PrecioCompra = ?, PrecioVenta = ?, " +
                  "StockMinimo = ?, Ubicacion = ?, Activo = ? " +
                  "WHERE ID_Producto = ?";
     return jdbcTemplate.update(sql,
             producto.getCodigoBarras(),
             producto.getDescripcion(),
             producto.getIdLineaProducto(),
             producto.getUnidadMedida(),
             producto.getPrecioCompra(),
             producto.getPrecioVenta(),
             producto.getStockMinimo(),
             producto.getUbicacion(),
             producto.getActivo(),
             producto.getIdProducto());
	}

	@Override
	public int disable(int id) {
		 String sql = "UPDATE Producto SET Activo = 0 WHERE ID_Producto = ?";
	        return jdbcTemplate.update(sql, id);
	}

	@Override
	public boolean existsById(int id) {
		 String sql = "SELECT COUNT(*) FROM Producto WHERE ID_Producto = ?";
	        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
	        return count != null && count > 0;
	}

	@Override
	public List<Producto> findActive() {
		String sql = "SELECT p.*, lp.Nombre AS LineaProductoNombre " +
                "FROM Producto p " +
                "JOIN LineaProducto lp ON p.ID_LineaProducto = lp.ID_LineaProducto " +
                "WHERE p.Activo = 1 " +
                "ORDER BY p.Descripcion";
   return jdbcTemplate.query(sql, new ProductoMapper());
	}

	@Override
	public List<Producto> findWithLowStock() {
		String sql = "SELECT p.*, lp.Nombre AS LineaProductoNombre " +
                "FROM Producto p " +
                "JOIN LineaProducto lp ON p.ID_LineaProducto = lp.ID_LineaProducto " +
                "WHERE p.Activo = 1 AND p.StockActual <= p.StockMinimo " +
                "ORDER BY p.StockActual ASC";
   return jdbcTemplate.query(sql, new ProductoMapper());
	}

	@Override
	public boolean existsByCodigoBarras(String codigoBarras, Integer excludeId) {
		String sql = "SELECT COUNT(*) FROM Producto WHERE CodigoBarras = ? AND ID_Producto <> COALESCE(?, -1)";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, codigoBarras, excludeId);
        return count != null && count > 0;
	}

	@Override
	public boolean productoExistsAndActive(Integer idProducto) {
		String sql = "SELECT COUNT(*) FROM Producto WHERE ID_Producto = ? AND Activo = 1";
	    Integer count = jdbcTemplate.queryForObject(sql, Integer.class, idProducto);
	    return count != null && count > 0;
	}

	@Override
	public void actualizarStock(Integer idProducto, BigDecimal cantidad, BigDecimal costoUnitario) {
		 String sql = "{call sp_ActualizarStockProducto(?, ?, ?)}";
		    
		    jdbcTemplate.update(sql, 
		        idProducto,
		        cantidad,
		        costoUnitario
		    );
		
	}

	@Override
	public Producto findById(Integer idProducto) {
		String sql = " SELECT p.ID_Producto, p.CodigoBarras, p.Descripcion, \r\n"
				+ "                   p.ID_LineaProducto, p.UnidadMedida, p.PrecioCompra, \r\n"
				+ "                   p.PrecioVenta, p.StockActual, p.StockMinimo, p.Ubicacion, \r\n"
				+ "                   p.Activo, lp.Nombre as LineaProductoNombre\r\n"
				+ "            FROM Producto p\r\n"
				+ "            JOIN LineaProducto lp ON p.ID_LineaProducto = lp.ID_LineaProducto\r\n"
				+ "            WHERE p.ID_Producto = ?";
		
		 try {
	            return jdbcTemplate.queryForObject(sql, new ProductoMapper (), idProducto);
	        } catch (EmptyResultDataAccessException e) {
	            throw new RuntimeException("Producto no encontrado con ID: " + idProducto);
	        }
	    
		
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<Producto> buscarPorTermino(String termino) {
		String sql = "SELECT * FROM producto WHERE activo = 1 " +
                "AND (LOWER(descripcion) LIKE LOWER(CONCAT('%',?,'%')) " +
                "OR LOWER(codigoBarras) LIKE LOWER(CONCAT('%',?,'%')))";
    
    return jdbcTemplate.query(
        sql,
        new Object[]{termino, termino}, // Los % se añaden en la consulta SQL
        new ProductoMapper()
    );
	}

	

}
