using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.AspNetCore.Mvc;

namespace BiosafeDatabaseProvider.Controllers
{
    [ApiController]
    [Route("/api/[controller]")]
    public class ArticlesController(ArticlesService _service) : Controller
    {
        private readonly ArticlesService _articles = _service;

        [HttpGet]
        public ActionResult<Article> GetAllArticles([FromQuery] int? categoryId)
        {
            if (categoryId.HasValue){ 
                return Ok(_articles.getArticlesByCategory(categoryId.Value)); 
            }
            return Ok(_articles.GetAllArticles());
        }
    }
}
