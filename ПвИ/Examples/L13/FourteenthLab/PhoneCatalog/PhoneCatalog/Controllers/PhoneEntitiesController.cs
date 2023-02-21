using System;
using System.Collections.Generic;
using System.Data;
using System.Data.Entity;
using System.Linq;
using System.Net;
using System.Web;
using System.Web.Mvc;
using PhoneCatalog.Models;

namespace PhoneCatalog.Controllers
{
    public class PhoneEntitiesController : Controller
    {
        private PhoneContext db = new PhoneContext();

        // GET: PhoneEntities
        public ActionResult Index()
        {
            return View(db.Phones.ToList());
        }

        // GET: PhoneEntities/Details/5
        public ActionResult Details(string id)
        {
            if (id == null)
            {
                return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            }
            PhoneEntity phoneEntity = db.Phones.Find(id);
            if (phoneEntity == null)
            {
                return HttpNotFound();
            }
            return View(phoneEntity);
        }

        // GET: PhoneEntities/Create
        public ActionResult Create()
        {
            return View();
        }

        // POST: PhoneEntities/Create
        // To protect from overposting attacks, please enable the specific properties you want to bind to, for 
        // more details see http://go.microsoft.com/fwlink/?LinkId=317598.
        [HttpPost]
        [ValidateAntiForgeryToken]
        public ActionResult Create([Bind(Include = "Phone,LastName,Name,BDay")] PhoneEntity phoneEntity)
        {
            if (ModelState.IsValid)
            {
                db.Phones.Add(phoneEntity);
                db.SaveChanges();
                return RedirectToAction("Index");
            }

            return View(phoneEntity);
        }

        // GET: PhoneEntities/Edit/5
        public ActionResult Edit(string id)
        {
            if (id == null)
            {
                return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            }
            PhoneEntity phoneEntity = db.Phones.Find(id);
            if (phoneEntity == null)
            {
                return HttpNotFound();
            }
            return View(phoneEntity);
        }

        // POST: PhoneEntities/Edit/5
        // To protect from overposting attacks, please enable the specific properties you want to bind to, for 
        // more details see http://go.microsoft.com/fwlink/?LinkId=317598.
        [HttpPost]
        [ValidateAntiForgeryToken]
        public ActionResult Edit([Bind(Include = "Phone,LastName,Name,BDay")] PhoneEntity phoneEntity)
        {
            if (ModelState.IsValid)
            {
                db.Entry(phoneEntity).State = EntityState.Modified;
                db.SaveChanges();
                return RedirectToAction("Index");
            }
            return View(phoneEntity);
        }

        // GET: PhoneEntities/Delete/5
        public ActionResult Delete(string id)
        {
            if (id == null)
            {
                return new HttpStatusCodeResult(HttpStatusCode.BadRequest);
            }
            PhoneEntity phoneEntity = db.Phones.Find(id);
            if (phoneEntity == null)
            {
                return HttpNotFound();
            }
            return View(phoneEntity);
        }

        // POST: PhoneEntities/Delete/5
        [HttpPost, ActionName("Delete")]
        [ValidateAntiForgeryToken]
        public ActionResult DeleteConfirmed(string id)
        {
            PhoneEntity phoneEntity = db.Phones.Find(id);
            db.Phones.Remove(phoneEntity);
            db.SaveChanges();
            return RedirectToAction("Index");
        }

        protected override void Dispose(bool disposing)
        {
            if (disposing)
            {
                db.Dispose();
            }
            base.Dispose(disposing);
        }
    }
}
