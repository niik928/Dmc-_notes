import React, { Component } from 'react';


class Sample extends Component 
{
    state = {companyname : "CDAC"}
    constructor()
    {
        super();
        console.log("Sample constructor is called.")
    }

    componentDidUpdate()
    {
         console.log("component updated.....")
    }
    componentDidMount()
    {
        console.log("component UI is now loaded.")
    }

    doSomething=()=>
    {
        console.log("Do something is called.")
        // debugger;
        // this.state.companyname = "Sunbeam";  //This line won't work!
        console.log("State value is now changing to Sunbeam!")
        this.setState({companyname : "Sunbeam"});
    }

    render() { 
        console.log("render is called.")
        return (<div>
                <h1>Welcome {this.state.companyname}</h1>
                    <button onClick={this.doSomething}>Click Me</button>
                </div>);
    }
}
 
export default Sample;