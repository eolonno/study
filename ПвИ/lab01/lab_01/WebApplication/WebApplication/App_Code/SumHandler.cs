using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;

namespace WebApplication.App_Code
{
    public class SumHandler : IHttpHandler
    {
        public bool IsReusable
        {
            get { return false; }
        }
        //   http://localhost:60707/sum.ayv?x=2&y=9 postman
        // Задание 4 в файле webclient запуск файла sum.aspx
        public void ProcessRequest(HttpContext context)
        {
            HttpRequest request = context.Request;
            HttpResponse response = context.Response;

            try
            {
                int x = Int32.Parse(request.Params["x"]);
                int y = Int32.Parse(request.Params["y"]);
                response.Write($"Задание 4  POST http ayv: sum = {x + y}");
            }
            catch(Exception ex)
            {
                
            }
        }
    }
}