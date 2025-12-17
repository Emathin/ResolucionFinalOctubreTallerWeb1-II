package com.tallerwebi.infraestructura;

import com.tallerwebi.config.SpringWebConfig;
import com.tallerwebi.dominio.Producto;
import com.tallerwebi.dominio.RepositorioProducto;
import com.tallerwebi.integracion.config.HibernateTestConfig;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;

import javax.transaction.Transactional;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes={HibernateTestConfig.class, SpringWebConfig.class})
@WebAppConfiguration
@Transactional
public class RepositorioProductoTest {

    @Autowired
    private RepositorioProducto repositorioProducto;

    @Autowired
    private SessionFactory sessionFactory;

    @Test
    @Rollback
    public void testQueAlBuscarElId999DevuelvaNull(){

        Producto producto1=new Producto("Mesa", 10, 100.0);
        Producto producto2=new Producto("Silla", 20, 50.0);
        Producto producto3=new Producto("Lampara", 15, 30.0);

        repositorioProducto.agregarProducto(producto1);
        repositorioProducto.agregarProducto(producto2);
        repositorioProducto.agregarProducto(producto3);

        Producto producto;
        producto=repositorioProducto.buscarProductoPorId(999L);

        assertThat(producto, nullValue());
    }

    @Test
    @Transactional
    @Rollback
    public void queSePuedaBuscarUnProductoPorId(){

        //Preparación
        Producto producto=new Producto("Mesa", 10, 100.0);
        sessionFactory.getCurrentSession().save(producto);

        //Ejecución
        Producto productoBuscado=repositorioProducto.buscarProductoPorId(producto.getId());

        //Contrastación
        assertThat(productoBuscado,is(notNullValue()));
        assertThat(productoBuscado.getId(),is(producto.getId()));
    }

    @Test
    @Transactional
    @Rollback
    public void queSeBusquenTodosLosProductosConStock(){
        //Preparación
        Producto producto1=new Producto();
        producto1.setStock(10);

        Producto producto2=new Producto();
        producto2.setStock(0);

        Producto producto3=new Producto();
        producto3.setStock(5);

        sessionFactory.getCurrentSession().save(producto1);
        sessionFactory.getCurrentSession().save(producto2);
        sessionFactory.getCurrentSession().save(producto3);

        List<Producto> productosConStock=repositorioProducto.buscarProductosConStock();

        assertThat(productosConStock,hasSize(2));
        assertThat(productosConStock,hasItem(producto1));
        assertThat(productosConStock,hasItem(producto3));
        assertThat(productosConStock,not(hasItem(producto2)));

    }
}
