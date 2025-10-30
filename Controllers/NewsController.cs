using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.AspNetCore.Mvc;

namespace BiosafeDatabaseProvider.Controllers
{
    [ApiController]
    [Route("/api/[controller]")]
    public class NewsController : Controller
    {

        private NewsService _query;
        private IWebHostEnvironment _environment;
        public NewsController(NewsService _service, IWebHostEnvironment _env)
        {
            _query = _service;
            _environment = _env;
        }
        
        [HttpGet]
        public ActionResult<News> getNews() =>
            Ok(_query.getNews());


        [HttpGet("images/{*imagePath}")]
        public IActionResult getNewsImage(string imagePath)
        {
            var fullPath = Path.Combine(_environment.WebRootPath, "images", imagePath);

            if (!System.IO.File.Exists(fullPath)) return NotFound();

            var imageBytes = System.IO.File.ReadAllBytes(fullPath);
            return File(imageBytes, "image/png");
        }
    }
}
