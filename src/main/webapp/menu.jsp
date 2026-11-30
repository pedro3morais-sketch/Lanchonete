<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"/>
<nav>
    <ul>
        <li><a href="${pageContext.request.contextPath}/Home.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONÁRIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar">FORNECEDOR</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar">CATEGORIA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar">COMPRA E ITENS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">PRODUTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/PedidoControlador?opcao=cancelar">PEDIDO E ITENS</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/MesaControlador?opcao=cancelar">MESA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioNativoControlador?opcao=cancelar">RELATÓRIOS</a></li>
        <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador?opcao=sair">LOGOUT</a></li>
    </ul>
       
</nav>
