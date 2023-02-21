using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Data.Entity;

namespace PhoneCatalog.Models
{
    public class PhoneContext: DbContext
    {
        public DbSet<PhoneEntity> Phones { get; set; }
    }
}