package com.ntu.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.apache.commons.compress.compressors.zstandard.ZstdUtils;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostPets implements Task {


    private final String name;
    private final String status;
    private final String photoUrls;

    public PostPets(String name,String photoUrls, String status) {
        this.name = name;
        this.photoUrls = photoUrls;
        this.status = status;
    }

    public static Performable fromPage(String name, String photoUrls, String status) {
        return instrumented(PostPets.class, name, photoUrls, status);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Post.to("/pet")
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(String.format(
                                "{"
                                        + "\"category\": {\"name\": \"%s\"},"
                                        + "\"name\": \"%s\","
                                        + "\"photoUrls\": [\"%s\"],"
                                        + "\"tags\": [{\"name\": \"%s\"}],"
                                        + "\"status\": \"%s\""
                                        + "}",
                                name,
                                name,
                                photoUrls,
                                name,
                                status
                        ))
                        .log().all()));

        SerenityRest.lastResponse().body().prettyPrint();
        if (SerenityRest.lastResponse().statusCode() == 200) {
            long petId = SerenityRest.lastResponse().path("id");
            OnStage.theActorInTheSpotlight().remember("petId", petId);
            System.out.println("✅ PET ID creado: " + petId);
        }
    }
}
