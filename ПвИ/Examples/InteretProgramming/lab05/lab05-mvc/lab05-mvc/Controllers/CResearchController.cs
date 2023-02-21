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

            string result;
            var buf = this.Request.BinaryRead(this.Request.ContentLength);
            var body = Encoding.UTF8.GetString(buf);
            
            string reqMethod = Request.HttpMethod; 
            string uri = Request.Url.AbsoluteUri;
            string query = Request.Url.Query;
            string heders = Request.Headers.ToString();

            result = "Method: " + reqMethod
                + "\n<br>Uri: " + uri
                + "\n </br><br>Headers: " + heders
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
            string result;
            var buf = this.Request.BinaryRead(this.Request.ContentLength);
            var body = Encoding.UTF8.GetString(buf);
            string resStatus = Response.StatusCode.ToString();
            string heders = Response.Headers.ToString();
           
            result = "Satus response: " + resStatus
                + "\n </br><br>Headers: " + heders
                + "\n <br>Body: " + body + "</br>";

            return Content(result);
        }

    }
}