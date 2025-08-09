/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.co.ocmsoft.controllers;

import java.io.IOException;
import java.io.Serializable;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

/**
 *
 * @author ocarrillo
 */
@ManagedBean
@ViewScoped
public class LoginController implements Serializable {
    private String usuario;
    private String password;

    public LoginController() {
    }
    
    public void ingresar(){
        if (usuario.equals("oscar") && password.equals("123")) {
            try {
                this.redireccionar("principal.xhtml");
            } catch (IOException ex) {
                FacesContext.getCurrentInstance().addMessage("formLogin:txtUsuario",
                        new FacesMessage(FacesMessage.SEVERITY_FATAL, "Pagina no existe", "Usuario : " + usuario));
                System.getLogger(LoginController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } else {
            FacesContext.getCurrentInstance().addMessage("formLogin:txtUsuario", 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario incorrecto", " Verifique "));
        }
    }

    private void redireccionar(String pagina) throws IOException{
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        ec.redirect(pagina);
    }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
}
