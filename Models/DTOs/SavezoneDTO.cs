using NetTopologySuite.Geometries;

namespace BiosafeDatabaseProvider.Models.DTOs
{
    public class SavezoneDTO
    {
        public int ZoneID { get; set; }
        public string ZoneName { get; set; } = null!;
        public string? ZoneDescription { get; set; } 
        public string ZoneType { get; set; } = null!;
        public double Latitude { get; set; }
        public double Longitude { get; set; }
        public string Location { get; set; } = null!;
        public bool is_good { get; set; }
        public int people_capacity { get; set; }
    }
}
