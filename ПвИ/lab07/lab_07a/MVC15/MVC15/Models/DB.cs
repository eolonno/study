
using Microsoft.EntityFrameworkCore;

namespace MVC15.Models
{
    public class DB : DbContext
    {
        public DB() : base() { }

        public virtual DbSet<PhoneCatalog> Phones { get; set; }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseInMemoryDatabase("Lab7a");
        }
    }
}