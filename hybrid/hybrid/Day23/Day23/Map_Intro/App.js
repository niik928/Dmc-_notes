import { useState } from 'react';
import { Button, StyleSheet, Text, View } from 'react-native';

export default function App() {

  const [tasks, setTasks] = useState([{id: 1, desc:"Study IOS" },
                                      {id: 2, desc:"Study C++" },
                                      {id: 3, desc:"Study Android" }]);

  const Remove = (id)=>{
    var filteredTasks =  tasks.filter((task)=>{ return task.id !=id  });
    setTasks(filteredTasks);
  }
  return (
    <View style={styles.container}>
        {
          tasks.map((tsk) =>{
            return  <View  key={tsk.id}>
                      <Text style={styles.content}>{tsk.desc}</Text>
                      <Button style={styles.button} 
                      onPress={()=>{Remove(tsk.id)}} title='Remove'>
                      </Button>
                    </View>
                  
          })
        }
    </View>
  );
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


  buttonRemove: {
    height: 40,
    width: 100,
    margin: 10,
    backgroundColor: "red",
    color: "white",
    fontWeight : "bold"
  }

}

);
