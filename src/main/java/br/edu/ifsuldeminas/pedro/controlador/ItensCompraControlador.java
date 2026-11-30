package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.CompraDao;
import br.edu.ifsuldeminas.pedro.dao.ItensCompraDao;
import br.edu.ifsuldeminas.pedro.dao.ProdutoDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Compra;
import br.edu.ifsuldeminas.pedro.modelo.entidade.ItensCompra;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Produto;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.USER_BASE + "/ItensCompraControlador")
public class ItensCompraControlador extends HttpServlet {

    private final ItensCompraDao objItensCompraDao = new ItensCompraDao();
    private final CompraDao objCompraDao = new CompraDao();
    private final ProdutoDao objProdutoDao = new ProdutoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String opcao = request.getParameter("opcao");

        if (opcao == null || opcao.trim().isEmpty()) {
            encaminharPagina(request, response);
            return;
        }

        try {
            switch (opcao) {
                case "carregarCompra":
                    encaminharPagina(request, response);
                    break;
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    encaminharPagina(request, response);
                    break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            encaminharPagina(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String strCompra = request.getParameter("compraForm");
        String strProduto = request.getParameter("produtoForm");
        String strQuantidade = request.getParameter("quantidadeForm");

        if (isVazio(strCompra) || isVazio(strProduto)) {
            request.setAttribute("mensagem", "Selecione uma compra e um produto!");
            encaminharPagina(request, response);
            return;
        }

        try {
            int idCompra = Integer.parseInt(strCompra.trim());
            int idProduto = Integer.parseInt(strProduto.trim());
            int quantidade = (!isVazio(strQuantidade)) ? Integer.parseInt(strQuantidade.trim()) : 1;

            Produto prodBanco = objProdutoDao.buscarProdutoPorId(idProduto);
            int preco = (prodBanco != null) ? prodBanco.getPrecoVenda() : 0;

            ItensCompra objItem = new ItensCompra();
            objItem.setQuantidade(quantidade);
            objItem.setPreco(preco);

            Compra comp = new Compra();
            comp.setIdCompra(idCompra);
            objItem.setCompra(comp);

            Produto prod = new Produto();
            prod.setIdProduto(idProduto);
            objItem.setProduto(prod);

            objItensCompraDao.salvar(objItem);
            request.setAttribute("mensagem", "Item adicionado à compra com sucesso!");
        } catch (Exception e) {
            request.setAttribute("mensagem", "Erro ao salvar item da compra.");
        }

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idItemStr = request.getParameter("idItem");
        if (!isVazio(idItemStr)) {
            try {
                ItensCompra objItem = new ItensCompra();
                objItem.setIdItensCompra(Integer.parseInt(idItemStr.trim()));

                objItensCompraDao.excluir(objItem);
                request.setAttribute("mensagem", "Item removido da compra!");
            } catch (Exception e) {
                request.setAttribute("mensagem", "Erro ao remover item da compra.");
            }
        }
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("compraForm", "");
        request.setAttribute("mensagem", "Operação cancelada.");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idCompraStr = request.getParameter("compraForm");

        if (isVazio(idCompraStr)) {
            Object idCompraAttr = request.getAttribute("compraForm");
            if (idCompraAttr != null) {
                idCompraStr = idCompraAttr.toString();
            }
        }

        if (!isVazio(idCompraStr)) {
            try {
                int idCompra = Integer.parseInt(idCompraStr.trim());
                List<ItensCompra> listaItemCompra = objItensCompraDao.buscarItensPorCompra(idCompra);
                Compra compraSelecionada = objCompraDao.buscarCompraPorId(idCompra);

                request.setAttribute("listaItemCompra", listaItemCompra);
                request.setAttribute("compraSelecionada", compraSelecionada);
                request.setAttribute("compraForm", idCompra);
            } catch (Exception e) {
                request.setAttribute("listaItemCompra", null);
                request.setAttribute("compraForm", "");
            }
        } else {
            request.setAttribute("listaItemCompra", null);
            request.setAttribute("compraForm", "");
        }

        List<Compra> listaCompra = objCompraDao.buscarTodosCompras();
        request.setAttribute("listaCompra", listaCompra);

        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroItensCompra.jsp");
        dispatcher.forward(request, response);
    }

    private boolean isVazio(String str) {
        return str == null || str.trim().isEmpty() || "null".equalsIgnoreCase(str.trim());
    }
}