
using MVC15.Models;
using System;
using System.Collections.Generic;
using System.Data.Entity;
using System.Linq;
using System.Web;

namespace MVC15.Models
{
    public class DB : DbContext
    {
        public DB() : base() { }

        public DbSet<PhoneCatalog> Phones { get; set; }
    }
}