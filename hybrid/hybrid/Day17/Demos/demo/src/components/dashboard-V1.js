import { useEffect, useState } from "react";
import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';

function Dashboard() 
{
    const [employees, setEmployees]= useState([]);
    const [employee, setEmployee] = useState({
                                              No : 0, 
                                              Name: "", 
                                              Address: ""});

    const [searchText, setSearchText] = useState("");

    const GetData = ()=>{
        var helper = new XMLHttpRequest();
        helper.onreadystatechange = ()=>{
            if(helper.readyState == 4 && helper.status == 200)
            {
                var reply = JSON.parse(helper.responseText);
                setEmployees(reply);
            }
        };
        helper.open("GET", "http://localhost:9898/employees");
        helper.send();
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
        // console.log(employee);
        var helper = new XMLHttpRequest();
        helper.onreadystatechange = ()=>{
            if(helper.readyState == 4 && helper.status == 200)
            {
                var reply = JSON.parse(helper.responseText);
                if(reply.affectedRows !=undefined || 
                    reply.affectedRows!= null
                )
                {
                    if(reply.affectedRows>0)
                    {
                        GetData();
                        ClearBoxes();
                    }
                }
            }
        };
        helper.open("POST", "http://localhost:9898/employees");
        helper.setRequestHeader("content-type", "application/json");
        helper.send(JSON.stringify(employee));
    }

    const UpdateRecord =()=>{
        // console.log(employee);
        var helper = new XMLHttpRequest();
        helper.onreadystatechange = ()=>{
            if(helper.readyState == 4 && helper.status == 200)
            {
                var reply = JSON.parse(helper.responseText);
                if(reply.affectedRows !=undefined || 
                    reply.affectedRows!= null
                )
                {
                    if(reply.affectedRows>0)
                    {
                        GetData();
                        ClearBoxes();
                    }
                }
            }
        };
        helper.open("PUT", 
                    "http://localhost:9898/employees/" + employee.No);
        helper.setRequestHeader("content-type", "application/json");
        helper.send(JSON.stringify(employee));
    }

     const Delete =(No)=>{
        var helper = new XMLHttpRequest();
        helper.onreadystatechange = ()=>{
            if(helper.readyState == 4 && helper.status == 200)
            {
                var reply = JSON.parse(helper.responseText);
                if(reply.affectedRows !=undefined || 
                    reply.affectedRows!= null
                )
                {
                    if(reply.affectedRows>0)
                    {
                        GetData();
                        ClearBoxes();
                    }
                }
            }
        };
        helper.open("DELETE", 
                    "http://localhost:9898/employees/" + No);
        helper.send();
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

    return (<div className="container">
                <br/><br/>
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