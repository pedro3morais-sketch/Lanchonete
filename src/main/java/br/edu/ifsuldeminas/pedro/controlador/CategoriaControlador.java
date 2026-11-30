package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.CategoriaDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Categoria;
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
@WebServlet(WebConstante.USER_BASE + "/CategoriaControlador")
public class CategoriaControlador extends HttpServlet {
    
    String idCategoria = "", nome = "", opcao = "";
    Categoria objCategoria = new Categoria();
    CategoriaDao objCategoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            idCategoria = request.getParameter("idCategoria");
            nome = request.getParameter("nome");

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
        objCategoria.setNome(nome);
        
        objCategoriaDao.salvar(objCategoria);
        request.setAttribute("mensagem", "Categoria cadastrada com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodasCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCategoria.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCategoria", idCategoria);
        request.setAttribute("nome", nome);
        
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite o nome da categoria e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setIdCategoria(Integer.valueOf(idCategoria));
        objCategoria.setNome(nome);
        
        objCategoriaDao.alterar(objCategoria);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCategoria", idCategoria);
        request.setAttribute("nome", nome);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão da categoria.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setIdCategoria(Integer.valueOf(idCategoria));
        objCategoriaDao.excluir(objCategoria);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCategoria", "0");
        request.setAttribute("nome", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}