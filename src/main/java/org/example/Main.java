package org.example;


import org.example.entities.traza1.Empresa;
import org.example.entities.traza1.*;
import org.example.entities.traza2.*;
import org.example.repository.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {


        // Inicializar repositorios
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        System.out.println(" -----------INICIO TRAZA 1----------");
        System.out.println(" - Crear un pais (Argentina)");
        Pais argentina = Pais.builder().nombre("Argentina").
                build();

        System.out.println(" - Crear una provincia relacionarla con el país (Buenos Aires).");
        Provincia buenosAires = Provincia.builder()
                .id(1L)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        System.out.println(" - Crear 1 localidad de Buenos Aires, estableciendo su relación ( Caba) ");
        Localidad caba = Localidad.builder()
                .id(1L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        System.out.println(" - Crear un domicilio para Caba");
        Domicilio domicilio1 = Domicilio.builder()
                .id(1L)
                .calle("Calle Caba 1")
                .numero(200)
                .cp(1500)
                .piso(1)
                .nroDpto(1)
                .localidad(caba)
                .build();

        System.out.println(" - Crear otra localidad de Buenos Aires, estableciendo su relación ( La Plata )");
        Localidad laPlata = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        System.out.println(" - Crear un domicilio para La Plata");
        Domicilio domicilio2 = Domicilio.builder()
                .id(2L)
                .calle("Calle La Plata 2")
                .numero(250)
                .cp(1800)
                .piso(1)
                .nroDpto(2)
                .localidad(laPlata)
                .build();


        System.out.println(" - Crear otra provincia relacionarla con el país (Córdoba).");
        Provincia cordoba = Provincia.builder()
                .id(2L)
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        System.out.println(" --\t Crear 1 localidad de Córdoba, estableciendo su relación ( Córdoba Capital ).");
        Localidad cordobaCapital = Localidad.builder()
                .id(3L)
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        System.out.println(" -Crear un domicilio para Córdoba Capital");
        Domicilio domicilio3 = Domicilio.builder()
                .id(3L)
                .calle("Calle Córdoba 3")
                .numero(410)
                .cp(2400)
                .piso(1)
                .nroDpto(1)
                .localidad(cordobaCapital)
                .build();


        System.out.println(" - Crear otra  localidad de Córdoba, estableciendo su relación ( Villa Carlos Paz )");
        Localidad villaCarlosPaz = Localidad.builder()
                .id(4L)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();


        System.out.println(" - Crear un domicilio para Villa Carlos Paz");
        Domicilio domicilio4 = Domicilio.builder()
                .id(4L)
                .calle("Calle 4")
                .numero(1400)
                .cp(3400)
                .piso(1)
                .nroDpto(1)
                .localidad(villaCarlosPaz)
                .build();

        System.out.println(" - Crear la Sucursal1 y relacionarla con el domicilio de Caba");
        Sucursal sucursal1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal 1")
                .horarioApertura(LocalTime.of(8, 30))
                .horarioCierre(LocalTime.of(19, 45))
                .esCasaMatriz(true)
                .domicilio(domicilio1)
                .build();

        System.out.println(" - Crear la Sucursal2 y relacionarla con el domicilio de La Plata");
        Sucursal sucursal2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal 2")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(19, 0))
                .esCasaMatriz(false)
                .domicilio(domicilio2)
                .build();


        System.out.println(" - Crear la Sucursal3 y relacionarla con el domicilio de Córdoba Capital.");
        Sucursal sucursal3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal 3")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(20, 0))
                .esCasaMatriz(true)
                .domicilio(domicilio3)
                .build();

        System.out.println(" -Crear  la Sucursal2 y relacionarla con el domicilio de Villa Carlos Paz");
        Sucursal sucursal4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal 4")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(false)
                .domicilio(domicilio4)
                .build();

        System.out.println(" - Crear la Empresa1 y relacionarlas con la sucursal 1 y 2");
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .razonSocial("RazonSocial emp1")
                .cuil(12345678901L)
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();
        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);

        System.out.println(" - Crear la Empresa2 y relacionarla con la sucursal 3 y 4.");
        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa 2")
                .razonSocial("RazonSocial emp2")
                .cuil(22225678901L)
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();



        // Guardardo las empresas en el repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        System.out.println("Todas las empresas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        // Buscar la empresa con id 1
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        // Buscar la empresa por un campo específico (nombre)
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // actualizar empresa 1
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Cambio nombre Empresa 1")
                .razonSocial("Cambio RazonSocial emp1 ")
                .cuil(12345678901L)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa 1 después de la actualización: " + e));

        //eliminar la empresa 1
        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        // mostrar todas las empresas después de la eliminación y verificar que la empresa 1 ya no está
        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println(" Sucursales de la empresa 2");

        // Mostrar las sucursales de una empresa deerminada
        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID " + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }


        System.out.println(" -----------FIN TRAZA 1----------\n\n");



        System.out.println(" -----------INICIO TRAZA 2----------");
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        InMemoryRepository<UnidadMedida> unidadMedidaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();

        System.out.println(" - Crear las categorías Pizzas, Sandwich, Lomos, Insumos");
        Categoria pizzas = Categoria.builder().denominacion("Pizzas").esInsumo(false).build();
        Categoria sandwich = Categoria.builder().denominacion("Sandwich").esInsumo(false).build();
        Categoria lomos = Categoria.builder().denominacion("Lomos").esInsumo(false).build();
        Categoria insumos = Categoria.builder().denominacion("Insumos").esInsumo(true).build();
        categoriaRepository.save(pizzas);
        categoriaRepository.save(sandwich);
        categoriaRepository.save(lomos);
        categoriaRepository.save(insumos);

        System.out.println(" - Crear como unidad de medida Kilogramos, Litros y gramos");
        UnidadMedida kg = UnidadMedida.builder().denominacion("Kilogramos").build();
        UnidadMedida litro = UnidadMedida.builder().denominacion("Litros").build();
        UnidadMedida gramos = UnidadMedida.builder().denominacion("Gramos").build();
        unidadMedidaRepository.save(kg);
        unidadMedidaRepository.save(litro);
        unidadMedidaRepository.save(gramos);

        System.out.println(" -  Crear los siguientes Artículos Insumos: sal, aceite, carne y harina");
        ArticuloInsumo sal = ArticuloInsumo.builder()
                .denominacion("Sal").precioCompra(1.0).stockActual(100)
                .stockMinimo(10).stockMaximo(200).esParaElaborar(true)
                .unidadMedida(gramos).categoria(insumos).build();

        ArticuloInsumo aceite = ArticuloInsumo.builder()
                .denominacion("Aceite").precioCompra(3.0).stockActual(30)
                .stockMinimo(3).stockMaximo(60).esParaElaborar(true)
                .unidadMedida(litro).categoria(insumos).build();

        ArticuloInsumo carne = ArticuloInsumo.builder()
                .denominacion("Carne").precioCompra(5.0).stockActual(20)
                .stockMinimo(2).stockMaximo(40).esParaElaborar(true)
                .unidadMedida(kg).categoria(insumos).build();

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .denominacion("Harina").precioCompra(0.5).stockActual(50)
                .stockMinimo(5).stockMaximo(100).esParaElaborar(true)
                .unidadMedida(kg).categoria(insumos).build();

        articuloInsumoRepository.save(sal);
        articuloInsumoRepository.save(aceite);
        articuloInsumoRepository.save(carne);
        articuloInsumoRepository.save(harina);

        System.out.println(" - Crear imagen1 para HawainaPizza1 \n" +
                " - Crear imagen2 para HawainaPizza2 \n" +
                " - Crear imagen3 para HawainaPizza3\n");
        ImagenArticulo img1 = ImagenArticulo.builder().name("HawaianaPizza1").url("http://example.com/pizza1").build();
        ImagenArticulo img2 = ImagenArticulo.builder().name("HawaianaPizza2").url("http://example.com/pizza2").build();
        ImagenArticulo img3 = ImagenArticulo.builder().name("HawaianaPizza3").url("http://example.com/pizza3").build();

        System.out.println(" - Crear imagen4 para LomoCompletoLomo1\n" +
                " - Crear imagen5 para  LomoCompletoLomo2\n" +
                " - Crear imagen6 para LomoCompletoLomo3\n");
        ImagenArticulo img4 = ImagenArticulo.builder().name("LomoCompletoLomo1").url("http://example.com/lomo1").build();
        ImagenArticulo img5 = ImagenArticulo.builder().name("LomoCompletoLomo2").url("http://example.com/lomo2").build();
        ImagenArticulo img6 = ImagenArticulo.builder().name("LomoCompletoLomo3").url("http://example.com/lomo3").build();

        System.out.println(" - Crear  el objeto detallePizzaHawaina1, con cantidad 1 e insumo la sal.\n" +
                " - Crear  el objeto detallePizzaHawaina2, con cantidad 2 e insumo la harina.\n" +
                " - Crear  el objeto detallePizzaHawaina3, con cantidad 1 e insumo el aceite.\n" );
        ArticuloManufacturadoDetalle detallePizza1 = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(sal).build();
        ArticuloManufacturadoDetalle detallePizza2 = ArticuloManufacturadoDetalle.builder().cantidad(2).articuloInsumo(harina).build();
        ArticuloManufacturadoDetalle detallePizza3 = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(aceite).build();


        System.out.println(" - Crear  el objeto detalleLomoCompleto1, con cantidad 1 e insumo la sal.\n" +
                " - Crear  el objeto detalleLomoCompleto2, con cantidad 1 e insumo la aceite.\n" +
                " - Crear  el objeto detalleLomoCompleto3, con cantidad 1 e insumo la carne.\n");
        ArticuloManufacturadoDetalle detalleLomo1 = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(sal).build();
        ArticuloManufacturadoDetalle detalleLomo2 = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(aceite).build();
        ArticuloManufacturadoDetalle detalleLomo3 = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(carne).build();

        System.out.println(" - Crear el Articulo Manufacturado Pizza Hawaina e incorporarle sus atributos, las tres primera imágenes y los tres primeros detalle de artículos manufacturados.\n");
        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder()
                .denominacion("Pizza Hawaina").precioVenta(12.0)
                .descripcion("Pizza con piña y jamón").tiempoEstimadoMinutos(20)
                .preparacion("Hornear por 20 minutos").categoria(pizzas).unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detallePizza1, detallePizza2, detallePizza3)))
                .build();

        System.out.println(" - Al Lomo completo las imágenes correspondiente y sus líneas de detalle.\n");
        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder()
                .denominacion("Lomo Completo").precioVenta(15.0)
                .descripcion("Lomo completo con todos los ingredientes").tiempoEstimadoMinutos(25)
                .preparacion("Cocinar a la parrilla por 25 minutos").categoria(lomos).unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img4, img5, img6)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalleLomo1, detalleLomo2, detalleLomo3)))
                .build();

        articuloManufacturadoRepository.save(pizzaHawaina);
        articuloManufacturadoRepository.save(lomoCompleto);


        System.out.println(" - Mostrar todas las catgorías.:");
        categoriaRepository.findAll().forEach(System.out::println);


        System.out.println(" - Mostrar todos los Artículos que son insumos:");
        articuloInsumoRepository.findAll().forEach(System.out::println);


        System.out.println(" - Mostrar todos los Artículos que son Manufacturados");
        articuloManufacturadoRepository.findAll().forEach(System.out::println);

        System.out.println(" - Buscar un  Artículo Manufacturado por Id.");
        articuloManufacturadoRepository.findById(1L)
                .ifPresent(a -> System.out.println("\nArtículo manufacturado encontrado por ID 1: " + a));

        System.out.println(" - Actualizar un  Artículo Manufacturado por Id");
        ArticuloManufacturado pizzaHawainaActualizada = ArticuloManufacturado.builder()
                .id(1L).denominacion("Pizza Hawaina Actualizada").precioVenta(14.0)
                .descripcion("Pizza con piña, jamón y queso extra").tiempoEstimadoMinutos(22)
                .preparacion("Hornear por 22 minutos").categoria(pizzas).unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detallePizza1, detallePizza2, detallePizza3)))
                .build();
        articuloManufacturadoRepository.genericUpdate(1L, pizzaHawainaActualizada);

        articuloManufacturadoRepository.findById(1L)
                .ifPresent(a -> System.out.println("\nArtículo manufacturado después de actualización: " + a));

        System.out.println(" - Eliminar un  Artículo Manufacturado por Id");
        articuloManufacturadoRepository.genericDelete(1L);
        if (articuloManufacturadoRepository.findById(1L).isEmpty()) {
            System.out.println("\nEl artículo manufacturado con ID 1 ha sido eliminado.");
        }


        System.out.println("Artículos manufacturados restantes después de la eliminación:");
        articuloManufacturadoRepository.findAll().forEach(System.out::println);

        System.out.println(" -----------FIN TRAZA 2----------");


    }
}
