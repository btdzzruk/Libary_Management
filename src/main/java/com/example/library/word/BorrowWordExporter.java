package com.example.library.word;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.Borrow;
import org.apache.poi.xwpf.usermodel.*;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class BorrowWordExporter {

    public ByteArrayResource export(Borrow borrow) {
        try (XWPFDocument doc = new XWPFDocument()) {

            XWPFParagraph title = doc.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);

            XWPFRun run = title.createRun();
            run.setText("PHIẾU MƯỢN SÁCH (ĐÃ DUYỆT)");
            run.setBold(true);
            run.setFontSize(18);

            createLine(doc, "Mã phiếu: " + borrow.getId());
            createLine(doc, "Họ tên: " + borrow.getMember().getFullName());
            createLine(doc, "CCCD: " + borrow.getMember().getCccd());
            createLine(doc, "Mã sách: " + borrow.getBook().getCode());
            createLine(doc, "Tên sách: " + borrow.getBook().getTitle());
            createLine(doc, "Ngày mượn: " + borrow.getBorrowDate());
            createLine(doc, "Hạn trả: " + borrow.getDueDate());
            createLine(doc, "Trạng thái: " + borrow.getStatus());

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.write(out);

            return new ByteArrayResource(out.toByteArray());

        } catch (Exception e) {
            throw new NotFoundException("Export Borrow Word lỗi!");
        }
    }

    private void createLine(XWPFDocument doc, String text) {
        XWPFParagraph p = doc.createParagraph();
        p.createRun().setText(text);
    }
}