import AsyncStorage from '@react-native-async-storage/async-storage';
import { useEffect, useState } from 'react';
import {StyleSheet,View, Text, Button} from 'react-native';
import axios from 'axios';
function About(props) {
    var url = `http://172.18.4.77:9898/employees`;
    const [EName, setEName] = useState("");
    const [userName, setUserName] = useState("");
    const [token,setToken] = useState(null);
    const [emps, setEmps] = useState([]);

  //  useEffect(()=>{
  //         debugger;
  //         AsyncStorage.getItem("EName").then((value)=>{setEName(value);})
  //     }, [])

    useEffect(()=>{
         AsyncStorage.getItem("loggedInuser").then((value)=>{
            if(value!=null || value!=undefined)
            {
              setUserName(value);
            }
            else
            {
              setUserName(userNameFromContext)
            }
        })

         AsyncStorage.getItem("token").then((value)=>{
          setToken(value)
        });
      }, [])

    useEffect(()=>{
      debugger;
      if(token!=null || token!=undefined)
      {
        axios.get(url, {headers:{Authorization: token}}).then(reply=>{
          debugger;
          setEmps(reply.data);
        })
      }
    }, [token])

    return (<View style={styles.container}>
                {/* <Text style={styles.content}>About Us | Welcome {EName}</Text> */}
                 <Text style={styles.content}>About Us | Welcome {userName}</Text>
                  
                  <View>
                  {
                    emps.map((emp)=>{
                                        return <View  key={emp.No} style={styles.container1}>
                                                <Text style={styles.content}>{emp.Name}</Text>
                                                <Button style={styles.buttonRemove} 
                                                onPress={()=>{Remove(emp.No)}} title='Remove'>
                                                </Button>
                                              </View>
                    })
                  }
                  </View>
                <Button onPress={()=>{props.navigation.navigate("go-home")}} 
                        title='Home'></Button>
                <Button onPress={()=>{props.navigation.navigate("go-contact")}}  
                        title='Contact Us'></Button>
            </View>);
}


const styles = StyleSheet.create(
{
  container: {
    margin: 60,
    backgroundColor: "skyblue",
    height: 300
  },

   container1: {
    margin: 20,
    backgroundColor: "yellow",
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
  },

  buttonRemove: {
    height: 40,
    width: 100,
    margin: 10,
    backgroundColor: "red",
    color: "white",
    fontWeight : "bold"
  }


})


export default About;