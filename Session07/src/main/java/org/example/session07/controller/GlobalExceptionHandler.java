package org.example.session07.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        String message = ex.getMessage();

        if (message != null) {
            String lower = message.toLowerCase();
            if (lower.contains("exceeds maximum size") || lower.contains("size exceeds")) {
                model.addAttribute("errorMessage", "File quá lớn");
                return "error/upload-error";
            }
        }

        if (ex.getCause() != null && ex.getCause().getMessage() != null) {
            String causeMessage = ex.getCause().getMessage().toLowerCase();
            if (causeMessage.contains("exceeds maximum size") || causeMessage.contains("size exceeds")) {
                model.addAttribute("errorMessage", "File quá lớn");
                return "error/upload-error";
            }
        }

        model.addAttribute("errorMessage", "Lỗi hệ thống khi xử lý upload");
        return "error/upload-error";
    }
}
