using Microsoft.EntityFrameworkCore;
using WebApplication.Models;

namespace WebApplication.Repository
{
    public class DatabaseContext : DbContext
    {
        public DbSet<Phone> Phones { get; set; }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseSqlServer("Server=DESKTOP-0K2DTOA\\SQLEXPRESS;Database=lab8-1;Trusted_Connection=True;");
        }

        protected override void OnModelCreating(ModelBuilder modelBuilder)
        {
            modelBuilder.Entity<Phone>().HasKey(x => x.Id);
        }
    }
}