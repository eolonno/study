using lab03.Models;
using System;
using System.Web.Mvc;

namespace lab03.Controllers
{
    public class DictController : Controller
    {
        PhoneBookContext _phoneBookContext;

        public ActionResult Index()
        {
            _phoneBookContext = new PhoneBookContext(Server.MapPath("~/Models/Data.json"));
            ViewBag.PhoneBooks = _phoneBookContext.PhoneBooks;
            return View();
        }
        [HttpGet]
        public ActionResult Add()
        {
            return View();
        }
        [HttpPost]
        public ActionResult AddSave(string surname, string telephone)
        {
            _phoneBookContext = new PhoneBookContext(Server.MapPath("~/Models/Data.json"));
            _phoneBookContext.Add(surname, telephone);
            ViewBag.PhoneBooks = _phoneBookContext.PhoneBooks;
            return View("Index");
        }
        [HttpGet]
        public ActionResult Update(string UpdSelectedItem)
        {
            ViewBag.Id = UpdSelectedItem;
            _phoneBookContext = new PhoneBookContext(Server.MapPath("~/Models/Data.json"));
            ViewBag.PhoneBooks = _phoneBookContext.PhoneBooks;
            return View();
        }
        [HttpPost]
        public ActionResult UpdateSave(string id, string surname, string telephone)
        {
            _phoneBookContext = new PhoneBookContext(Server.MapPath("~/Models/Data.json"));
            _phoneBookContext.Update(Convert.ToInt32(id), surname, telephone);
            ViewBag.PhoneBooks = _phoneBookContext.PhoneBooks;
            return View("Index");
        }
        public ActionResult Delete(string delSelectedItem)
        {
            ViewBag.Id = delSelectedItem;
            return View();
        }
        [HttpPost]
        public ActionResult DeleteSave(string id)
        {
            _phoneBookContext = new PhoneBookContext(Server.MapPath("~/Models/Data.json"));
            _phoneBookContext.Delete(Convert.ToInt32(id));
            ViewBag.PhoneBooks = _phoneBookContext.PhoneBooks;
            return View("Index");
        }
    }
}