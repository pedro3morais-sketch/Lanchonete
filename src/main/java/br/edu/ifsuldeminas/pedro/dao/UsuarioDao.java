/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.dao;

/**
 *
 * @author 11476365679
 */


import br.edu.ifsuldeminas.pedro.modelo.entidade.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDao extends GenericoDAO<Usuario> {

    public void salvar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nomeusuario, senhahash, email) VALUES (?, ?, ?)";
        save(sql, usuario.getNomeusuario(), usuario.getSenhahash(), usuario.getEmail());
    }

    public Usuario buscarPorNomeUsuario(String nomeusuario) {
        String sql = "SELECT * FROM usuario WHERE nomeusuario = ?";
        return buscarPorId(sql, new UsuarioRowMapper(), nomeusuario);
    }

    public Usuario buscarPorEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        return buscarPorId(sql, new UsuarioRowMapper(), email);
    }

    private static class UsuarioRowMapper implements RowMapper<Usuario> {
        @Override
        public Usuario mapRow(ResultSet rs) throws SQLException {
            Usuario u = new Usuario();
            u.setId(rs.getInt("id"));
            u.setNomeusuario(rs.getString("nomeusuario"));
            u.setSenhahash(rs.getString("senhahash"));
            u.setEmail(rs.getString("email"));
            return u;
        }
    }
}