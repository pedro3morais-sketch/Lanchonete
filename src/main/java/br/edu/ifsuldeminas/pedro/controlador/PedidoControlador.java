package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.ClienteDao;
import br.edu.ifsuldeminas.pedro.dao.FuncionarioDao;
import br.edu.ifsuldeminas.pedro.dao.ItemPedidoDao;
import br.edu.ifsuldeminas.pedro.dao.PedidoDao;
import br.edu.ifsuldeminas.pedro.dao.ProdutoDao;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Funcionario;
import br.edu.ifsuldeminas.pedro.modelo.entidade.ItemPedido;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Pedido;
import br.edu.ifsuldeminas.pedro.modelo.entidade.Produto;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.USER_BASE + "/PedidoControlador")
public class PedidoControlador extends HttpServlet {

    private final PedidoDao objPedidoDao = new PedidoDao();
    private final ItemPedidoDao objItemPedidoDao = new ItemPedidoDao();
    private final ClienteDao objClienteDao = new ClienteDao();
    private final FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    private final ProdutoDao objProdutoDao = new ProdutoDao();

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
                case "selecionarPedido":
                    selecionarPedido(request, response);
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
                    encaminharPagina(request, response);
                    break;
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro ao processar requisição: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String data = request.getParameter("dataPedidoForm");
        String clienteStr = request.getParameter("clienteForm");
        String funcionarioStr = request.getParameter("funcionarioForm");
        String pagamento = request.getParameter("formaPagamentoForm");

        if (isVazio(data) || isVazio(clienteStr) || isVazio(funcionarioStr)) {
            encaminharPagina(request, response);
            return;
        }

        Pedido objPedido = new Pedido();
        objPedido.setDataPedido(data);
        objPedido.setFormaPagamento(pagamento);

        Cliente c = new Cliente();
        c.setIdCliente(Integer.valueOf(clienteStr));
        objPedido.setCliente(c);

        Funcionario f = new Funcionario();
        f.setIdFuncionario(Integer.valueOf(funcionarioStr));
        objPedido.setFuncionario(f);

        objPedidoDao.salvar(objPedido);

        int idGerado = 0;
        List<Pedido> todos = objPedidoDao.buscarTodosPedidos();
        if (todos != null && !todos.isEmpty()) {
            idGerado = todos.get(todos.size() - 1).getIdPedido();
        }

        request.setAttribute("idPedido", idGerado);
        request.setAttribute("dataPedidoForm", data);
        request.setAttribute("formaPagamentoForm", pagamento);
        request.setAttribute("clienteForm", clienteStr);
        request.setAttribute("funcionarioForm", funcionarioStr);

        request.setAttribute("mensagem", "Pedido Nº " + idGerado + " iniciado com sucesso! Adicione os produtos abaixo.");
        encaminharPagina(request, response);
    }

protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String idPedidoStr = request.getParameter("idPedido");
    
    if (!isVazio(idPedidoStr)) {
        int idPedido = Integer.parseInt(idPedidoStr);
        Pedido ped = objPedidoDao.buscarPedidoPorId(idPedido);
        
        if (ped != null) {
            String dataStr = ped.getDataPedido();
            if (dataStr != null && dataStr.length() >= 10) {
                dataStr = dataStr.substring(0, 10);
            }
            request.setAttribute("idPedido", ped.getIdPedido());
            request.setAttribute("dataPedidoForm", dataStr);
            request.setAttribute("formaPagamentoForm", ped.getFormaPagamento());
            request.setAttribute("clienteForm", ped.getCliente() != null ? ped.getCliente().getIdCliente() : "");
            request.setAttribute("funcionarioForm", ped.getFuncionario() != null ? ped.getFuncionario().getIdFuncionario() : "");
            
            // Carrega os itens já salvos do pedido no select "Itens no Pedido"
            request.setAttribute("listaItemPedido", objItemPedidoDao.buscarItensPorPedido(idPedido));
        }
    }

    request.setAttribute("opcao", "executarAlterar");
    request.setAttribute("mensagem", "Edite os dados do pedido e altere seus itens conforme necessário.");
    
    encaminharPagina(request, response);
}

protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String idPedidoStr = request.getParameter("idPedido");
    String data = request.getParameter("dataPedidoForm");
    String clienteStr = request.getParameter("clienteForm");
    String funcionarioStr = request.getParameter("funcionarioForm");
    String pagamento = request.getParameter("formaPagamentoForm");

    Pedido objPedido = new Pedido();
    objPedido.setIdPedido(Integer.valueOf(idPedidoStr));
    objPedido.setDataPedido(data);
    objPedido.setFormaPagamento(pagamento);

    Cliente c = new Cliente();
    c.setIdCliente(Integer.valueOf(clienteStr));
    objPedido.setCliente(c);

    Funcionario f = new Funcionario();
    f.setIdFuncionario(Integer.valueOf(funcionarioStr));
    objPedido.setFuncionario(f);

    // 1. Atualiza os dados no banco
    objPedidoDao.alterar(objPedido);

    // 2. Limpa o formulário e volta o estado para cadastro
    request.setAttribute("idPedido", "");
    request.setAttribute("dataPedidoForm", "");
    request.setAttribute("formaPagamentoForm", "");
    request.setAttribute("clienteForm", "");
    request.setAttribute("funcionarioForm", "");
    
    request.setAttribute("opcao", "cadastrar");
    request.setAttribute("mensagem", "Pedido Nº " + idPedidoStr + " atualizado com sucesso!");

    encaminharPagina(request, response);
}
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idPedidoStr = request.getParameter("idPedido");
        String dataStr = request.getParameter("dataPedidoForm");

        if (dataStr != null && dataStr.length() >= 10) {
            dataStr = dataStr.substring(0, 10);
        }

        request.setAttribute("idPedido", idPedidoStr);
        request.setAttribute("dataPedidoForm", dataStr);
        request.setAttribute("formaPagamentoForm", request.getParameter("formaPagamentoForm"));
        request.setAttribute("clienteForm", request.getParameter("clienteForm"));
        request.setAttribute("funcionarioForm", request.getParameter("funcionarioForm"));
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão do pedido.");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pedido objPedido = new Pedido();
        objPedido.setIdPedido(Integer.valueOf(request.getParameter("idPedido")));

        objPedidoDao.excluir(objPedido);
        request.setAttribute("mensagem", "Pedido excluído com sucesso!");
        request.setAttribute("idPedido", "");
        encaminharPagina(request, response);
    }

    protected void selecionarPedido(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idPedidoStr = request.getParameter("idPedido");
        if (!isVazio(idPedidoStr)) {
            Pedido ped = objPedidoDao.buscarPedidoPorId(Integer.parseInt(idPedidoStr));
            if (ped != null) {
                String dataStr = ped.getDataPedido();
                if (dataStr != null && dataStr.length() >= 10) {
                    dataStr = dataStr.substring(0, 10);
                }
                request.setAttribute("idPedido", ped.getIdPedido());
                request.setAttribute("dataPedidoForm", dataStr);
                request.setAttribute("formaPagamentoForm", ped.getFormaPagamento());
                request.setAttribute("clienteForm", ped.getCliente() != null ? ped.getCliente().getIdCliente() : "");
                request.setAttribute("funcionarioForm", ped.getFuncionario() != null ? ped.getFuncionario().getIdFuncionario() : "");
            }
        }
        encaminharPagina(request, response);
    }

    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idPedidoStr = request.getParameter("idPedido");
        String idProdutoStr = request.getParameter("produtoForm");
        String quantidadeStr = request.getParameter("quantidadeForm");

        int idPedido = Integer.parseInt(idPedidoStr);
        int idProduto = Integer.parseInt(idProdutoStr);
        int quantidade = Integer.parseInt(quantidadeStr);

        Produto prod = objProdutoDao.buscarProdutoPorId(idProduto);

        ItemPedido item = new ItemPedido();

        Pedido p = new Pedido();
        p.setIdPedido(idPedido);
        item.setPedido(p);

        Produto pr = new Produto();
        pr.setIdProduto(idProduto);
        item.setProduto(pr);

        item.setQuantidade(quantidade);
        item.setPrecoUnitario((int) prod.getPrecoVenda());

        objItemPedidoDao.salvar(item);

        Pedido pedido = objPedidoDao.buscarPedidoPorId(idPedido);
        if (pedido != null) {
            String dataStr = pedido.getDataPedido();
            if (dataStr != null && dataStr.length() >= 10) {
                dataStr = dataStr.substring(0, 10);
            }
            request.setAttribute("idPedido", pedido.getIdPedido());
            request.setAttribute("dataPedidoForm", dataStr);
            request.setAttribute("clienteForm", pedido.getCliente() != null ? pedido.getCliente().getIdCliente() : "");
            request.setAttribute("funcionarioForm", pedido.getFuncionario() != null ? pedido.getFuncionario().getIdFuncionario() : "");
            request.setAttribute("formaPagamentoForm", pedido.getFormaPagamento());
        }

        request.setAttribute("mensagem", "Item adicionado ao pedido com sucesso!");
        encaminharPagina(request, response);
    }

    protected void removerItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idItemStr = request.getParameter("idItem");
        String idPedidoStr = request.getParameter("idPedido");

        int idItem = Integer.parseInt(idItemStr);
        int idPedido = Integer.parseInt(idPedidoStr);

        ItemPedido item = new ItemPedido();
        item.setIdItem(idItem);

        objItemPedidoDao.excluir(item);

        Pedido pedido = objPedidoDao.buscarPedidoPorId(idPedido);
        if (pedido != null) {
            String dataStr = pedido.getDataPedido();
            if (dataStr != null && dataStr.length() >= 10) {
                dataStr = dataStr.substring(0, 10);
            }
            request.setAttribute("idPedido", pedido.getIdPedido());
            request.setAttribute("dataPedidoForm", dataStr);
            request.setAttribute("clienteForm", pedido.getCliente() != null ? pedido.getCliente().getIdCliente() : "");
            request.setAttribute("funcionarioForm", pedido.getFuncionario() != null ? pedido.getFuncionario().getIdFuncionario() : "");
            request.setAttribute("formaPagamentoForm", pedido.getFormaPagamento());
        }

        request.setAttribute("mensagem", "Item removido do pedido com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("idPedido", "");
        request.setAttribute("dataPedidoForm", "");
        request.setAttribute("formaPagamentoForm", "");
        request.setAttribute("clienteForm", "");
        request.setAttribute("funcionarioForm", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

    private void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());
        request.setAttribute("listaProduto", objProdutoDao.buscarTodosProdutos());
        request.setAttribute("listaPedido", objPedidoDao.buscarTodosPedidos());

        Object idPedidoObj = request.getAttribute("idPedido");
        String idPedidoStr = (idPedidoObj != null) ? idPedidoObj.toString() : request.getParameter("idPedido");

        if (!isVazio(idPedidoStr)) {
            int idPedido = Integer.parseInt(idPedidoStr);
            request.setAttribute("listaItemPedido", objItemPedidoDao.buscarItensPorPedido(idPedido));
        }

        request.getRequestDispatcher("/CadastroPedido.jsp").forward(request, response);
    }

    private boolean isVazio(String str) {
        return str == null || str.trim().isEmpty() || "null".equalsIgnoreCase(str.trim());
    }
}