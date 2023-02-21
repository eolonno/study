using Lab04.DataAccess.EntityFramework.Entities;

namespace Lab04.Services.Interfaces;

public interface IPhoneBookService
{
    public IEnumerable<PhoneBookRecord> GetAll();

    public void Add(string firstName, string phoneNumber);

    public void Update(Guid id, string firstName, string phoneNumber);

    public void Delete(Guid id);
}