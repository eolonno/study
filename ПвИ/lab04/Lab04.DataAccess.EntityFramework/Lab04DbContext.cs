using Lab04.DataAccess.EntityFramework.Entities;
using Microsoft.EntityFrameworkCore;

namespace Lab04.DataAccess.EntityFramework;

public class Lab04DbContext : DbContext
{
    public DbSet<PhoneBookRecord> PhoneBook { get; set; }

    public Lab04DbContext(DbContextOptions<Lab04DbContext> options) : base(options) { }

    protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
    {
        optionsBuilder.UseInMemoryDatabase(databaseName: "Lab04");
    }

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<PhoneBookRecord>().HasKey(x => x.Id);
    }
}