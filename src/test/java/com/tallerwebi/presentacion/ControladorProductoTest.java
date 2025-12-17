package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import com.tallerwebi.dominio.excepcion.ProductoNoEncontradoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ControladorProductoTest {

    @Mock
    private ServicioProducto servicioProducto;

    @InjectMocks
    private ControladorProducto controladorProducto;

    @Test
    public void queSePuedaVerElDetalleDeUnProductoExitosamente() throws ProductoNoEncontradoException{
        //Preparación

        Producto producto=new Producto();
        producto.setId(1L);

        when(servicioProducto.buscarProductoPorId(1L)).thenReturn(producto);

        //Ejecución

        ModelAndView mav=controladorProducto.verDetalle(1L);

        //Contrastación

        assertThat(mav.getViewName(),equalTo("detalle-producto"));

        assertThat(mav.getModel().get("producto"), equalTo(producto));
    }

    @Test
    public void queAlPedirUnProductoInexistenteSeLanceLaExcepcion() throws ProductoNoEncontradoException{
        //Preparación

        when(servicioProducto.buscarProductoPorId(1L)).thenThrow(ProductoNoEncontradoException.class);

       //Ejecución

        ModelAndView mav=controladorProducto.verDetalle(1L);

        //Contrastación

        assertThat(mav.getViewName(),equalTo("error"));
        assertThat(mav.getModel().get("error"),is("El producto buscado no existe"));

    }

    @Test
    public void queSePuedanVerTodosLosProductosConStock(){
        //Preparación
        List<Producto> productos=new ArrayList<>();
        productos.add(new Producto());

        when(servicioProducto.buscarProductosConStock()).thenReturn(productos);

        //Ejecución
        ModelAndView mav=controladorProducto.verProductosConStock();

        //Contrastación
        assertThat(mav.getViewName(),is("productos-con-stock"));
        assertThat(mav.getModel().get("productos"), equalTo(productos));
    }
}
