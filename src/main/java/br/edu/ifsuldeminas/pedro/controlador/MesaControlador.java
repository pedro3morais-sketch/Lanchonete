/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.MesaDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Mesa;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
/**
 *
 * @author 12986252621
 */
@WebServlet(WebConstante.USER_BASE + "/MesaControlador")
public class MesaControlador extends HttpServlet {
    
    String idMesa = "", numero = "", capacidade = "", opcao = "";
    Mesa objMesa = new Mesa();
    MesaDao objMesaDao = new MesaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            idMesa = request.getParameter("idMesa");
            numero = request.getParameter("numero");
            capacidade = request.getParameter("capacidade");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: valor numérico inválido. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objMesa.setNumero(Double.valueOf(numero));
        objMesa.setCapacidade(Double.valueOf(capacidade));
        objMesaDao.salvar(objMesa);
        request.setAttribute("mensagem", "Mesa cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Mesa> listaMesa = objMesaDao.buscarTodosMesas();
        request.setAttribute("listaMesa", listaMesa);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroMesa.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idMesa", idMesa);
        request.setAttribute("numero", numero);
        request.setAttribute("capacidade", capacidade);
        
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do cliente e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objMesa.setIdMesa(Integer.valueOf(idMesa));
        objMesa.setNumero(Double.valueOf(numero));
        objMesa.setCapacidade(Double.valueOf(capacidade));
        
        objMesaDao.alterar(objMesa);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idMesa", idMesa);
        request.setAttribute("numero", numero);
        request.setAttribute("capacidade", capacidade);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão do cliente.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objMesa.setIdMesa(Integer.valueOf(idMesa));
        objMesaDao.excluir(objMesa);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idMesa", "0");
        request.setAttribute("numero", "");
        request.setAttribute("capacidade", "");
        request.setAttribute("salario", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
