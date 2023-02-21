package serzheka.l14;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.io.IOException;
import java.time.LocalTime;

@WebServlet(name = "Jjj", value = "/jjj")
public class Jjj extends HttpServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        if (req.getParameter("method") == null) {
            req.getRequestDispatcher(String.format("%s.jsp", getTimeOfDay())).forward(req, res);
        } else {
            HttpClient client = new HttpClient();
            GetMethod getMethod = new GetMethod(String.format("http://localhost:8080/L14_war_exploded/%s.jsp", getTimeOfDay()));
            int statusCode = client.executeMethod(getMethod);
            if (statusCode != HttpStatus.SC_OK) {
                System.out.println("error getting ggg");
                return;
            }
            System.out.println("From Jjj");
            res.getWriter().write(getMethod.getResponseBodyAsString());
        }
    }

    public static String getTimeOfDay() {
        int hour = LocalTime.now().getHour();
        if (hour < 7) return "night";
        else if (hour < 12) return "morning";
        else if (hour < 18) return "afternoon";
        else return "evening";
    }
}
