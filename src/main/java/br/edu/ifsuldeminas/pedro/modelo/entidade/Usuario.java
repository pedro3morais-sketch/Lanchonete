/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package br.edu.ifsuldeminas.pedro.modelo.entidade;
/**
 *
 * @author 11476365679
 */


public class Usuario {
    
    
    private Integer id;
    private String nomeusuario;
    private String senhahash;
    private String email;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNomeusuario() { return nomeusuario; }
    public void setNomeusuario(String nomeusuario) { this.nomeusuario = nomeusuario; }

    public String getSenhahash() { return senhahash; }
    public void setSenhahash(String senhahash) { this.senhahash = senhahash; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}