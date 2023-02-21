using Lab04.DataAccess.EntityFramework;
using Lab04.DataAccess.EntityFramework.Entities;
using Lab04.Services.Interfaces;
using Microsoft.EntityFrameworkCore;

namespace Lab04.Services;

public class PhoneBookService : IPhoneBookService
{
    private readonly Lab04DbContext _dbContext;

    public PhoneBookService(Lab04DbContext dbContext)
    {
        _dbContext = dbContext;
    }

    public IEnumerable<PhoneBookRecord> GetAll()
    {
        var phoneBook = _dbContext.PhoneBook
            .AsNoTracking()
            .ToList();

        return phoneBook;
    }

    public void Add(string firstName, string phoneNumber)
    {
        _dbContext.PhoneBook.Add(new PhoneBookRecord
        {
            Id = Guid.NewGuid(),
            FirstName = firstName,
            PhoneNumber = phoneNumber
        });

        _dbContext.SaveChanges();
    }

    public void Update(Guid id, string firstName, string phoneNumber)
    {
        var entry = _dbContext.PhoneBook.FirstOrDefault(x => x.Id == id);

        entry!.FirstName = firstName;
        entry.PhoneNumber = phoneNumber;

        _dbContext.SaveChanges();
    }

    public void Delete(Guid id)
    {
        var entry = _dbContext.PhoneBook.FirstOrDefault(x => x.Id == id);
            
        _dbContext.PhoneBook.Remove(entry!);
        _dbContext.SaveChanges();

    }
}