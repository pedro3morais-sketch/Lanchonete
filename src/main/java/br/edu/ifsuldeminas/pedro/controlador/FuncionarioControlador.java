/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.FuncionarioDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Funcionario;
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
@WebServlet(WebConstante.USER_BASE + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {
    
    String idFuncionario = "", nome = "", cargo = "", salario = "", opcao = "";
    Funcionario objFuncionario = new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            idFuncionario = request.getParameter("idFuncionario");
            nome = request.getParameter("nome");
            cargo = request.getParameter("cargo");
            salario = request.getParameter("salario");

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
        objFuncionario.setNome(nome);
        objFuncionario.setCargo(cargo);
        objFuncionario.setSalario(Double.valueOf(salario));
        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionario cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", idFuncionario);
        request.setAttribute("nome", nome);
        request.setAttribute("cargo", cargo);
        request.setAttribute("salario", salario);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do cliente e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setIdFuncionario(Integer.valueOf(idFuncionario));
        objFuncionario.setNome(nome);
        objFuncionario.setCargo(cargo);
        objFuncionario.setSalario(Double.valueOf(salario));
        
        objFuncionarioDao.alterar(objFuncionario);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", idFuncionario);
        request.setAttribute("nome", nome);
        request.setAttribute("cargo", cargo);
        request.setAttribute("salario", salario);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão do cliente.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setIdFuncionario(Integer.valueOf(idFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFuncionario", "0");
        request.setAttribute("nome", "");
        request.setAttribute("cargo", "");
        request.setAttribute("salario", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
