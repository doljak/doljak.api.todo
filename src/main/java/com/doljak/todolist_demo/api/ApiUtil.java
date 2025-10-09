package com.doljak.todolist_demo.api;

import org.springframework.web.context.request.NativeWebRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public final class ApiUtil {
    private ApiUtil() {}

    public static void setExampleResponse(NativeWebRequest request, String contentType, String example) {
        if (request == null || contentType == null || example == null) return;
        HttpServletResponse response = request.getNativeResponse(HttpServletResponse.class);
        if (response == null) return;
        try {
            if (!response.isCommitted()) {
                response.setCharacterEncoding("UTF-8");
                response.setContentType(contentType);
                try (PrintWriter writer = response.getWriter()) {
                    writer.print(example);
                    writer.flush();
                }
            }
        } catch (IOException ignored) {
            // silencioso para não quebrar fluxo
        }
    }
}
