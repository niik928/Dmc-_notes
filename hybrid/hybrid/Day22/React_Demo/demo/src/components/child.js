function Child(props) {
    debugger;
    const TryChangingStateOfParent =()=>{
        debugger;
       // props.employee.No = 56;
    }
    return ( <>
                No : <input type="text" 
                            value={props.employee.No} 
                            name="No" 
                            onChange={props.OnTextBoxChange}/>

                Name : <input type="text" 
                              value={props.employee.Name} 
                              name="Name" 
                              onChange={props.OnTextBoxChange}/>

                Address : <input type="text" 
                                 value={props.employee.Address} name="Address" 
                                 onChange={props.OnTextBoxChange}/>
                
                <button onClick={props.DoSomething}>Click Me</button>
                 <button onClick={TryChangingStateOfParent}>Do something odd</button>
            </> );
}

export default Child;