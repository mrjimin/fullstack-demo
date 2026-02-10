import {useEffect, useState} from 'react'
import './App.css'
import axios from "axios";

function App() {
    const [data, setData] = useState('')

    useEffect(() => {
        axios.get("/api/hello")
            .then(response => setData(response.data))
            .catch(error => console.log(error))
    })

    return (
        <div>
            받아온 값 : {data}
        </div>
    )
}

export default App
