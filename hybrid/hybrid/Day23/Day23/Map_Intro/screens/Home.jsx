import AsyncStorage from '@react-native-async-storage/async-storage';
import { useContext, useEffect, useState } from 'react';
import {StyleSheet,View, Text, Button, TextInput} from 'react-native';
import UserContext from '../contexts/UserContext';
function Home(props) 
{
    var userNameFromContext =  useContext(UserContext)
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
    }, [])

    const [Name, setName ] =  useState("")
    const [userName, setUserName] = useState("");


    const OnTextChange = (value)=>{
        setName(value);
    }

     const HandleClick =  ()=>{
            AsyncStorage.setItem("EName", Name).then(()=>{
            console.log("Data Added To Storage!")
        });
    }

    return (<View style={styles.container}>
                <Text style={styles.content}>Welcome Home {userName}</Text>
                 <Text style={styles.content}>Enter Name</Text>
                    <TextInput style={styles.TextInput} 
                                value={Name} 
                                onChangeText={OnTextChange}></TextInput>
                    <Button style={styles.Button} onPress={HandleClick} title="Save Storage"></Button>


                <Button onPress={()=>{props.navigation.navigate("go-about")}} 
                        title='About Us'></Button>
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
      TextInput: {
        margin: 10,
        padding: 10,
        borderColor: "blue",
        borderWidth: 2
    },
})


export default Home;