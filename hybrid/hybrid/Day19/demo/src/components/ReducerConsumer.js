import { useReducer, useState } from "react";
import SBReducer from "./SBReducer";
function ReducerConsumer() 
{

    const [X, dispatch] = useReducer(SBReducer, 0)
    //  const [X, setX] = useState(0);

    return (<>
                <h1>X Value is {X}</h1>
                <button onClick={()=>{dispatch("add") }}>Click Me 1</button>
                <button onClick={()=>{dispatch("sub") }}>Click Me 2</button>
            </>);
}

export default ReducerConsumer;