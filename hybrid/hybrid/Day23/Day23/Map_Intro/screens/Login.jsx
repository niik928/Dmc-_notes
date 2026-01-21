import AsyncStorage from '@react-native-async-storage/async-storage';
import { useContext, useEffect, useState } from 'react';
import {StyleSheet,View, Text, Button, TextInput} from 'react-native';
import UserContext from '../contexts/UserContext';
import axios from 'axios';
function Login(props) 
{
    var uName = useContext(UserContext);

    const [credentials, setCredentials] = useState({userName: "", password: ""});
    var url = `http://172.18.4.77:9898/login`;

    const SignIn = ()=>{
      console.log("sending credentials to node server");
      console.log(credentials);

      axios.post(url, credentials).then(async (reply)=>{
          if(reply.data.token!=undefined || reply.data.token!=null)
          {
            await AsyncStorage.setItem("token", reply.data.token);
            await AsyncStorage.setItem("loggedInuser", credentials.userName);
            props.navigation.navigate("go-home");
          }
          else
          {
            //fallback
          }
      });
    }

    return (<View style={styles.container}>
                 <Text style={styles.content}>Welcome {uName}</Text>
                 <Text style={styles.field}>User Name</Text>
                 <TextInput style={styles.TextInput} value={credentials.userName}
                 onChangeText={(value)=>
                            {
                              // debugger;
                              setCredentials({...credentials, userName: value})
                            }
                          }/>
                 <Text style={styles.field}>Password</Text>
                 <TextInput style={styles.TextInput} value={credentials.password}
                 onChangeText={(value)=>
                            {
                              setCredentials({...credentials, password: value})
                            }
                          }/>
                 <Button title='Sign In' onPress={SignIn}></Button>
            </View>);
}


const styles = StyleSheet.create(
{
  container: {
    margin: 60,
    backgroundColor: "skyblue", 
    height: 500
  },


  content: {
    height: 40,
    margin: 5,
    backgroundColor: "black",
    color: 'white',
    fontWeight: "bold",
    padding: 10
  },

   field: {
    height: 40,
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
  },
      TextInput: {
        margin: 5,
        padding: 10,
        borderColor: "black",
        backgroundColor:"white",
        borderWidth: 2
    },
})


export default Login;