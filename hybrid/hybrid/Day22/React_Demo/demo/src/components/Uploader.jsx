import axios from "axios";
import { useState } from "react";

function Uploader(){
    const [file, setFile] =  useState([]);
    const sendFile = ()=>{
        debugger;
        const formData = new FormData();
        
        formData.append("file",file,file.name)
        axios.post("http://127.0.0.1:9999/upload",formData).then((reply)=>{
            debugger;
            alert(reply.data);
        })
    }
    return (<>
                     <h1>Welcome Home</h1>
                     <input type='file' multiple onChange={(args)=>{
                        debugger;setFile(args.target.files[0]);
                     }}></input>   
                     <button onClick={sendFile}>Upload</button>
                </>
                );
}
export default Uploader;
