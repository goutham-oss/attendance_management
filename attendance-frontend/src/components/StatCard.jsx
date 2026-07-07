function StatCard({ title, value }) {

  let valueClass = "";

  if (value === "Safe") {
    valueClass = "safe-text";
  } else if (value === "Warning") {
    valueClass = "warning-text";
  } else if (value === "Critical") {
    valueClass = "critical-text";
  }

  return (
    <div className="stat-card">

      <h3>{title}</h3>

      <h1 className={valueClass}>
        {value}
      </h1>

    </div>
  );
}

export default StatCard;