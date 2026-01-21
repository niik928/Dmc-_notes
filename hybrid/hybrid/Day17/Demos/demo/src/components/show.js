import React, { Component } from 'react';
class Show extends Component {
    state = { emp: {No : 1, Name: "Sachin", Address: "Pune"}  }

    DoSomething =()=>{
        // this.state.emp.Name = "Sourav" //this is not state change!!
     //this.setState({emp: {No : 1, Name: "Sourav", Address: "Pune"} })   

    //  var replica = {...this.state.emp};
    //  replica.Name = "Sourav";
    //  this.setState({emp:replica});


    //  var emp1 = {...this.state.emp, Name : "Sourav"};
    //  this.setState({emp:emp1});

     this.setState({emp:{...this.state.emp, Name : "Sourav"}});
    }
    render() { 
        return (<>
                    <h2>No is {this.state.emp.No}</h2>
                    <h2>Name is {this.state.emp.Name}</h2>
                    <h2>Address is {this.state.emp.Address}</h2>
                    <button onClick={this.DoSomething}>Click Me</button>
                </>);
    }
}
 
export default Show;