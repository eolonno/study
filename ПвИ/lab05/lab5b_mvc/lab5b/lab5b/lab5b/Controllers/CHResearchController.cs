using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Web;
using System.Web.Mvc;

namespace lab5b.Controllers
{
    public class CHResearchController : Controller
    {
        // GET: AD - Cache 5 sec
        [HttpGet]
        [OutputCache(Duration = 5, Location = System.Web.UI.OutputCacheLocation.ServerAndClient)]
        [Route("chresearch/ad")]
        public void AD()
        {
            StringBuilder result = new StringBuilder("AD");
            result.AppendLine(DateTime.UtcNow.ToString());
            Response.Write(result.ToString());
        }

        // POST: AP - cache 7 sec
        [HttpPost]
        [OutputCache(Duration = 7, Location = System.Web.UI.OutputCacheLocation.Server)]
        [Route("chresearch/ap")]
        public void AP(int x, int y)
        {
            StringBuilder result = new StringBuilder("AD ");
            result.AppendLine((x + y).ToString() + "\n");
            result.AppendLine(DateTime.UtcNow.ToString());
            Response.Write(result.ToString());
        }
    }
}