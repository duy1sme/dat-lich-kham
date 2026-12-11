const statusEl = document.getElementById('status');

fetch('/api/health')
  .then(res => res.json())
  .then(data => {
    statusEl.textContent = `Backend: ${data.app} | Database: ${data.database}`;
  })
  .catch(() => {
    statusEl.textContent = 'Không gọi được backend.';
  });
