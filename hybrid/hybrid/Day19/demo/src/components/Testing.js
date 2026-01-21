import React, { Component } from 'react';
import { connect } from 'react-redux';

function Testing(props){
            return ( <div>
                        <h1>Welcome {props.myEmp.name} from {props.myEmp.address}</h1>
                        <button onClick={props.DoChange}>Change</button>
                    </div> );
}

// class Testing extends Component {
//     render() { 
//         return ( <div>
//                     <h1>Welcome {this.props.myEmp.name} from {this.props.myEmp.address}</h1>
//                     <button onClick={this.props.DoChange}>Change</button>
//                 </div> );
//     }
// }

export default  connect((state)=>{return {myEmp: state}},
                        (dispatch)=>{ return {DoChange: ()=>{dispatch({type:"UPDATE"})}} })(Testing)



//--------------------------------------------------- Old Code Below---------------------------------

// import React, { Component } from 'react';
// import { connect } from 'react-redux';

// class Testing extends Component {
//     render() { 
//         debugger;

//         return ( <div>
//             <h1>Welcome {this.props.myEmp.name} from {this.props.myEmp.address}</h1>
//             <button onClick={this.props.DoChange}>Change</button>
//         </div> );
//     }
// }

// debugger;
// //Property mapping of myEmp with Store Data
// let MapStateFromStoreToProps = (stateReceivedFromStore)=>{ debugger; return {myEmp: stateReceivedFromStore}};

// //Event mapping of DoChange with Action-Update
// let MapEventHandlerToProps = (dispatch)=>{ debugger; return {DoChange: ()=>{debugger; dispatch({type:"UPDATE"})}} }

// //Calling connect irrespective of component
// let getComponent =  connect(MapStateFromStoreToProps,MapEventHandlerToProps)

// //calling getComponent to get Updated Testing Component
// let UpdatedTestingComponent = getComponent(Testing);

// debugger;
// export default UpdatedTestingComponent;