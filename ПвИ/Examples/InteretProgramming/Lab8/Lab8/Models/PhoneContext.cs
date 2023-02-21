using Microsoft.EntityFrameworkCore;
using System.Collections.Generic;
using System.Linq;

namespace Lab8
{
    public class PhoneContext : DbContext, IPhoneDictionary
    {
        public DbSet<Phones> phone { get; set; }

        public PhoneContext(DbContextOptions<PhoneContext> options)
            : base(options)
        {
            Database.EnsureCreated();
        }



        public List<Phones> selectAll()
        {
            var telephones = this.phone;
            return telephones.OrderBy(t => t.Name).ToList();
        }

        public Phones selectById(int id)
        {
            Phones tel = this.phone.Find(id);
            return tel == null? null : tel;
        }

        public bool insert(string name, string phoneNumber)
        {
            if (name != null && phoneNumber != null)
            {
                Phones tel = new Phones();
                tel.PhoneNumber = phoneNumber;
                tel.Name = name;

                this.phone.Add(tel);
                this.SaveChanges();
                return true;
            }
            else
            {
                return false;
            }
        }

        public bool update(int? id, string name, string phoneNumber)
        {
            if (id != null && name != null && phoneNumber != null)
            {
                var telephones = this.phone;

                Phones tel = this.phone.Find(id);
                if (tel != null)
                {
                    tel.Name = name;
                    tel.PhoneNumber = phoneNumber;
                    this.Entry(tel).State = EntityState.Modified;
                    this.SaveChanges();
                    return true;
                }
                else
                {
                    return false;
                }
            }
            else
            {
                return false;
            }
        }

        public bool delete(int? id)
        {
            if (id != null)
            {
                Phones tel = this.phone.Find(id);
                if (tel != null)
                {
                    this.phone.Remove(tel);
                    this.SaveChanges();
                    return true;
                }
                else
                {
                    return false;
                }
            }
            else
            {
                return false;
            }
        }
    }
}