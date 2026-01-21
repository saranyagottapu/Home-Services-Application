import { useState } from "react";
import axios from "axios";

function AddCategory() {
  const [category, setCategory] = useState({
    catname: "",
    imageUrl: ""
  });

  const [categoryAdded, setCategoryAdded] = useState(false); // to show sub form
  const [subService, setSubService] = useState({
    name: "",
    imageUrl: ""
  });

  const CatChange = (e) => {
    setCategory({ ...category, [e.target.name]: e.target.value });
  };

  const SubChange = (e) => {
    setSubService({ ...subService, [e.target.name]: e.target.value });
  };

  const submitCategory = async (e) => {
    e.preventDefault();
    if (!category.catname || !category.imageUrl) {
      alert("All category fields required");
      return;
    }

    try {
      const res = await axios.post("http://localhost:3019/admin/add-category", category);
      alert("Category added!");
      localStorage.setItem("catId", res.data.id); // Save for subcategory use
      setCategoryAdded(true);
    } 
    catch (err) {
      alert("Error adding category");
      console.log(err);
    }
  };

  const submitSub = async (e) => {
    e.preventDefault();
    const catId = localStorage.getItem("catId");
    if (!subService.name  || !subService.imageUrl) {
      alert("All subcategory fields required");
      return;
    }

    try {
      const newSub = {
        ...subService,
        category: { id: catId }
      };

      await axios.post("http://localhost:3019/admin/add-subservice", newSub);
      alert("Subcategory added!");
      setSubService({ name: "", imageUrl: "" });
    } catch (err) {
      if (err.response?.status === 400) {
        alert("Category already exists!");
      } else {
        alert("Error adding category");
      }
    }

  };

  return (
    <div style={{ padding: "20px" }}>
      {!categoryAdded && (
        <>
            <h2>Add Category</h2>
            <form onSubmit={submitCategory}>
              <input type="text" name="catname" placeholder="Category Name" value={category.catname} onChange={CatChange} /><br /><br />
              <input type="text" name="imageUrl" placeholder="Image URL" value={category.imageUrl} onChange={CatChange} /><br /><br />
              <button type="submit">Add Category</button>
            </form>
        </>
      )}

      {categoryAdded && (
        <>
          <hr />
          <h2>Add SubCategory to "{category.catname}"</h2>
          <form onSubmit={submitSub}>
            <input type="text" name="name" placeholder="SubService Name" value={subService.name} onChange={SubChange} /><br /><br />
            <input type="text" name="imageUrl" placeholder="Image URL" value={subService.imageUrl} onChange={SubChange} /><br /><br />
            <button type="submit">Add SubCategory</button>
          </form>
          
        </>
      )}
    </div>
  );
}

export default AddCategory;
