package com.tallerwebi.dominio;

import com.tallerwebi.dominio.excepcion.ProductoNoEncontradoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class ServicioProductoImpl implements ServicioProducto{

    @Autowired
    private RepositorioProducto repositorioProducto;

    @Override
    public Producto buscarProductoPorId(long l) throws ProductoNoEncontradoException {

      Producto productoEncontrado=repositorioProducto.buscarProductoPorId(l);

      if (productoEncontrado==null) {
          throw new ProductoNoEncontradoException("Producto no encontrado con ID: " + l);
      }

      return productoEncontrado;
    }

    @Override
    public List<Producto> buscarProductosConStock() {
        return repositorioProducto.buscarProductosConStock();
    }
}
