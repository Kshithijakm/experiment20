package com.example;

import static org.mockito.Mockito.*;
import java.io.PrintWriter;
import java.io.StringWriter;

import javax.servlet.http.*;
import org.junit.jupiter.api.Test;

public class HelloServletTest {

    @Test
    void testDoGet() throws Exception {

        HelloServlet servlet = new HelloServlet();

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        StringWriter sw = new StringWriter();
        PrintWriter writer = new PrintWriter(sw);

        when(response.getWriter()).thenReturn(writer);

        servlet.doGet(request, response);

        writer.flush();

        String result = sw.toString();

        assert(result.contains("Deployment Successful!"));
        verify(response).setContentType("text/html");
    }
}