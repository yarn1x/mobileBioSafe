namespace BiosafeDatabaseProvider.Models.DTOs
{
    public class ArticleDTO
    {
        public int ArticleId { get; set; }
        public string Name { get; set; } = null!;
        public string Text { get; set; } = null!;
        public DateOnly CreationDate { get; set; }
        public Category Category { get; set; } = null!;
    }
}
