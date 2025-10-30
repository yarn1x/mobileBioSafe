using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class News
{
    public int NewsId { get; set; }

    public string Title { get; set; } = null!;

    public string Content { get; set; } = null!;

    public string? NewsImage { get; set; }
}
