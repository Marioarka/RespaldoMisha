package com.puntoventa.implementacion;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import com.microsoft.sqlserver.jdbc.SQLServerDataTable;
import com.microsoft.sqlserver.jdbc.SQLServerException;
import com.microsoft.sqlserver.jdbc.SQLServerPreparedStatement;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.SqlParameterValue;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import com.puntoventa.InterFac.ICompras;
import com.puntoventa.dtos.DetalleCompraDTO; 
import com.puntoventa.model.Compra;

import com.puntoventa.model.Proveedor;

@Repository
public class ComprasImplementacion implements ICompras{
	
	 @Autowired
	    private JdbcTemplate jdbcTemplate;
	 
	 private static final class CompraMapper implements RowMapper<Compra> {

		@Override
		public Compra mapRow(ResultSet rs, int rowNum) throws SQLException {
			 
			 Compra compra = new Compra();
	           
	            compra.setNumeroFactura(rs.getString("NumeroFactura"));
	            Timestamp timestamp = rs.getTimestamp("FechaCompra");
	            compra.setFechaCompra(timestamp != null ? timestamp.toLocalDateTime() : null);
	            compra.setIdProveedor(rs.getInt("ID_Proveedor"));
	            compra.setSubtotal(rs.getBigDecimal("Subtotal"));
	            compra.setIva(rs.getBigDecimal("IVA"));
	            compra.setTotal(rs.getBigDecimal("total"));
	
	            return compra;
		}
		 
	 }
	 
	 
	

	@Override
	public List<Compra> findAll() {
		String sql = "SELECT * FROM Compra ORDER BY FechaCompra DESC";
        return jdbcTemplate.query(sql, new CompraMapper());
	}

	@Override
	public Compra findById(int id) {
		 String sql = "SELECT * FROM Compra WHERE ID_Compra = ?";
	        return jdbcTemplate.queryForObject(sql, new CompraMapper(), id);
	}

	

	@Override
	public boolean existsByNumeroFacturaAndProveedor(String numeroFactura, int idProveedor) {
		String sql = "SELECT COUNT(*) FROM Compra WHERE NumeroFactura = ? AND ID_Proveedor = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, numeroFactura, idProveedor);
        return count != null && count > 0;
	}
	
	 @Override
	    public List<Compra> findByProveedor(int idProveedor) {
	        String sql = "SELECT c.*, p.RazonSocial, p.RFC FROM Compra c " +
	                     "JOIN Proveedor p ON c.ID_Proveedor = p.ID_Proveedor " +
	                     "WHERE c.ID_Proveedor = ? " +
	                     "ORDER BY c.FechaCompra DESC";
	        return jdbcTemplate.query(sql, new CompraMapper(), idProveedor);
	    }
	    
	    @Override
	    public List<Compra> findByFecha(java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin) {
	        String sql = "SELECT c.*, p.RazonSocial, p.RFC FROM Compra c " +
	                     "JOIN Proveedor p ON c.ID_Proveedor = p.ID_Proveedor " +
	                     "WHERE CAST(c.FechaCompra AS DATE) BETWEEN ? AND ? " +
	                     "ORDER BY c.FechaCompra DESC";
	        return jdbcTemplate.query(sql, new CompraMapper(), 
	            java.sql.Date.valueOf(fechaInicio), 
	            java.sql.Date.valueOf(fechaFin));
	    }

		@Override
		public Long registrarCompra(String numeroFactura, Integer idProveedor, List<DetalleCompraDTO> detalles) {
			  // 1. Crear una tabla temporal SQL
	        String sqlCrearTempTable = "DECLARE @DetallesTemp AS DetalleCompraType; ";
	        
	        // 2. Insertar datos en la tabla temporal
	        StringBuilder sqlInsertTemp = new StringBuilder();
	        for (int i = 0; i < detalles.size(); i++) {
	            DetalleCompraDTO d = detalles.get(i);
	            sqlInsertTemp.append("INSERT INTO @DetallesTemp VALUES (")
	                .append(d.getIdProducto()).append(", ")
	                .append(d.getCantidad()).append(", ")
	                .append(d.getCostoUnitario()).append(", ")
	                .append(d.getAplicaIva() ? 1 : 0).append(", ")
	                .append(d.getSubtotal()).append(", ")
	                .append(d.getIva()).append(", ")
	                .append(d.getTotal()).append("); ");
	        }
	        
	        // 3. Llamar al procedimiento almacenado
	        String sqlCallSP = "DECLARE @idCompra INT; " +
	                          "EXEC @idCompra = sp_RegistrarCompra ?, ?, @DetallesTemp; " +
	                          "SELECT @idCompra;";
	        
	        // 4. Ejecutar todo como un solo batch
	        String sqlFinal = sqlCrearTempTable + sqlInsertTemp.toString() + sqlCallSP;
	        
	        return jdbcTemplate.queryForObject(
	            sqlFinal,
	            new Object[]{numeroFactura, idProveedor},
	            Long.class
	        );
	    }
	
		
	
	

}
