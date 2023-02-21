package project.l15;

import javax.servlet.jsp.tagext.TagSupport;
import java.io.IOException;

public class Sex extends TagSupport {
    @Override
    public int doStartTag() {
        try {
            pageContext.getOut().println("<p>Sex: </p>\n" +
                    "<input name=sex type=radio value=male checked />" +
                    "<label>Male</label><br>\n" +
                    "<input name=sex type=radio value=female />" +
                    "<label>Female</label><br>");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return EVAL_BODY_INCLUDE;
    }
}
