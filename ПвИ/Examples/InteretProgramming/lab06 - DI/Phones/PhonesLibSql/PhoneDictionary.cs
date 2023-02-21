using Newtonsoft.Json;
using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Web;

namespace PhonesLibSql
{
    public class PhoneDictionary : IPhoneDictionary<Contact>
    {
        public List<Contact> GetConList()
        {
            using (var db = new AppContext())
            {
                List<Contact> contacts = db.Contacts.OrderBy(p => p.Surname).ToList();
                return contacts;
            }
        }

        public Contact GetContact(long id)
        {
            Contact contact;
            using (var db = new AppContext())
            {
                contact = db.Contacts.Find(id);
                return contact;
            }
        }

        public void Create(Contact item)
        {
            using (var db = new AppContext())
            {
                db.Contacts.Add(item);
                db.SaveChanges();
            }
        }

        public void Delete(long id)
        {
            using (var db = new AppContext())
            {
                Contact contact = db.Contacts.FirstOrDefault(p => p.Id.Equals(id));
                db.Contacts.Remove(contact);
                db.SaveChanges();
            }
        }

        public void Update(Contact item)
        {
            using (AppContext db = new AppContext())
            {
                var contact = db.Contacts.Find(item.Id);
                contact.Phone = item.Phone;
                contact.Surname = item.Surname;
                db.Entry(contact).State = System.Data.Entity.EntityState.Modified;
                db.SaveChanges();
            }
        }
    }
}
