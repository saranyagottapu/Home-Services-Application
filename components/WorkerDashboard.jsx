import { useEffect, useState } from "react";
import axios from "axios";

function WorkerDashboard() {
  const [assignedWork, setAssignedWork] = useState([]);
  const email = localStorage.getItem("email");

  useEffect(() => {
  axios
    .get(`http://localhost:3019/Mapping/worker/${email}`)
    .then((res) => {
      const filtered = res.data.filter(work => work.workStatus !== "Rejected");
      setAssignedWork(filtered);
    })
    .catch((err) => console.error("Error fetching work for worker", err));
}, [email]);

  const updateStatus = (id, status) => {
  axios
    .put(`http://localhost:3019/Mapping/status/${id}?status=${status}`)
    .then(() => {
      alert(`Work ${status}`);
      // Update status in local state instead of reloading
      setAssignedWork(prev =>
        prev.map(work =>
          work.id === id ? { ...work, workStatus: status } : work
        )
      );
    })
    .catch(() => alert("Error updating work status"));
};

  return (
    <div style={{ padding: "20px" }}>
      <h2>Welcome to Worker Dashboard</h2>

      {assignedWork.length === 0 ? (
        <p>No work assigned yet.</p>
      ) : (
        <table border="1" cellPadding="10">
          <thead>
            <tr>
              <th>Work</th>
              <th>User</th>
              <th>Date</th>
              <th>Status</th>
              <th>Actions</th>
              <th>Arrived</th>

            </tr>
          </thead>
          <tbody>
            {assignedWork.map((work) => (
              <tr key={work.id}>
                <td>{work.workName}</td>
                <td>{work.userName}</td>
                <td>{new Date(work.dateTime).toLocaleString()}</td>
                <td>{work.workStatus || "Assigned"}</td>
                <td>
                  <button onClick={() => updateStatus(work.id, "Accepted")}>Accept</button>{" "}
                  <button onClick={() => updateStatus(work.id, "Rejected")}>Reject</button>
                </td>

              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default WorkerDashboard;
