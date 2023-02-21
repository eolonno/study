using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Lab8
{
    public class Phones
    {
        public int Id { get; set; }
        public string Name { get; set; }
        public string PhoneNumber { get; set; }
    }

    /*
        use pislab8;
        go
        create table phone 
        (
	        id int IDENTITY(1,1),
	        Name nvarchar(30),
	        PhoneNumber nvarchar(30)
        ); 
    */
}
