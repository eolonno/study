package servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import context.CommentContext;
import model.CommentModel;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet(name = "Comment", value = "/Comment")
public class Comment extends HttpServlet {
    private CommentContext context;

    @Override
    public void init() {
        try {
            context = new CommentContext();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Gson gson = new GsonBuilder().setDateFormat("MM/dd/yyyy").create();
            String json = gson.toJson(context.getComments(Integer.parseInt(req.getParameter("id"))));
            resp.getWriter().write(json);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        CommentModel comment = new Gson().fromJson(req.getReader().readLine(), CommentModel.class);
        try {
            comment.setStamp(new Date(System.currentTimeMillis()));
            context.addComment(comment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        CommentModel comment = new Gson().fromJson(req.getReader().readLine(), CommentModel.class);
        try {
            context.updateComment(comment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        CommentModel comment = new Gson().fromJson(req.getReader().readLine(), CommentModel.class);
        try {
            context.deleteComment(comment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
