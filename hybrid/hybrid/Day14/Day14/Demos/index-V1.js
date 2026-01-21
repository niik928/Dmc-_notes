const express = require('express');
const mysql = require('mysql');
const cors = require('cors');
const config = require('config');

const app = express();

app.use(express.json());

var connectionDetails = {
                              host     : config.get("server"),
                              user     :config.get("username"),
                              password : config.get("password"),
                              database : config.get("dbname"),
                              port: config.get("port")
                        };

// app.use((request, response, next)=>{
//     response.setHeader("Access-Control-Allow-Origin", "*");
//     response.setHeader("Access-Control-Allow-Headers", "*");
//     response.setHeader("Access-Control-Allow-Methods", "*");
//     next();
// })


app.use(cors());

app.get("/employees", (request, response)=>{
    const connection = mysql.createConnection(connectionDetails);
    connection.connect();

    var queryText = `select * from employee`;

    connection.query(queryText, (error, result)=>
        {
            response.setHeader("content-type", "application/json");
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result); 
                response.write(dataInJSON)
                response.end();
            }
            else
            {
                console.log(error);
                response.write(error);
                response.end();
            }
        connection.end();
    })
});

app.get("/employees/:No", (request, response)=>{
    var No = request.params.No;
    const connection = mysql.createConnection(connectionDetails);
    connection.connect();

    var queryText = `select * from employee where No = ${No}`;

    connection.query(queryText, (error, result)=>
        {
            response.setHeader("content-type", "application/json");
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result); 
                response.write(dataInJSON)
                response.end();
            }
            else
            {
                console.log(error);
                response.write(error);
                response.end();
            }
        connection.end();
    })
});

app.post("/employees", (request, response)=>{

    console.log("Data Received from request Body is: ");
    console.log(request.body);

    const connection = mysql.createConnection(connectionDetails);
    connection.connect();

    var queryText = `insert into employee(Name, Address) 
                     values('${request.body.Name}', '${request.body.Address}')`;

    console.log(queryText);

    connection.query(queryText, (error, result)=>
        {
            response.setHeader("content-type", "application/json");
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result); 
                response.write(dataInJSON)
                response.end();
            }
            else
            {
                console.log(error);
                response.write(error);
                response.end();
            }
        connection.end();
    })
});

app.put("/employees/:No", (request, response)=>
{
    var No = request.params.No; //No from Header
    var Name = request.body.Name;   //Name from Body
    var Address = request.body.Address; //Address from Body
    const connection = mysql.createConnection(connectionDetails);
    connection.connect();

    var queryText = `update employee set Name = '${Name}', 
                            Address= '${Address}' where No = ${No}`;

    console.log(queryText);

    connection.query(queryText, (error, result)=>
        {
            response.setHeader("content-type", "application/json");
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result); 
                response.write(dataInJSON)
                response.end();
            }
            else
            {
                console.log(error);
                response.write(error);
                response.end();
            }
        connection.end();
    })
});

app.delete("/employees/:No", (request, response)=>
{
    var No = request.params.No; //No from Header
 
    const connection = mysql.createConnection(connectionDetails);
    connection.connect();

    var queryText = `delete from employee where No = ${No}`;

    console.log(queryText);

    connection.query(queryText, (error, result)=>
        {
            response.setHeader("content-type", "application/json");
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result); 
                response.write(dataInJSON)
                response.end();
            }
            else
            {
                console.log(error);
                response.write(error);
                response.end();
            }
        connection.end();
    })
});

const port = config.get("httpport");

app.listen(port,()=>
    {
        console.log(`Server started at PORT No  ${port} `)
    })