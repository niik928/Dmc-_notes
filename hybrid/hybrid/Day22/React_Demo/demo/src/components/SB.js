import { useState } from "react";
import helper from './AuthHelper';

function SB() 
{
    const [uname, setUname] =  useState("");
  

    const DoSomething = ()=>
    {
        debugger;
        helper.DoSignIN(callback);
    //     var loggedInUser =   sessionStorage.getItem("username");
    //    if(loggedInUser !=null || loggedInUser!= undefined)
    //     {
    //         setUname(loggedInUser);
    //     }    
    //     else
    //     {
    //         setUname("Guest");
    //     }
    }

    const callback =(loggedInUserName)=>{
         debugger;
         setUname(loggedInUserName);
    }
    
    return (<>
                <h1>welcome {uname}</h1>
                <button onClick={DoSomething}>Click Me</button>
            </>);
}

export default SB;