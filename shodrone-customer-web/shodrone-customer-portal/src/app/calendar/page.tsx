"use client";

import { useState, useEffect, useRef } from "react";
import MainLayout from "@/components/layout/MainLayout";
import ScheduledCalendar, { ScheduledShow } from "@/components/ScheduledCalendar";
import { getScheduledShows } from "@/lib/api/proposals";
import { useAuth } from "@/lib/hooks/useAuth";
import { useRouter } from "next/navigation";

export default function CalendarPage() {
  const { token } = useAuth();
  const router = useRouter();
  const [scheduled, setScheduled] = useState<ScheduledShow[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const fetchedRef = useRef(false);

  // Redirect if not logged in
  useEffect(() => {
    if (!isLoading && !token) {
      router.replace("/auth/login");
    }
  }, [isLoading, token, router]);

  // Fetch scheduled shows once we have a token
  useEffect(() => {
    if (token && !fetchedRef.current) {
      fetchedRef.current = true;
      fetchScheduled();
    }
  }, [token]);

  const fetchScheduled = async () => {
    if (!token) return;
    setIsLoading(true);
    try {
      const data = await getScheduledShows(token);
      setScheduled(data);
      setError(null);
    } catch {
      setError("Failed to load scheduled shows.");
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <MainLayout>
      <div className="min-h-screen relative">
        <div className="absolute inset-0 overflow-hidden opacity-30">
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
        <div className="absolute inset-0 z-0 overflow-hidden">
          <div className="glow-line glow-line-1"></div>
          <div className="glow-line glow-line-2"></div>
          <div className="glow-line glow-line-3"></div>
        </div>
        <div className="container mx-auto px-4 py-8">
          <h1 className="text-3xl font-bold mb-6 text-gray-200">Show Calendar</h1>
          <ScheduledCalendar events={scheduled} isLoading={isLoading} />
          {error && (
            <div className="mt-6 text-center text-red-500">{error}</div>
          )}
        </div>
      </div>
    </MainLayout>
  );
}
