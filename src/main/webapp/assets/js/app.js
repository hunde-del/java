document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('[data-password-toggle]').forEach((button) => {
    button.addEventListener('click', () => {
      const input = document.querySelector(button.dataset.passwordToggle);
      if (input) input.type = input.type === 'password' ? 'text' : 'password';
    });
  });

  document.querySelectorAll('[data-delete-title]').forEach((button) => {
    button.addEventListener('click', () => {
      document.getElementById('deleteTaskTitle').textContent = button.dataset.deleteTitle;
      document.getElementById('deleteTaskId').value = button.dataset.deleteId;
    });
  });
});
