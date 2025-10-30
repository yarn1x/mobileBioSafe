using System;
using System.Collections.Generic;
using Microsoft.EntityFrameworkCore;

namespace BiosafeDatabaseProvider.Models;

public partial class BioSafeContext : DbContext
{
    public BioSafeContext()
    {
    }

    public BioSafeContext(DbContextOptions<BioSafeContext> options)
        : base(options)
    {
    }

    public virtual DbSet<Article> Articles { get; set; }

    public virtual DbSet<Category> Categories { get; set; }

    public virtual DbSet<Message> Messages { get; set; }

    public virtual DbSet<News> News { get; set; }

    public virtual DbSet<Region> Regions { get; set; }

    public virtual DbSet<Savezone> Savezones { get; set; }

    public virtual DbSet<SavezoneType> SavezoneTypes { get; set; }

    public virtual DbSet<TempImage> TempImages { get; set; }

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<Article>(entity =>
        {
            entity.HasKey(e => e.ArticleId).HasName("PK__Article__75D3D35E8BD1757F");

            entity.ToTable("Article");

            entity.Property(e => e.ArticleId)
                .ValueGeneratedNever()
                .HasColumnName("articleID");
            entity.Property(e => e.Category).HasColumnName("category");
            entity.Property(e => e.CreateDate).HasColumnName("create_date");
            entity.Property(e => e.Name)
                .HasMaxLength(64)
                .IsUnicode(false)
                .HasColumnName("name");
            entity.Property(e => e.Text)
                .IsUnicode(false)
                .HasColumnName("text");

            entity.HasOne(d => d.CategoryNavigation).WithMany(p => p.Articles)
                .HasForeignKey(d => d.Category)
                .HasConstraintName("FK__Article__categor__4BAC3F29");
        });

        modelBuilder.Entity<Category>(entity =>
        {
            entity.HasKey(e => e.CategoryId).HasName("PK__Category__23CAF1F88332694A");

            entity.ToTable("Category");

            entity.Property(e => e.CategoryId)
                .ValueGeneratedNever()
                .HasColumnName("categoryID");
            entity.Property(e => e.CategoryImage)
                .HasMaxLength(1024)
                .HasColumnName("category_image");
            entity.Property(e => e.Name)
                .HasMaxLength(64)
                .IsUnicode(false)
                .HasColumnName("name");
        });

        modelBuilder.Entity<Message>(entity =>
        {
            entity.HasKey(e => e.MessageId).HasName("PK__message__4808B87350561AE1");

            entity.ToTable("message");

            entity.Property(e => e.MessageId)
                .ValueGeneratedNever()
                .HasColumnName("messageID");
            entity.Property(e => e.CreateDate)
                .HasColumnType("datetime")
                .HasColumnName("create_date");
            entity.Property(e => e.RegionId)
                .HasColumnName("regionID");
            entity.Property(e => e.Text)
                .IsUnicode(false)
                .HasColumnName("text");

            entity.HasOne(d => d.Region)
                .WithMany(p => p.Messages)
                .HasForeignKey(d => d.RegionId)
                .HasConstraintName("FK__message__regionI__5070F446");
        });

        modelBuilder.Entity<News>(entity =>
        {
            entity.HasKey(e => e.NewsId).HasName("PK__News__5218047E0C55EBE5");

            entity.Property(e => e.NewsId)
                .ValueGeneratedNever()
                .HasColumnName("newsID");
            entity.Property(e => e.Content)
                .IsUnicode(false)
                .HasColumnName("content");
            entity.Property(e => e.NewsImage)
                .HasColumnName("newsImage")
                .HasMaxLength(1024);
            entity.Property(e => e.Title)
                .HasMaxLength(256)
                .IsUnicode(false)
                .HasColumnName("title");
        });

        modelBuilder.Entity<Region>(entity =>
        {
            entity.HasKey(e => e.RegionId).HasName("PK__Region__15EA90889308C46E");

            entity.ToTable("Region");

            entity.Property(e => e.RegionId)
                .ValueGeneratedNever()
                .HasColumnName("regionID");
            entity.Property(e => e.Region1)
                .HasMaxLength(64)
                .IsUnicode(false)
                .HasColumnName("region");
        });

        modelBuilder.Entity<Savezone>(entity =>
        {
            entity.HasKey(e => e.ZoneId).HasName("PK__savezone__2F75DE997FA1E9C4");

            entity.ToTable("savezone");

            entity.Property(e => e.ZoneId)
                .ValueGeneratedNever()
                .HasColumnName("zoneID");
            entity.Property(e => e.Adress)
                .HasMaxLength(256)
                .IsUnicode(false)
                .HasColumnName("adress");
            entity.Property(e => e.Coordinates).HasColumnName("coordinates");
            entity.Property(e => e.Description)
                .HasMaxLength(128)
                .IsUnicode(false)
                .HasColumnName("description");
            entity.Property(e => e.IsGoodConditions).HasColumnName("is_good_conditions");
            entity.Property(e => e.Name)
                .HasMaxLength(32)
                .IsUnicode(false)
                .HasColumnName("name");
            entity.Property(e => e.PeopleCapacity).HasColumnName("people_capacity");
            entity.Property(e => e.TypeId).HasColumnName("typeID");

            entity.HasOne(d => d.Type).WithMany(p => p.Savezones)
                .HasForeignKey(d => d.TypeId)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK__savezone__typeID__6477ECF3");
        });

        modelBuilder.Entity<SavezoneType>(entity =>
        {
            entity.HasKey(e => e.TypeId).HasName("PK__savezone__F04DF11A6A15C991");

            entity.ToTable("savezone_type");

            entity.Property(e => e.TypeId)
                .ValueGeneratedNever()
                .HasColumnName("typeID");
            entity.Property(e => e.SavezoneTypeName)
                .HasMaxLength(32)
                .IsUnicode(false)
                .HasColumnName("savezone_type_name");
        });

        modelBuilder.Entity<TempImage>(entity =>
        {
            entity.HasNoKey();

            entity.Property(e => e.ImageData).HasColumnName("imageData");
            entity.Property(e => e.NewsId).HasColumnName("newsID");
        });

        OnModelCreatingPartial(modelBuilder);
    }

    partial void OnModelCreatingPartial(ModelBuilder modelBuilder);
}
