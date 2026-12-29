// Show proposal status colors for UI display
export const showProposalStatuses: Record<string, string> = {
  'DRAFT': 'bg-gray-100 text-gray-800',
  'PENDING': 'bg-yellow-100 text-yellow-800',
  'WAITING': 'bg-yellow-100 text-yellow-800',
  'ACCEPTED': 'bg-green-100 text-green-800',
  'ACCEPTEDBYCUSTOMER': 'bg-green-100 text-green-800',
  'REJECTED': 'bg-red-100 text-red-800',
  'SCHEDULED': 'bg-blue-100 text-blue-800',
  'COMPLETED': 'bg-gray-100 text-gray-800',
}

// API endpoints base URLs
export const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080'

// Common status labels
export const STATUS_LABELS = {
  DRAFT: 'Draft',
  PENDING: 'Pending Review',
  WAITING: 'Waiting for Approval',
  ACCEPTED: 'Accepted',
  ACCEPTEDBYCUSTOMER: 'Accepted by Customer',
  REJECTED: 'Rejected',
  SCHEDULED: 'Scheduled',
  COMPLETED: 'Completed',
} 