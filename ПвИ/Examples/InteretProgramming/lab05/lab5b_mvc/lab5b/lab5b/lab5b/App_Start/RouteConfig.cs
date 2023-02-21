using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.Mvc;
using System.Web.Routing;

namespace lab5b
{
    public class RouteConfig
    {
        public static void RegisterRoutes(RouteCollection routes)
        {
            routes.IgnoreRoute("{resource}.axd/{*pathInfo}");

            routes.MapMvcAttributeRoutes(); // Use Attribute Routes

            /*routes.MapRoute(
               name: "M042",
               url: "it/{email}/",
               defaults: new { controller = "MResearch", action = "M05" },
               constraints: new { email = @"^[\w-\.]+@([\w-]+\.)+[\w-]{2,4}$" }

           );*/

            routes.MapRoute(
                name: "Default",
                url: "{controller}/{action}/{id}",
                defaults: new { controller = "MResearch", action = "M01B", id = UrlParameter.Optional }
            );
           
        }
    }
}
