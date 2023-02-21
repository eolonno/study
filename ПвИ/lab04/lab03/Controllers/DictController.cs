using lab03.Models;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.Mvc;
using Lab04.Services;

namespace lab03.Controllers
{
    public class DictController : Controller
    {
        private PhoneBookService _phoneBookService;

        public DictController()
        {
            _phoneBookService = new PhoneBookService();
        }

        public ActionResult Index()
        {
            ViewBag.PhoneBooks = _phoneBookService.GetAll();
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
            _phoneBookService.Add(surname, telephone);
            ViewBag.PhoneBooks = _phoneBookService.PhoneBooks;
            return View("Index");
        }

        [HttpGet]
        public ActionResult Update(string UpdSelectedItem)
        {
            ViewBag.Id = UpdSelectedItem;
            ViewBag.PhoneBooks = _phoneBookService.GetAll();
            return View();
        }

        [HttpPost]
        public ActionResult UpdateSave(string id, string surname, string telephone)
        {
            _phoneBookService.Update(Guid.Parse(id), surname, telephone);
            ViewBag.PhoneBooks = _phoneBookService.GetAll();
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
            _phoneBookService.Delete(Guid.Parse(id));
            ViewBag.PhoneBooks = _phoneBookService.GetAll();
            return View("Index");
        }
    }
}