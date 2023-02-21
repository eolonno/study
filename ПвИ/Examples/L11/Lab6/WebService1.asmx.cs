using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.Services;

namespace Lab6
{
    [WebService(Namespace = "http://sps.by/")]
    [WebServiceBinding(ConformsTo = WsiProfiles.BasicProfile1_1)]
    [System.ComponentModel.ToolboxItem(false)]
    public class WebService1 : System.Web.Services.WebService
    {
        [WebMethod(Description = "sum")]
        public int Sum(int x, int y)
        {
            return x + y;
        }

        [WebMethod(Description = "sub")]
        public int Sub(int x, int y)
        {
            return x - y;
        }

        [WebMethod(Description = "mul")]
        public int Mul(int x, int y)
        {
            return x * y;
        }

        [WebMethod(Description = "add", EnableSession = true)]
        public void Add(string x)
        {
            this.Session["key"] = x;
        }

        [WebMethod(Description = "get", EnableSession = true)]
        public string Get()
        {
            if (this.Session["key"] != null)
                return this.Session["key"].ToString();
            else
                return "Not found";
        }
    }
}
