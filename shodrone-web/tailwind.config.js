/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/**/*.{js,jsx,ts,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        primary: {
          light: '#4a9aff',
          DEFAULT: '#0077ff',
          dark: '#0053b3'
        }
      }
    },
  },
  plugins: [],
} 