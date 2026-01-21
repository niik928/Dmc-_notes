function SayHi(name)
{
    console.log("hi " + name    );
}

const pi = 3.14;

class Person
{
    constructor(no, name, address)
    {
        this.No = no; this.Name = name; this.Address = address;
    }
    Print()
    {
        console.log(this.No + this.Name + this.Address);
    }
}

var arr = new Array();
arr.push("Monday");
arr.push("Tuesday");
arr.push("Wednesday");

module.exports = { SayHi, pi, Person, arr}