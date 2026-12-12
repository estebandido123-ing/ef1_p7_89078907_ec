package eva_p7_8922_ec.Domain.Services;


import java.util.List;
import java.util.Optional;

import eva_p7_8922_ec.Domain.Repository.VehiculoRepository;
import eva_p7_8922_ec.Domain.model.Vehiculo;
import eva_p7_8922_ec.Infraestructure.Interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;


    @Auditar
    public void guardar(Vehiculo vehiculo) {
        this.vehiculoRepository.create(vehiculo);
    }

    @Auditar
    public Optional<Vehiculo> buscarPorId(Integer id) {
        return this.vehiculoRepository.read(id);
    }

    @Auditar
    public void actualizar(Vehiculo vehiculo) {
        this.vehiculoRepository.update(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.vehiculoRepository.delete(id);
    }

    //JPQ
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return this.vehiculoRepository.readByPlaca(placa);
    }

    // Nat_Querie
    public List<Vehiculo> buscarPorPrecioMayorNative(Double precio) {
        return this.vehiculoRepository.readByPrecioMayorNative(precio);
    }

    //Criteria queri
    public List<Vehiculo> buscarConFiltros(String marca, String modelo, Integer añoMinimo, Double precioMaximo) {
        return this.vehiculoRepository.readAllFiltros(marca, modelo, añoMinimo, precioMaximo);
    }
}
