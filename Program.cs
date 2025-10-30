using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.DependencyInjection.Extensions;

var builder = WebApplication.CreateBuilder(args);

builder.WebHost.UseUrls("http://10.42.173.96:80");

builder.Services.AddControllers();
builder.Services.AddCors();


builder.Services.AddScoped<MessagesService>();
builder.Services.AddScoped<ArticlesService>();
builder.Services.AddScoped<SavezonesService>();
builder.Services.AddScoped<ArticleCategoryService>();
builder.Services.AddScoped<NewsService>();

builder.Services.AddDbContext<BioSafeContext>(options =>
{
    var connectionString = builder.Configuration.GetConnectionString("DefaultConnection");
    options.UseSqlServer(connectionString,
        sqlOptions => sqlOptions.UseNetTopologySuite()); // ”казываем, что используем внешнюю библиотеку дл€ преобразовани€ координат
});

builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen();

var app = builder.Build();

app.UseCors(policy => policy
    .AllowAnyOrigin()
    .AllowAnyMethod()
    .AllowAnyHeader());

if (app.Environment.IsDevelopment())
{
    app.UseSwagger();
    app.UseSwaggerUI();
}

//app.UseHttpsRedirection();

app.UseAuthorization();

app.MapControllers();

app.Run("http://0.0.0.0:80");
