import { useState } from "react";
import Context from "./Context";
import B from "./E";

function A() 
{
    const [uname, setUname]  = useState("NOTHING")

    return (
               <Context.Provider value={uname}>
                     <h1>This is A. UName is {uname}</h1>
                     <button onClick={()=>{setUname("Suyash")}}>Click Me</button>
                     <hr></hr>
                     <B></B>
               </Context.Provider>
          );
}
export default A;