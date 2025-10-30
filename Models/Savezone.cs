using System;
using System.Collections.Generic;
using NetTopologySuite.Geometries;

namespace BiosafeDatabaseProvider.Models;

public partial class Savezone
{
    public int ZoneId { get; set; }

    public string Name { get; set; } = null!;

    public Geometry Coordinates { get; set; } = null!;

    public string? Adress { get; set; }

    public string? Description { get; set; }

    public bool IsGoodConditions { get; set; }

    public int TypeId { get; set; }

    public int PeopleCapacity { get; set; }

    public virtual SavezoneType Type { get; set; } = null!;
}
