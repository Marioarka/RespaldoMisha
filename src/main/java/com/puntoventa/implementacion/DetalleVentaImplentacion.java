package com.puntoventa.implementacion;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.puntoventa.InterFac.IDetalleVenta;
import com.puntoventa.model.DetalleVenta;

public class DetalleVentaImplentacion implements IDetalleVenta{
	
	 	@Autowired
	    private JdbcTemplate jdbcTemplate;
	 	
	 	
	 	 private static final class DetalleVentaMapper implements RowMapper<DetalleVenta> {

			@Override
			public DetalleVenta mapRow(ResultSet rs, int rowNum) throws SQLException {
				DetalleVenta detalle = new DetalleVenta();
	            detalle.setIdDetalleVenta(rs.getInt("ID_DetalleVenta"));
	            detalle.setIdVenta(rs.getInt("ID_Venta"));
	            detalle.setIdProducto(rs.getInt("ID_Producto"));
	            detalle.setCantidad(rs.getBigDecimal("Cantidad"));
	            detalle.setPrecioUnitario(rs.getBigDecimal("PrecioUnitario"));
	            detalle.setDescuento(rs.getBigDecimal("Descuento"));
	            detalle.setSubtotal(rs.getBigDecimal("Subtotal"));
	            detalle.setIva(rs.getBigDecimal("IVA"));
	            detalle.setTotal(rs.getBigDecimal("Total"));
	            
	            // Campos adicionales de joins
	           
	            
	            return detalle;
			}
	 		 
	 	 }
	 	 
	 	

	@Override
	public List<DetalleVenta> findByVentaId(int idVenta) {
		String sql = "SELECT dv.*, p.Nombre, p.CodigoBarras " +
                "FROM DetalleVenta dv " +
                "INNER JOIN Producto p ON dv.ID_Producto = p.ID_Producto " +
                "WHERE dv.ID_Venta = ? " +
                "ORDER BY dv.ID_DetalleVenta";
    return jdbcTemplate.query(sql, new DetalleVentaMapper(), idVenta);
	}

	@Override
	public int insert(DetalleVenta detalleVenta) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int update(DetalleVenta detalleVenta) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete(int id) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteByVentaId(int idVenta) {
		// TODO Auto-generated method stub
		return 0;
	}

}
