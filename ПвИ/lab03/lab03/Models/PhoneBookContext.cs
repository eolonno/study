using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using Newtonsoft.Json;

namespace lab03.Models
{
    public class PhoneBookContext
    {
        public List<PhoneBook> PhoneBooks { get; set; }
        private readonly string _path;

        public PhoneBookContext()
        {
            PhoneBooks = new List<PhoneBook>();
        }

        public PhoneBookContext(string path)
        {
            _path = path;
            if (!File.Exists(path)) return;

            using (var fs = new StreamReader(path))
            {
                var jsonTextReader = new JsonTextReader(fs);
                var jsonSerializer = new JsonSerializer();
                PhoneBooks = jsonSerializer.Deserialize<List<PhoneBook>>(jsonTextReader);
                PhoneBooks.Sort((p1, p2) => string.Compare(p1.Surname, p2.Surname, StringComparison.Ordinal));
            }
        }
        public void Save()
        {
            var serializer = new JsonSerializer();
            using (var sw = new StreamWriter(_path))
            using (var writer = new JsonTextWriter(sw))
            {
                serializer.Serialize(writer, PhoneBooks);
            }
        }
        public void Add(string surname, string telephone)
        {
            var lastId = PhoneBooks.Max(p => p.Id);
            var phoneBook = new PhoneBook
            {
                Id = lastId + 1, 
                Surname = surname, 
                TelephoneNumber = telephone
            };

            PhoneBooks.Add(phoneBook);
            PhoneBooks.Sort((p1, p2) => string.Compare(p1.Surname, p2.Surname, StringComparison.Ordinal));

            Save();
        }
        public void Update(int id, string surname, string telephone)
        {
            foreach (var record in PhoneBooks.Where(record => record.Id == id))
            {
                record.Surname = surname;
                record.TelephoneNumber = telephone;
                break;
            }

            PhoneBooks.Sort((p1, p2) => string.Compare(p1.Surname, p2.Surname, StringComparison.Ordinal));
            Save();
        }
        public void Delete(int id)
        {
            for (int item = 0; item < PhoneBooks.Count; item++)
            {
                if (PhoneBooks[item].Id == id)
                {
                    PhoneBooks.RemoveAt(item);
                    break;
                }
            }
            PhoneBooks.Sort((p1, p2) => string.Compare(p1.Surname, p2.Surname, StringComparison.Ordinal));
            Save();
        }
    }
}