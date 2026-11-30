package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.CompraDao;
import br.edu.ifsuldeminas.pedro.dao.FornecedorDao;
import br.edu.ifsuldeminas.pedro.dao.FuncionarioDao;
import br.edu.ifsuldeminas.pedro.dao.ItensCompraDao;
import br.edu.ifsuldeminas.pedro.dao.ProdutoDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Compra;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Fornecedor;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.USER_BASE + "/CompraControlador")
public class CompraControlador extends HttpServlet {
    
    private final CompraDao objCompraDao = new CompraDao();
    private final FornecedorDao objFornecedorDao = new FornecedorDao();
    private final FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    private final ProdutoDao objProdutoDao = new ProdutoDao();
    private final ItensCompraDao objItensCompraDao = new ItensCompraDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    private void processarRequisicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
                case "adicionarItem":
                    adicionarItem(request, response);
                    break;
                case "removerItem":
                    removerItem(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro ao processar requisição: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    Compra objCompra = new Compra();
    objCompra.setDataCompra(request.getParameter("dataCompraForm"));
    
    Fornecedor forn = new Fornecedor();
    forn.setIdFornecedor(Integer.valueOf(request.getParameter("fornecedorCompraForm")));
    objCompra.setFornecedor(forn);

    Funcionario func = new Funcionario();
    func.setIdFuncionario(Integer.valueOf(request.getParameter("funcionarioCompraForm")));
    objCompra.setFuncionario(func);
    
    // 1. Grava no banco usando GenericoDAO
    objCompraDao.salvar(objCompra);
    
    // 2. Busca o ID do registro que acabou de ser criado
    int idGerado = objCompraDao.buscarUltimoId();
    
    // 3. Atualiza os dados no request para que a JSP exiba o painel de itens
    recarregarEstadoCompra(request, idGerado);
    
    request.setAttribute("mensagem", "Compra Nº " + idGerado + " iniciada com sucesso! Selecione os itens abaixo.");
    encaminharPagina(request, response);
}

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idCompraStr = request.getParameter("idCompra");
        
        if (idCompraStr != null && !idCompraStr.isEmpty()) {
            int idCompra = Integer.parseInt(idCompraStr);
            Compra comp = objCompraDao.buscarCompraPorId(idCompra);
            
            if (comp != null) {
                String dataStr = comp.getDataCompra();
                if (dataStr != null && dataStr.length() >= 10) {
                    dataStr = dataStr.substring(0, 10);
                }
                request.setAttribute("idCompra", comp.getIdCompra());
                request.setAttribute("dataCompraForm", dataStr);
                request.setAttribute("fornecedorCompraForm", comp.getFornecedor() != null ? comp.getFornecedor().getIdFornecedor() : "");
                request.setAttribute("funcionarioCompraForm", comp.getFuncionario() != null ? comp.getFuncionario().getIdFuncionario() : "");
                
                // Carrega a lista de ItensCompra gravados no banco
                request.setAttribute("listaItensCompra", objItensCompraDao.buscarItensPorCompra(idCompra));
            }
        }

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados da compra e gerencie os itens.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idCompraStr = request.getParameter("idCompra");
        
        Compra objCompra = new Compra();
        objCompra.setIdCompra(Integer.valueOf(idCompraStr));
        objCompra.setDataCompra(request.getParameter("dataCompraForm"));
        
        Fornecedor forn = new Fornecedor();
        forn.setIdFornecedor(Integer.valueOf(request.getParameter("fornecedorCompraForm")));
        objCompra.setFornecedor(forn);

        Funcionario func = new Funcionario();
        func.setIdFuncionario(Integer.valueOf(request.getParameter("funcionarioCompraForm")));
        objCompra.setFuncionario(func);
        
        objCompraDao.alterar(objCompra);

        request.setAttribute("mensagem", "Compra Nº " + idCompraStr + " finalizada com sucesso!");
        cancelar(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCompra", request.getParameter("idCompra"));
        request.setAttribute("dataCompraForm", request.getParameter("dataCompraForm"));
        request.setAttribute("fornecedorCompraForm", request.getParameter("fornecedorCompraForm"));
        request.setAttribute("funcionarioCompraForm", request.getParameter("funcionarioCompraForm"));
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão da compra.");
        encaminharPagina(request, response);
    }

protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int idCompra = Integer.parseInt(request.getParameter("idCompra"));

    // 1. Apaga primeiro todos os itens associados a esta compra no banco
    objItensCompraDao.excluirPorCompra(idCompra);

    // 2. Apaga a compra
    Compra objCompra = new Compra();
    objCompra.setIdCompra(idCompra);
    objCompraDao.excluir(objCompra);

    request.setAttribute("mensagem", "Compra Nº " + idCompra + " e seus itens foram excluídos com sucesso!");
    cancelar(request, response);
}

    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int idCompra = Integer.parseInt(request.getParameter("idCompra"));
    int idProduto = Integer.parseInt(request.getParameter("produtoForm"));
    int quantidade = Integer.parseInt(request.getParameter("quantidadeForm"));

    // Busca as informações do produto selecionado
    Produto prod = objProdutoDao.buscarProdutoPorId(idProduto);

    // Monta o objeto ItensCompra
    ItensCompra item = new ItensCompra();
    Compra c = new Compra();
    c.setIdCompra(idCompra);
    
    item.setCompra(c);
    item.setProduto(prod);
    item.setQuantidade(quantidade);
    
    // CALCULA E DEFINE O PREÇO AQUI:
    // (Substitua getPreco() pelo nome exato do getter de preço na sua classe Produto, se for diferente)
    item.setPreco((int) (prod.getPrecoVenda() * quantidade)); 

    // Grava o item no banco de dados
    objItensCompraDao.salvar(item);

    // Recarrega a tela com os itens atualizados
    recarregarEstadoCompra(request, idCompra);
    encaminharPagina(request, response);
}

    protected void removerItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idItensCompra = Integer.parseInt(request.getParameter("idItensCompra"));
        int idCompra = Integer.parseInt(request.getParameter("idCompra"));

        ItensCompra item = new ItensCompra();
        item.setIdItensCompra(idItensCompra);
        objItensCompraDao.excluir(item);

        recarregarEstadoCompra(request, idCompra);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idCompra", "");
        request.setAttribute("dataCompraForm", "");
        request.setAttribute("fornecedorCompraForm", "");
        request.setAttribute("funcionarioCompraForm", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

    private void recarregarEstadoCompra(HttpServletRequest request, int idCompra) {
        Compra comp = objCompraDao.buscarCompraPorId(idCompra);
        if (comp != null) {
            String dataStr = comp.getDataCompra();
            if (dataStr != null && dataStr.length() >= 10) {
                dataStr = dataStr.substring(0, 10);
            }
            request.setAttribute("idCompra", comp.getIdCompra());
            request.setAttribute("dataCompraForm", dataStr);
            request.setAttribute("fornecedorCompraForm", comp.getFornecedor() != null ? comp.getFornecedor().getIdFornecedor() : "");
            request.setAttribute("funcionarioCompraForm", comp.getFuncionario() != null ? comp.getFuncionario().getIdFuncionario() : "");
            
            // Recarrega os itens atualizados no request
            request.setAttribute("listaItensCompra", objItensCompraDao.buscarItensPorCompra(idCompra));
            request.setAttribute("opcao", "executarAlterar");
        }
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listaCompra", objCompraDao.buscarTodosCompras());
        request.setAttribute("listaFornecedor", objFornecedorDao.buscarTodosFornecedores());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());
        request.setAttribute("listaProduto", objProdutoDao.buscarTodosProdutos());
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCompra.jsp");
        dispatcher.forward(request, response);
    }
}