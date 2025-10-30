using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class SavezoneType
{
    public int TypeId { get; set; }

    public string SavezoneTypeName { get; set; } = null!;

    public virtual ICollection<Savezone> Savezones { get; set; } = new List<Savezone>();
}
