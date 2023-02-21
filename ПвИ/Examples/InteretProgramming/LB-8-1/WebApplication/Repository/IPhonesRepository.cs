using System.Collections.Generic;
using System.Threading.Tasks;
using WebApplication.Models;

namespace WebApplication.Repository
{
    public interface IPhonesRepository
    {
        Task<List<Phone>> GetPhones();

        Task<Phone> GetPhone(int id);
        
        Task AddPhone(Phone phone);

        Task UpdatePhone(Phone phone);
        
        Task RemovePhone(int id);
    }
}