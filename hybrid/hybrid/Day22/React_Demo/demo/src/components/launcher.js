import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';
import Footer from './footer';
import Header from './header';
import Dashboard from './dashboard';
import Home from './home';
import About from './about';
import { Link, Route,Switch } from 'react-router-dom';
import NotFound from './NotFound';
import ProtectedRoute from './protectedRoute';
import Profile from './profile';

function Launcher() 
{

    return (<div className='container'>
                <img alt='logo' src='http://localhost:3000/logo.jpg' className='img-responsive'/>
                <hr></hr>
                <Header/>
                <hr></hr>
                    <Link to="/">Home</Link> { " | " }
                    <Link to="/about">About Us</Link> { " | " }
                    <Link to="/db">Dashboard</Link> { " | " }
                    <Link to="/profile">Profile</Link> { " | " }
                <hr></hr>
                    <Switch>
                        <Route exact path="/" component={Home}></Route>
                        <Route exact path="/home" component={Home}></Route>
                        <Route exact path="/about" component={About}></Route>
                        <ProtectedRoute path="/db" component={Dashboard}/>
                        <ProtectedRoute path="/profile" component={Profile}/>
                        <Route exact path="*" component={NotFound}></Route>
                    </Switch>
                    {/* <Dashboard/> */}
                    {/* <Home/> */}
                    {/* <About/> */}
                <hr></hr>
                <Footer/>
            </div>);
}

export default Launcher;