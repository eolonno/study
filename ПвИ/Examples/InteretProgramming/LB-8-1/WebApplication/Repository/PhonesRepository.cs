using System.Collections.Generic;
using System.Threading.Tasks;
using Microsoft.EntityFrameworkCore;
using WebApplication.Models;

namespace WebApplication.Repository
{
    public class PhonesRepository : IPhonesRepository
    {
        private readonly DatabaseContext _databaseContext;

        public PhonesRepository(DatabaseContext databaseContext)
        {
            _databaseContext = databaseContext;
        }
        
        public async Task<List<Phone>> GetPhones()
        {
            return await _databaseContext.Phones.ToListAsync();
        }

        public async Task<Phone> GetPhone(int id)
        {
            var phone = await _databaseContext.Phones.SingleOrDefaultAsync(x => x.Id == id);

            return phone;
        }

        public async Task AddPhone(Phone phone)
        {
            await _databaseContext.AddAsync(phone);

            await _databaseContext.SaveChangesAsync();
        }

        public async Task UpdatePhone(Phone phone)
        {
            _databaseContext.Update(phone);

            await _databaseContext.SaveChangesAsync();
        }

        public async Task RemovePhone(int id)
        {
            var deletingEntity = await _databaseContext.Phones.SingleOrDefaultAsync(x => x.Id == id);
            if (deletingEntity != null)
            {
                _databaseContext.Remove(deletingEntity);
            }

            await _databaseContext.SaveChangesAsync();
        }
    }
}