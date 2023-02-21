using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;

namespace WebApplication.App_Code
{
    public class MulHandler : IHttpHandler
    {
        public bool IsReusable
        {
            get { return false; }
        }

        public void ProcessRequest(HttpContext context)
        {
            HttpRequest request = context.Request;
            HttpResponse response = context.Response;

            //          POST        http://localhost:60707/mul.ayv
            //          Body->Form-Data->x = ... y = ...
            try
            {
                int x = Int32.Parse(request.Params["x"]);
                int y = Int32.Parse(request.Params["y"]);
                response.Write($"POST http ayv: x={x}, y={y}| mul = {x * y}");
            }
            catch (Exception ex)
            {

            }
        }
    }
}