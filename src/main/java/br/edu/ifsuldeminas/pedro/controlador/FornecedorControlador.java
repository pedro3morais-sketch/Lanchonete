package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.FornecedorDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Fornecedor;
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
@WebServlet(WebConstante.USER_BASE + "/FornecedorControlador")
public class FornecedorControlador extends HttpServlet {
    
    String idFornecedor = "", nome = "", contato = "", cnpj = "", endereco = "", opcao = "";
    Fornecedor objFornecedor = new Fornecedor();
    FornecedorDao objFornecedorDao = new FornecedorDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            idFornecedor = request.getParameter("idFornecedor");
            nome = request.getParameter("nome");
            contato = request.getParameter("contato");
            cnpj = request.getParameter("cnpj");
            endereco = request.getParameter("endereco");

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
        objFornecedor.setNome(nome);
        objFornecedor.setContato(contato);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setEndereco(endereco);
        
        objFornecedorDao.salvar(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Fornecedor> listaFornecedor = objFornecedorDao.buscarTodosFornecedores();
        request.setAttribute("listaFornecedor", listaFornecedor);
        // Certifique-se de que o nome do JSP seja este ou altere conforme seu arquivo
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFornecedor", idFornecedor);
        request.setAttribute("nome", nome);
        request.setAttribute("contato", contato);
        request.setAttribute("cnpj", cnpj);
        request.setAttribute("endereco", endereco);
        
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados do fornecedor e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFornecedor.setIdFornecedor(Integer.valueOf(idFornecedor));
        objFornecedor.setNome(nome);
        objFornecedor.setContato(contato);
        objFornecedor.setCnpj(cnpj);
        objFornecedor.setEndereco(endereco);
        
        objFornecedorDao.alterar(objFornecedor);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFornecedor", idFornecedor);
        request.setAttribute("nome", nome);
        request.setAttribute("contato", contato);
        request.setAttribute("cnpj", cnpj);
        request.setAttribute("endereco", endereco);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão do fornecedor.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFornecedor.setIdFornecedor(Integer.valueOf(idFornecedor));
        objFornecedorDao.excluir(objFornecedor);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idFornecedor", "0");
        request.setAttribute("nome", "");
        request.setAttribute("contato", "");
        request.setAttribute("cnpj", "");
        request.setAttribute("endereco", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}