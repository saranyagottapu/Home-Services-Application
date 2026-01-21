import { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function UserCategories() {
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState(null);
  const [subServices, setSubServices] = useState([]);
  const navigate = useNavigate();

  // Fetch all categories
  useEffect(() => {
    axios
      .get("http://localhost:3019/usdb/categories")
      .then((res) => setCategories(res.data))
      .catch((err) => console.log("Error fetching categories", err));
  }, []);

  // On category click, get its subcategories
  const handleCategoryClick = (category) => {
    setSelectedCategory(category);
    axios
      .get(`http://localhost:3019/usdb/subservices/${category.id}`)
      .then((res) => setSubServices(res.data))
      .catch((err) => console.log("Error fetching subservices", err));
  };

  // Reset to main category view
  const clearSelection = () => {
    setSelectedCategory(null);
    setSubServices([]);
  };

  // Navigate to available workers for selected subcategory
  const handleSubcategoryClick = (sub) => {
    const location = localStorage.getItem("location");
    if (!location) {
      alert(" Please set your location first.");
      return;
    }
    navigate(`/avworks/${encodeURIComponent(sub.name)}`, {
  state: { fromSubcategory: true }, // 👈 pass a flag
});

  };

  return (
    <div style={{ padding: "20px" }}>
      <h2 style={{ marginBottom: "20px" }}>Service Categories</h2>

      {!selectedCategory ? (
        <div className="card-container">
          {categories.map((cat) => (
            <div
              className="card"
              key={cat.id}
              onClick={() => handleCategoryClick(cat)}
            >
              <img
                src={cat.imageUrl || "https://via.placeholder.com/300"}
                alt={cat.catname}
                className="card-image"
              />
              <h3>{cat.catname}</h3>
            </div>
          ))}
        </div>
      ) : (
        <div className="fade-slide">
          <button
            onClick={clearSelection}
            style={{ marginTop: "30px", marginBottom: "15px" }}
          >
            ← Back to Categories
          </button>
          <h2>Subcategories under "{selectedCategory.catname}"</h2>

          {subServices.length === 0 ? (
            <p>No subcategories found for this category.</p>
          ) : (
            <div className="card-container">
              {subServices.map((sub) => (
                <div
                  className="card"
                  key={sub.id}
                  onClick={() => handleSubcategoryClick(sub)}
                  style={{ cursor: "pointer" }}
                >
                  <img
                    src={sub.imageUrl || "https://via.placeholder.com/300"}
                    alt={sub.name}
                    className="card-image"
                  />
                  <h4>{sub.name}</h4>
                </div>
              ))}
            </div>
          )}
        </div>
      )}
    </div>
  );
}

export default UserCategories;
