import { Button, Text, TextInput,Snackbar } from 'react-native-paper';
import { View } from 'react-native';
import { useState } from 'react';
function Registration() {
    const [showPassword,setShowPassword] = useState(true);
 
    return (<View style={{flex: 1, margin:5}}>
                <TextInput label={"Enter Your Name"} mode='outlined'/>
                
                <TextInput label={"Enter Your Password"} 
                           mode='outlined'        
                           secureTextEntry={showPassword}
                           right={<TextInput.Icon icon={"eye"}
                           onLongPress={(args)=>{
                            debugger;
                           }}
                           onPress={()=>{setShowPassword(!showPassword)}}
                        />}/>
                <Button icon={"login"}>
                        Register</Button>
                {/* <View style={{flexDirection:"row"}}>
                    <TextInput label={"Enter Your Password"} mode='outlined' secureTextEntry={showPassword}/>
                    <Button style={{marginTop: 25, marginLeft: -40}} icon={"eye"} onPress={()=>{setShowPassword(!showPassword)}}></Button>
                </View> */}

            </View>);
}

export default Registration;