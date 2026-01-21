import { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function User() {
  const nav = useNavigate();
  const [form, setForm] = useState({
    location: "",
    phone: "",
    dateTime: ""
  });

  const [showTable, setShowTable] = useState(false);
  const [myData, setMyData] = useState([]);
  const [search, setSearch] = useState("");
  const [currentPage, setCurrentPage] = useState(1);
  const [otpMap, setOtpMap] = useState({});
  const rowsPerPage = 5;

  const email = localStorage.getItem("email");

  const change = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const submit = async (e) => {
    e.preventDefault();
    const { location, phone, dateTime } = form;
    if (!location || !phone || !dateTime) {
      alert("All fields are required");
      return;
    }

    localStorage.setItem("location", location);

    try {
      const res = await axios.post("http://localhost:3019/usdb/user", form, {
        withCredentials: true,
      });
      alert("✅ Booking submitted!");
      console.log(res.data);
      nav("/cat");
    } catch (err) {
      console.error(err);
      if (err.response?.data) {
        alert(err.response.data);
      } else {
        alert("❌ Something went wrong");
      }
    }
  };

  const viewBookings = () => {
    axios
      .get(`http://localhost:3019/Mapping/user/${email}`, { withCredentials: true })
      .then((res) => {
        setMyData(res.data);
        setShowTable(true);
      })
      .catch((err) => console.error("Error fetching bookings:", err));
  };

  const verifyOtp = (id) => {
  const otp = otpMap[id];
  if (!otp) {
    alert("Please enter the OTP first");
    return;
  }

  axios.post(`http://localhost:3019/Mapping/verify-otp/${id}?otp=${otp}`)
    .then(res => {
      alert("✅ OTP Verified Successfully!");
      viewBookings(); // Refresh table after verification
      console.log(res.data);
    })
    .catch(err => {
      alert("❌ Invalid OTP");
      console.error(err);
    });
};

const markWorkerReached = (id) => {
  axios.put(`http://localhost:3019/Mapping/worker-arrived/${id}`)
    .then(res => {
      alert("Worker Marked as Reached. OTP sent to you.");
      viewBookings(); // refresh
      console.log(res);
    })
    .catch(err => {
      console.error(err);
      alert("Error marking worker as arrived");
    });
};

const completeWork = (id) => {
  axios.put(`http://localhost:3019/Mapping/complete/${id}`)
    .then(() => {
      alert("✅ Work marked as completed");
      viewBookings();
    })
    .catch(() => alert("❌ Failed to mark complete"));
};


  useEffect(() => {
    let interval;
    if (showTable) {
      viewBookings();
      interval = setInterval(() => {
        viewBookings();
      }, 10000); // auto-refresh every 10 seconds
    }

    return () => clearInterval(interval);
  }, [showTable]);

  const handleBack = () => {
    setShowTable(false);
    setCurrentPage(1);
    setSearch("");
  };


  
  const filteredData = myData.filter((item) =>
    [item.workName, item.workerName, item.workStatus]
      .join(" ")
      .toLowerCase()
      .includes(search.toLowerCase())
  );

  const indexOfLast = currentPage * rowsPerPage;
  const indexOfFirst = indexOfLast - rowsPerPage;
  const currentData = filteredData.slice(indexOfFirst, indexOfLast);
  const totalPages = Math.ceil(filteredData.length / rowsPerPage);

  return (
    <div style={{ padding: "20px" }}>
      {!showTable ? (
        <>
          <h1>Welcome to User Dashboard</h1>
          <form onSubmit={submit}>
            <label>Location:</label><br />
            <input
              type="text"
              name="location"
              placeholder="Enter your location"
              onChange={change}
            /><br /><br />

            <label>Phone:</label><br />
            <input
              type="text"
              name="phone"
              placeholder="Enter your phone number"
              onChange={change}
            /><br /><br />

            <label>Date & Time:</label><br />
            <input
              type="datetime-local"
              name="dateTime"
              onChange={change}
            /><br /><br />

            <button type="submit">📥 Submit</button>
          </form>

          <br />
          <button onClick={viewBookings}>📋 View My Bookings</button>
        </>
      ) : (
        <>
          <h2>📌 My Assigned Works</h2>
          <button onClick={handleBack}>← Back to Form</button><br /><br />

          <input
            type="text"
            placeholder="🔍 Search by work, worker, or status"
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            style={{ padding: "5px", width: "300px", marginBottom: "10px" }}
          />

          <table border="1" width="100%" style={{ marginTop: "10px" }}>
            <thead>
              <tr>
                <th>Work</th>
                <th>Worker</th>
                <th>Status</th>
                <th>Assigned Date</th>
                <th>OTP Verification</th> {/* ✅ Added */}
              </tr>
            </thead>
            <tbody>
              {currentData.map((item) => (
                <tr key={item.id}>
                  <td>{item.workName}</td>
                  <td>{item.workerName}</td>
                  <td>{item.workStatus}</td>
                  <td>{new Date(item.dateTime).toLocaleString()}</td>
                  <td>
                    <td>
  {item.workStatus === "Assigned" && (
    <span style={{ color: "gray" }}>⏳ Waiting for worker to respond</span>
  )}

  {item.workStatus === "Accepted" && !item.workerReached && (
    <button onClick={() => markWorkerReached(item.id)}>🚶 Worker Reached</button>
  )}

  {item.workerReached && !item.otpVerified && (
    <>
      <input
        type="text"
        placeholder="Enter OTP"
        value={otpMap[item.id] || ""}
        onChange={(e) =>
          setOtpMap((prev) => ({ ...prev, [item.id]: e.target.value }))
        }
      />
      <button onClick={() => verifyOtp(item.id)}>Verify OTP</button>
    </>
  )}

  {item.otpVerified && !item.completed && (
    <button onClick={() => completeWork(item.id)}>✅ Complete Work</button>
  )}

  {item.completed && <span style={{ color: "blue" }}>🎉 Work Completed</span>}
</td>

                </td>
                                
                </tr>
              ))}
            </tbody>
          </table>

          <div style={{ marginTop: "15px" }}>
            <button
              onClick={() => setCurrentPage((p) => Math.max(p - 1, 1))}
              disabled={currentPage === 1}
            >
              ⬅ Prev
            </button>

            <span style={{ margin: "0 10px" }}>
              Page {currentPage} of {totalPages}
            </span>

            <button
              onClick={() => setCurrentPage((p) => Math.min(p + 1, totalPages))}
              disabled={currentPage === totalPages}
            >
              Next ➡
            </button>
          </div>
        </>
      )}
    </div>
  );
}

export default User;
