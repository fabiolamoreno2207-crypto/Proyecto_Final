package edu.unam.practica_uno.system.util;

import com.lowagie.text.Document;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractPdfView;

import java.awt.*;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

@Component("usuarios/usuarios-pdf")
public class UsuariosPdf extends AbstractPdfView {
    @Override
    protected void buildPdfDocument(Map<String, Object> model,
                                    Document document,
                                    PdfWriter writer,
                                    HttpServletRequest request,
                                    HttpServletResponse response) throws Exception {

        List<UserInfoDTO> datos=(List<UserInfoDTO>)model.get("datos");
        String ruta=((String)model.get("ruta"));
        String rutaAlm=ruta+"temp.pdf";
        PdfWriter.getInstance(document,new FileOutputStream(rutaAlm));
        document.open();
        PdfPTable tabla=new PdfPTable(3);
        PdfPCell celda=new PdfPCell(new Phrase("Nombre"));
        celda.setBackgroundColor(new Color(167,218,255));
        celda.setPadding(8f);
        tabla.addCell(celda);
        tabla.addCell("Email");
        tabla.addCell("Rol");

        for(UserInfoDTO cl:datos){
            tabla.addCell(cl.getUseName());
            tabla.addCell(cl.getUseEmail());
            if (cl.getRole() != null) {
                tabla.addCell(cl.getRole().getUsrRoleName());
            } else {
                tabla.addCell("Sin rol");
            }
        }
        document.add(tabla);
        document.close();
    }
}