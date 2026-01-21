import React, { Component } from 'react';
import Sample from './sample';

class Home extends Component {
    render() { 
        console.log("Home render is called.")
         return (<>
                 <h1>Welcome Home</h1>
                 <h1>Welcome Home</h1>
                 <Sample></Sample>
                </>
        // return (<div>
        //          <h1>Welcome Home</h1>
        //          <h1>Welcome Home</h1>
        //         </div>
        );
    }
}
 
export default Home;