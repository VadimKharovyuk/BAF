package com.example.fakebaf.contract;

import com.example.fakebaf.company.BafCompany;
import com.openhtmltopdf.outputdevice.helper.BaseRendererBuilder.FontStyle;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Делает PDF договора: Thymeleaf заполняет HTML, openhtmltopdf превращает его в PDF
@Service
@RequiredArgsConstructor
public class ContractPdfService {

    private static final String FONTS = "/net/sf/jasperreports/fonts/dejavu/";

    private final TemplateEngine templateEngine;

    public byte[] render(BafCompany company, BafContract contract) throws IOException {
        Context context = new Context();
        context.setVariable("company", company);
        context.setVariable("contract", contract);
        String html = templateEngine.process("contract", context);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfRendererBuilder builder = new PdfRendererBuilder();
        addFont(builder, "DejaVuSans.ttf", 400);
        addFont(builder, "DejaVuSans-Bold.ttf", 700);
        builder.withHtmlContent(html, null);
        builder.toStream(out);
        builder.run();
        return out.toByteArray();
    }

    private void addFont(PdfRendererBuilder builder, String file, int weight) {
        builder.useFont(() -> getClass().getResourceAsStream(FONTS + file),
                "DejaVu", weight, FontStyle.NORMAL, true);
    }
}
