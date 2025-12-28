import { useAuth } from "../auth/AuthContext";
import { useNavigate } from "react-router-dom";

const Dashboard = () => {
  const { logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <div className="dashboard-container">
      <nav className="dashboard-nav">
        <div className="dashboard-logo">🔐 SecureAuth</div>
        <button className="btn-logout" onClick={handleLogout}>
          🚪 Logout
        </button>
      </nav>

      <div className="dashboard-content">
        <div className="welcome-card">
          <h1>🎉 Welcome to Dashboard</h1>
          <p>You have successfully authenticated with JWT security.</p>

          <div className="user-info">
            <div className="user-info-item">
              <div className="icon">👤</div>
              <div>
                <div className="label">Username</div>
                <div className="value">John Doe</div>
              </div>
            </div>
            <div className="user-info-item">
              <div className="icon">📧</div>
              <div>
                <div className="label">Email</div>
                <div className="value">john@example.com</div>
              </div>
            </div>
            <div className="user-info-item">
              <div className="icon">📱</div>
              <div>
                <div className="label">Mobile</div>
                <div className="value">+91 9876543210</div>
              </div>
            </div>
          </div>

          <div className="stats-grid">
            <div className="stat-card">
              <h3>Status</h3>
              <div className="value">✅ Active</div>
            </div>
            <div className="stat-card">
              <h3>Session</h3>
              <div className="value">🔒 Secure</div>
            </div>
            <div className="stat-card">
              <h3>Auth Type</h3>
              <div className="value">🎫 JWT</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
