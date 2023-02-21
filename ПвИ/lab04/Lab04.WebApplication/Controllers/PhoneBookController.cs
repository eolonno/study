using Lab04.Services.Interfaces;
using Microsoft.AspNetCore.Mvc;

namespace Lab04.WebApplication.Controllers;

public class PhoneBookController : Controller
{
    private readonly IPhoneBookService _phoneBookService;

    public PhoneBookController(IPhoneBookService phoneBookService)
    {
        _phoneBookService = phoneBookService;
    }

    public ActionResult Index()
    {
        ViewBag.PhoneBooks = _phoneBookService.GetAll();
        return View();
    }

    [HttpGet]
    public ActionResult Add()
    {
        return View();
    }

    [HttpPost]
    public ActionResult AddSave(string firstName, string phoneNumber)
    {
        _phoneBookService.Add(firstName, phoneNumber);
        ViewBag.PhoneBooks = _phoneBookService.GetAll();
        return View("Index");
    }

    [HttpGet]
    public ActionResult Update(string UpdSelectedItem)
    {
        ViewBag.Id = UpdSelectedItem;
        ViewBag.PhoneBooks = _phoneBookService.GetAll();
        return View();
    }

    [HttpPost]
    public ActionResult UpdateSave(string id, string firstName, string phoneNumber)
    {
        _phoneBookService.Update(Guid.Parse(id), firstName, phoneNumber);
        ViewBag.PhoneBooks = _phoneBookService.GetAll();
        return View("Index");
    }

    public ActionResult Delete(string delSelectedItem)
    {
        ViewBag.Id = delSelectedItem;
        return View();
    }

    [HttpPost]
    public ActionResult DeleteSave(string id)
    {
        _phoneBookService.Delete(Guid.Parse(id));
        ViewBag.PhoneBooks = _phoneBookService.GetAll();
        return View("Index");
    }
}
