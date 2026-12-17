function ProfileCard({ name, role, experience, available }) {
  return (
    <div style={{
      border: "1px solid #ddd",
      borderRadius: "8px",
      padding: "16px",
      margin: "8px 0",
      maxWidth: "320px"
    }}>
      <h2 style={{ margin: "0 0 4px" }}>{name}</h2>
      <p style={{ margin: "0 0 8px", color: "#666" }}>{role}</p>
      <p style={{ margin: "0 0 8px" }}>Experience: {experience} years</p>
      <p style={{ margin: 0 }}>
        {available ? "🟢 Available" : "🔴 Not available"}
      </p>
    </div>
  );
}

export default ProfileCard;