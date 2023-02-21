package servlet;

import com.google.gson.Gson;
import context.ReferenceContext;
import model.ReferenceModel;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "Reference", value = "/Reference")
public class Reference extends HttpServlet {
    private ReferenceContext context;

    @Override
    public void init() {
        try {
            context = new ReferenceContext();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            StringBuilder sessionId = new StringBuilder();
            if (req.getCookies() != null)
                for (Cookie cookie : req.getCookies())
                    if (cookie.getName().equals("JSESSIONID")) {
                        sessionId.append(cookie.getValue());
                        break;
                    }
            resp.setHeader("sessionId", sessionId.toString());
            String json = new Gson().toJson(context.getReferences(req.getParameter("filter")));
            resp.getWriter().write(json);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ReferenceModel reference = new Gson().fromJson(req.getReader().readLine(), ReferenceModel.class);
        try {
            context.addReferences(reference);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ReferenceModel reference = new Gson().fromJson(req.getReader().readLine(), ReferenceModel.class);
        try {
            context.updateReferences(reference);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ReferenceModel reference = new Gson().fromJson(req.getReader().readLine(), ReferenceModel.class);
        try {
            context.deleteReference(reference);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
