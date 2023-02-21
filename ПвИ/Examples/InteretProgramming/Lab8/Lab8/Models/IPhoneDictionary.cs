using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Lab8
{
    public interface IPhoneDictionary
    {
        List<Phones> selectAll();
        Phones selectById(int id);
        bool insert(string name, string phoneNumber);
        bool update(int? id, string name, string phoneNumber);
        bool delete(int? id);
    }
}
