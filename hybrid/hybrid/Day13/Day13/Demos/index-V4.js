const express = require('express');

const app = express();

app.use((request, response, next)=>{
    response.write("HI");
    next();
})

app.use((request, response, next)=>{
    response.write("HELLo");
      next();
})

app.use((request, response, next)=>{
    response.write("Bye");
    response.end();  
})
app.listen(9898,()=>{console.log("Server started at PORT No 9898 ")})
