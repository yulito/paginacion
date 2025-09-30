/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import DB.ConnectionDb;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Person;

/**
 *
 * @author yulia
 */
public class PersonController {
    
    public List<Person> getAll(int offset) {
    
        ConnectionDb conexion = ConnectionDb.getInstance();
        Connection conn = conexion.getConnection();
        List<Person> list = new ArrayList<>();

        // Cambiar la llamada para incluir el tercer parámetro OUT
        // get_person_data(_limit, _offset, total_registros)
        String call = "{CALL get_person_data(?, ?, ?)}";

        try (CallableStatement cstmt = conn.prepareCall(call)) {

            // Asignar parámetros IN
            cstmt.setInt(1, 10);      // _limit: 10
            cstmt.setInt(2, offset);  // _offset

            // Registrar el TIPO de dato del parámetro OUT (el tercer '?' es el conteo)
            cstmt.registerOutParameter(3, java.sql.Types.INTEGER);

            // Ejecutar el procedimiento
            boolean hasResultSet = cstmt.execute(); 

            // Capturar el ÚNICO Conjunto de Resultados (La lista de Personas)
            if (hasResultSet) {
                try (ResultSet rs = cstmt.getResultSet()) {
                    while (rs.next()) {
                        Person obj = new Person();
                        obj.setId(rs.getInt("id"));
                        obj.setName(rs.getString("nombre"));
                        obj.setNro(rs.getInt("nro_depto"));
                   
                        // No asignamos el total aquí todavía, lo hacemos al final.
                        list.add(obj);
                    }
                }
            }

            // Capturar el valor del parámetro OUT
            int totalRegistros = cstmt.getInt(3); 

            // Asignar el conteo total al atributo 'total' de la primera persona de la lista
            // (Esta es una práctica común para evitar crear una clase extra para la paginación).
            if (!list.isEmpty()) {
                list.get(0).setTotal(totalRegistros);                 
            }

        } catch (SQLException e) {
            // Manejo de la excepción
            e.printStackTrace();
        } 

        // Devolver solo la lista, sabiendo que el primer elemento contiene el total.
        return list;
    }
}
