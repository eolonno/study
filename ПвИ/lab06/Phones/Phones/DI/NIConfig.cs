using Ninject.Modules;
using Ninject.Web.Common;
using PhonesLibSql;
using PhoneDictionary = PhonesLibSql.PhoneDictionary;

namespace Phones.DI
{
    public class NIConfig : NinjectModule
    {
        public override void Load()
        {
            Bind<AppContext>().ToSelf().InRequestScope();
            Bind<IPhoneDictionary>().To<PhoneDictionary>(); // тип внедрения, при котором объект репозитория создается
            //на новый экземпляр на каждый вызов


            //Bind<IPhoneDictionary>().To<PhoneDictionary>().InThreadScope();  //TASK 2 - новый экземпляр на каждый поток

            //Bind<IPhoneDictionary>().To<PhoneDictionary>().InRequestScope(); //TASK 3 - новый экземпляр на каждый HTTP-запрос
        }
    }
}