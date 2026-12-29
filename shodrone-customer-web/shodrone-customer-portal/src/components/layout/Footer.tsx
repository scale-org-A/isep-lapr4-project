import Link from 'next/link';

function Footer() {
  const currentYear = new Date().getFullYear();
  
  return (
    <footer className="relative overflow-hidden" style={{ background: 'white' }}>
      {/* Animated stars background */}
      <div className="stars-container">
        {Array.from({ length: 20 }).map((_, i) => (
          <div key={i} className={`star star-${i+1}`}></div>
        ))}
      </div>
      
      {/* Glowing lines */}
      <div className="glow-line glow-line-1"></div>
      <div className="glow-line glow-line-2"></div>
      <div className="glow-line glow-line-3"></div>
      
      {/* Main content */}
      <div className="container mx-auto px-6 py-16 relative z-10">
        {/* Main Footer Content */}
        <div className="flex flex-col md:flex-row justify-between gap-12">
          {/* Company Info */}
          <div className="md:w-1/3 fade-in">
            <div className="flex items-center space-x-3 mb-6 group">
              <div className="relative">
                <div className="absolute -inset-1 bg-gradient-to-r from-[#007bff] to-[#39FF14] rounded-full opacity-0 group-hover:opacity-70 blur-md transition-opacity duration-500"></div>
                <div className="w-10 h-10 relative z-10 flex items-center justify-center bg-white rounded-full border border-gray-300 group-hover:border-[#007bff] transition-all duration-300">
                  <span className="text-lg font-bold text-[#007bff] group-hover:text-white transition-colors duration-300">SD</span>
                </div>
              </div>
              <span className="text-2xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-gray-800 to-gray-600 group-hover:bg-gradient-to-r group-hover:from-[#007bff] group-hover:to-[#39FF14] transition-colors duration-300">ShoDrone</span>
            </div>
            <p className="text-gray-600 mb-8 max-w-md leading-relaxed">
              Transforming the night sky with spectacular drone light shows for events, celebrations, and special occasions. Elevate your experience with cutting-edge technology and mesmerizing visual displays.
            </p>
          </div>
          
          {/* Links */}
          <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-10 md:w-2/3">
            {/* Quick Links */}
            <div className="fade-in-delay-1">
              <h3 className="text-xl font-bold mb-6 text-gray-800 inline-block relative">
                <span className="relative z-10">Quick Links</span>
                <span className="absolute -bottom-2 left-0 w-12 h-0.5 bg-[#007bff]"></span>
              </h3>
              <ul className="space-y-4">
                <li>
                  <Link href="/" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#007bff] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    Home
                  </Link>
                </li>
                <li>
                  <Link href="/proposals" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#007bff] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    Show Proposals
                  </Link>
                </li>
                <li>
                  <Link href="/shows" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#007bff] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    My Shows
                  </Link>
                </li>
              </ul>
            </div>
            
            {/* Company */}
            <div className="fade-in-delay-2">
              <h3 className="text-xl font-bold mb-6 text-gray-800 inline-block relative">
                <span className="relative z-10">Company</span>
                <span className="absolute -bottom-2 left-0 w-12 h-0.5 bg-[#39FF14]"></span>
              </h3>
              <ul className="space-y-4">
                <li>
                  <Link href="/about" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#39FF14] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    About Us
                  </Link>
                </li>
                <li>
                  <Link href="/contact" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#39FF14] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    Contact
                  </Link>
                </li>
                <li>
                  <Link href="/faq" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#39FF14] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    FAQ
                  </Link>
                </li>
              </ul>
            </div>
            
            {/* Legal */}
            <div className="fade-in-delay-3">
              <h3 className="text-xl font-bold mb-6 text-gray-800 inline-block relative">
                <span className="relative z-10">Legal</span>
                <span className="absolute -bottom-2 left-0 w-12 h-0.5 bg-[#FF5500]"></span>
              </h3>
              <ul className="space-y-4">
                <li>
                  <Link href="/terms" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#FF5500] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    Terms of Use
                  </Link>
                </li>
                <li>
                  <Link href="/privacy" className="text-gray-600 hover:text-gray-900 transition-colors duration-300 flex items-center group">
                    <span className="w-1.5 h-1.5 rounded-full bg-[#FF5500] mr-2 opacity-0 group-hover:opacity-100 transition-opacity duration-300"></span>
                    Privacy Policy
                  </Link>
                </li>
              </ul>
            </div>
          </div>
        </div>
        
        {/* Copyright */}
        <div className="border-t border-gray-300 mt-12 pt-8 text-center md:text-left">
          <div className="flex flex-col md:flex-row justify-between items-center">
            <p className="text-sm text-gray-600">
              © {currentYear} ShoDrone. All rights reserved.
            </p>
            <div className="mt-4 md:mt-0">
              <span className="text-xs text-gray-700 inline-flex items-center">
                <span className="w-2 h-2 rounded-full bg-[#39FF14] animate-pulse mr-2"></span>
                Powered by cutting-edge drone technology
              </span>
            </div>
          </div>
        </div>
      </div>
    </footer>
  );
}

export default Footer;
