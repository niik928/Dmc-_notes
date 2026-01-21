import { useEffect, useState } from "react";
import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';
import axios from "axios";
import { useHistory } from "react-router-dom";
import './common.css'
function Dashboard() 
{
    const history = useHistory();

    const [employees, setEmployees]= useState([]);
    const [employee, setEmployee] = useState({
                                              No : 0, 
                                              Name: "", 
                                              Address: ""});

    const [searchText, setSearchText] = useState("");
    const [message, setMessage] = useState("");
  
    useEffect(()=>{
        if(message!="")
        {
           setTimeout(() => {
             setMessage("");
           }, 3000);
        }
    }, [message]);

    const GetData = ()=>{
        var tokenFromStorage =   sessionStorage.getItem("token")
        var myHeaders = {Authorization: tokenFromStorage};
        debugger;

        axios.get("http://localhost:9898/employees",{headers: myHeaders})
             .then((result)=>{
                setEmployees(result.data);
               // setMessage("Data Pull Successfull!")
             });
    }

    const ClearBoxes = ()=>{
        setEmployee({
                        No : 0, 
                        Name: "", 
                        Address: ""});
    }

    useEffect(()=>{
      GetData();
    }, []);

  
    const OnSearchTextChange = (args)=>{
        setSearchText(args.target.value);
    }

    const OnTextChange = (args)=>{
        var copy = {...employee};
        copy[args.target.name] = args.target.value;
        setEmployee(copy);
    }

    const AddRecord =()=>{
        var tokenFromStorage =   sessionStorage.getItem("token")
        var myHeaders = {Authorization: tokenFromStorage};
        axios.post("http://localhost:9898/employees", employee, {headers: myHeaders})
             .then((result)=>
             {
                    if(result.data.affectedRows>0)
                    {
                        setMessage("Record Added")
                        GetData();
                        ClearBoxes();
                    }
             })
    }

    const UpdateRecord =()=>{
        var tokenFromStorage =   sessionStorage.getItem("token")
        var myHeaders = {Authorization: tokenFromStorage};
        axios.put( `http://localhost:9898/employees/${employee.No}`,employee,{headers:myHeaders})
             .then((result)=>{
            if(result.data.affectedRows>0)
            {
                   setMessage("Record Updated")
                GetData();
                ClearBoxes();
            }
            })

    }

     const Delete =(No)=>{
         var tokenFromStorage =   sessionStorage.getItem("token")
        var myHeaders = {Authorization: tokenFromStorage};
          axios.delete( `http://localhost:9898/employees/${No}`, {headers: myHeaders})
               .then((result)=>{
                if(result.data.affectedRows>0)
                {
                       setMessage("Record Removed")
                    GetData();
                    ClearBoxes();
                }
            })
    }

    const Edit=(No)=>{
        for(let i =0;i<employees.length ;i++)
        {
            if(employees[i].No == No)
            {
                setEmployee(employees[i]);
                break;
            }
        }
    }

    const Signout = ()=>{
        sessionStorage.removeItem("token");
        sessionStorage.removeItem("isLoggedIn");
        history.push("/");
    }

    return (<div className="container">
                <br/><br/>
                   <button className="btn btn-primary" onClick={Signout}>Logout</button>    
                <center>
                   
                   <div className="table-responsive">
                        <table className="table table-bordered">
                            <tbody>
                                <tr>
                                    <td>Name</td>
                                    <td>
                                        <input type="text"
                                            name="Name"
                                            value={employee.Name}
                                            onChange={OnTextChange}/>
                                    </td>
                                </tr>

                                  <tr>
                                    <td>Address</td>
                                    <td>
                                        <input type="text"
                                            name="Address"
                                            value={employee.Address}
                                            onChange={OnTextChange}/>
                                    </td>
                                </tr>

                                 <tr>
                                    <td colSpan={2}>
                                       <button className="btn btn-primary" onClick={AddRecord}>Add Record</button>
                                        {" "}

                                       <button className="btn btn-info" onClick={ClearBoxes}>Clear</button>
                                        {" "}
                                        <button className="btn btn-success" onClick={UpdateRecord}>Update</button>
                                    </td>
                                </tr>
                            </tbody>
                         </table>
                   </div>
                </center>
                <hr></hr>

                <center>
                  Search City Word:   
                  <input type="text" value={searchText}
                        onChange={OnSearchTextChange}/>
                </center>
                <hr></hr>
                <div className="alert alert-warning"><h2>{message}</h2></div>
                  <hr></hr>
                <div className="table-responsive">
                    <table className="table table-bordered text-center">
                        <tbody>
                            {
                                employees.map((emp)=>{
                                   if(emp.Address.toLowerCase().includes(searchText.toLowerCase()))
                                   {
                                     return (<tr key={emp.No}>
                                              <td>{emp.No}</td>
                                              <td>{emp.Name}</td>
                                              <td>{emp.Address}</td>
                                              <td>
                                                <button className="btn btn-warning" 
                                                onClick={()=>{
                                                    Edit(emp.No)
                                                }}>Edit</button>
                                              </td>

                                              <td>
                                                <button className="btn btn-danger" onClick={()=>{
                                                    Delete(emp.No)
                                                }}>Delete</button>
                                              </td>
                                           </tr>)
                                   }
                                })
                            }
                        </tbody>
                    </table>
                </div>
            </div>);
}

export default Dashboard;