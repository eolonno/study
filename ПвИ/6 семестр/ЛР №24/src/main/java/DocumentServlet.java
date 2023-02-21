import com.dropbox.core.DbxException;
import com.dropbox.core.v2.files.FileMetadata;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static JSP.Constants.*;

@WebServlet("/DocumentServlet")
public class DocumentServlet extends HttpServlet {

    public DocumentServlet() {
        super();
        System.out.println("Class " + this.getClass().getSimpleName());
    }

    @Override
    public void init() {
        System.out.println("INIT " + this.getClass().getSimpleName());

        try { BaseDBApiImplementation.init(); }
        catch (DbxException e) { e.printStackTrace(); }
    }

    @Override
    protected void service(final HttpServletRequest req, final HttpServletResponse resp) {

        String task = req.getParameter("TASK");

        switch(task) {

            case "1": {
                try {
                    BaseDBApiImplementation.createDirectory(DIR_NAME);
                    resp.getWriter().write("<p><h2>Folder created successfully!</h2></p>");
                }
                catch (DbxException | IOException e) { e.printStackTrace(); }
            }
            break;

            case "2": {
                try {
                    BaseDBApiImplementation.upload(LOCAL_FILE_PATH, FILE_PATH);
                    resp.getWriter().write("<p><h2>File uploaded successfully!</h2></p>");
                }

                catch (IOException | DbxException e) { e.printStackTrace(); }
            }
            break;

            case "3": {
                try {
                    BaseDBApiImplementation.download(FILE_PATH);
                    resp.getWriter().write("<p><h2>File downloaded successfully to " +
                            FILE_PATH + "</h2></p>");
                }
                catch (DbxException | IOException e) { e.printStackTrace(); }
            }
            break;

            case "4": {
                try {
                    System.out.println("FROM: " + FILE_PATH + ";" + "TO: " + COPY_PATH );
                    BaseDBApiImplementation.copyFile(FILE_PATH, COPY_PATH); //from, to
                    resp.getWriter().write("<p><h2>File has been copied from " +
                            FILE_PATH + ";" + " TO: " + COPY_PATH + "</h2></p>");
                }
                catch (DbxException | IOException e) { e.printStackTrace(); }
            }
            break;
        }
    }

    public void destroy(){ System.out.println("DESTROY " + this.getClass().getSimpleName()); }
}
