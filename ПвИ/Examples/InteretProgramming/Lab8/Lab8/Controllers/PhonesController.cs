using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;
using Lab8;

namespace Lab8.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class PhonesController : ControllerBase
    {
        private IPhoneDictionary _context;
        public PhonesController(IPhoneDictionary context)
        {
            _context = context;
        }
        

        // GET: api/Phones
        [HttpGet]
        public IEnumerable<Phones> Getphone()
        {
            return _context.selectAll();
        }

        // GET: api/Phones/5
        [HttpGet("{id}")]
        public async Task<IActionResult> GetPhones([FromRoute] int id)
        {
            if (!ModelState.IsValid)
            {
                return BadRequest(ModelState);
            }

            var phones =  _context.selectById(id);

            if (phones == null)
            {
                return NotFound();
            }

            return Ok(phones);
        }

        // PUT: api/Phones/5
        [HttpPut("{id}")]
        public async Task<IActionResult> PutPhones([FromRoute] int id, [FromBody] Phones phones)
        {
            if (!ModelState.IsValid)
            {
                return BadRequest(ModelState);
            }

            if (id != phones.Id)
            {
                return BadRequest();
            }

            _context.update(id,phones.Name,phones.PhoneNumber);

            return Ok(phones);
        }

        // POST: api/Phones
        [HttpPost]
        public async Task<IActionResult> PostPhones([FromBody] Phones phones)
        {

            _context.insert(phones.Name, phones.PhoneNumber);

            return CreatedAtAction("GetPhones", new { id = phones.Id }, phones);
        }

        // DELETE: api/Phones/5
        [HttpDelete("{id}")]
        public async Task<IActionResult> DeletePhones([FromRoute] int id)
        {
            if (!ModelState.IsValid)
            {
                return BadRequest(ModelState);
            }
            _context.delete(id);

            return null;
        }

      
    }
}