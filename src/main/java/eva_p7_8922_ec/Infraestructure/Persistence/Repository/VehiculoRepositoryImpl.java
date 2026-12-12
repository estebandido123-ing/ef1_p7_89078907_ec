package eva_p7_8922_ec.Infraestructure.Persistence.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import eva_p7_8922_ec.Domain.Repository.VehiculoRepository;
import eva_p7_8922_ec.Domain.model.Vehiculo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;



    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }



    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        Optional<Vehiculo> vehiculo = this.read(id);
        vehiculo.ifPresent(this.entityManager::remove);
    }



    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);

        List<Vehiculo> resultados = query.getResultList();
        Vehiculo vehiculo = null;
        if (!resultados.isEmpty()) {
            vehiculo = resultados.get(0);
        }
        return Optional.ofNullable(vehiculo);
    }



    @Override
    public List<Vehiculo> readByPrecioMayorNative(Double precio) {
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio", Vehiculo.class);
        myQuery.setParameter("precio", precio);
        return (List<Vehiculo>) myQuery.getResultList();
    }


    @Override
    public List<Vehiculo> readAllFiltros(String marca, String modelo, Integer añoMinimo, Double precioMaximo) {
        
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();

        CriteriaQuery<Vehiculo> miQuery = miBuilder.createQuery(Vehiculo.class);

        Root<Vehiculo> entidad = miQuery.from(Vehiculo.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (marca != null) {
            Predicate condicionMarca = miBuilder.equal(entidad.get("marca"), marca);
            condiciones.add(condicionMarca);
        }

        if (modelo != null) {
            Predicate condicionModelo = miBuilder.like(entidad.get("modelo"), "%" + modelo + "%");
            condiciones.add(condicionModelo);
        }

        if (añoMinimo != null) {
            Predicate condicionAnio = miBuilder.greaterThanOrEqualTo(entidad.get("anioFabricacion"), añoMinimo);
            condiciones.add(condicionAnio);
        }

        if (precioMaximo != null) {
            Predicate condicionPrecio = miBuilder.lessThanOrEqualTo(entidad.get("precio"), precioMaximo);
            condiciones.add(condicionPrecio);
        }

        if (!condiciones.isEmpty()) {
            miQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));
        } else {
            miQuery.select(entidad);
        }

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(miQuery);
        return query.getResultList();


    }
}
