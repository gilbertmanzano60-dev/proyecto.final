package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;

public class FlujoPrincipalSteps {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @Given("que el usuario se encuentra en la página de login de OrangeHRM")
    public void queElUsuarioSeEncuentraEnLaPaginaDeLoginDeOrangeHRM() {
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.gotoPage();
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se cargó la página de login de OrangeHRM");
    }

    @When("ingresa credenciales válidas con usuario {string} y contraseña {string}")
    public void ingresaCredencialesValidasConUsuarioYContrasena(String usuario, String contrasena) {
        loginPage.loginAs(usuario, contrasena);
        dashboardPage = new DashboardPage(Hooks.getDriver());
    }

    @Then("debe visualizar el Dashboard")
    public void debeVisualizarElDashboard() {
        Assert.assertTrue(dashboardPage.isOnDashboard(), "El usuario no ingresó al Dashboard");
        Assert.assertEquals(dashboardPage.getHeaderText(), "Dashboard", "El encabezado no corresponde al Dashboard");
    }

    @Given("que el usuario ha iniciado sesión con usuario {string} y contraseña {string}")
    public void queElUsuarioHaIniciadoSesionConUsuarioYContrasena(String usuario, String contrasena) {
        queElUsuarioSeEncuentraEnLaPaginaDeLoginDeOrangeHRM();
        ingresaCredencialesValidasConUsuarioYContrasena(usuario, contrasena);
        debeVisualizarElDashboard();
    }

    @When("navega al módulo PIM")
    public void navegaAlModuloPIM() {
        dashboardPage.goToPIM();
        pimPage = new PIMPage(Hooks.getDriver());
        Assert.assertTrue(pimPage.isOnPIMPage(), "No se navegó correctamente al módulo PIM");
    }

    @When("busca el empleado con nombre {string}")
    public void buscaElEmpleadoConNombre(String nombre) {
        pimPage.searchEmployeeByName(nombre);
    }

    @Then("se deben mostrar resultados de la búsqueda en PIM")
    public void seDebenMostrarResultadosDeLaBusquedaEnPIM() {
        Assert.assertTrue(pimPage.hasResults(), "No se mostraron resultados en la búsqueda de PIM");
    }

    @When("cierra sesión en la aplicación")
    public void cierraSesionEnLaAplicacion() {
        dashboardPage.logout();
        loginPage = new LoginPage(Hooks.getDriver());
    }

    @Then("debe regresar a la página de login")
    public void debeRegresarALaPaginaDeLogin() {
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se regresó a la página de login tras cerrar sesión");
    }
}