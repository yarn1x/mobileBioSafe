using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class TempImage
{
    public int? NewsId { get; set; }

    public byte[]? ImageData { get; set; }
}
