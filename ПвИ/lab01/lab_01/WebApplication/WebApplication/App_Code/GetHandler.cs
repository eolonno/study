using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;

namespace WebApplication.App_Code
{
    public class GetHandler : IHttpHandler
    {
        public void ProcessRequest(HttpContext context)
        {
            HttpRequest request = context.Request;
            HttpResponse response = context.Response;
            string ParmA = request.Params["ParmA"];
            string ParmB = request.Params["ParmB"];

            //   http://localhost:60707/d.ayv?ParmA=2&ParmB=9
            if (ParmA != null && ParmB != null)
            {
                response.Write($"Задание 1 - GET http ayv: parmA={ParmA}, parmB={ParmB}");
            }
            else
            {
                response.Write("Get Handler");
            }
                      
        }

        public bool IsReusable
        {
            get { return false; }
        }
    }
}