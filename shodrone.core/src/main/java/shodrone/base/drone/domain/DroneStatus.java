package shodrone.base.drone.domain;

public enum DroneStatus {
    AVAILABLE {
        @Override
        public String toString() {
            return "Available";
        }
    },

    UNAVAILABLE {
        @Override
        public String toString() {
            return "Unavailable";
        }
    },

    UNDER_MAINTENANCE{
        @Override
        public String toString() {
            return "Under Maintenance";
        }
    }
}
