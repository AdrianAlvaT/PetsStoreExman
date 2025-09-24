package com.ntu.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetIdPets implements Task {

    private final Long petId;

    public GetIdPets(Long petId) {
        this.petId = petId;
    }

    public static Performable withId(Long petId) {
        return instrumented(GetIdPets.class, petId);
    }

    @Override
    public  <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/pet/{id}")
                        .with(request -> request
                                .contentType(ContentType.JSON)
                                .pathParam("id", petId)
                                .log().all()
                        )
        );
    }
}
