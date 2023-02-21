using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;

namespace WebApplication.App_Code
{
    public class PostHandler : IHttpHandler
    {
        public void ProcessRequest(HttpContext context)
        {
            HttpRequest request = context.Request;
            HttpResponse response = context.Response;
            string ParmA = request.Params["ParmA"];
            string ParmB = request.Params["ParmB"];
            //  http://localhost:60707/d.vpa?ParmA=2&ParmB=9 postman

            if (ParmA != null && ParmB != null)
            {
                context.Response.Write($"Задание 2 - POST http vpa: parmA={ParmA}, parmB={ParmB}");
            }
            else
            {
                response.Write("Post Handler"); ;
            }
       
        }

        public bool IsReusable
        {
            get { return false; }
        }
    }
}