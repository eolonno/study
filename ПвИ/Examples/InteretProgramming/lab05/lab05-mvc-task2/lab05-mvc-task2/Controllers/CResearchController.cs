using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.Mvc;

namespace lab05_mvc_task2.Controllers
{
    public class CResearchController : Controller
    {
        public ActionResult Index()
        {
            return View();
        }

        [AcceptVerbs("post","get")]
        public ActionResult C01()
        {
            HttpContextBase c = this.HttpContext;
            HttpRequestBase rq = c.Request;
            ViewBag.Request = rq;
            return View();
        }

        [AcceptVerbs("post", "get")]
        public ActionResult C02()
        {
            HttpContextBase c = this.HttpContext;
            HttpResponseBase rs = c.Response;
            HttpRequestBase rq = c.Request;
            ViewBag.Response = rs;
            ViewBag.Request = rq;
            return View();
        }
    }
}