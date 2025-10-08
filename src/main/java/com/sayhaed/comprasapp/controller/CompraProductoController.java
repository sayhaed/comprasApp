    package com.sayhaed.comprasapp.controller;

    import com.sayhaed.comprasapp.dto.CompraProductoDTO;
    import com.sayhaed.comprasapp.entity.Compra;
    import com.sayhaed.comprasapp.entity.CompraProducto;
    import com.sayhaed.comprasapp.entity.Producto;
    import com.sayhaed.comprasapp.service.CompraProductoService;
    import com.sayhaed.comprasapp.service.CompraService;
    import com.sayhaed.comprasapp.service.ProductoService;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.time.LocalDate;
    import java.util.List;
    import java.util.Locale;
    import java.util.Optional;

    @RestController
    @RequestMapping("api/CompraProducto")
    public class CompraProductoController {

        public CompraService compraService;
        public CompraProductoService compraProductoService;
        public ProductoService productoService;

        public CompraProductoController(CompraProductoService compraProductoService, CompraService compraService,ProductoService productoService){
            this.compraProductoService = compraProductoService;
            this.compraService = compraService;
            this.productoService = productoService;
        }

        @GetMapping
        public ResponseEntity<List<CompraProducto>> getAllCompraProducto(){
            List<CompraProducto> compraProducto = compraProductoService.getAllCompras();
            return ResponseEntity.ok(compraProducto);
        }

        @PostMapping
        public ResponseEntity<CompraProductoDTO> registerCompraProducto(@Valid @RequestBody CompraProductoDTO compraProductoDTO){
            CompraProducto compraProducto = compraProductoService.registerCompraProducto(compraProductoDTO);
            return new ResponseEntity<>(compraProductoDTO, HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<CompraProducto> getCompraById(@PathVariable int id){
            return compraProductoService.getCompraProductoById(id)
                    .map(compra -> ResponseEntity.ok(compra)) // Si la compra existe, la envuelve en un 200 OK
                    .orElse(ResponseEntity.notFound().build()); // Si no existe, devuelve un 404 Not Found
        }

        //me devuelve todas las compras producto con el id de compra
        @GetMapping("/compra/{id}")
        public ResponseEntity<List<CompraProducto>> getCompraProductoByCompra(@PathVariable int id){
            Compra compra = compraService.getCompraById(id);
            List<CompraProducto> miscp = compraProductoService.getCompraProductosByCompra(compra);
            return ResponseEntity.ok(miscp);
        }

        @GetMapping("/producto/{id}")
        public ResponseEntity<List<CompraProducto>> getCompraProductoByProducto(@PathVariable int id){
            Producto producto = productoService.getProductoById(id);
            List<CompraProducto> miscp = compraProductoService.getCompraProductosByProducto(producto);
            return ResponseEntity.ok(miscp);
        }

        @GetMapping("/fecha/{fecha}")
        public ResponseEntity<List<CompraProducto>> getCompraProductoByFecha(LocalDate fecha){
            List<CompraProducto> miscp = compraProductoService.getCompraProductoByFecha(fecha);
            return ResponseEntity.ok(miscp);
        }


        @GetMapping("/fechas")
        public ResponseEntity<List<CompraProducto>> getCompraProductoBetweenFechas(
                @RequestParam("fechaInicio") LocalDate fechaInicio,
                @RequestParam("fechaFin") LocalDate fechaFin) {

            List<CompraProducto> compras = compraProductoService.getCompraProductoBetweenFechas(fechaInicio, fechaFin);
            return ResponseEntity.ok(compras);
        }

        @PutMapping("/id/{id}")
        public ResponseEntity<CompraProducto> updateCompraProducto(@PathVariable int id, @Valid @RequestBody CompraProductoDTO compraProductoDTO){
            CompraProducto miscp = compraProductoService.updateCompraProducto(id,compraProductoDTO);
            return ResponseEntity.ok(miscp);
        }

    }
