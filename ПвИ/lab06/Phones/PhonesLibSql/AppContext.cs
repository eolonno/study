using Microsoft.EntityFrameworkCore;

namespace PhonesLibSql
{
    public class AppContext : DbContext
    {
        public virtual DbSet<Contact> Contacts { get; set; }

        public AppContext() : base() { }

        protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            optionsBuilder.UseInMemoryDatabase("Lab6");
        }
    }
}
