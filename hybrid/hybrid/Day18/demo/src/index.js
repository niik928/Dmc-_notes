import React from 'react';
import ReactDOM from 'react-dom/client';
// import TestEffect from './components/testEffect';
// import ShowFun from './components/showfun';
// import Parent from './components/parent';
// import Dashboard from './components/dashboard';
import Launcher from './components/launcher';
import { BrowserRouter } from 'react-router-dom';
// import Home from './components/home';
// import About from './components/about';
// import Show from './components/show';
// import Emps from './components/emps';
// import Test from './components/test';
// import Demo from './components/demo';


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
root.render(<BrowserRouter>
                <Launcher/>
            </BrowserRouter>)
// root.render(<TestEffect/>)
