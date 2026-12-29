// Wait for the DOM to be fully loaded
document.addEventListener('DOMContentLoaded', function() {
  // Form validation enhancer
  const forms = document.querySelectorAll('form');
  forms.forEach(form => {
    form.addEventListener('submit', function(event) {
      if (!form.checkValidity()) {
        event.preventDefault();
        event.stopPropagation();
        
        // Highlight invalid fields
        const invalidFields = form.querySelectorAll(':invalid');
        invalidFields.forEach(field => {
          field.classList.add('border-red-500');
          
          // Add validation message if not already present
          if (!field.nextElementSibling || !field.nextElementSibling.classList.contains('validation-message')) {
            const message = document.createElement('p');
            message.classList.add('validation-message', 'text-red-500', 'text-sm', 'mt-1');
            message.textContent = field.validationMessage;
            field.parentNode.insertBefore(message, field.nextSibling);
          }
        });
      }
    });
    
    // Clear validation styling on input
    const inputs = form.querySelectorAll('input, textarea, select');
    inputs.forEach(input => {
      input.addEventListener('input', function() {
        input.classList.remove('border-red-500');
        
        // Remove validation message if exists
        if (input.nextElementSibling && input.nextElementSibling.classList.contains('validation-message')) {
          input.nextElementSibling.remove();
        }
      });
    });
  });
  
  // Date field enhancement
  const dateFields = document.querySelectorAll('input[type="date"]');
  dateFields.forEach(field => {
    // If no date is selected, default to today
    if (!field.value) {
      const today = new Date().toISOString().split('T')[0];
      field.value = today;
    }
  });
  
  // Notification system
  const notification = {
    container: document.getElementById('notification-container'),
    
    show: function(message, type = 'info') {
      if (!this.container) {
        // Create container if it doesn't exist
        this.container = document.createElement('div');
        this.container.id = 'notification-container';
        this.container.className = 'fixed top-4 right-4 z-50 flex flex-col gap-2';
        document.body.appendChild(this.container);
      }
      
      const toast = document.createElement('div');
      toast.className = 'rounded-md shadow-md p-4 flex items-center justify-between transition-all duration-300 transform translate-x-full';
      
      // Set color based on type
      if (type === 'success') {
        toast.classList.add('bg-green-100', 'text-green-800', 'border-l-4', 'border-green-500');
      } else if (type === 'error') {
        toast.classList.add('bg-red-100', 'text-red-800', 'border-l-4', 'border-red-500');
      } else {
        toast.classList.add('bg-blue-100', 'text-blue-800', 'border-l-4', 'border-blue-500');
      }
      
      toast.innerHTML = `
        <div class="flex-1">${message}</div>
        <button class="ml-4 text-gray-500 hover:text-gray-700">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path>
          </svg>
        </button>
      `;
      
      this.container.appendChild(toast);
      
      // Animate in
      setTimeout(() => {
        toast.classList.remove('translate-x-full');
      }, 10);
      
      // Set up close button
      const closeBtn = toast.querySelector('button');
      closeBtn.addEventListener('click', () => {
        toast.classList.add('translate-x-full');
        setTimeout(() => {
          toast.remove();
        }, 300);
      });
      
      // Auto remove after 5 seconds
      setTimeout(() => {
        if (toast.parentNode) {
          toast.classList.add('translate-x-full');
          setTimeout(() => {
            if (toast.parentNode) {
              toast.remove();
            }
          }, 300);
        }
      }, 5000);
    }
  };
  
  // Expose notification to window for global access
  window.showNotification = function(message, type) {
    notification.show(message, type);
  };
}); 