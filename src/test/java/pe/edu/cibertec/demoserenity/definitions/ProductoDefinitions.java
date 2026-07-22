package pe.edu.cibertec.demoserenity.definitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.demoserenity.steps.ProductoSteps;

public class ProductoDefinitions {

    @Steps
    ProductoSteps productoSteps;

    @Dado("que el usuario configura el servicio de catálogo de productos")
    public void queElUsuarioConfiguraElServicioDeCatalogoDeProductos() {
        productoSteps.establecerEndpointBase();
    }

    @Cuando("consulta el producto con el identificador {int}")
    public void consultaElProductoConElIdentificador(int id) {
        productoSteps.consultarProductoPorId(id);
    }

    @Entonces("la API responde con un código de estado {int}")
    public void laApiRespondeConUnCodigoDeEstado(int codigo) {
        productoSteps.verificarCodigoEstado(codigo);
    }

    @Y("el cuerpo de la respuesta contiene el título {string}")
    public void elCuerpoDeLaRespuestaContieneElTitulo(String titulo) {
        productoSteps.verificarTituloProducto(titulo);
    }
}
