package serzheka.l13;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.GetMethod;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "SssClientRemote", value = "/sss_client_remote")
public class SssClientRemote extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpClient client = new HttpClient();
        GetMethod getMethod = new GetMethod("http://172.16.193.69:8080/AS_3021SEV2/ggg?servlet_name=sss_client_remote");
        int statusCode = client.executeMethod(getMethod);
        if (statusCode != HttpStatus.SC_OK)
            System.out.println("error getting ggg");
        response.getWriter().write(getMethod.getResponseBodyAsString());
    }
}
