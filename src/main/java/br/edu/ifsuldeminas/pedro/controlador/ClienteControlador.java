/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.ClienteDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Cliente;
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
@WebServlet(WebConstante.USER_BASE + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {
    
    String idCliente = "", nome = "", telefone = "", cpf = "", dataNascimento = "", endereco = "", email = "", opcao = "";
    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            idCliente = request.getParameter("idCliente");
            nome = request.getParameter("nome");
            telefone = request.getParameter("telefone");
            cpf = request.getParameter("cpf");
            dataNascimento = request.getParameter("dataNascimento");
            endereco = request.getParameter("endereco");
            email = request.getParameter("email");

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
        objCliente.setNome(nome);
        objCliente.setTelefone(telefone);
        objCliente.setCpf(cpf);
        objCliente.setDataNascimento(dataNascimento);
        objCliente.setEndereco(endereco);
        objCliente.setEmail(email);
        
        objClienteDao.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nome", nome);
        request.setAttribute("telefone", telefone);
        request.setAttribute("cpf", cpf);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("endereco", endereco);
        request.setAttribute("email", email);
        
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do cliente e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setIdCliente(Integer.valueOf(idCliente));
        objCliente.setNome(nome);
        objCliente.setTelefone(telefone);
        objCliente.setCpf(cpf);
        objCliente.setDataNascimento(dataNascimento);
        objCliente.setEndereco(endereco);
        objCliente.setEmail(email);
        
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", idCliente);
        request.setAttribute("nome", nome);
        request.setAttribute("telefone", telefone);
        request.setAttribute("cpf", cpf);
        request.setAttribute("dataNascimento", dataNascimento);
        request.setAttribute("endereco", endereco);
        request.setAttribute("email", email);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão do cliente.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setIdCliente(Integer.valueOf(idCliente));
        objClienteDao.excluir(objCliente);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCliente", "0");
        request.setAttribute("nome", "");
        request.setAttribute("telefone", "");
        request.setAttribute("cpf", "");
        request.setAttribute("dataNascimento", "");
        request.setAttribute("endereco", "");
        request.setAttribute("email", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
