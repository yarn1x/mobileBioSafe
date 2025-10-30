using BiosafeDatabaseProvider.Models;
using BiosafeDatabaseProvider.Services;
using Microsoft.AspNetCore.Mvc;

namespace BiosafeDatabaseProvider.Controllers
{
    [ApiController]
    [Route("/api/[controller]")]
    public class MessagesController(MessagesService _service) : Controller
    {
        private readonly MessagesService _messages = _service;

        [HttpGet]
        public ActionResult<Message> GetAllMessages() =>
            Ok(_messages.GetAllMessages());

    }
}
