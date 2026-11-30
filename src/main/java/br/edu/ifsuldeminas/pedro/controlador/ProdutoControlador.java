/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.pedro.controlador;

/**
 *
 * @author lucia
 */

import br.edu.ifsuldeminas.pedro.dao.ProdutoDao;
import br.edu.ifsuldeminas.pedro.dao.CategoriaDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Produto;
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

@WebServlet(WebConstante.USER_BASE + "/ProdutoControlador")
public class ProdutoControlador extends HttpServlet {
    
    // DAOs permanecem aqui pois não guardam dados temporários da requisição
    private final ProdutoDao objProdutoDao = new ProdutoDao();
    private final CategoriaDao objCategoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "cadastrar";
        }
        
        try {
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
            request.setAttribute("mensagem", "Erro: Formato numérico inválido detectado.");
            encaminharPagina(request, response);
        } catch (IllegalArgumentException ex) {
            request.setAttribute("mensagem", "Erro: Parâmetros ausentes.");
            encaminharPagina(request, response);
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Produto objProduto = new Produto();
        objProduto.setNome(request.getParameter("nomeProduto"));
        objProduto.setPrecoVenda(Integer.valueOf(request.getParameter("precoVendaProduto")));
        objProduto.setQuantidadeEstoque(Integer.valueOf(request.getParameter("quantidadeEstoqueProduto")));
        
        objProduto.getCategoria().setIdCategoria(Integer.valueOf(request.getParameter("categoriaProduto")));
        
        objProdutoDao.salvar(objProduto);
        request.setAttribute("mensagem", "Produto cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idProduto", request.getParameter("idProduto"));
        request.setAttribute("nomeProduto", request.getParameter("nomeProduto"));
        request.setAttribute("precoVendaProduto", request.getParameter("precoVendaProduto"));
        request.setAttribute("quantidadeEstoqueProduto", request.getParameter("quantidadeEstoqueProduto"));
        request.setAttribute("categoriaProduto", request.getParameter("categoriaProduto"));
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Produto objProduto = new Produto();
        // Lendo os parâmetros diretamente do formulário enviado no clique do botão "Salvar"
        objProduto.setIdProduto(Integer.valueOf(request.getParameter("idProduto")));
        objProduto.setNome(request.getParameter("nomeProduto"));
        objProduto.setPrecoVenda(Integer.valueOf(request.getParameter("precoVendaProduto")));
        objProduto.setQuantidadeEstoque(Integer.valueOf(request.getParameter("quantidadeEstoqueProduto")));
        
        objProduto.getCategoria().setIdCategoria(Integer.valueOf(request.getParameter("categoriaProduto")));
        
        objProdutoDao.alterar(objProduto);
        request.setAttribute("mensagem", "Produto alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idProduto", request.getParameter("idProduto"));
        request.setAttribute("nomeProduto", request.getParameter("nomeProduto"));
        request.setAttribute("precoVendaProduto", request.getParameter("precoVendaProduto"));
        request.setAttribute("quantidadeEstoqueProduto", request.getParameter("quantidadeEstoqueProduto"));
        request.setAttribute("categoriaProduto", request.getParameter("categoriaProduto"));
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Produto objProduto = new Produto();
        objProduto.setIdProduto(Integer.valueOf(request.getParameter("idProduto")));
        
        objProdutoDao.excluir(objProduto);
        request.setAttribute("mensagem", "Produto excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idProduto", "");
        request.setAttribute("nomeProduto", "");
        request.setAttribute("precoVendaProduto", "");
        request.setAttribute("quantidadeEstoqueProduto", "");
        request.setAttribute("categoriaProduto", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
        
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodasCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroProduto.jsp");
        dispatcher.forward(request, response);
    }
}