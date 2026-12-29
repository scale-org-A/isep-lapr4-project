package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.*;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemodel.domain.DroneModelName;

import java.util.List;

public class JpaDroneRepository extends JpaAutoTxRepository<Drone, Long, DroneSerialNumber> implements DroneRepository {

    public JpaDroneRepository(TransactionalContext tx){
        super(tx, "id");
    }

    private EntityManager getEntityManager(){
        EntityManagerFactory factory= Persistence.createEntityManagerFactory("backoffice");
        EntityManager manager= factory.createEntityManager();
        return manager;
    }
    @Override
    public Drone save(Drone entity) {
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Drone savedEntity = em.merge(entity);
        
        tx.commit();
        em.close();
        return savedEntity;
    }

    @Override
    public List<Drone> findAllActiveDrones() {
        TypedQuery<Drone> query = getEntityManager().createQuery(
                "SELECT d FROM Drone d WHERE d.disableDate IS NULL AND d.disableReason IS NULL", Drone.class
        );
        return query.getResultList();
    }

    @Override
    public Drone findDroneBySerialNumber(DroneSerialNumber droneSerialNumber) {
        TypedQuery<Drone> query = getEntityManager().createQuery(
                "SELECT d FROM Drone d WHERE d.droneSerialNumber= :id", Drone.class
        );
        query.setParameter("id", droneSerialNumber);
        return query.getSingleResult();
    }

    @Override
    public List<Drone> findAllActiveDronesForModel(DroneModelName droneModelName) {
        TypedQuery<Drone> query = getEntityManager().createQuery(
                "SELECT d FROM Drone d WHERE d.droneModel.droneModelName = :name AND d.disableDate IS NULL AND d.disableReason IS NULL", Drone.class
        );

        query.setParameter("name", droneModelName);
        return query.getResultList();
    }

}
