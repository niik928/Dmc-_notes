
import { Route} from 'react-router-dom';
import Login from "./Login";
function ProtectedRoute(props) 
{
    var isLoggedIn = sessionStorage.getItem("isLoggedIn");
    // isLoggedIn = true;
    if(isLoggedIn== "true")
    {
        debugger;
        return (<Route exact path={props.path} component={props.component}></Route>);
    }
    else
    {
        return <Login/>
    }
}

export default ProtectedRoute;