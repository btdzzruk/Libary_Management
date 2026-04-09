package com.example.library.word;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.BorrowRequest;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class BorrowRequestWordExporter {

    public ByteArrayResource export(BorrowRequest request) {
        try (XWPFDocument doc = new XWPFDocument()) {

            XWPFParagraph title = doc.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);

            XWPFRun run = title.createRun();
            run.setText("PHIẾU MƯỢN SÁCH");
            run.setBold(true);
            run.setFontSize(18);

            createLine(doc, "Mã phiếu: " + request.getCode());
            createLine(doc, "Họ tên: " + request.getFullName());
            createLine(doc, "CCCD: " + request.getCccd());
            createLine(doc, "Mã sách: " + request.getBookCode());
            createLine(doc, "Ngày tạo: " + request.getCreatedAt());

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.write(out);

            return new ByteArrayResource(out.toByteArray());

        } catch (Exception e) {
            throw new NotFoundException("Export lỗi !");
        }
    }

    private void createLine(XWPFDocument doc, String text) {
        XWPFParagraph p = doc.createParagraph();
        p.createRun().setText(text);
    }
}
