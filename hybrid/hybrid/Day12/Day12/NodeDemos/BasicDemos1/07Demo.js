const httpHelper = require('http');
// console.log(httpHelper);

const server = httpHelper.createServer((request,response)=>{
    // console.log("Details from Browser received are:");
    // console.log("Default Language Details " + request.headers['accept-language']);
    // console.log("Browser Details " + request.headers['user-agent']);
    // console.log("Url Called is " + request.url);
    if(request.url == "/api/employees")
    {
        var employees = [{No : 11, Name : "mahesh1", Address: "Pune1"},
                         {No : 12, Name : "mahesh2", Address: "Pune2"},
                         {No : 13, Name : "mahesh3", Address: "Pune3"},
                         {No : 14, Name : "mahesh4", Address: "Pune4"}
        ];

        var dataInString = JSON.stringify(employees);
        response.setHeader("Content-Type", "application/json");
        response.write(dataInString);
    }
    else if(request.url == "/about")
    {
        var reply = `<html>
                        <head>
                            <title>Demo NODE</title>
                        </head>
                        <body>
                            <h1>Welcome to Node JS</h1>
                        </body>
                    </html>`;

        response.setHeader("Content-Type", "text/html");
        response.write(reply)
    }
    else
    {
        response.setHeader("Content-Type", "text/plain");
        response.write("Blah! Blah!");
    }
    response.end();

});

server.listen(9999,()=>{console.log("server started listening on port no 9999")});