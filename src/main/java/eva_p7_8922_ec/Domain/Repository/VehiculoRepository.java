package eva_p7_8922_ec.Domain.Repository;


import java.util.List;
import java.util.Optional;

import eva_p7_8922_ec.Domain.model.Vehiculo;


public interface VehiculoRepository {

    public void create(Vehiculo vehiculo);

    public Optional<Vehiculo> read(Integer id);

    public void update(Vehiculo vehiculo);

    public void delete(Integer id);

    public Optional<Vehiculo> readByPlaca(String placa);

    public List<Vehiculo> readByPrecioMayorNative(Double precio);

    public List<Vehiculo> readAllFiltros(String marca, String modelo, Integer anioMinimo, Double precioMaximo);
}
