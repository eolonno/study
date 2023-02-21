using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PhonesLibSql
{
    public interface IPhoneDictionary
    {
        List<Contact> GetConList();
        Contact GetContact(long id);
        void Create(Contact item);
        void Update(Contact item);
        void Delete(long id);
    }
}
