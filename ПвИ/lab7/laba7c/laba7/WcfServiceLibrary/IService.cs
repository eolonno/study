using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using System.ServiceModel;
using System.Text;
using WcfServiceLibrary.Models;

namespace WcfServiceLibrary
{
    [ServiceContract]
    public interface IService
    {
        [OperationContract]
        List<Person> GetDict();
        [OperationContract]
        void AddDict(Person person);
        [OperationContract]
        void UpdDict(Person person);
        [OperationContract]
        void DelDict(Person person);
    }
}
