using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Web;
using System.Web.Mvc;

namespace lab5b.Controllers
{
    public class AResearchController : Controller
    {
        //GET: AA - Фильтр экшена
        [F3]
        [Route("aresearch/aa")]
        public void AA()
        {
            StringBuilder result = new StringBuilder("AA");
            Response.Write(result.ToString());
        }
        public class F3Attribute : FilterAttribute, IActionFilter
        {
            public void OnActionExecuted(ActionExecutedContext filterContext)
            {
                filterContext.HttpContext.Response.Write(" OnActionExecuted ");
            }

            public void OnActionExecuting(ActionExecutingContext filterContext)
            {
                filterContext.HttpContext.Response.Write(" OnActionExecuting ");
            }
        }



        // GET: AR - Фильтр результата
        [F4]
        [Route("aresearch/ar")]
        public void AR()
        {
            StringBuilder result = new StringBuilder("AR");
            Response.Write(result.ToString());
        }
        public class F4Attribute : FilterAttribute, IResultFilter
        {
            public void OnResultExecuting(ResultExecutingContext filterContext)
            {
                filterContext.HttpContext.Response.Write(" OnResultExecuting ");
            }
            public void OnResultExecuted(ResultExecutedContext filterContext)
            {
                filterContext.HttpContext.Response.Write(" OnResultExecuted ");
            }

          
        }

        // GET: AE - Фильтр исключения
        [F5]
        [Route("aresearch/ae")]
        public void AE()
        {
            StringBuilder result = new StringBuilder("AE");
            throw new Exception("My exception");


            Response.Write(result.ToString());
        }
        public class F5Attribute : FilterAttribute, IExceptionFilter
        {
            public void OnException(ExceptionContext filterContext)
            {
                filterContext.HttpContext.Response.Write(" OnException ");
                ViewResult viewResult = new ViewResult();
                viewResult.ViewName = "Error";
                filterContext.Result = viewResult;
                filterContext.ExceptionHandled = true;
            }
        }

    }
}