import {useState} from "react"
import "./App.css"

const API_URL = import.meta.env.VITE_API_UTL || "http://localhost:8080"

function App() {
    const [data, setData] = useState<string>("")
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState(null)

    const fetchData = async () => {
        setLoading(true)
        setError(null)
        try {
            const response = await fetch(`${API_URL}/test`)
            if (!response.ok) {
                // noinspection ExceptionCaughtLocallyJS
                throw new Error("Network response was not ok")
            }
            const result = await response.text()
            setData(result)
        } catch (err: any) {
            setError(err.message)
        } finally {
            setLoading(false)
        }
    }

    return (
        <>
            <button onClick={fetchData} disabled={loading}>
                {loading ? "Loading..." : "Fetch Data from Java Backend"}
            </button>
            {error && <p className="error-message">Error: {error}</p>}
            {data.length > 0 && (
                <div>
                    {data}
                </div>
            )}
        </>
    )
}

export default App
