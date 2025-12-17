package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.ServicioProducto;
import com.tallerwebi.dominio.excepcion.ProductoNoEncontradoException;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControladorProducto {

    private ServicioProducto servicioProducto;

    @Autowired
    public ControladorProducto(ServicioProducto servicioProducto) {
        this.servicioProducto = servicioProducto;
    }

    @RequestMapping("/productos-en-stock")
    public ModelAndView verProductosConStock() {
        ModelAndView mav=new ModelAndView("productos-con-stock");
        mav.addObject("productos",servicioProducto.buscarProductosConStock());
        return mav;
    }

    @RequestMapping(path = "/producto/{id}")
    public ModelAndView verDetalle(@PathVariable("id")Long id){

        ModelAndView mav=new ModelAndView();

        try {

            Producto producto=servicioProducto.buscarProductoPorId(id);
           mav.setViewName("detalle-producto");
           mav.addObject("producto",producto);

        }catch(ProductoNoEncontradoException e){

            mav.setViewName("error");
            mav.addObject("error","El producto buscado no existe");

        }
        return mav;
    }
}
