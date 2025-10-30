using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.AspNetCore.Mvc;
using System.Net.WebSockets;

namespace BiosafeDatabaseProvider.Controllers
{
    [ApiController]
    [Route("/api/Articles/[controller]")]
    public class CategoriesController : Controller
    {
        private readonly ArticleCategoryService _category;
        private readonly IWebHostEnvironment _env;

        
        public CategoriesController(ArticleCategoryService service, IWebHostEnvironment env)
        {
            _category = service;
            _env = env;
        }

        [HttpGet]
        public ActionResult<Category> getCategories() =>
            Ok(_category.getCategories());


        [HttpGet("images/{*imagePath}")]
        public IActionResult getCategoryImage(string imagePath)
        {
            var fullPath = Path.Combine(_env.WebRootPath, "images", imagePath);

            if (!System.IO.File.Exists(fullPath)) return NotFound();

            var imageBytes = System.IO.File.ReadAllBytes(fullPath);
            return File(imageBytes, "image/jpg");
        }
    }
}
