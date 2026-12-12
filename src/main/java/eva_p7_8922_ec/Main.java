package eva_p7_8922_ec;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import eva_p7_8922_ec.Domain.Services.AuditoriaService;
import eva_p7_8922_ec.Domain.Services.VehiculoService;
import eva_p7_8922_ec.Domain.model.Auditoria;
import eva_p7_8922_ec.Domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;


@QuarkusMain
public class Main implements QuarkusApplication {
    


@Inject
    private VehiculoService vehiculoService;

    @Inject
    private AuditoriaService auditoriaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Conexion a base de datos");

        System.out.println("\n CRUD Del Vehiculo");

        // crear 
        Vehiculo v1 = new Vehiculo();
        v1.setPlaca("PBC-1234");
        v1.setMarca("Toyota");
        v1.setModelo("Corolla");
        v1.setPrecio(24500.00);
        v1.setAnioFabricacion(2022);
        v1.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(v1);

        Vehiculo v2 = new Vehiculo();
        v2.setPlaca("PBC-5678");
        v2.setMarca("Toyota");
        v2.setModelo("Hilux");
        v2.setPrecio(38000.00);
        v2.setAnioFabricacion(2023);
        v2.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(v2);

        Vehiculo v3 = new Vehiculo();
        v3.setPlaca("GBA-9012");
        v3.setMarca("Chevrolet");
        v3.setModelo("Spark");
        v3.setPrecio(12500.00);
        v3.setAnioFabricacion(2019);
        v3.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(v3);

        Vehiculo v4 = new Vehiculo();
        v4.setPlaca("PAA-4321");
        v4.setMarca("Hyundai");
        v4.setModelo("Tucson");
        v4.setPrecio(27000.00);
        v4.setAnioFabricacion(2021);
        v4.setFechaRegistro(LocalDateTime.now());
        this.vehiculoService.guardar(v4);

        // buscar por id
        Optional<Vehiculo> vehiculoBuscado = this.vehiculoService.buscarPorId(v1.getId());
        if (vehiculoBuscado.isPresent()) {
            System.out.println("Vehiculo encontrado por ID: " + vehiculoBuscado.get());
        } else {
            System.out.println("Vehiculo no encontrado por ID");
        }

        // actualizando vechiculo
        v1.setPrecio(25000.00);
        this.vehiculoService.actualizar(v1);
        System.out.println("Vehiculo actualizado: " + v1);

        // eliminar vehiculo
        this.vehiculoService.eliminar(v4.getId());
        System.out.println("Vehiculo eliminado con ID: " + v4.getId());

        // Consulta de la placapor JPQ
        
        System.out.println("\n JPQL a travez de placa");

        
        Optional<Vehiculo> placaExistente = this.vehiculoService.buscarPorPlaca("PBC-1234");
        if (placaExistente.isPresent()) {
            System.out.println("Placa existente encontrada: " + placaExistente.get());
        } else {
            System.out.println("Placa PBC-1234 no encontrada");
        }

        // busca erroneea
        Optional<Vehiculo> placaInexistente = this.vehiculoService.buscarPorPlaca("ZZZ-9999");
        if (placaInexistente.isPresent()) {
            System.out.println("Placa encontrada: " + placaInexistente.get());
        } else {
            System.out.println("Placa ZZZ-9999 no encontrada (busqueda inexistente demostrada)");
        }

        //consultas Por precioso

        System.out.println("\n nativ query  cuanod precio es mayor 20000 ");

        List<Vehiculo> vehiculosCaros = this.vehiculoService.buscarPorPrecioMayorNative(20000.00);
        for (Vehiculo v : vehiculosCaros) {
            System.out.println(v);
        }

        // criteria qeury mas busqueda dinamica

        
        System.out.println("\n cRITERIA qUery dINAMICA  ");

        //marca=Toyota
        System.out.println("\nCombinacion 1:marca = Toyota ---");
        List<Vehiculo> unFiltro = this.vehiculoService.buscarConFiltros("Toyota", null, null, null);
        for (Vehiculo v : unFiltro) {
            System.out.println(v);
        }

        //Varios filtros
        System.out.println("\nCombinacion 2: Varios filtros");
        List<Vehiculo> variosFiltros = this.vehiculoService.buscarConFiltros("Toyota", "Coro", 2020, 30000.00);
        for (Vehiculo v : variosFiltros) {
            System.out.println(v);
        }

        //retornalos vehiculos
        System.out.println("\nCombinacion 3:todos los vehiculos");
        List<Vehiculo> sinFiltros = this.vehiculoService.buscarConFiltros(null, null, null, null);
        for (Vehiculo v : sinFiltros) {
            System.out.println(v);
        }

        // verificar

        System.out.println("\n registroa en la Tabla auditoria");

        List<Auditoria> auditorias = this.auditoriaService.buscarTodos();
        for (Auditoria a : auditorias) {
            System.out.println(a);
        }

        return 0;
    }
}
