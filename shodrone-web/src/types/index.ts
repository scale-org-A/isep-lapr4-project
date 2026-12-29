// User and authentication types
export type Role = 
  | 'ADMIN'
  | 'DRONE_TECH'
  | 'SHOW_DESIGNER'
  | 'CRM_COLLABORATOR'
  | 'CRM_MANAGER';

export interface User {
  id: string;
  username: string;
  email: string;
  // **remova** o campo `role` singular
  roles: Role[];
}


// Drone related types
export interface Drone {
  id: string;
  serialNumber: string;
  acquisitionDate: string;
  model: DroneModel;
  maintenanceRecords: DroneMaintenanceRecord[];
  status: 'AVAILABLE' | 'IN_USE' | 'MAINTENANCE' | 'RETIRED';
  usageTime?: string; // Format: HH:mm
}

export interface MaintenanceType {
    resetUsage: boolean;
  id: string;
  name: string;
  description: string;
  estimatedDuration: number;
  requiredSkillLevel: string;
  isPreventive: boolean;
  isActive: boolean;
  createdAt: string;
}

export interface DroneMaintenanceRecord {
  id: string;
  date: string;
  description: string;
  cost: number;
  type: 'PREVENTIVE' | 'CORRECTIVE';
  drone?: Drone;
}

export interface DroneModel {
  // Support both naming conventions to handle both API formats
  id?: string;
  name?: string;
  // Java DTO field names
  modelId?: string | number;
  modelName?: string;
  
  windBehaviors: DroneWindBehavior[];
  programmingLanguage: ProgrammingLanguage;
}

export interface DroneWindBehavior {
  id?: string;
  maxSpeed: number;
  minSpeed: number;
  drift: number;
  safeToFly: boolean;
}

export interface ProgrammingLanguage {
  // Support both naming conventions to handle both API formats
  id?: string;
  name?: string;
  version?: string;
  // Java DTO field names
  languageID?: string | number;
  languageName?: string;
  languageVersion?: string;
  
  // Override toString to provide a fallback display
  toString?: () => string;
}

// Customer related types
export interface Customer {
  id: string;
  name: string;
  vatNumber: string;
  email: string;
  phoneNumber: string;
  address: Address;
  isActive: boolean;
}

export interface CustomerRepresentative {
  id: string;
  customerId: string;
  name: string;
  email: string;
  phoneNumber: string;
  position: string;
}

export interface Address {
  street: string;
  city: string;
  zipCode: string;
  country: string;
}

// Figure related types
export interface Figure {
  id: string;
  name: string;
  complexity: number;
  categoryId: string;
  category?: string;
  description: string;
  isActive: boolean;
  figureCode: string;
  version: number;
  creationDate: string;
  customerName?: string;
  creator?: string;
  keywords?: string;
}

export interface FigureCategory {
  name: string;
  description: string;
  active: boolean;
  createdAt: string; 
  lastModified: string; 
}

// Show request related types
export interface ShowRequest {
  id: string;
  customerId: string;
  date: Date | string;
  location: Address;
  hasStage: boolean;
  duration: string;
  extraInfo: string;
  description: string;
  numberOfDrones: number;
  status: 'PENDING' | 'APPROVED' | 'REJECTED' | 'COMPLETED';
}

// Show proposal related types
export interface ShowProposal {
  id: string;
  showRequestId: string;
  customerId: string;
  createdAt: string;
  status: 'DRAFT' | 'SENT' | 'ACCEPTED' | 'REJECTED';
  document?: {
    id: string;
    document: string;
    createdAt: string;
  };
}

// Template related types
export interface TemplateField {
  id: string;
  name: string;
  type: 'text' | 'number' | 'date' | 'select';
  required: boolean;
  options?: string[]; // For select type
}

export interface Template {
  id: string;
  name: string;
  description: string;
  fields: TemplateField[];
}
