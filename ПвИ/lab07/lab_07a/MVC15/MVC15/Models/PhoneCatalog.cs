using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using System.Linq;
using System.Web;

namespace MVC15.Models
{
    public class PhoneCatalog
    {

        [Key]
        public int PhoneCatalogId { get; set; }

        [MaxLength(30)]
        public string Surname { get; set; }

        [MaxLength(30)]
        public string Firstname { get; set; }

        [MaxLength(30)]
        public string Middlename { get; set; }

        [Range(typeof(DateTime), "29.10.1900", "01.01.2022")]
        public DateTime Birthday { get; set; }

        [Phone]
        [MaxLength(10)]
        public string Phone { get; set; }
    }
}