using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Text;
using System.Web;
using System.Web.Mvc;

namespace lab05_mvc.Controllers
{
    public class CResearchController : Controller
    {

        public ActionResult Index()
        {
            return View();
        }
        [AcceptVerbs("get", "post")]
        public ActionResult C01()
        {
            var buf = this.Request.BinaryRead(this.Request.ContentLength);
            var body = Encoding.UTF8.GetString(buf);
            
            var reqMethod = Request.HttpMethod; 
            var uri = Request.Url.AbsoluteUri;
            var query = Request.Url.Query;
            var headers = Request.Headers.ToString();

            var result = "Method: " + reqMethod
                                    + "\n<br>Uri: " + uri
                                    + "\n </br><br>Headers: " + headers
                                    + "\n </br><br>Query string: " + query + "</br>";
            if (reqMethod == "POST") 
            { 
                result += "\n <br>Body: " + body + "</br>";
            }

            return Content(result);
        }

        [AcceptVerbs("get", "post")]
        public ActionResult C02()
        {
            var buf = this.Request.BinaryRead(this.Request.ContentLength);
            var body = Encoding.UTF8.GetString(buf);
            var resStatus = Response.StatusCode.ToString();
            var headers = Response.Headers.ToString();
           
            var result = "Satus response: " + resStatus
                                            + "\n </br><br>Headers: " + headers
                                            + "\n <br>Body: " + body + "</br>";

            return Content(result);
        }

    }
}