import React, { Component } from 'react';

class About extends Component {

    state = { companyName: "CDAC" } 
    
    constructor() {
        super();
        console.log("About Constructor Called")
    }

    DoSomething = ()=>{
        this.setState({companyName : "Sunbeam"});
        console.log("State changed to Sunbeam")
    }

    componentDidMount()
    {
        console.log("Component did mount called.")
    }


    shouldComponentUpdate()
    {
        // if  (state old value == state new value)
        // {
        //     return false;
        // }
        console.log("Should component update is called.")
        console.log("Should update ? TRUE")
        return true;
    }

    componentDidUpdate()
    {
        console.log("Component did ***UPDATE*** called.")
    }

    render() { 
        console.log("render called. UI is about to change")
        return (<>
                    <div id='myDiv'>{this.state.companyName}</div>
                    <button onClick={this.DoSomething}>Click Me</button>
                </>);
    }
}
 
export default About;