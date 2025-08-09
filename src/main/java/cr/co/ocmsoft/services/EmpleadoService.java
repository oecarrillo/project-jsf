/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.co.ocmsoft.services;

import cr.co.ocmsoft.entity.Empleado;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ocarrillo
 */
public class EmpleadoService implements Serializable {

    public List<Empleado> consultarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();
        Empleado empleado = new Empleado();
        Empleado empleado1 = new Empleado();
        Empleado empleado2 = new Empleado();
        Empleado empleado3 = new Empleado();
        
        empleado.setNombre("Oscar");
        empleado.setPrimerApellido("Carrillo");
        empleado.setSegundoApellido("Morales");
        empleado.setEstatus(true);
        empleado.setPuesto("Programmer");
        
        empleado1.setNombre("Susan");
        empleado1.setPrimerApellido("Carrillo");
        empleado1.setSegundoApellido("Morales");
        empleado1.setEstatus(true);
        empleado1.setPuesto("CEO");
        
        empleado2.setNombre("Patsy");
        empleado2.setPrimerApellido("Carrillo");
        empleado2.setSegundoApellido("Morales");
        empleado2.setEstatus(true);
        empleado2.setPuesto("Assistant");
        
        empleado3.setNombre("Andrea");
        empleado3.setPrimerApellido("Carrillo");
        empleado3.setSegundoApellido("Morales");
        empleado3.setEstatus(true);
        empleado3.setPuesto("Manager");
        
        empleados.add(empleado);
        empleados.add(empleado1);
        empleados.add(empleado2);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        empleados.add(empleado3);
        
        return empleados;
    }
}
