import React from 'react';
import ReactDOM from 'react-dom/client';
// import Home from './components/home';
// import About from './components/about';
// import Show from './components/show';
// import Emps from './components/emps';
// import Test from './components/test';
import Demo from './components/demo';


console.log("GETTING VIRTUAL DOM DIV ID ROOT REFERENCE")
const root = ReactDOM.createRoot(document.getElementById('root'));
// root.render(<Home/>);
console.log("ABOUT COMPONENT IS CALLED!")
// root.render(<About/>)
// root.render(<Show/>)
// root.render(<Emps/>)
// root.render(<Test/>)
root.render(<Demo/>)
