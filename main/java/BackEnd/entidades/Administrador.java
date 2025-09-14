/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.entidades;

/**
 *
 * @author gonca
 */
import java.io.Serializable;

public class Administrador implements Serializable{
    private String nomeUser;
    private String password;

    public Administrador(String nomeUser, String password) {
        this.nomeUser = nomeUser;
        this.password = password;
    }

    public String getNomeUser() {
        return nomeUser;
    }
    
    public void setNomeUser(String nomeUser) {
        this.nomeUser = nomeUser;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public boolean verificarPassword(String password) {
        return this.password.equals(password);
    }

}

