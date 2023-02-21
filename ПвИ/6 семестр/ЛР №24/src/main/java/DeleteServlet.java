import com.dropbox.core.DbxException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static JSP.Constants.COPY_PATH;
import static JSP.Constants.DIR_NAME;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    public DeleteServlet() {
        super();
        System.out.println("Class " + this.getClass().getSimpleName());
    }

    @Override
    public void init() {
        System.out.println("INIT " + this.getClass().getSimpleName());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            BaseDBApiImplementation.delete(DIR_NAME);
            resp.getWriter().write("<p><h2>Deleted dir //Tomcat from DropBox</h2></p>");
            System.out.println("Deleted dir //Tomcat from DropBox");
        }
        catch (DbxException e) { e.printStackTrace(); }

        try {
            BaseDBApiImplementation.delete(COPY_PATH);
            resp.getWriter().write("<p><h2>Deleted file \"Hello Dropbox.txt\" from root dir of DropBox</h2></p>");
            System.out.println("Deleted file \"Hello Dropbox.txt\" from root dir of DropBox");
        }
        catch (DbxException e) { e.printStackTrace(); }
    }

    public void destroy(){ System.out.println("DESTROY " + this.getClass().getSimpleName()); }
}
