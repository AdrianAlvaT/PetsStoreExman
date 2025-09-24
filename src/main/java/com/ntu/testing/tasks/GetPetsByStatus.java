package com.ntu.testing.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetPetsByStatus implements Task {

    private final String status;

    public GetPetsByStatus(String status) {
        this.status = status;
    }

    public static Performable withStatus(String status) {
        return instrumented(GetPetsByStatus.class, status);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/pet/findByStatus")
                        .with(request -> request.queryParam("status", status))
        );
    }
}
