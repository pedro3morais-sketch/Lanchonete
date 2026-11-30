<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Central de Relatórios Gerenciais - Lanchonete do Bom</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <style>
        .container-rel { max-width: 1200px; margin: 30px auto; padding: 20px; background: #fff; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.08); }
        .grid-rel { display: grid; grid-template-columns: repeat(auto-fit, minmax(320px, 1fr)); gap: 15px; margin-bottom: 30px; }
        .card-rel { border: 1px solid #ddd; border-left: 5px solid #d4af37; padding: 15px; border-radius: 8px; background: #fdfbf7; }
        .btn-pdf { background: #e63946; color: #fff; padding: 6px 12px; border-radius: 5px; text-decoration: none; font-size: 12px; font-weight: bold; }
        .btn-xls { background: #2a9d8f; color: #fff; padding: 6px 12px; border-radius: 5px; text-decoration: none; font-size: 12px; font-weight: bold; }
        .btn-ver { background: #1a1a24; color: #fff; padding: 6px 12px; border-radius: 5px; text-decoration: none; font-size: 12px; font-weight: bold; }
        table.rel-table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        table.rel-table th { background: #1a1a24; color: #d4af37; padding: 10px; text-align: left; }
        table.rel-table td { border-bottom: 1px solid #eee; padding: 10px; }
    </style>
</head>
<body>
    <%@include file="menu.jsp" %>

    <div class="container-rel">
        <h1>Central de Inteligência e Relatórios (10 Relatórios)</h1>

        <h2>Abordagem 1: JasperReports (.jrxml compilado via JDBC)</h2>
        <div class="grid-rel">
            <div class="card-rel">
                <strong>R01 - Vendas por Forma de Pagamento</strong>
                <p>Receita agrupada por PIX, Cartão e Dinheiro.</p>
                <a class="btn-pdf" target="_blank" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R01&formato=pdf">PDF</a>
                <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R01&formato=xlsx">Excel (.xlsx)</a>
            </div>
            <div class="card-rel">
                <strong>R02 - Ranking de Produtos Mais Vendidos</strong>
                <p>Curva ABC de saída e faturamento por item.</p>
                <a class="btn-pdf" target="_blank" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R02&formato=pdf">PDF</a>
                <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R02&formato=xlsx">Excel (.xlsx)</a>
            </div>
            <div class="card-rel">
                <strong>R03 - Desempenho de Vendas por Funcionário</strong>
                <p>Total de pedidos, ticket médio e receita por atendente.</p>
                <a class="btn-pdf" target="_blank" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R03&formato=pdf">PDF</a>
                <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R03&formato=xlsx">Excel (.xlsx)</a>
            </div>
            <div class="card-rel">
                <strong>R04 - Reposição e Estoque Crítico</strong>
                <p>Produtos com estoque abaixo do mínimo (10 un.).</p>
                <a class="btn-pdf" target="_blank" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R04&formato=pdf&estoqueMinimo=10">PDF</a>
                <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R04&formato=xlsx&estoqueMinimo=10">Excel (.xlsx)</a>
            </div>
            <div class="card-rel">
                <strong>R05 - Histórico de Compras por Fornecedor</strong>
                <p>Auditoria de suprimentos por CNPJ e nota.</p>
                <a class="btn-pdf" target="_blank" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R05&formato=pdf">PDF</a>
                <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioJasperControlador?relatorio=R05&formato=xlsx">Excel (.xlsx)</a>
            </div>
        </div>

        <hr/>

        <h2>Abordagem 3: Relatórios Nativos Interativos (HTML + OpenPDF + Apache POI)</h2>
        <div class="grid-rel">
            <c:forEach var="item" items="${fn:split('R06:Faturamento por Categoria,R07:Clientes VIP (RFM),R08:Margem Bruta (Compra vs Venda),R09:Folha Salarial por Cargo,R10:Capacidade do Salão (Mesas)', ',')}">
                <c:set var="cod" value="${fn:substringBefore(item, ':')}"/>
                <c:set var="nom" value="${fn:substringAfter(item, ':')}"/>
                <div class="card-rel" style="border-left-color: #e63946;">
                    <strong>${cod} - ${nom}</strong><br><br>
                    <a class="btn-ver" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioNativoControlador?relatorio=${cod}&formato=html">Visualizar</a>
                    <a class="btn-pdf" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioNativoControlador?relatorio=${cod}&formato=pdf">PDF</a>
                    <a class="btn-xls" href="${pageContext.request.contextPath}${URL_BASE}/RelatorioNativoControlador?relatorio=${cod}&formato=xlsx">Excel (.xlsx)</a>
                </div>
            </c:forEach>
        </div>

        <c:if test="${not empty dadosRelatorio}">
            <h3>${tituloAtual}</h3>
            <div style="max-width: 600px; margin: 20px auto;">
                <canvas id="graficoRelatorio"></canvas>
            </div>

            <table class="rel-table" id="tabelaDados">
                <thead>
                    <tr>
                        <c:forEach var="entry" items="${dadosRelatorio[0]}">
                            <th>${fn:replace(entry.key, '_', ' ')}</th>
                        </c:forEach>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="linha" items="${dadosRelatorio}">
                        <tr>
                            <c:forEach var="celula" items="${linha}">
                                <td>${celula.value}</td>
                            </c:forEach>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>

            <script>
                const rows = document.querySelectorAll('#tabelaDados tbody tr');
                const labels = [];
                const values = [];
                rows.forEach(r => {
                    const cols = r.querySelectorAll('td');
                    labels.push(cols[0].innerText);
                    const lastVal = parseFloat(cols[cols.length - 1].innerText.replace(',', '.'));
                    values.push(isNaN(lastVal) ? 0 : lastVal);
                });
                new Chart(document.getElementById('graficoRelatorio'), {
                    type: 'bar',
                    data: {
                        labels: labels,
                        datasets: [{ label: '${tituloAtual}', data: values, backgroundColor: '#d4af37' }]
                    }
                });
            </script>
        </c:if>
    </div>
</body>
</html>