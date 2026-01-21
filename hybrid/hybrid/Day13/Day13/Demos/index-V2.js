const helper = require('http');
const mysql = require('mysql');


var connectionDetails = {
                              host     : 'localhost',
                              user     : 'root',
                              password : 'manager',
                              database : 'dmcdb',
                              port: 3306
                        };
                        
const server = helper.createServer((request, response)=>{
    if(request.url == "/api/employees" && request.method == "GET")
    {
        const connection = mysql.createConnection(connectionDetails);
        connection.connect();
        var queryText = `select * from employee`;

        connection.query(queryText, (error, result)=>{
            if(error == null)
            {
                var dataInJSON = JSON.stringify(result);
                response.setHeader("content-type", "application/json"); 
                response.write(dataInJSON);
                 connection.end();
                response.end();
            }
            else
            {
                console.log("Something went wrong!");
                console.log("Technical Details are:");
                console.log(error);
                 response.setHeader("content-type", "application/json");
                response.write(error);
                 connection.end();
                response.end();
            }
        })
    }
    else if(request.url == "/api/employees" && request.method == "POST")
    {
        //Insert logic here
    }
    else if(request.url == "/api/employees" && request.method == "PUT")
    {
        //Update logic here
    }
    else if(request.url == "/api/employees" && request.method == "DELETE")
    {
        //Delete logic here
    }
    else
    {
        response.write("Resource not found!");
        response.end();
    }
    
})
server.listen(9898, ()=>{console.log("Server started at PORT 9898")})



