// Toggle Sidebar en móviles
document.addEventListener("DOMContentLoaded", function() {
  const sidebarToggle = document.querySelector(".sidebar-toggle");
  const body = document.body;

  sidebarToggle.addEventListener("click", function() {
    body.classList.toggle("sidebar-toggle-show");
  });
});