using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Web.Http;

namespace lab3_2.Controllers
{
    public class WebController : ApiController
    {
        private static List<string> entries = new List<string> {"obj1", "obj2", "obj3"};

        [HttpGet]
        public IEnumerable<string> GetParams(string par1, string par2)
        {
            return new List<string> {"Method: GET ", "par1 = " + par1, "par2 = " + par2 };
        }

        [HttpPost]
        public IEnumerable<string> PostParams(string par1, string par2)
        {
            string sum = "0";
            try
            {
                sum = (Int32.Parse(par1) + Int32.Parse(par2)).ToString();
            }
            catch {
                sum = "-1";
            }
            return new List<string> { "Method POST", "par1 = " + par1, "par2 = " + par2,  "Sum = " + sum, sum};
        }

        [HttpPut]
        public IEnumerable<string> PutParams(string par1, string par2)
        {
            return new List<string> { "Method PUT", "par1 = " + par1, "par2 = " + par2 };
        }
    }


}