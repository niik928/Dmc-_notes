import { Component } from "react";
import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';
import axios from "axios";

class Dashboard extends Component 
{

    state = { employees: [],searchText: "",message:"",
              employee: {
                         No : 0, 
                         Name: "", 
                         Address: ""
                        },
            };

    setMessage=(msg)=>
    {
        this.setState({message: msg})
        if(msg!="")
        {
           setTimeout(() => {
                this.setState({message: ""})
           }, 3000);
        }
    };

    GetData = ()=>{
        axios.get("http://localhost:9898/employees")
             .then((result)=>{
                this.setState({employees: result.data});
             });
    }

    ClearBoxes = ()=>{
        this.setState({employee: {
                        No : 0, 
                        Name: "", 
                        Address: ""}});
    }

    componentDidMount(){
     this.GetData();
    }
  
    OnSearchTextChange = (args)=>{
        this.setState({searchText: args.target.value});
    }

    OnTextChange = (args)=>{
        var copy = {...this.state.employee};
        copy[args.target.name] = args.target.value;
        this.setState({employee: copy});
    }

    AddRecord =()=>{
        axios.post("http://localhost:9898/employees", this.state.employee)
             .then((result)=>
             {
                    if(result.data.affectedRows>0)
                    {
                        this.setMessage("Record Added")
                        this.GetData();
                        this.ClearBoxes();
                    }
             })
    }

   UpdateRecord =()=>{
        axios.put( `http://localhost:9898/employees/${this.state.employee.No}`,
                    this.state.employee)
             .then((result)=>{
            if(result.data.affectedRows>0)
            {
                this.setMessage("Record Updated")
                this.GetData();
                this.ClearBoxes();
            }
            })

    }

     Delete =(No)=>{
          axios.delete( `http://localhost:9898/employees/${No}`)
               .then((result)=>{
                if(result.data.affectedRows>0)
                {
                    this.setMessage("Record Removed")
                    this.GetData();
                    this.ClearBoxes();
                }
            })
    }

    Edit=(No)=>{
        for(let i =0;i<this.state.employees.length ;i++)
        {
            if(this.state.employees[i].No == No)
            {
                this.setState({employee: this.state.employees[i]});
                break;
            }
        }
    }

    render()
    {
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
                                            value={this.state.employee.Name}
                                            onChange={this.OnTextChange}/>
                                    </td>
                                </tr>

                                  <tr>
                                    <td>Address</td>
                                    <td>
                                        <input type="text"
                                            name="Address"
                                            value={this.state.employee.Address}
                                            onChange={this.OnTextChange}/>
                                    </td>
                                </tr>

                                 <tr>
                                    <td colSpan={2}>
                                       <button className="btn btn-primary" onClick={this.AddRecord}>Add Record</button>
                                        {" "}

                                       <button className="btn btn-info" onClick={this.ClearBoxes}>Clear</button>
                                        {" "}
                                        <button className="btn btn-success" onClick={this.UpdateRecord}>Update</button>
                                    </td>
                                </tr>
                            </tbody>
                         </table>
                   </div>
                </center>
                <hr></hr>

                <center>
                  Search City Word:   
                  <input type="text" value={this.state.searchText}
                        onChange={this.OnSearchTextChange}/>
                </center>
                <hr></hr>
                <div className="alert alert-warning"><h2>{this.state.message}</h2></div>
                  <hr></hr>
                <div className="table-responsive">
                    <table className="table table-bordered text-center">
                        <tbody>
                            {
                                this.state.employees.map((emp)=>{
                                   if(emp.Address.toLowerCase().includes(this.state.searchText.toLowerCase()))
                                   {
                                     return (<tr key={emp.No}>
                                              <td>{emp.No}</td>
                                              <td>{emp.Name}</td>
                                              <td>{emp.Address}</td>
                                              <td>
                                                <button className="btn btn-warning" 
                                                onClick={()=>{
                                                    this.Edit(emp.No)
                                                }}>Edit</button>
                                              </td>

                                              <td>
                                                <button className="btn btn-danger" onClick={()=>{
                                                    this.Delete(emp.No)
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
}

export default Dashboard;