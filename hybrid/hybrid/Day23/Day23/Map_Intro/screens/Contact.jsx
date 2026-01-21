import { useEffect } from 'react';
import {View} from 'react-native';
import {StyleSheet, Text,Button} from 'react-native-paper';
import * as React from 'react';
import { Snackbar } from 'react-native-paper';
import { getTranslation,initLocales } from '../utils/localization';

function Contact(props) {
  
   useEffect(()=>{
            debugger;
            // initLocales("en");
            initLocales("hi");
        }, [])
      const [visible, setVisible] = React.useState(false);
    
      const onToggleSnackBar = () => setVisible(!visible);
    
      const onDismissSnackBar = () => setVisible(false);
    return (<View style={{flex: 1, margin:10}}>
                <Text>{getTranslation("contact-us-label")}</Text>
                  <Button onPress={()=>{props.navigation.navigate("go-home")}} 
                        title={getTranslation("Home-Button-Title")}></Button>
                <Button onPress={()=>{props.navigation.navigate("go-about")}}  
                        title={getTranslation("About-Us-Title")}></Button>
                 <View style={{flex:1, margin: 10}} >
                  <Button onPress={onToggleSnackBar}>{visible ? getTranslation("show-button2") : getTranslation("show-button1")}</Button>
                  <Snackbar
                    visible={visible}
                    onDismiss={onDismissSnackBar}
                    action={{
                      label: 'Undo',
                      onPress: () => {
                        debugger;
                        alert(getTranslation("undo-message"))
                      },
                    }}>
                   {getTranslation("Record-removed-alert")}
                  </Snackbar>
                </View>
            </View>);
}


export default Contact;