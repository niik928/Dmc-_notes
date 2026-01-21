import React, { Component } from 'react';
import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';

class Emps extends Component {
    state = 
     { 
        employees : [
                            {"id":1,"email":"george.bluth@reqres.in","first_name":"George","last_name":"Bluth","avatar":"https://reqres.in/img/faces/1-image.jpg"},
                            {"id":2,"email":"janet.weaver@reqres.in","first_name":"Janet","last_name":"Weaver","avatar":"https://reqres.in/img/faces/2-image.jpg"},
                            {"id":3,"email":"emma.wong@reqres.in","first_name":"Emma","last_name":"Wong","avatar":"https://reqres.in/img/faces/3-image.jpg"}
                            ]
     } 

     DoSomething = ()=>{
       var arrayCopy=   [...this.state.employees];
       arrayCopy.pop() 
       this.setState({employees: arrayCopy});
    }

    render() { 
        return (<div className='container'>
                    <button onClick={this.DoSomething}>Click Me</button>
                    <div className='table-responsive text-center'>
                        <table className='table table-bordered'>
                            <thead>
                               <tr>
                                 <th className='text-center'>No</th>
                                <th className='text-center'>Name</th>
                                <th className='text-center'>Address</th>
                                <th className='text-center'>Photo</th>
                               </tr>
                            </thead>
                            <tbody>
                                {
                                    this.state.employees.map(employee=>{
                                        return <tr key={employee.id}>
                                                <td>{employee.id}</td>
                                                <td>{employee.first_name} 
                                                    {employee.last_name}
                                                </td>
                                                <td>{employee.email}</td>
                                                <td>
                                                    <img src={employee.avatar}alt={employee.first_name}/>
                                                </td>
                                            </tr>
                                    })
                                }
                            </tbody>
                        </table>
                    </div>
                </div>);
    }
}
 
export default Emps;