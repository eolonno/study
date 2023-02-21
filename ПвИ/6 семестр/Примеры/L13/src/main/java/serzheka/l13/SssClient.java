package serzheka.l13;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "SssClient", value = "/sss_client")
public class SssClient extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpClient client = new HttpClient();
        GetMethod getMethod = new GetMethod("http://localhost:8080/L13_war_exploded/ggg?firstname=sss_client");
        int statusCode = client.executeMethod(getMethod);
        if (statusCode != HttpStatus.SC_OK)
            System.out.println("error getting ggg");
        response.getWriter().write(getMethod.getResponseBodyAsString());
    }
}
