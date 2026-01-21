
class AuthHelper
{
    DoSignIN(callbackFn)
    {
        debugger;
       var loggedInUser =   sessionStorage.getItem("username");
       if(loggedInUser !=null || loggedInUser!= undefined)
        {
            callbackFn(loggedInUser);
        }    
        else
        {
            callbackFn("Guest");
        }
    }
}

const helper = new AuthHelper();
export default helper;