
package by.javaguru.git.mergeexperience;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/topic-details")
public class TopicDetailsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        String topic = request.getParameter("topic");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        if ("SERVLET".equals(topic)) {

            out.println("<h1>HttpServlet</h1>");

            out.println("<h2>Что такое Servlet?</h2>");
            out.println("<p>Servlet — это Java-класс, который обрабатывает HTTP-запросы "
                    + "от клиента и формирует HTTP-ответы.</p>");

            out.println("<h2>Как работает Servlet?</h2>");
            out.println("<p>1. Браузер отправляет HTTP-запрос.</p>");
            out.println("<p>2. Tomcat принимает запрос и передаёт его Servlet.</p>");
            out.println("<p>3. Servlet обрабатывает запрос.</p>");
            out.println("<p>4. Servlet отправляет ответ браузеру.</p>");

            out.println("<h2>Основные методы</h2>");
            out.println("<p>doGet() — обрабатывает GET-запросы.</p>");
            out.println("<p>doPost() — обрабатывает POST-запросы.</p>");

        } else {
            out.println("<h1>Функционал не реализован</h1>");
        }

        out.println("<br><a href='module1'>Вернуться к темам</a>");
        out.println("</body></html>");
    }
}
