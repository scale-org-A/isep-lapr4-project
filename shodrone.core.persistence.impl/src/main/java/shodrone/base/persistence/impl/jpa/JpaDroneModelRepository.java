package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.*;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.repositories.DroneModelRepository;


import java.util.List;


public class JpaDroneModelRepository extends JpaAutoTxRepository<DroneModel,Long, DroneModelName> implements DroneModelRepository {

    public JpaDroneModelRepository(TransactionalContext tx){
        super(tx,"id");
    }

    private EntityManager getEntityManager(){
        EntityManagerFactory factory= Persistence.createEntityManagerFactory("backoffice");
        EntityManager manager= factory.createEntityManager();
        return manager;
    }
    @Override
    public DroneModel save(DroneModel entity) {
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(entity);

        tx.commit();
        em.close();
        return entity;
    }

    @Override
    public List<DroneModel> findAllDroneModels(){
        TypedQuery<DroneModel> query=getEntityManager().createQuery(
                "SELECT dm FROM DroneModel dm", DroneModel.class
        );
        return query.getResultList();
    }

    @Override
    public DroneModel findDroneModelByID(Long Id){
        TypedQuery<DroneModel> query = getEntityManager().createQuery(
                "SELECT dm FROM DroneModel dm WHERE dm.droneModelID = :id", DroneModel.class
        );
        query.setParameter("id", Id);
        return query.getSingleResult();
    }

    @Override
    public DroneModel findDroneModelByName(String name){
        TypedQuery<DroneModel> query = getEntityManager().createQuery(
                "SELECT dm FROM DroneModel dm WHERE dm.droneModelName.droneModelName = :name", DroneModel.class
        );
        query.setParameter("name", name);

        return query.getSingleResult();
    }


}
