using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.AspNetCore.Mvc;

namespace BiosafeDatabaseProvider.Controllers
{
    [ApiController]
    [Route("/api/[controller]")]
    public class SavezonesController(SavezonesService _service) : Controller
    {
        private readonly SavezonesService _savezone = _service;

        [HttpGet]
        public ActionResult<Savezone> GetAllZones() =>
            Ok(_savezone.GetAllZones());
    }
}
