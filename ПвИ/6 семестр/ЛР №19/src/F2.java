import javax.servlet.*;
import java.io.IOException;

public class F2 implements Filter {
    public void destroy() {
        System.out.println("F2: destroy");
    }

    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws ServletException, IOException {

        System.out.println("F2: doFilter");

        if(req.getParameter("CBean") == null) {
            RequestDispatcher requestDispatcher = req.getRequestDispatcher("/error.jsp" );
            requestDispatcher.forward(req, resp);
        }

        chain.doFilter(req, resp);

    }

    public void init(FilterConfig config) throws ServletException {
        System.out.println("F2: init");
    }
}