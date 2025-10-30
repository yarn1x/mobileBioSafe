using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Models.DTOs;
using Microsoft.EntityFrameworkCore;
using NetTopologySuite;

namespace BiosafeDatabaseProvider.Services
{

    static class SavezonesExtensions
    {
        public static IQueryable<SavezoneDTO> toSavezoneDto(this IQueryable<Savezone> query)
        {
            return query
                .Select(s => new SavezoneDTO()
                {
                    ZoneID = s.ZoneId,
                    ZoneName = s.Name,
                    ZoneDescription = s.Description,
                    Location = s.Adress,
                    Latitude = s.Coordinates.Centroid.Y,
                    Longitude = s.Coordinates.Centroid.X,
                    is_good = s.IsGoodConditions,
                    ZoneType = s.Type.SavezoneTypeName,
                    people_capacity = s.PeopleCapacity,
                });
        }
    }

    public class SavezonesService(BioSafeContext _context)
    {
        private readonly BioSafeContext _db = _context;

        public List<SavezoneDTO> GetAllZones() => [.. _db.Savezones.Include(sz => sz.Type).toSavezoneDto()];
    }
}
