using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Models.DTOs;

namespace BiosafeDatabaseProvider.Services
{
    public class ArticleCategoryService(BioSafeContext context)
    {
        private readonly BioSafeContext _db = context;
        public List<CategoryDto> getCategories() => 
            _db.Categories
            .Select(c => new CategoryDto()
            {
                CategoryID = c.CategoryId,
                Name = c.Name,
                ImageUrl = $"http://10.238.23.96:80/api/Articles/Categories/images/{c.CategoryImage}"
            })
            .ToList(); 
    }
}
