package pe.edu.cibertec.demoserenity.steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class ProductoSteps {

    private static final String BASE_URL = "https://fakestoreapi.com/products";

    @Step("Configurar la URL base de la pasarela de productos")
    public void establecerEndpointBase() {
        // En SerenityRest no es estrictamente obligatorio inicializar si pasamos la URL completa,
        // pero mapear la base aquí centraliza el control.
    }

    @Step("Enviar solicitud GET para consultar el ID {0}")
    public void consultarProductoPorId(int id) {
        SerenityRest.given()
                .baseUri(BASE_URL)
                .pathParam("productId", id)
                .when()
                .get("/{productId}");
    }

    @Step("Validar que el código HTTP sea {0}")
    public void verificarCodigoEstado(int statusCode) {
        SerenityRest.then().statusCode(statusCode);
    }

    @Step("Validar que el título coincida con: {0}")
    public void verificarTituloProducto(String tituloEsperado) {
        SerenityRest.then()
                .body("title", containsString(tituloEsperado));
    }
}
