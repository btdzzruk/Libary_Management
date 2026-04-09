package com.example.library.word;

import com.example.library.exception.NotFoundException;
import com.example.library.model.entity.Borrow;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Component
public class BorrowHistoryWordExporter {

    public ByteArrayResource export(List<Borrow> borrows) {
        try (XWPFDocument doc = new XWPFDocument()) {

            XWPFParagraph title = doc.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);

            XWPFRun run = title.createRun();
            run.setText("LỊCH SỬ MƯỢN SÁCH");
            run.setBold(true);
            run.setFontSize(18);

            for (Borrow b : borrows) {
                createLine(doc, "------------------------");
                createLine(doc, "Tên: " + b.getMember().getFullName());
                createLine(doc, "Sách: " + b.getBook().getTitle());
                createLine(doc, "Ngày mượn: " + b.getBorrowDate());
                createLine(doc, "Hạn trả: " + b.getDueDate());
                createLine(doc, "Ngày trả: " + b.getReturnDate());
                createLine(doc, "Trạng thái: " + b.getStatus());
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            doc.write(out);

            return new ByteArrayResource(out.toByteArray());

        } catch (Exception e) {
            throw new NotFoundException("Export lịch sử lỗi !");
        }
    }

    private void createLine(XWPFDocument doc, String text) {
        XWPFParagraph p = doc.createParagraph();
        p.createRun().setText(text);
    }
}