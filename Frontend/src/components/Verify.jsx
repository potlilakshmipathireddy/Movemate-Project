import { useEffect, useState } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";

function Verify() {

    const [searchParams] = useSearchParams();
    const navigate = useNavigate();

    const [message, setMessage] = useState("Verifying your email...");

    useEffect(() => {

        const token = searchParams.get("token");

        if (!token) {
            setMessage("Invalid Verification Link");
            return;
        }

        fetch(`http://localhost:8080/auth/verify?token=${token}`)

            .then(async (res) => {

                const text = await res.text();

                if (res.ok) {
                    setMessage("✅ Email Verified Successfully");

                    setTimeout(() => {
                        navigate("/login?verified=true");
                    }, 2000);

                } else {

                    setMessage(text || "Verification Failed");

                    setTimeout(() => {
                        navigate("/login?verified=false");
                    }, 2000);
                }

            })

            .catch(() => {

                setMessage("Server Error. Please try again.");

                setTimeout(() => {
                    navigate("/login?verified=false");
                }, 2000);

            });

    }, []);

    return (

        <div
            style={{
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                height: "100vh",
                fontSize: "25px",
                fontWeight: "bold"
            }}
        >
            {message}
        </div>

    );

}

export default Verify;