import C from "./C";

function B(props) {
    return (<>
                <h1>This is B.</h1>
                <C uname={props.uname}/>
            </>);
}

export default B;