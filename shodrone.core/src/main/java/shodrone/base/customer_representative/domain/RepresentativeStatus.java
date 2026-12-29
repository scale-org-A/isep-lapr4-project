package shodrone.base.customer_representative.domain;

public enum RepresentativeStatus {
    ACTIVE {
        @Override
        public String toString() {
            return "Active";
        }
    },

    DISABLED{
        @Override
        public String toString() {
            return "Disabled";
        }
    }
}
