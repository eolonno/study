using MVC16.Models;
using System.IO;
using System.Web;
using System.Web.Mvc;
using System.Web.UI.WebControls;

namespace MVC16.Controllers
{
    public class HomeController : Controller
    {
        FileStream fs;
        Video video = new Video();

        // This action renders the form
        public ActionResult Index()
        {
            return View("Index", video);
        }

        // This action handles the form POST and the upload
        [HttpPost]
        public ActionResult Index(HttpPostedFileBase file)
        {
            if (file != null && file.ContentLength > 0)
            {
                video.NameVideo = Path.GetFileName(file.FileName);
                video.Path = Path.Combine(Server.MapPath("~/App_Data/uploads"), video.NameVideo);
                file.SaveAs(video.Path);
                fs = video.Filestream = new FileStream(video.Path, FileMode.Open, FileAccess.Read);

            }
            return RedirectToAction("Index");
        }
        

        public FileStreamResult GetFile()
        {
            return new FileStreamResult(video.Filestream, "video/mp4");
        }
    }
}