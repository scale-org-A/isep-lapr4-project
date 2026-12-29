'use client'

import { useState } from 'react'
import { useRouter } from 'next/navigation'
import {
  Calendar as BigCalendar,
  dateFnsLocalizer,
  Event,
  Views,
  View,
  NavigateAction,
  ToolbarProps,
} from 'react-big-calendar'
import { parse, format, startOfWeek, getDay } from 'date-fns'
import { pt } from 'date-fns/locale/pt'
import 'react-big-calendar/lib/css/react-big-calendar.css'

const locales = { 'pt-PT': pt }
const localizer = dateFnsLocalizer({
  format,
  parse,
  startOfWeek: () => startOfWeek(new Date(), { locale: pt }),
  getDay,
  locales,
})

export interface ScheduledShow {
  proposalId: string
  proposalDescription: string
  requestDate: string
}

interface Props {
  events: ScheduledShow[]
  isLoading?: boolean
}

// Custom event interface that extends Event to include proposalId and ensures start/end dates
interface CalendarEvent extends Event {
  proposalId: string
  start: Date
  end: Date
  title: string
}

export default function ScheduledCalendar({ events, isLoading = false }: Props) {
  const router = useRouter()
  
  // map shows into BigCalendar events with enhanced data
  const bgcEvents: CalendarEvent[] = events.map((s) => ({
    title: s.proposalDescription,
    start: new Date(s.requestDate),
    end: new Date(s.requestDate),
    allDay: true,
    proposalId: s.proposalId,
  }))

  const [date, setDate] = useState(new Date())
  const [view, setView] = useState<View>('month')

  const handleNavigate = (newDate: Date, view: View, action: NavigateAction) => {
    setDate(newDate)
  }

  const handleSelectEvent = (event: CalendarEvent) => {
    router.push(`/proposals/${event.proposalId}`)
  }

  const handleViewChange = (newView: View) => {
    setView(newView)
  }

  // Custom event styling based on date
  const eventStyleGetter = (event: CalendarEvent) => {
    const eventDate = new Date(event.start)
    const today = new Date()
    const isUpcoming = eventDate > today
    const isPast = eventDate < today
    const isToday = eventDate.toDateString() === today.toDateString()

    let backgroundColor = '#6366f1' // Default indigo
    let borderColor = '#4f46e5'

    if (isToday) {
      backgroundColor = '#059669' // Green for today
      borderColor = '#047857'
    } else if (isPast) {
      backgroundColor = '#6b7280' // Gray for past events
      borderColor = '#4b5563'
    } else if (isUpcoming) {
      backgroundColor = '#dc2626' // Red for upcoming
      borderColor = '#b91c1c'
    }

    return {
      style: {
        backgroundColor,
        borderColor,
        border: `2px solid ${borderColor}`,
        borderRadius: '8px',
        color: 'white',
        fontSize: '12px',
        fontWeight: '600',
        padding: '2px 6px',
        boxShadow: '0 2px 4px rgba(0, 0, 0, 0.1)',
        cursor: 'pointer',
        transition: 'all 0.2s ease-in-out',
      },
    }
  }

  if (isLoading) {
    return (
      <div className="bg-white rounded-xl shadow-lg border border-gray-200 p-6">
        <div className="flex items-center justify-between mb-6">
          <div className="flex items-center space-x-3">
            <div className="w-8 h-8 bg-indigo-100 rounded-lg flex items-center justify-center">
              <svg className="w-5 h-5 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
              </svg>
            </div>
            <div>
              <h2 className="text-xl font-bold text-gray-900">Show Schedule</h2>
              <p className="text-sm text-gray-500">Loading your scheduled drone shows...</p>
            </div>
          </div>
        </div>
        
        <div className="animate-pulse">
          <div className="h-96 bg-gray-200 rounded-lg"></div>
        </div>
      </div>
    )
  }

  if (events.length === 0) {
    return (
      <div className="bg-white rounded-xl shadow-lg border border-gray-200 p-8">
        <div className="text-center">
          <div className="w-16 h-16 bg-gray-100 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg className="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
            </svg>
          </div>
          <h3 className="text-lg font-semibold text-gray-900 mb-2">No Scheduled Shows</h3>
          <p className="text-gray-500 mb-6">You don't have any scheduled drone shows at the moment.</p>
          <button 
            onClick={() => router.push('/proposals')}
            className="bg-indigo-600 hover:bg-indigo-700 text-white px-6 py-2 rounded-lg font-medium transition-colors duration-200"
          >
            View Proposals
          </button>
        </div>
      </div>
    )
  }

  return (
    <div className="bg-white rounded-xl shadow-lg border border-gray-200 overflow-hidden">
      {/* Header */}
      <div className="bg-gradient-to-r from-indigo-600 to-purple-600 px-6 py-4">
        <div className="flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <div className="w-8 h-8 bg-white/20 rounded-lg flex items-center justify-center">
              <svg className="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
              </svg>
            </div>
            <div>
              <h2 className="text-xl font-bold text-white">Show Schedule</h2>
              <p className="text-indigo-100 text-sm">{events.length} scheduled show{events.length !== 1 ? 's' : ''}</p>
            </div>
          </div>
          
          {/* Legend */}
          <div className="hidden md:flex items-center space-x-4 text-sm">
            <div className="flex items-center space-x-2">
              <div className="w-3 h-3 bg-red-500 rounded-full"></div>
              <span className="text-white">Upcoming</span>
            </div>
            <div className="flex items-center space-x-2">
              <div className="w-3 h-3 bg-green-500 rounded-full"></div>
              <span className="text-white">Today</span>
            </div>
            <div className="flex items-center space-x-2">
              <div className="w-3 h-3 bg-gray-400 rounded-full"></div>
              <span className="text-white">Past</span>
            </div>
          </div>
        </div>
      </div>

      {/* Calendar Container */}
      <div className="p-6">
        <div className="calendar-container overflow-hidden rounded-lg border border-gray-200">
          <BigCalendar
            localizer={localizer}
            culture="pt-PT"
            events={bgcEvents}
            startAccessor="start"
            endAccessor="end"
            views={['month', 'week', 'day']}
            view={view}
            date={date}
            onNavigate={handleNavigate}
            onView={handleViewChange}
            onSelectEvent={handleSelectEvent}
            style={{ height: 500 }}
            eventPropGetter={eventStyleGetter}
            showMultiDayTimes={false}
            popup={true}
            messages={{
              next: 'Next',
              previous: 'Previous',
              today: 'Today',
              month: 'Month',
              week: 'Week',
              day: 'Day',
              date: 'Date',
              time: 'Time',
              event: 'Event',
              noEventsInRange: 'No shows scheduled in this period',
            }}
            components={{
              toolbar: (props: ToolbarProps<CalendarEvent, object>) => (
                <div className="flex flex-col sm:flex-row justify-between items-center p-4 bg-gray-50 border-b border-gray-200">
                  <div className="flex items-center space-x-2 mb-2 sm:mb-0">
                    <button
                      onClick={() => props.onNavigate('PREV')}
                      className="p-2 rounded-lg hover:bg-gray-200 transition-colors duration-200"
                    >
                      <svg className="w-5 h-5 text-gray-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
                      </svg>
                    </button>
                    <h3 className="text-lg font-semibold text-gray-900 min-w-0">
                      {format(props.date, 'MMMM yyyy', { locale: pt })}
                    </h3>
                    <button
                      onClick={() => props.onNavigate('NEXT')}
                      className="p-2 rounded-lg hover:bg-gray-200 transition-colors duration-200"
                    >
                      <svg className="w-5 h-5 text-gray-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" />
                      </svg>
                    </button>
                  </div>
                  <div className="flex items-center space-x-2">
                    <button
                      onClick={() => props.onNavigate('TODAY')}
                      className="px-3 py-1.5 text-sm font-medium text-indigo-600 hover:bg-indigo-50 rounded-lg transition-colors duration-200"
                    >
                      Today
                    </button>
                    <div className="flex rounded-lg border border-gray-300 overflow-hidden">
                      {['month', 'week', 'day'].map((viewType) => (
                        <button
                          key={viewType}
                          onClick={() => props.onView && props.onView(viewType as View)}
                          className={`px-3 py-1.5 text-sm font-medium capitalize transition-colors duration-200 ${
                            props.view === viewType
                              ? 'bg-indigo-600 text-white'
                              : 'bg-white text-gray-700 hover:bg-gray-50'
                          }`}
                        >
                          {viewType}
                        </button>
                      ))}
                    </div>
                  </div>
                </div>
              ),
            }}
          />
        </div>
      </div>

      {/* Mobile Legend */}
      <div className="md:hidden border-t border-gray-200 p-4 bg-gray-50">
        <div className="flex justify-center space-x-6 text-sm">
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-red-500 rounded-full"></div>
            <span className="text-gray-700">Upcoming</span>
          </div>
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-green-500 rounded-full"></div>
            <span className="text-gray-700">Today</span>
          </div>
          <div className="flex items-center space-x-2">
            <div className="w-3 h-3 bg-gray-400 rounded-full"></div>
            <span className="text-gray-700">Past</span>
          </div>
        </div>
      </div>

      <style jsx global>{`
        .calendar-container .rbc-calendar {
          background: white;
        }
        
        .calendar-container .rbc-header {
          background: #f8fafc;
          border-bottom: 1px solid #e2e8f0;
          color: #374151;
          font-weight: 600;
          padding: 12px 8px;
          text-transform: uppercase;
          font-size: 12px;
          letter-spacing: 0.05em;
        }
        
        .calendar-container .rbc-date-cell {
          padding: 8px;
          border-right: 1px solid #f1f5f9;
        }
        
        .calendar-container .rbc-date-cell.rbc-off-range-bg {
          background: #fafafa;
        }
        
        .calendar-container .rbc-today {
          background: #eff6ff !important;
        }
        
        .calendar-container .rbc-event {
          border-radius: 6px !important;
          border: none !important;
          font-size: 11px !important;
          padding: 2px 6px !important;
          margin: 1px !important;
        }
        
        .calendar-container .rbc-event:hover {
          transform: translateY(-1px);
          box-shadow: 0 4px 8px rgba(0, 0, 0, 0.15) !important;
        }
        
        .calendar-container .rbc-month-view {
          border: none;
        }
        
        .calendar-container .rbc-day-bg {
          border-right: 1px solid #f1f5f9;
        }
        
        .calendar-container .rbc-day-bg + .rbc-day-bg {
          border-left: none;
        }
        
        .calendar-container .rbc-month-row {
          border-bottom: 1px solid #f1f5f9;
        }
        
        .calendar-container .rbc-button-link {
          color: #374151;
          font-weight: 500;
        }
        
        .calendar-container .rbc-button-link:hover {
          color: #6366f1;
        }
      `}</style>
    </div>
  )
}
