import React, { Component } from 'react';
class Demo extends Component {
    state = { emp: {No : 0, Name : "", Address: ""} } 
    Print = ()=>{
        console.log(this.state.emp)
    }

    OnTextBoxChange =(args)=>{
        // console.log(args.target.name + " changed to " + args.target.value);
        debugger;
       var CopyOfState = {...this.state.emp};
       CopyOfState[args.target.name] = args.target.value;
       this.setState({emp: CopyOfState});
    }
    render() { 
        return (<center>
                    <table>
                        <tr>
                            <td>No</td>
                            <td>
                            <input type="text" 
                                   name="No"
                                   value={this.state.emp.No}
                                   onChange={this.OnTextBoxChange}/>
                            </td>
                        </tr>

                           <tr>
                            <td>Name</td>
                            <td>
                            <input type="text" 
                                name = "Name"
                                   value={this.state.emp.Name}
                                    onChange={this.OnTextBoxChange}/>
                            </td>
                        </tr>

                           <tr>
                            <td>Address</td>
                            <td>
                            <input type="text" 
                                   name = "Address"
                                   value={this.state.emp.Address}
                                    onChange={this.OnTextBoxChange}/>
                            </td>
                        </tr>

                           <tr>
                             <td colSpan={2}>
                                <button onClick={this.Print}>Click Me</button>
                             </td>
                        </tr>
                    </table>
                </center>);
    }
}
 
export default Demo;