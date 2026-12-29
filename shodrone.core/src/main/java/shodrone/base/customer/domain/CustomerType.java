package shodrone.base.customer.domain;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
public enum CustomerType {
    DELETED {
        @Override
        public String toString() {
            return "Deleted";
        }
    },
    
    INFRINGEMENT {
        @Override
        public String toString() {
            return "Infringement";
        }
    },
    
    CREATED {
        @Override
        public String toString() {
            return "Created";
        }
    },
    
    REGULAR {
        @Override
        public String toString() {
            return "Regular";
        }
    },
    
    VIP {
        @Override
        public String toString() {
            return "VIP";
        }
    }
} 