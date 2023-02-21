using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Web;

namespace MVC16.Models
{
    public class Video
    {
        public FileStream Filestream { get; set; }
        public String NameVideo { get; set; }
        public String Path { get; set; }
        public Video()
        {
            Path = "D:\\4 kurs\\java\\Лабораторная работа №16\\MVC16\\MVC16\\App_Data\\Uploads\\";
            NameVideo = "rko.mp4";
            Filestream = new FileStream(Path + NameVideo, FileMode.Open, FileAccess.Read);

        }
    }
}