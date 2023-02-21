using System.Collections.Generic;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Mvc;
using WebApplication.Models;
using WebApplication.Repository;

namespace WebApplication.Controllers
{
    [ApiController]
    [Route("phone")]
    public class PhonesController : ControllerBase
    {
        private readonly IPhonesRepository _phonesRepository;

        public PhonesController(IPhonesRepository phonesRepository)
        {
            _phonesRepository = phonesRepository;
        }

        [HttpGet]
        public async Task<ActionResult<List<Phone>>> GetPhones() => await _phonesRepository.GetPhones();
        
        [HttpGet]
        [Route("{id}")]
        public async Task<ActionResult<Phone>> GetPhone(int id) => await _phonesRepository.GetPhone(id);
        
        [HttpPost]
        public async Task<IActionResult> AddPhone([FromBody] Phone phone)
        {
            await _phonesRepository.AddPhone(phone);

            return Created("phone", phone);
        }
        
        [HttpPut]
        public async Task<IActionResult> UpdatePhone([FromBody] Phone phone)
        {
            await _phonesRepository.UpdatePhone(phone);

            return Ok(phone);
        }
        
        [HttpDelete]
        [Route("{id}")]
        public async Task<IActionResult> RemovePhone(int id)
        {
            await _phonesRepository.RemovePhone(id);

            return NoContent();
        }
    }
}