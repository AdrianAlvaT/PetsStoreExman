package com.ntu.testing.PetStepDefinitions;

import com.ntu.testing.questions.ResponseCode;
import com.ntu.testing.tasks.GetIdPets;
import com.ntu.testing.tasks.GetPetsByStatus;
import com.ntu.testing.tasks.PatchPets;
import com.ntu.testing.tasks.PostPets;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import net.serenitybdd.screenplay.Actor;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.CoreMatchers.equalTo;

public class PetStepDef {
    @Before
    public void setTheStage(){
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el actor establece el endpoint de PetStore")
    public void elActorEstableceElEndpointDePetStore() {
        OnStage.theActorCalled("usuario").whoCan(
                CallAnApi.at("https://petstore.swagger.io/v2")
        );
    }

    @When("el actor realiza una solicitud GET con id {int}")
    public void elActorRealizaUnaSolicitudGET(Integer petId) {
        OnStage.theActorInTheSpotlight().attemptsTo(GetIdPets.withId(petId.longValue())
        );
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int respondeCode) {
        theActorInTheSpotlight().should(seeThat("El codigo de respuesta", ResponseCode.getStatus(), equalTo(respondeCode)));
    }

    @When("el actor realiza una solicitud GET de mascotas con status {string}")
    public void elActorRealizaUnaSolicitudGETDeMascotasConStatus(String status) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                GetPetsByStatus.withStatus(status)
        );
    }

    @When("el actor crea una mascota con el {string} {string} {string}")
    public void elActorCreaUnaMascotaConEl(String name, String photoUrls, String status) {
        theActorInTheSpotlight().attemptsTo(PostPets.fromPage(name, photoUrls, status));

    }

    @And("el actor consulta la mascota creada")
    public void elActorConsultaLaMascotaCreada() {
        long petId = OnStage.theActorInTheSpotlight().recall("petId");
        theActorInTheSpotlight().attemptsTo(GetIdPets.withId(petId));

        System.out.println("🔎 Consultando mascota con ID: " + petId);
        System.out.println("👉 Respuesta GET: " + SerenityRest.lastResponse().asString());
    }

    @And("el actor consulta la mascota actualizada con id {long}")
    public void elActorConsultaLaMascotaActualizadaConId( long id) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(GetIdPets.withId(id));
    }


    @When("el actor actualiza la mascota con id {long} {string} {string} {string}")
    public void elActorActualizaLaMascotaConId(Long id, String categoryName, String petName, String tagName) {

        String status = "available";
        String photoUrl = "string";

        Actor actor = net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                PatchPets.withData(id, categoryName, petName, tagName, status, photoUrl)
        );

    }
}
