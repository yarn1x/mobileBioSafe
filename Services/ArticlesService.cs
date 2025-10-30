using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Models.DTOs;
using Microsoft.EntityFrameworkCore;

namespace BiosafeDatabaseProvider.Services
{
    public static class ArticleExtensions
    {
        public static IQueryable<ArticleDTO> toArticleDto(this IQueryable<Article> query)
        {
            return query
                .Select(a => new ArticleDTO()
                {
                    ArticleId = a.ArticleId,
                    Name = a.Name,
                    Text = a.Text,
                    Category = a.CategoryNavigation
                });
        }
    }

    public class ArticlesService(BioSafeContext _context)
    {
        private readonly BioSafeContext _db = _context;

        public List<ArticleDTO> GetAllArticles() => [.. _db.Articles.Include(a => a.CategoryNavigation).toArticleDto()];

        public List<ArticleDTO> getArticlesByCategory(int Id)
        {
            return [.. _db.Articles
                .Where(a => a.CategoryNavigation.CategoryId == Id)
                .toArticleDto()];
        }
    }
}
