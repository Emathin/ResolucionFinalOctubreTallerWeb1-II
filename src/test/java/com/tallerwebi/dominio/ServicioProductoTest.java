package com.tallerwebi.dominio;

import com.tallerwebi.dominio.excepcion.ProductoNoEncontradoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension; // Importante

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ServicioProductoTest {


    @Mock
    private RepositorioProducto repositorioProducto;

    @InjectMocks
    private ServicioProductoImpl servicioProducto;

    @Test
    public void queAlRecibirNullDelRepositorioArrojeUnaExcepcion() throws ProductoNoEncontradoException {

        //Preparación
        when(repositorioProducto.buscarProductoPorId(999L)).thenReturn(null);

        //Ejecución y contrastación
        assertThrows(ProductoNoEncontradoException.class, () -> {
            servicioProducto.buscarProductoPorId(999L);
        });
    }

    @Test
    public void queSiElProductoExisteLoDevuelva() throws ProductoNoEncontradoException {
        Producto productoEsperado=new Producto();
        productoEsperado.setId(999L);

        when(repositorioProducto.buscarProductoPorId(999L)).thenReturn(productoEsperado);

        Producto productoResultado=servicioProducto.buscarProductoPorId(999L);

        assertNotNull(productoResultado);
        assertEquals(productoEsperado, productoResultado);
    }

    @Test
    public void queSePuedanBuscarTodosLosProductosConStock(){

        //Preparación
        Producto producto1=new Producto();
        producto1.setStock(10);

        Producto producto2=new Producto();
        producto2.setStock(20);

        List<Producto> productosEsperados=new ArrayList<>();

        productosEsperados.add(producto1);
        productosEsperados.add(producto2);

        when(repositorioProducto.buscarProductosConStock()).thenReturn(productosEsperados);

        //Ejecución
        List<Producto> productosRecibidos=servicioProducto.buscarProductosConStock();

        //Contrastación
        assertThat(productosEsperados,equalTo(productosRecibidos));
        assertThat(productosRecibidos,hasSize(2));

    }
}
