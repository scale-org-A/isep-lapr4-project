package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import jakarta.persistence.*;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;

import java.util.List;

public class JpaMaintenanceTypeRepository implements MaintenanceTypeRepository {

    public JpaMaintenanceTypeRepository(TransactionalContext tx){
        super();
    }
    private EntityManager getEntityManager(){
        EntityManagerFactory factory= Persistence.createEntityManagerFactory("backoffice");
        EntityManager manager= factory.createEntityManager();
        return manager;
    }
    @Override
    public MaintenanceType save(MaintenanceType entity) {
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        MaintenanceType savedEntity = em.merge(entity);

        tx.commit();
        em.close();
        return savedEntity;
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypes() {
        TypedQuery<MaintenanceType> query=getEntityManager().createQuery(
                "SELECT mt FROM MaintenanceType mt", MaintenanceType.class
        );
        return query.getResultList();
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypesWithoutRecords() {
        TypedQuery<MaintenanceType> query = getEntityManager().createQuery(
                "SELECT mt FROM MaintenanceType mt " +
                        "LEFT JOIN DroneMaintenanceRecord dmr ON dmr.maintenanceType = mt " +
                        "WHERE dmr IS NULL", MaintenanceType.class
        );
        return query.getResultList();
    }

   @Override
    public MaintenanceType findMaintenanceTypeByName(String name) {
        TypedQuery<MaintenanceType> query = getEntityManager().createQuery(
            "SELECT mt "
        + "FROM MaintenanceType mt "
        + "WHERE mt.maintenanceTypeName.maintenanceTypeName = :name", 
        MaintenanceType.class
        );
        query.setParameter("name", name);
        return query.getSingleResult();
    }


}
