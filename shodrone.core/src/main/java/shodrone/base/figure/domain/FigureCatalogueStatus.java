package shodrone.base.figure.domain;

public enum FigureCatalogueStatus {

    ACTIVE {
        @Override
        public String toString() {
            return "Active";
        }
    },

    DECOMMISSIONED {
        @Override
        public String toString() {
            return "Decommissioned";
        }
    };
}
