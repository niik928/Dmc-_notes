import AsyncStorage from "@react-native-async-storage/async-storage";
import { useState } from "react";
import { View, StyleSheet,Text,TextInput, Button } from "react-native";

function DemoStorage() 
{
    const [emp, setEmp] = useState({Name: "", Address: ""});
    const OnTextChange = (args)=>{
        setEmp({...emp, Name: args});
    }

    // const HandleClick =async  ()=>{
    //     debugger;
    //       await AsyncStorage.setItem("EName", emp.Name);
    //       console.log("Data Added!")
    //     }


    const HandleClick =  ()=>{
            AsyncStorage.setItem("EName", emp.Name).then(()=>{
            console.log("Data Added!")
        });
    }

    const HandleClick2 =  ()=>{
            AsyncStorage.getItem("EName").then((data)=>{
             setEmp({...emp, Name: data});
            });
        }


    return (     <View style={styles.container}>
                    <Text style={styles.Text}>Enter Your Name</Text>
                    <TextInput style={styles.TextInput} 
                                value={emp.Name} 
                                onChangeText={OnTextChange}></TextInput>
                    <Button style={styles.Button} onPress={HandleClick} title="Save Storage"></Button>

                    <Button style={styles.Button} onPress={HandleClick2} title="Get Storage"></Button>
                  </View>);
}

const styles = StyleSheet.create({
    container: {
        backgroundColor: 'skyblue',
        height: 300,
        width: 500,
        margin: 10
    },
     TextInput: {
        margin: 10,
        padding: 10,
        borderColor: "blue",
        borderWidth: 2
    },

      Text: {
        padding: 10
    },

     Button: {
        margin: 30,
        padding: 10,
    },

      content: {
        alignSelf: "center",
        alignContent: "center"
    }
})

export default DemoStorage;