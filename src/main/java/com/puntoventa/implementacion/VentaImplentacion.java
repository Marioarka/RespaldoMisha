package com.puntoventa.implementacion;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.puntoventa.InterFac.IVenta;
import com.puntoventa.model.DetalleVenta;
import com.puntoventa.model.ResultadoVenta;
import com.puntoventa.model.Venta;

public class VentaImplentacion  implements IVenta{
	
	@Autowired
    private JdbcTemplate jdbcTemplate;

	
	
	private static final class VentaMapper implements RowMapper<Venta> {

		@Override
		public Venta mapRow(ResultSet rs, int rowNum) throws SQLException {
			Venta venta = new Venta();
            venta.setIdVenta(rs.getInt("ID_Venta"));
            venta.setFechaVenta(rs.getTimestamp("FechaVenta").toLocalDateTime());
            venta.setSubtotal(rs.getBigDecimal("Subtotal"));
            venta.setDescuento(rs.getBigDecimal("Descuento"));
            venta.setIva(rs.getBigDecimal("IVA"));
            venta.setTotal(rs.getBigDecimal("Total"));
            venta.setFechaRegistro(rs.getTimestamp("FechaRegistro").toLocalDateTime());
            return venta;
		}
		
	}

	@Override
	public List<Venta> findAll() {
		 String sql = "SELECT * FROM Venta ORDER BY FechaVenta DESC";
	        return jdbcTemplate.query(sql, new VentaMapper());
	}

	@Override
	public Venta findById(int id) {
		 String sql = "SELECT * FROM Venta WHERE ID_Venta = ?";
	        return jdbcTemplate.queryForObject(sql, new VentaMapper(), id);
	}

	@Override
	public int insert(Venta venta) {
		 String sql = "INSERT INTO Venta (FechaVenta, Subtotal, Descuento, IVA, Total) " +
                 "VALUES (?, ?, ?, ?, ?)";
     return jdbcTemplate.update(sql,
             venta.getFechaVenta(),
             venta.getSubtotal(),
             venta.getDescuento(),
             venta.getIva(),
             venta.getTotal());
	}

	@Override
	public int update(Venta venta) {
		String sql = "UPDATE Venta SET FechaVenta = ?, Subtotal = ?, Descuento = ?, IVA = ?, Total = ? " +
                "WHERE ID_Venta = ?";
    return jdbcTemplate.update(sql,
            venta.getFechaVenta(),
            venta.getSubtotal(),
            venta.getDescuento(),
            venta.getIva(),
            venta.getTotal(),
            venta.getIdVenta());
	}

	@Override
	public int delete(int id) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<Venta> findByFecha(LocalDate fecha) {
		 String sql = "SELECT * FROM Venta WHERE CAST(FechaVenta AS DATE) = ? ORDER BY FechaVenta DESC";
	        return jdbcTemplate.query(sql, new VentaMapper(), fecha);
	}

	@Override
	public int getNextId() {
		 String sql = "SELECT IDENT_CURRENT('Venta') + 1";
	        return jdbcTemplate.queryForObject(sql, Integer.class);
	}

	@SuppressWarnings("deprecation")
	@Override
	public ResultadoVenta registrarVentaConDetalles(List<DetalleVenta> detalles, BigDecimal descuentoTotal,
			Integer idUsuario) {
		// 1. Crear la tabla temporal
	    try {
            // 1. Crear la tabla temporal
            String sqlCrearTempTable = "DECLARE @DetallesTemp AS DetalleVentaType; ";
            
            // 2. Insertar datos en la tabla temporal
            StringBuilder sqlInsertTemp = new StringBuilder();
            for (DetalleVenta detalle : detalles) {
                sqlInsertTemp.append("INSERT INTO @DetallesTemp VALUES (")
                    .append(detalle.getIdProducto()).append(", ")
                    .append(detalle.getCantidad()).append(", ")
                    .append(detalle.getPrecioUnitario()).append(", ")
                    .append(detalle.getDescuento()).append(", ")
                    .append(detalle.getSubtotal()).append(", ")
                    .append(detalle.getIva()).append(", ")
                    .append(detalle.getTotal()).append("); ");
            }
            
            // 3. Llamar al procedimiento almacenado
            String sqlCallSP = "DECLARE @ID_Venta INT, @Mensaje NVARCHAR(200), @Error BIT; " +
                              "EXEC sp_RegistrarVentaDetalles " +
                              "  @DetallesVenta = @DetallesTemp, " +
                              "  @DescuentoTotal = ?, " +
                              "  @ID_Usuario = ?, " +
                              "  @ID_Venta = @ID_Venta OUTPUT, " +
                              "  @Mensaje = @Mensaje OUTPUT, " +
                              "  @Error = @Error OUTPUT; " +
                              "SELECT @ID_Venta, @Mensaje, @Error;";
            
            // 4. Ejecutar todo como un solo batch
            String sqlFinal = sqlCrearTempTable + sqlInsertTemp.toString() + sqlCallSP;
            
            // 5. Preparar parámetros
            Object[] params;
            if (idUsuario != null) {
                params = new Object[]{
                    descuentoTotal != null ? descuentoTotal : BigDecimal.ZERO,
                    idUsuario
                };
            } else {
                params = new Object[]{
                    descuentoTotal != null ? descuentoTotal : BigDecimal.ZERO,
                    null
                };
            }
            
            // 6. Ejecutar la consulta y obtener resultados
            return jdbcTemplate.queryForObject(sqlFinal, params, (rs, rowNum) -> {
                int idVenta = rs.getInt(1);
                String mensaje = rs.getString(2);
                boolean error = rs.getBoolean(3);
                return new ResultadoVenta(idVenta, mensaje, error);
            });
            
        } catch (Exception e) {
            return new ResultadoVenta(0, "Error al ejecutar el procedimiento: " + e.getMessage(), true);
        }
	}

	
}
