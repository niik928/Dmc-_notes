import { useContext } from "react";
import Context from "./Context";

function C()
{
  var datafromParent =   useContext(Context)
  return   <>
                <h1>This is C. UName is {datafromParent}</h1>
            </>
}

export default C;