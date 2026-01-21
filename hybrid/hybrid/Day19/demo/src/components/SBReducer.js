function SBReducer(data, action) 
{
    switch (action) {
        case "add":
            return data + 1;
        case "sub":
            return data - 1;
        default:
            return data;
    }
}

export default SBReducer;