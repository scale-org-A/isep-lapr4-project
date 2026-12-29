import Image from "next/image";
import MainLayout from "@/components/layout/MainLayout";
import ProtectedLink from "@/components/common/ProtectedLink";

export default function Home() {
  return (
    <MainLayout>
      {/* Hero Section with futuristic background and particles */}
      <section 
        className="relative min-h-[85vh] flex items-center justify-center overflow-hidden"
        style={{
          background: 'white',
        }}
      >
        {/* Animated background particles */}
        <div className="absolute inset-0 overflow-hidden opacity-60">
          <div className="stars-container">
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
          </div>
        </div>
        
        {/* Background image with overlay */}
        <div 
          className="absolute inset-0 z-0" 
          style={{
            backgroundImage: 'linear-gradient(rgba(255, 255, 255, 0.7), rgba(255, 255, 255, 0.8)), url("/images/drone-show-bg.jpg")',
            backgroundSize: 'cover',
            backgroundPosition: 'center',
            filter: 'blur(2px)'
          }}
        ></div>
        
        {/* Glowing accent lines */}
        <div className="absolute inset-0 z-0 overflow-hidden">
          <div className="glow-line glow-line-1" style={{backgroundColor: '#007bff', opacity: '0.4'}}></div>
          <div className="glow-line glow-line-2" style={{backgroundColor: '#39FF14', opacity: '0.4'}}></div>
          <div className="glow-line glow-line-3" style={{backgroundColor: '#007bff', opacity: '0.4'}}></div>
        </div>
        
        {/* Hero content */}
        <div className="container mx-auto px-4 z-10 relative">
          <div className="hero-content text-center max-w-3xl mx-auto">
            <div className="space-y-8">
              {/* Logo */}
              <div className="flex justify-center mb-8">
                <div className="relative group">
                  <div className="absolute -inset-4 bg-gradient-to-r from-[#007bff] to-[#39FF14] rounded-full opacity-0 group-hover:opacity-30 blur-xl transition-opacity duration-700"></div>
                  <Image
                    src="/images/logo.svg"
                    alt="ShoDrone Logo"
                    width={200}
                    height={120}
                    className="relative z-10 transition-transform duration-500 group-hover:scale-105"
                  />
                </div>
              </div>
              <h1 className="text-4xl md:text-5xl font-bold mb-4 text-black tracking-tight leading-none">
                <span className="block mt-2 text-black">Spectacular Light Shows</span>
              </h1>
              <p className="py-2 text-xl text-gray-700 max-w-2xl mx-auto leading-relaxed">
                Experience spectacular drone light shows that transform the night sky into a canvas of light and motion. Elevate your events with cutting-edge aerial displays.
              </p>
              <div className="flex flex-col sm:flex-row gap-4 justify-center pt-4">
                <ProtectedLink 
                  href="/proposals" 
                  className="btn bg-[#007bff] hover:bg-[#0056b3] text-white border-none rounded-full px-8 py-3 text-lg font-medium transition-all duration-300 hover:shadow-[0_0_15px_rgba(0,123,255,0.5)] hover:scale-105"
                >
                  View Proposals
                </ProtectedLink>
                <ProtectedLink 
                  href="/shows" 
                  className="btn bg-transparent backdrop-blur-sm border-[#39FF14] text-[#39FF14] hover:bg-[#39FF14]/10 rounded-full px-8 py-3 text-lg font-medium transition-all duration-300 hover:shadow-[0_0_15px_rgba(57,255,20,0.5)] hover:scale-105"
                >
                  Explore Shows
                </ProtectedLink>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Services Section with futuristic design */}
      <section className="py-24" style={{ background: 'white' }}>
        <div className="container mx-auto px-4 max-w-6xl">
          <div className="text-center mb-16">
            <h2 className="text-4xl font-bold mb-4 text-black inline-block relative">
              <span className="relative z-10">Our Services</span>
              <span className="absolute -bottom-2 left-0 w-full h-1 bg-gradient-to-r from-[#007bff] to-[#39FF14] rounded-full"></span>
            </h2>
            <p className="text-gray-700 max-w-2xl mx-auto text-lg">Discover how our drone technology can transform your events into unforgettable experiences</p>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8 max-w-6xl mx-auto">
            {/* Show Proposals Card */}
            <div className="bg-white rounded-2xl overflow-hidden transition-all duration-500 group hover:translate-y-[-10px] border border-gray-300 shadow-lg flex flex-col h-full relative">
              {/* Glowing border effect on hover */}
              <div className="absolute inset-0 rounded-2xl opacity-0 group-hover:opacity-100 transition-opacity duration-500 z-0 overflow-hidden">
                <div className="absolute inset-[-1px] bg-gradient-to-r from-[#007bff] to-[#39FF14] rounded-2xl blur-[2px]"></div>
              </div>
              
              <div className="p-8 flex flex-col items-center relative z-10">
                <div className="w-24 h-24 bg-[#f8f9fa] rounded-full flex items-center justify-center mb-8 group-hover:shadow-[0_0_15px_rgba(0,123,255,0.5)] transition-all duration-500 relative">
                  <div className="absolute inset-0 bg-gradient-to-br from-[#007bff]/10 to-transparent rounded-full"></div>
                  <Image 
                    src="/images/proposal.svg" 
                    alt="Show Proposals" 
                    width={60} 
                    height={60} 
                    className="text-[#007bff] relative z-10 group-hover:scale-110 transition-transform duration-500" 
                  />
                </div>
                <h3 className="text-2xl font-bold mb-4 text-gray-800 group-hover:text-[#007bff] transition-colors duration-300">Show Proposals</h3>
                <p className="text-center text-gray-600 mb-8 leading-relaxed">Review and approve custom drone show proposals tailored to your event. Visualize your ideas before they take flight.</p>
              </div>
              <div className="mt-auto p-6 pt-0 relative z-10">
                <ProtectedLink 
                  href="/proposals" 
                  className="btn bg-white text-[#007bff] hover:bg-[#007bff] hover:text-white border border-[#007bff] w-full rounded-full py-3 text-lg font-medium transition-all duration-300 flex items-center justify-center group-hover:shadow-[0_0_15px_rgba(0,123,255,0.3)]"
                >
                  View Proposals
                </ProtectedLink>
              </div>
            </div>
            
            {/* Show Scheduling Card */}
            <div className="bg-white rounded-2xl overflow-hidden transition-all duration-500 group hover:translate-y-[-10px] border border-gray-300 shadow-lg flex flex-col h-full relative">
              {/* Glowing border effect on hover */}
              <div className="absolute inset-0 rounded-2xl opacity-0 group-hover:opacity-100 transition-opacity duration-500 z-0 overflow-hidden">
                <div className="absolute inset-[-1px] bg-gradient-to-r from-[#39FF14] to-[#007bff] rounded-2xl blur-[2px]"></div>
              </div>
              
              <div className="p-8 flex flex-col items-center relative z-10">
                <div className="w-24 h-24 bg-[#f8f9fa] rounded-full flex items-center justify-center mb-8 group-hover:shadow-[0_0_15px_rgba(57,255,20,0.5)] transition-all duration-500 relative">
                  <div className="absolute inset-0 bg-gradient-to-br from-[#39FF14]/10 to-transparent rounded-full"></div>
                  <Image 
                    src="/images/calendar.svg" 
                    alt="Show Scheduling" 
                    width={60} 
                    height={60} 
                    className="text-[#39FF14] relative z-10 group-hover:scale-110 transition-transform duration-500" 
                  />
                </div>
                <h3 className="text-2xl font-bold mb-4 text-gray-800 group-hover:text-[#39FF14] transition-colors duration-300">Show Scheduling</h3>
                <p className="text-center text-gray-600 mb-8 leading-relaxed">Check your upcoming shows and manage your event calendar. Stay organized with our intuitive scheduling system.</p>
              </div>
              <div className="mt-auto p-6 pt-0 relative z-10">
                <ProtectedLink 
                  href="/shows" 
                  className="btn bg-white text-[#39FF14] hover:bg-[#39FF14] hover:text-white border border-[#39FF14] w-full rounded-full py-3 text-lg font-medium transition-all duration-300 flex items-center justify-center group-hover:shadow-[0_0_15px_rgba(57,255,20,0.3)]"
                >
                  View Schedule
                </ProtectedLink>
              </div>
            </div>
            
            {/* Drone Shows Card */}
            <div className="bg-white rounded-2xl overflow-hidden transition-all duration-500 group hover:translate-y-[-10px] border border-gray-300 shadow-lg flex flex-col h-full relative">
              {/* Glowing border effect on hover */}
              <div className="absolute inset-0 rounded-2xl opacity-0 group-hover:opacity-100 transition-opacity duration-500 z-0 overflow-hidden">
                <div className="absolute inset-[-1px] bg-gradient-to-r from-[#FF5500] to-[#FF9D00] rounded-2xl blur-[2px]"></div>
              </div>
              
              <div className="p-8 flex flex-col items-center relative z-10">
                <div className="w-24 h-24 bg-[#f8f9fa] rounded-full flex items-center justify-center mb-8 group-hover:shadow-[0_0_15px_rgba(255,85,0,0.5)] transition-all duration-500 relative">
                  <div className="absolute inset-0 bg-gradient-to-br from-[#FF5500]/10 to-transparent rounded-full"></div>
                  <Image 
                    src="/images/drone.svg" 
                    alt="Drone Shows" 
                    width={60} 
                    height={60} 
                    className="text-[#FF5500] relative z-10 group-hover:scale-110 transition-transform duration-500" 
                  />
                </div>
                <h3 className="text-2xl font-bold mb-4 text-gray-800 group-hover:text-[#FF5500] transition-colors duration-300">Drone Shows</h3>
                <p className="text-center text-gray-600 mb-8 leading-relaxed">View details of your past and upcoming drone shows. Relive the magic and plan for future spectacles.</p>
              </div>
              <div className="mt-auto p-6 pt-0 relative z-10">
                <ProtectedLink 
                  href="/shows" 
                  className="btn bg-white text-[#FF5500] hover:bg-[#FF5500] hover:text-white border border-[#FF5500] w-full rounded-full py-3 text-lg font-medium transition-all duration-300 flex items-center justify-center group-hover:shadow-[0_0_15px_rgba(255,85,0,0.3)]"
                >
                  My Shows
                </ProtectedLink>
              </div>
            </div>
          </div>
        </div>
      </section>
    </MainLayout>
  );
}
