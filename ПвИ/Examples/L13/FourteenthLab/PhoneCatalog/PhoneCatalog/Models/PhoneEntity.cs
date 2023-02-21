using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using System.Data.Entity;
using System.Linq;
using System.Web;

namespace PhoneCatalog.Models
{
    public class PhoneEntity
    {
        [Key]
        [DatabaseGenerated(DatabaseGeneratedOption.None)]
        [Display(Name = "Телефон")]
        [StringLength(10, ErrorMessage = "Значение должно содержать не более 10 символов.")]
        public string Phone { get; set; }

        [Display(Name ="Фамилия")]
        [StringLength(30, ErrorMessage ="Значение \"{0}\" должно содержать не менее {2} символов.",
            MinimumLength = 2)]
        public string LastName { get; set; }

        [Display(Name = "Имя")]
        [StringLength(30, ErrorMessage = "Значение \"{0}\" должно содержать не менее {2} символов.",
            MinimumLength = 2)]
        public string Name { get; set; }

        [Display(Name = "Дата рождения")]
        [DisplayFormat(DataFormatString ="{0:MM.dd.yyyy}", ApplyFormatInEditMode = true)]
        public DateTime BDay { get; set; }

    }
}