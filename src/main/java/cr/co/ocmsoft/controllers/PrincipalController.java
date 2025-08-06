/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.co.ocmsoft.controllers;

import cr.co.ocmsoft.entity.Empleado;
import cr.co.ocmsoft.services.EmpleadoService;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

/**
 *
 * @author ocarrillo
 */

@ManagedBean
@ViewScoped
public class PrincipalController {
    
    private EmpleadoService empleadoService = new EmpleadoService();
    private Empleado empleado;
    private List<Empleado> empleados;

    public PrincipalController() {
    }

    @PostConstruct
    public void init() {
        consultarEmpleados();
    }
    
    public void consultarEmpleados(){
        this.empleados = this.empleadoService.consultarEmpleados();
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }
    
    
}
