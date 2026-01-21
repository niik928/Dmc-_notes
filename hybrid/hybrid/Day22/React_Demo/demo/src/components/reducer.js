function reducer(state={no:1, name:"mahesh",address:"pune"}, action) 
{
    switch(action.type)
    {
        case "UPDATE":
           return {...state, name: "sachin"}
        default: 
            return {...state}
    }
}

export default reducer;

























//-------------------------------------------OLD Code---------------------------------

// //here action passed will be action={type:"UPDATE"} on button click
// function reducer(state={no:1, name:"mahesh",address:"pune"}, action) 
// {
//     debugger;
//     switch(action.type)
//     {
//         case "UPDATE":
//            return {...state, name: "sachin"}
//     }

//     debugger;
//     return state;
// }

// export default reducer;