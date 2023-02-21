package servlet;

import com.google.gson.Gson;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

@WebServlet(name = "Authorize", value = "/Authorize")
public class Authorize extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        PrintWriter pw =resp.getWriter();
        Map jsonJavaRootObject = new Gson().fromJson(req.getReader().readLine(), Map.class);
        if(jsonJavaRootObject.get("password").equals(getServletContext().getInitParameter("Password")))
            pw.println(new Gson().toJson("You are logged in"));
        else
            pw.println(new Gson().toJson("You entered an incorrect password"));
        pw.close();
    }
}
