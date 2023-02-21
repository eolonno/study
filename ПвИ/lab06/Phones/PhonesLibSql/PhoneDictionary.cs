using System.Collections.Generic;
using System.Linq;
using Microsoft.EntityFrameworkCore;

namespace PhonesLibSql
{
    public class PhoneDictionary : IPhoneDictionary
    {
        private readonly AppContext _context;

        public PhoneDictionary(AppContext context)
        {
            _context = context;
        }

        public List<Contact> GetConList()
        {
            var contacts = _context.Contacts.OrderBy(p => p.Surname).ToList();
            return contacts;
        }

        public Contact GetContact(long id)
        {
            return _context.Contacts.Find(id);
        }

        public void Create(Contact item)
        {
            _context.Contacts.Add(item);
            _context.SaveChanges();
        }

        public void Delete(long id)
        {
            var contact = _context.Contacts.FirstOrDefault(p => p.Id.Equals(id));
            _context.Contacts.Remove(contact);
            _context.SaveChanges();
        }

        public void Update(Contact item)
        {
            var contact = _context.Contacts.Find(item.Id);
            contact.Phone = item.Phone;
            contact.Surname = item.Surname;
            _context.Entry(contact).State = EntityState.Modified;
            _context.SaveChanges();
        }
    }
}
