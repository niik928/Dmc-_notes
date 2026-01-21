import { NavigationContainer } from '@react-navigation/native';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import {StyleSheet,View, Text} from 'react-native';
import About from './About';
import Home from './Home';
import Contact from './Contact';
import UserContext from '../contexts/UserContext';
import Login from './Login';
function Launcher() 
{
    var Stack = createNativeStackNavigator();
    return (<NavigationContainer>
               <UserContext.Provider value='GUEST'>
                 <Stack.Navigator>
                    <Stack.Screen name='login' component={Login}/>
                    <Stack.Screen name='go-home' component={Home}/>
                    <Stack.Screen name='go-about' component={About}/>
                    <Stack.Screen name='go-contact' component={Contact}/>
                 </Stack.Navigator>
               </UserContext.Provider>
            </NavigationContainer>);
}


const styles = StyleSheet.create(
{
  container: {
    margin: 60,
    backgroundColor: "skyblue"
  },


  content: {
    height: 40,
    margin: 10,
    backgroundColor: "black",
    color: 'white',
    fontWeight: "bold",
    padding: 10
  },


  button: {
    height: 40,
    width: 100,
    margin: 10,
    backgroundColor: "red",
    color: "white",
    fontWeight : "bold"
  }
})


export default Launcher;