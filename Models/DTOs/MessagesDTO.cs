namespace BiosafeDatabaseProvider.Models.DTOs
{
    public class MessagesDTO
    {
        public int MessageID { get; set; }
        public string Text { get; set; } = null!;
        public DateTime CreateDate { get; set; }
        public string RegionText { get; set; } = null!;
    }
}
