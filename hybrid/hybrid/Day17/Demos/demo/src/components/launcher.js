import '../../node_modules/bootstrap/dist/css/bootstrap.min.css';
import Footer from './footer';
import Header from './header';
import Dashboard from './dashboard';
function Launcher() 
{

    return (<div className='container'>
                <img alt='logo' src='http://localhost:3000/logo.jpg' className='img-responsive'/>
                <hr></hr>
                <Header/>
                <hr></hr>
                    <Dashboard/>
                <hr></hr>
                <Footer/>
            </div>);
}

export default Launcher;