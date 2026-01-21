import React, { Component } from 'react';
class Test extends Component 
{
    // state = { companyName : "CDAC" } 
       state = { companyName : "" } 

    DoSomething =()=>{
        this.setState({companyName: "Sunbeam"});
    }

    OnTextBoxChange=(args)=>{
        // debugger;
        console.log(args.target.value);
        this.setState({companyName: args.target.value});
    }

    Print  =()=>{
        console.log("Company Name in State is " + this.state.companyName)   
    }
    render() 
    { 
        console.log("Render is called.")
        return (<>
                    <h1>Welcome to {this.state.companyName}</h1>
                    <input type='text' value={this.state.companyName}
                           onChange={this.OnTextBoxChange}/>
                    <button onClick={this.DoSomething}>Click Me</button>
                    <button onClick={this.Print}>Click Me 2</button>
              
              
                </>);
    }
}
 
export default Test;