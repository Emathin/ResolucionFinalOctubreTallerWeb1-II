package com.tallerwebi.dominio;

import java.util.List;

public interface RepositorioProducto {
    void agregarProducto(Producto producto);

    Producto buscarProductoPorId(Long id);


    List<Producto> buscarProductosConStock();
}
