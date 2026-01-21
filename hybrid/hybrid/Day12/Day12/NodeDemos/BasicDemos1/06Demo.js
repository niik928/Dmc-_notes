var fs = require('fs');


console.log("hi");

fs.readdir("C:\\DMC_Aug24\\Day12\\NodeDemos\\BasicDemos1", DoSomething);

console.log("bye");


function DoSomething(err, result)
{
    if(err==null)
    {
        result.map(item =>{console.log(item);});
    }
    else
    {
        console.log("Something wrong!");
    }
}