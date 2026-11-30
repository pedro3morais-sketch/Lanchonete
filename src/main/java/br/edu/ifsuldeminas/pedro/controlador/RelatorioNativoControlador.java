package br.edu.ifsuldeminas.pedro.controlador;

import br.edu.ifsuldeminas.pedro.dao.RelatorioDao;
import br.edu.ifsuldeminas.pedro.servico.WebConstante;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.awt.Color;
import java.io.IOException;
import java.util.*;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@WebServlet(WebConstante.USER_BASE + "/RelatorioNativoControlador")
public class RelatorioNativoControlador extends HttpServlet {

    private final RelatorioDao relatorioDao = new RelatorioDao();

    private static final Map<String, String> TITULOS = Map.of(
        "R06", "R06 - Faturamento por Categoria de Produto",
        "R07", "R07 - Clientes VIP e Frequência de Compra (RFM)",
        "R08", "R08 - Análise de Margem Bruta (Compra vs. Venda)",
        "R09", "R09 - Folha Salarial e Custos de RH por Cargo",
        "R10", "R10 - Ocupação e Capacidade do Salão (Mesas)"
    );

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String codigo = request.getParameter("relatorio");
        if (codigo != null) {
            codigo = codigo.trim().toUpperCase();
        }
        if (codigo == null || !TITULOS.containsKey(codigo)) {
            codigo = "R06";
        }

        String formato = request.getParameter("formato"); // html, pdf ou xlsx

        try {
            List<Map<String, Object>> dados = relatorioDao.executarConsulta(codigo);
            String titulo = TITULOS.get(codigo);

            if ("pdf".equalsIgnoreCase(formato)) {
                exportarPdf(response, codigo, titulo, dados);
            } else if ("xlsx".equalsIgnoreCase(formato)) {
                exportarExcel(response, codigo, titulo, dados);
            } else {
                request.setAttribute("codigoAtual", codigo);
                request.setAttribute("tituloAtual", titulo);
                request.setAttribute("dadosRelatorio", dados);
                request.getRequestDispatcher("/Relatorios.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException("Erro ao processar relatório: " + e.getMessage(), e);
        }
    }

    private void exportarPdf(HttpServletResponse response, String codigo, String titulo,
                             List<Map<String, Object>> dados) throws Exception {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=" + codigo + "_Nativo.pdf");

        try (Document doc = new Document(PageSize.A4.rotate())) {
            PdfWriter.getInstance(doc, response.getOutputStream());
            doc.open();

            Font fontTitulo = new Font(Font.HELVETICA, 15, Font.BOLD, new Color(26, 26, 36));
            Paragraph pTitulo = new Paragraph("LANCHONETE DO BOM - " + titulo + "\n\n", fontTitulo);
            pTitulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(pTitulo);

            if (!dados.isEmpty()) {
                Set<String> colunas = dados.get(0).keySet();
                PdfPTable tabela = new PdfPTable(colunas.size());
                tabela.setWidthPercentage(100);

                Font fontHeader = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
                for (String col : colunas) {
                    PdfPCell cell = new PdfPCell(new Phrase(col.replace("_", " "), fontHeader));
                    cell.setBackgroundColor(new Color(230, 57, 70));
                    cell.setPadding(6);
                    tabela.addCell(cell);
                }

                for (Map<String, Object> linha : dados) {
                    for (Object valor : linha.values()) {
                        PdfPCell cell = new PdfPCell(new Phrase(valor != null ? valor.toString() : "-"));
                        cell.setPadding(5);
                        tabela.addCell(cell);
                    }
                }
                doc.add(tabela);
            } else {
                doc.add(new Paragraph("Nenhum registro encontrado para este relatório."));
            }
        }
    }

    private void exportarExcel(HttpServletResponse response, String codigo, String titulo,
                               List<Map<String, Object>> dados) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + codigo + "_Nativo.xlsx");

        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet(codigo);
            Row rowTitulo = sheet.createRow(0);
            rowTitulo.createCell(0).setCellValue(titulo);

            if (!dados.isEmpty()) {
                List<String> colunas = new ArrayList<>(dados.get(0).keySet());
                Row header = sheet.createRow(2);
                for (int i = 0; i < colunas.size(); i++) {
                    header.createCell(i).setCellValue(colunas.get(i).replace("_", " "));
                }

                int rowIdx = 3;
                for (Map<String, Object> linha : dados) {
                    Row row = sheet.createRow(rowIdx++);
                    int colIdx = 0;
                    for (Object val : linha.values()) {
                        if (val instanceof Number) {
                            row.createCell(colIdx++).setCellValue(((Number) val).doubleValue());
                        } else {
                            row.createCell(colIdx++).setCellValue(val != null ? val.toString() : "");
                        }
                    }
                }
                for (int i = 0; i < colunas.size(); i++) {
                    sheet.autoSizeColumn(i);
                }
            }
            wb.write(response.getOutputStream());
        }
    }
}
