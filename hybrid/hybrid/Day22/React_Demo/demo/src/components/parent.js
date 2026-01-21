import { useState } from "react";
import Child from "./child";

// import React, { Component } from 'react';

// class Parent extends Component {
//     state = { name : "Mahesh" } 
//     DoSomething =()=>{
//      this.setState({name: "Nilesh"});
//     }
//     render() { 
//          return (<>
//                 <h1>This Parent UI</h1>
//                 <h2>State value Name is - as of now - {this.state.name} </h2>
//                 <button onClick={this.DoSomething}>Click Me</button>
//             </>);
//     }
// }
 
// export default Parent;

//----------------------------------------------------------------
// function Parent() {
//     const [name, setName] = useState("Mahesh");

//     const DoSomething =()=>{
//      setName("Nilesh");
//     }
//     return (<>
//                 <h1>This Parent UI</h1>
//                 <h2>State value Name is - as of now - {name} </h2>
//                 <button onClick={DoSomething}>Click Me</button>
//             </>);
// }

// export default Parent;


//----------------------------------------------------------------


// function Parent() {
//     const [emp, setEmp] = 
//         useState({No : 1, Name : "Mahesh", Address: "Pune"});

//     const DoSomething =()=>{
//     //  setEmp({No : 11, Name : "Mahesh1", Address: "Pune1"});
//     //// var copy = {...emp, Name : "Nilesh"};
//     //// setEmp(copy);
     
//     setEmp( {...emp, Name : "Nilesh"});
//     }
//     return (<>
//                 <h1>This Parent UI</h1>
//                 <h2>No is {emp.No} </h2>
//                 <h2>Name is {emp.Name} </h2>
//                 <h2>Address is {emp.Address} </h2>
//                 <button onClick={DoSomething}>Click Me</button>
//             </>);
// }

// export default Parent;

//----------------------------------------------------------------



// function Parent() {
//     const [emps, setEmps] = 
//         useState([{No : 11, Name : "Mahesh", Address: "Pune1"},
//                   {No : 12, Name : "Nilesh", Address: "Pune2"},
//                   {No : 13, Name : "Suresh", Address: "Pune3"}]);

//     const DoSomething =()=>{
//         var copyOfEmps = [...emps];
//         copyOfEmps.pop();
//         setEmps(copyOfEmps)
//     }
//     return (<>
//                 <h1>This Parent UI</h1>
//                 <div>
//                     {emps.map(emp=>{
//                         return (<div key={emp.No} >
//                                     <h2>No is {emp.No} </h2>
//                                     <h2>Name is {emp.Name} </h2>
//                                     <h2>Address is {emp.Address} </h2>
//                                 </div>);
//                     })}
//                 </div>

//                 <button onClick={DoSomething}>Click Me</button>
//             </>);
// }

// export default Parent;

//----------------------------------------------------------------





// function Parent() {
//     const [emp, setEmp] = 
//         useState({No : 1, Name : "Mahesh", Address: "Pune"});

//     const DoSomething =()=>{
//       console.log(emp);
//     }

//     const OnTextBoxChange = (args)=>{
//         var copy = {...emp};
//         copy[args.target.name] = args.target.value;
//         setEmp(copy);
//     }
//     return (<>
//                 <h1>This Parent UI</h1>
//                 No : <input type="text" value={emp.No} name="No" onChange={OnTextBoxChange}/>

//                 Name : <input type="text" value={emp.Name} name="Name" onChange={OnTextBoxChange}/>

//                 Address : <input type="text" value={emp.Address} name="Address" onChange={OnTextBoxChange}/>
                
//                 <button onClick={DoSomething}>Click Me</button>
//             </>);
// }

// export default Parent;


//----------------------------------------------------------------



function Parent() {
    const [emp, setEmp] = 
        useState({No : 1, Name : "Mahesh", Address: "Pune"});

    const DoSomething =()=>{
      //console.log(emp);
      setEmp({...emp, No : 56});
    }

    const OnTextBoxChange = (args)=>{
        var copy = {...emp};
        copy[args.target.name] = args.target.value;
        setEmp(copy);
    }
    return (<>
                <h1>This Parent UI</h1>
                <Child employee={emp} 
                       OnTextBoxChange={OnTextBoxChange}
                       DoSomething = {DoSomething}/>
            </>);
}

export default Parent;
