using System.Collections.Generic;

namespace PhonesLib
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
