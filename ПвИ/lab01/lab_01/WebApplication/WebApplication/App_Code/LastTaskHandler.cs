using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;

namespace WebApplication.App_Code
{
    public class LastTaskHandler : IHttpHandler
    {
        public void ProcessRequest(HttpContext context)
        {
            HttpRequest request = context.Request;
            HttpResponse response = context.Response;
            string ParmA = request.Params["x"];
            string ParmB = request.Params["y"];

            //         http://localhost:60707/last.ayv
            //         http://localhost:60707/last.ayv?x=2&y=9 postman post

            if (request.HttpMethod == "POST")
            {
                context.Response.Write($"Задание 5 6 http ayv: parmA={ParmA}, parmB={ParmB}");
            }
            else if(request.HttpMethod == "GET")                
            {
                response.Redirect("index.html"); ;
            }

        }

        public bool IsReusable
        {
            get { return false; }
        }
    }
}