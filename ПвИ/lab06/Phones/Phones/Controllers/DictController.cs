//using PhonesLib;

using System;
using System.Linq;
using System.Web.Mvc;
using PhonesLibSql;
using Contact = PhonesLibSql.Contact;

namespace Phones.Controllers
{
    public class DictController : Controller
    {
        private readonly IPhoneDictionary phones;
        public DictController(IPhoneDictionary phones)
        {
            this.phones = phones;
        }//внедряем обв конт

        // GET: Dict
        public ActionResult Index()
        {
            var contacts = phones.GetConList();
            return View(contacts);
        }

        // GET: Dict/Add
        public ActionResult Add()
        {
            return View();
        }

        // POST: Dict/AddSave
        [HttpPost]
        public ActionResult AddSave(FormCollection collection)
        {
            try
            {
                var surname = Convert.ToString(collection["Surname"]);
                var phone = Convert.ToString(collection["Phone"]);
                var contacts = phones.GetConList();
                var maxId = contacts.Count > 0 ? contacts.Max(p => p.Id) : 0;
                var contact = new Contact() { Id = maxId + 1, Surname = surname, Phone = phone };
                phones.Create(contact);
                return RedirectToAction("Index");
            }
            catch (Exception e)
            {
                Console.WriteLine(e.Message);
                return View();
            }
        }


        // GET: Dict/Update/Id
        public ActionResult Update(long? id)
        {
            if (id == null)
            {
                return RedirectToAction("Index");
            }
            else
            {
                var contacts = phones.GetConList();
                var contact = contacts.FirstOrDefault(p => p.Id.Equals(id));
                return View(contact);
            }
        }

        // POST: Dict/UpdateSave
        [HttpPost]
        public ActionResult UpdateSave(FormCollection collection)
        {
            try
            {
                var surname = Convert.ToString(collection["Surname"]);
                var phone = Convert.ToString(collection["Phone"]);
                var id = Convert.ToInt64(collection["Id"]);
                var updatedContact = new Contact { Id = id, Phone = phone, Surname = surname };
                phones.Update(updatedContact);
                return RedirectToAction("Index");
            }
            catch
            {
                return View();
            }
        }

        // GET: Dict/Delete/name
        public ActionResult Delete(long? id)
        {
            if (id == null)
            {
                return RedirectToAction("Index");
            }
            else
            {
                var contacts = phones.GetConList();
                var contact = contacts.Where(p => p.Id.Equals(id)).FirstOrDefault();
                return View(contact);
            }
        }

        // POST: Dict/DeleteSave
        [HttpPost]
        public ActionResult DeleteSave(FormCollection collection)
        {
            try
            {
                long id = Convert.ToInt64(collection["Id"]);
                phones.Delete(id);
                return RedirectToAction("Index");
            }
            catch
            {
                return View();
            }
        }

        public ActionResult Partial(Contact item)
        {
            ViewBag.Message = "Это частичное представление.";
            return PartialView(item);
        }
    }
}