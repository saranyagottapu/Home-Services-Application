import { Link } from "react-router-dom";
import axios from "axios";
import { useState } from "react";

function Admin() {
  const [data, setData] = useState([]);
  const [showTable, setShowTable] = useState(false);
  const [search, setSearch] = useState("");
  const [currentPage, setCurrentPage] = useState(1);
  const [sortField, setSortField] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");

  const rowsPerPage = 5;

  const handleViewAllWorks = () => {
    axios.get("http://localhost:3019/Mapping/admin/all")
      .then(res => {
        setData(res.data);
        setShowTable(true);
      })
      .catch(err => console.error("Error loading all works:", err));
  };

  const handleBack = () => {
    setShowTable(false);
    setData([]);
    setCurrentPage(1);
    setSearch("");
    setSortField("");
    setSortOrder("asc");
  };

  const handleSort = (field) => {
    if (sortField === field) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
      setSortField(field);
      setSortOrder("asc");
    }
  };

  const handleExportCSV = () => {
    const headers = ["Work Name", "User Name", "Worker Name", "Status", "Date"];
    const csvRows = [headers.join(",")];

    filteredAndSortedData.forEach(item => {
      csvRows.push([
        `"${item.workName}"`,
        `"${item.userName}"`,
        `"${item.workerName}"`,
        `"${item.workStatus}"`,
        `"${new Date(item.dateTime).toLocaleString()}"`
      ].join(","));
    });

    const blob = new Blob([csvRows.join("\n")], { type: "text/csv" });
    const url = URL.createObjectURL(blob);
    const a = document.createElement("a");
    a.href = url;
    a.download = "all_works.csv";
    a.click();
    URL.revokeObjectURL(url);
  };

  // Search + Sort Logic
  const filteredData = data.filter(item =>
    item.workName?.toLowerCase().includes(search.toLowerCase()) ||
    item.userName?.toLowerCase().includes(search.toLowerCase()) ||
    item.workerName?.toLowerCase().includes(search.toLowerCase()) ||
    item.workStatus?.toLowerCase().includes(search.toLowerCase())
  );

  const filteredAndSortedData = [...filteredData].sort((a, b) => {
    if (!sortField) return 0;
    const aVal = sortField === "dateTime" ? new Date(a[sortField]) : a[sortField]?.toLowerCase();
    const bVal = sortField === "dateTime" ? new Date(b[sortField]) : b[sortField]?.toLowerCase();

    if (aVal < bVal) return sortOrder === "asc" ? -1 : 1;
    if (aVal > bVal) return sortOrder === "asc" ? 1 : -1;
    return 0;
  });

  const indexOfLast = currentPage * rowsPerPage;
  const indexOfFirst = indexOfLast - rowsPerPage;
  const currentData = filteredAndSortedData.slice(indexOfFirst, indexOfLast);
  const totalPages = Math.ceil(filteredAndSortedData.length / rowsPerPage);

  return (
    <div style={{ padding: "20px" }}>
      {!showTable ? (
        <>
          <h1>Welcome to Admin Dashboard</h1>
          <Link to="/add">Add Worker</Link><br />
          <Link to="/View">View All Details</Link><br />
          <Link to="/addcat">Add a Category</Link><br />
          <Link to="/addsubcat">Add a SubCategory</Link><br />
          <Link to="/updcat">Update</Link><br />
          <Link to="/mngwork">Manage Workers</Link><br /><br />
          <button onClick={handleViewAllWorks}>📋 View All Works</button>
        </>
      ) : (
        <>
          <h2>All Assigned Works</h2>
          <button onClick={handleBack}>← Back to Dashboard</button>
          <br /><br />
          <input
            type="text"
            placeholder="Search by work/user/worker/status..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            style={{ padding: "5px", width: "300px" }}
          />
          <button onClick={handleExportCSV} style={{ marginLeft: "15px" }}>
            📁 Export to CSV
          </button>

          <table border="1" style={{ marginTop: "20px", width: "100%", borderCollapse: "collapse" }}>
  <thead>
    <tr>
      <th>ID</th>
      <th>Work Name</th>
      <th>User Name</th>
      <th>Worker Name</th>
      <th>Status</th>
      <th>Money Status</th>
      <th>Rating</th>
      <th>Review</th>
      <th onClick={() => handleSort("dateTime")} style={{ cursor: "pointer" }}>
        Date {sortField === "dateTime" && (sortOrder === "asc" ? "↑" : "↓")}
      </th>
    </tr>
  </thead>
  <tbody>
    {currentData.map((item) => (
      <tr key={item.id}>
        <td>{item.id}</td>
        <td>{item.workName}</td>
        <td>{item.userName}</td>
        <td>{item.workerName}</td>
        <td>{item.workStatus}</td>
        <td>{item.moneyStatus || "-"}</td>
        <td>{item.rating || "-"}</td>
        <td>{item.review || "-"}</td>
        <td>{new Date(item.dateTime).toLocaleString()}</td>
      </tr>
    ))}
  </tbody>
</table>

          {/* Pagination Controls */}
          <div style={{ marginTop: "15px" }}>
            <button
              onClick={() => setCurrentPage(p => Math.max(p - 1, 1))}
              disabled={currentPage === 1}
            >
              ⬅ Prev
            </button>
            <span style={{ margin: "0 10px" }}>
              Page {currentPage} of {totalPages}
            </span>
            <button
              onClick={() => setCurrentPage(p => Math.min(p + 1, totalPages))}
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

export default Admin;
