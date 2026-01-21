import { useState } from "react";
import B from "./B";

function A() 
{
    const [uname, setUName] = useState("NOTHING");

    const DoSomething=()=>{setUName("Suyash");}
    return (<>
                <h1>A said User name is {uname}</h1>
                <button onClick={DoSomething}> Click Me(A)</button>
                <hr></hr>
                <B uname={uname}/>
            </>);
}



export default A;