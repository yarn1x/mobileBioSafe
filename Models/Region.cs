using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class Region
{
    public int RegionId { get; set; }

    public string Region1 { get; set; } = null!;

    public virtual ICollection<Message> Messages { get; set; } = new List<Message>();
}
