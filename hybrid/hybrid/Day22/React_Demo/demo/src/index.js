import React from 'react';
import ReactDOM from 'react-dom/client';
import { createStore } from 'redux';
import reducer from './components/reducer';
import { Provider } from 'react-redux';
import Testing from './components/Testing';
import Uploader from './components/Uploader';
// import ReducerConsumer from './components/ReducerConsumer';
// import SB from './components/SB';
// import A from './components/A';
// import TestEffect from './components/testEffect';
// import ShowFun from './components/showfun';
// import Parent from './components/parent';
// import Dashboard from './components/dashboard';
// import Launcher from './components/launcher';
// import { BrowserRouter } from 'react-router-dom';
// import Home from './components/home';
// import About from './components/about';
// import Show from './components/show';
// import Emps from './components/emps';
// import Test from './components/test';
// import Demo from './components/demo';
//  import A from './components/D';

// console.log("GETTING VIRTUAL DOM DIV ID ROOT REFERENCE")
const root = ReactDOM.createRoot(document.getElementById('root'));
// root.render(<Home/>);
// root.render(<About/>)
// root.render(<Show/>)
// root.render(<Emps/>)
// root.render(<Test/>)
// root.render(<Demo/>)
// root.render(<ShowFun/>)
// root.render(<Parent/>)
// root.render(<Dashboard/>)
// root.render(<BrowserRouter>
//                 <Launcher/>
//             </BrowserRouter>)
// root.render(<TestEffect/>)
// root.render(<A/>)

// root.render(<ReducerConsumer/>)

// root.render(<SB/>)


// const store =  createStore(reducer);


// root.render(<Provider store={store}>
//                     <Testing></Testing>
//                 </Provider>, document.getElementById("root"));

root.render(<Uploader/>, document.getElementById("root"));