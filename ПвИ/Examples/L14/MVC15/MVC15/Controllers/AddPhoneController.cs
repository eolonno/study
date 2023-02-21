using MVC15.Models;
using MVC15.Models;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Web.Http;

namespace MVC15.Controllers
{
    public class AddPhoneController : ApiController
    {
        DB db = new DB();

        [HttpGet]
        public IEnumerable<PhoneCatalog> Get()
        {
            return db.Phones;
        }

        [HttpGet]
        public PhoneCatalog Get(int id)
        {
            return db.Phones.Find(id);
        }

        [HttpPost]
        public void Post([FromBody]PhoneCatalog phone)
        {
            db.Phones.Add(phone);
            db.SaveChanges();
        }

        [HttpPut]
        public void Update(int id, [FromBody]PhoneCatalog phone)
        {
            PhoneCatalog phone2 = db.Phones.First(x => x.PhoneCatalogId == id);
            phone2.Phone = phone.Phone;
            db.SaveChanges();
        }

        [HttpDelete]
        public void Delete(int id)
        {
            PhoneCatalog phone = db.Phones.Find(id);
            if (phone != null)
            {
                db.Phones.Remove(phone);
                db.SaveChanges();
            }
        }
    }
}
