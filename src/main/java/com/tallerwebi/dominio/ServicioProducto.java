package com.tallerwebi.dominio;

import com.tallerwebi.dominio.excepcion.ProductoNoEncontradoException;

import java.util.List;

public interface ServicioProducto  {

    Producto buscarProductoPorId(long l) throws ProductoNoEncontradoException;

    List<Producto> buscarProductosConStock();
}
