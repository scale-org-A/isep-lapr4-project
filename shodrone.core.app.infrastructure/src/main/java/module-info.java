// For compatibility with Java modules
module App.Infrastructure {
    // Required dependencies
    requires org.slf4j;
    requires eapli.framework.infrastructure.authz;
    
    // Exports
    exports infrastructure.authz;
    exports infrastructure;
}