package br.edu.ifsuldeminas.pedro.dao;

import java.sql.*;
import java.util.*;

public class RelatorioDao {

    public List<Map<String, Object>> executarConsulta(String codigoRelatorio) throws SQLException {
        if (codigoRelatorio == null || codigoRelatorio.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do relatório não pode ser nulo ou vazio.");
        }

        String sql;

        switch (codigoRelatorio.toUpperCase()) {
            case "R06": // Faturamento por Categoria
                sql = "SELECT c.nome AS Categoria, COUNT(DISTINCT ip.idPedido) AS Pedidos, "
                    + "COALESCE(SUM(ip.quantidade), 0) AS Itens_Vendidos, "
                    + "COALESCE(SUM(ip.quantidade * ip.precoUnitario), 0) AS Faturamento_Total "
                    + "FROM categoria c "
                    + "LEFT JOIN produto p ON p.idCategoria = c.idCategoria "
                    + "LEFT JOIN itenspedido ip ON ip.idProduto = p.idProduto "
                    + "GROUP BY c.idCategoria, c.nome ORDER BY Faturamento_Total DESC";
                break;

            case "R07": // Clientes VIP (RFM)
                sql = "SELECT cl.nome AS Cliente, cl.telefone AS Telefone, cl.email AS Email, "
                    + "COUNT(DISTINCT p.idPedido) AS Total_Pedidos, "
                    + "COALESCE(SUM(ip.quantidade * ip.precoUnitario), 0) AS Valor_Gasto, "
                    + "COALESCE(DATE_FORMAT(MAX(p.dataPedido), '%d/%m/%Y %H:%i'), 'Sem pedidos') AS Ultimo_Pedido "
                    + "FROM cliente cl "
                    + "LEFT JOIN pedidos p ON p.idCliente = cl.idCliente "
                    + "LEFT JOIN itenspedido ip ON ip.idPedido = p.idPedido "
                    + "GROUP BY cl.idCliente, cl.nome, cl.telefone, cl.email ORDER BY Valor_Gasto DESC";
                break;

            case "R08": // Margem Bruta (Custo Médio Compra vs Preço Venda)
                sql = "SELECT p.nome AS Produto, p.precoVenda AS Preco_Venda, "
                    + "COALESCE(ROUND(AVG(ic.preco), 2), 0) AS Custo_Medio_Compra, "
                    + "ROUND(p.precoVenda - COALESCE(AVG(ic.preco), 0), 2) AS Lucro_Unitario, "
                    + "ROUND(((p.precoVenda - COALESCE(AVG(ic.preco), 0)) / NULLIF(p.precoVenda, 0)) * 100, 1) AS Margem_Percentual "
                    + "FROM produto p "
                    + "LEFT JOIN itenscompra ic ON ic.idProduto = p.idProduto "
                    + "GROUP BY p.idProduto, p.nome, p.precoVenda ORDER BY Margem_Percentual ASC";
                break;

            case "R09": // Folha Salarial por Cargo
                sql = "SELECT COALESCE(cargo, 'Não Definido') AS Cargo, "
                    + "COUNT(idFuncionario) AS Qtd_Funcionarios, "
                    + "ROUND(AVG(salario), 2) AS Media_Salarial, "
                    + "ROUND(SUM(salario), 2) AS Total_Folha "
                    + "FROM funcionario GROUP BY cargo ORDER BY Total_Folha DESC";
                break;

            case "R10": // Capacidade e Distribuição de Mesas
                sql = "SELECT CASE WHEN capacidade <= 2 THEN 'Casal (até 2 lugares)' "
                    + "WHEN capacidade <= 4 THEN 'Padrão (3 a 4 lugares)' "
                    + "ELSE 'Família/Grupo (5+ lugares)' END AS Porte_Mesa, "
                    + "COUNT(idMesa) AS Quantidade_Mesas, "
                    + "COALESCE(SUM(capacidade), 0) AS Total_Assentos "
                    + "FROM mesa GROUP BY Porte_Mesa ORDER BY Total_Assentos DESC";
                break;

            default:
                throw new IllegalArgumentException("Código de relatório inválido: " + codigoRelatorio);
        }

        List<Map<String, Object>> resultado = new ArrayList<>();

        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int colunas = meta.getColumnCount();

            while (rs.next()) {
                Map<String, Object> linha = new LinkedHashMap<>();
                for (int i = 1; i <= colunas; i++) {
                    linha.put(meta.getColumnLabel(i), rs.getObject(i));
                }
                resultado.add(linha);
            }
        }

        return resultado;
    }
}
