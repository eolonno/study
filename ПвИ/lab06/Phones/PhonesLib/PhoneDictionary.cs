using Newtonsoft.Json;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;

namespace PhonesLib
{
    public class PhoneDictionary : IPhoneDictionary
    {
        readonly string path = "D:/data.json";

        public List<Contact> GetConList()
        {

            using (var r = new StreamReader(path))
            {
                var json = r.ReadToEnd();
                var contacts = JsonConvert.DeserializeObject<List<Contact>>(json);
                return contacts;
            }
        }

        public Contact GetContact(long id)
        {
            var contacts = GetConList();
            var contact = contacts.FirstOrDefault(p => p.Id.Equals(id));
            return contact;
        }

        public void Create(Contact item)
        {
            var contacts = GetConList();
            contacts.Add(item);
            var convertedJson = JsonConvert.SerializeObject(contacts, Formatting.Indented);
            using (var w = new StreamWriter(path, false, Encoding.Default))
            {
                w.WriteLine(convertedJson);
            }
        }

        public void Delete(long id)
        {
            var contacts = GetConList();
            var contact = contacts.FirstOrDefault(p => p.Id.Equals(id));
            contacts.Remove(contact);
            var convertedJson = JsonConvert.SerializeObject(contacts, Formatting.Indented);
            using (var w = new StreamWriter(path, false, Encoding.Default))
            {
                w.WriteLine(convertedJson);
            }
        }

        public void Update(Contact item)
        {
            var contacts = GetConList();
            var contact = contacts.FirstOrDefault(p => p.Id.Equals(item.Id));
            contacts.Remove(contact);
            contacts.Add(item);
            var convertedJson = JsonConvert.SerializeObject(contacts, Formatting.Indented);
            using (var w = new StreamWriter(path, false, Encoding.Default))
            {
                w.WriteLine(convertedJson);
            }
        }
    }
}
