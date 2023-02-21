package project.l15;

import javax.servlet.jsp.tagext.TagSupport;
import java.io.IOException;

public class Submit extends TagSupport {
    @Override
    public int doStartTag() {
        try {
            pageContext.getOut().println("<input type=submit value=OK size=20 />&nbsp\n" +
                    "<input type=reset value=Cancel size=20 />");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return EVAL_BODY_INCLUDE;
    }
}
