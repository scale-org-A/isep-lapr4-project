package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.domain.ShowRequestId;
import shodrone.base.showrequest.repositories.ShowRequestRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class JpaShowRequestRepository extends JpaAutoTxRepository<ShowRequest,Long, ShowRequestId>implements ShowRequestRepository {

    public JpaShowRequestRepository(TransactionalContext tx) {
        super(tx, "ShowRequestId");
    }

    public JpaShowRequestRepository(String persistenceUnitName) {
        super(persistenceUnitName, "requestId");
    }

    public JpaShowRequestRepository(String persistenceUnitName, String identityFieldName) {
        super(persistenceUnitName, identityFieldName);
    }

    public JpaShowRequestRepository(String persistenceUnitName, Map properties, String identityFieldName) {
        super(persistenceUnitName, properties, identityFieldName);
    }

    public JpaShowRequestRepository(TransactionalContext tx, String identityFieldName) {
        super(tx, identityFieldName);
    }

    @Override
    public Iterable<ShowRequest> findByCustomer(Long customer) {
        final Map<String, Object> params = new HashMap<>();
        params.put("customer", customer);
        return match("e.customer.id = :customer", params);
    }
    
    @Override
    public Optional<ShowRequest> findById(String id) {
        final Map<String, Object> params = new HashMap<>();
        params.put("id", java.util.UUID.fromString(id));
        return matchOne("e.requestId.requestId = :id", params);
    }
}