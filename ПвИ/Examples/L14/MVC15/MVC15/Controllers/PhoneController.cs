using MVC15.Models;
using MVC15.Models;
using System.Data.Entity.Migrations;
using System.Linq;
using System.Web.Mvc;

namespace MVC15.Controllers
{
    public class PhoneController : Controller
    {
        [HttpGet]
        public ActionResult Add()
        {
            return View(new PhoneCatalog());
        }

        [HttpPost]
        public ActionResult Add(PhoneCatalog model)
        {
            using (DB db = new DB())
            {
                db.Phones.Add(model);
                db.SaveChanges();
            }
            return RedirectToAction("Browse");
        }

        [HttpGet]
        public ActionResult Browse()
        {
            using (DB db = new DB())
            {
                return View(db.Phones.ToList());
            };
        }

        [HttpGet]
        public ActionResult Update(int id)
        {
            using (DB db = new DB())
            {
                var updatePhone = db.Phones.SingleOrDefault(x => x.PhoneCatalogId == id);
                return View(updatePhone);
            }
        }

        [HttpPost]
        public ActionResult Update(PhoneCatalog model)
        {
            using (DB db = new DB())
            {
                db.Phones.AddOrUpdate(model);
                db.SaveChanges();
            }
            return RedirectToAction("Browse");
        }

        [HttpGet]
        public ActionResult Delete(int id)
        {
            using (DB db = new DB())
            {
                var phone = db.Phones.SingleOrDefault(x => x.PhoneCatalogId == id);
                db.Phones.Remove(phone);
                db.SaveChanges();
                return RedirectToAction("Browse");
            }
        }
    }
}