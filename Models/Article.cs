using System;
using System.Collections.Generic;

namespace BiosafeDatabaseProvider.Models;

public partial class Article
{
    public int ArticleId { get; set; }

    public string Name { get; set; } = null!;

    public string Text { get; set; } = null!;

    public DateOnly CreateDate { get; set; }

    public int? Category { get; set; }

    public virtual Category? CategoryNavigation { get; set; }
}
