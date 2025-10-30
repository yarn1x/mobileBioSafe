using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class Message
{
    public int MessageId { get; set; }

    public string Text { get; set; } = null!;

    public DateTime CreateDate { get; set; }

    public int? RegionId { get; set; }

    public virtual Region? Region { get; set; }
}
