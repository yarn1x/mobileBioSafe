using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Models.DTOs;
using Microsoft.EntityFrameworkCore;

namespace BiosafeDatabaseProvider.Services
{

    public static class MessagesExtensions
    {
        public static IQueryable<MessagesDTO> ToMessagesDto(this IQueryable<Message> query)
        {
            return query
                .Select(m => new MessagesDTO()
                {
                    MessageID = m.MessageId,
                    Text = m.Text,
                    CreateDate = m.CreateDate,
                    RegionText = m.Region.Region1
                });
        }
    }

    public class MessagesService(BioSafeContext _context)
    {
        private readonly BioSafeContext _db = _context;

        public List<MessagesDTO> GetAllMessages() => [.. _db.Messages.Include(m => m.Region).ToMessagesDto()];

    }
}
