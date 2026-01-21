import { useEffect, useState } from "react";

function TestEffect() {

    const [company, setCompany] = useState("sunbeam")
    const [programmer, setProgrammer] = useState("Shailesh")

    const ChangeCompany = ()=>{
        setCompany("CDAC");
    }

     const ChangeProgrammer = ()=>{
        setProgrammer("Chetan");
    }

    useEffect(()=>{
         console.log("Component DID Mount like code called")
    },[])


    useEffect(()=>{
        console.log("ComponentDIDUpdate like code called because Company Change")
    },[company])

     useEffect(()=>{
         console.log("ComponentDIDUpdate like code called because Programmer Change")
    },[programmer])


    useEffect(()=>{
         console.log("ComponentDIDUpdate like code called because Company OR Programmer Change")
    },[company, programmer])

    const ChangeBoth = ()=>{
        setCompany("Infosys");
        setProgrammer("Harish");
    }

    console.log("render like code")
    return (<>
                <h1>{company}</h1>
                <button onClick={ChangeCompany}>Change Company</button>

                 <h1>{programmer}</h1>
                <button onClick={ChangeProgrammer}>Change Programmer Name</button>

                <button onClick={ChangeBoth}>Change Company + Programmer</button>
            </>);
}

export default TestEffect;