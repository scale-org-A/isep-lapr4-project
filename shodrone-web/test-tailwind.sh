#!/bin/bash

# Check if public/css directory exists
if [ ! -d "public/css" ]; then
  echo "Creating public/css directory..."
  mkdir -p public/css
fi

# Check if tailwind input file exists
if [ ! -f "public/css/tailwind.css" ]; then
  echo "Creating tailwind.css input file..."
  cat > public/css/tailwind.css << EOL
@tailwind base;
@tailwind components;
@tailwind utilities;

@layer components {
  .btn {
    @apply px-4 py-2 rounded-md font-medium transition-colors;
  }
  
  .btn-primary {
    @apply bg-primary text-white hover:bg-primary-dark;
  }
  
  .btn-secondary {
    @apply bg-secondary text-white hover:bg-secondary-dark;
  }
}
EOL
fi

# Generate the CSS output file
echo "Generating TailwindCSS output..."
npx tailwindcss -i public/css/tailwind.css -o public/css/style.css

# Check if the CSS was generated successfully
if [ -f "public/css/style.css" ]; then
  echo "Success! TailwindCSS is working correctly."
  echo "Output file size: $(wc -c < public/css/style.css) bytes"
else
  echo "Error: Could not generate TailwindCSS output."
fi 