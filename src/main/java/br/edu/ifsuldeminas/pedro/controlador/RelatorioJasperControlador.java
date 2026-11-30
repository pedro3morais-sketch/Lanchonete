package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.ConnectionFactory;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@WebServlet(WebConstante.USER_BASE + "/RelatorioJasperControlador")
public class RelatorioJasperControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("relatorio"); // R01 a R05
        String formato = request.getParameter("formato");  // pdf ou xlsx

        Map<String, Object> parametros = new HashMap<>();
        String arquivoJrxml;

        switch (codigo) {
            case "R01":
                arquivoJrxml = "/relatorios/R01_vendas_pagamento.jrxml";
                parametros.put("DATA_INICIO", request.getParameter("dataInicio") != null ? request.getParameter("dataInicio") : "2026-01-01");
                parametros.put("DATA_FIM", request.getParameter("dataFim") != null ? request.getParameter("dataFim") : "2026-12-31");
                break;
            case "R02":
                arquivoJrxml = "/relatorios/R02_produtos_vendidos.jrxml";
                break;
            case "R03":
                arquivoJrxml = "/relatorios/R03_desempenho_funcionarios.jrxml";
                break;
            case "R04":
                arquivoJrxml = "/relatorios/R04_estoque_critico.jrxml";
                String min = request.getParameter("estoqueMinimo");
                parametros.put("ESTOQUE_MINIMO", (min != null && !min.isEmpty()) ? Integer.parseInt(min) : 10);
                break;
            case "R05":
                arquivoJrxml = "/relatorios/R05_compras_fornecedor.jrxml";
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Relatório Jasper inválido.");
                return;
        }

        try (Connection con = ConnectionFactory.getInstance().getConnection();
             InputStream jrxmlStream = getClass().getResourceAsStream(arquivoJrxml)) {

            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, con);

            if ("xlsx".equalsIgnoreCase(formato)) {
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setHeader("Content-Disposition", "attachment; filename=" + codigo + "_Jasper.xlsx");

                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(response.getOutputStream()));
                SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
                config.setDetectCellType(true);
                config.setOnePagePerSheet(false);
                exporter.setConfiguration(config);
                exporter.exportReport();
            } else {
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "inline; filename=" + codigo + "_Jasper.pdf");
                JasperExportManager.exportReportToPdfStream(jasperPrint, response.getOutputStream());
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório JasperReports: " + e.getMessage(), e);
        }
    }
}