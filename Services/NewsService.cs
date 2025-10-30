using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Models.DTOs;

namespace BiosafeDatabaseProvider.Services
{
    public class NewsService(BioSafeContext context)
    {
        private readonly BioSafeContext _db = context;
        public List<NewsDto> getNews() => 
            _db.News
            .Select(n => new NewsDto()
            {
                NewsID = n.NewsId,
                Title = n.Title,
                Content = n.Content,
                NewsImageUrl = $"http://10.238.23.96:80/api/News/images/{n.NewsImage}"
            })
            .ToList();
    }
}
