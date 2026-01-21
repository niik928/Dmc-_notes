import { useState } from 'react';
import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';
import axios from 'axios';
import { useHistory } from 'react-router-dom';

function Login() {
    const [credentials, setCredentials] = useState({userName: "" , password: "" })
    const history =  useHistory();
    const OnTextChange = (args)=>{
        var copyOfCredentials = {...credentials};
        copyOfCredentials[args.target.name] = args.target.value;
        setCredentials(copyOfCredentials);
    }

    const DoLogin = ()=>{
        axios.post("http://127.0.0.1:9898/login",credentials).then((reply)=>{
           if(reply.data.token!=null || reply.data.token !=undefined)
           {
            debugger;
            sessionStorage.setItem("token", reply.data.token);
            sessionStorage.setItem("isLoggedIn", "true");
            history.push("/db")
           }
           else
           {
            alert("User Invalid")
           }
        });

    }

    return (    <div className='table-responsive'>
                    <table className='table table-bordered col-md-6'>
                        <tbody>
                            <tr>
                                <td>User Name</td>
                                <td>
                                    <input type='text' value={credentials.userName}
                                           name='userName' onChange={OnTextChange} />
                                </td>
                            </tr>

                            <tr>
                                <td>Password</td>
                                <td>
                                    <input type='password' value={credentials.password}
                                           name='password' onChange={OnTextChange}/>
                                </td>
                            </tr>

                            <tr>
                                <td colSpan={2}>
                                  <button onClick={DoLogin} className='btn btn-primary'>Sign In</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>);
}

export default Login;