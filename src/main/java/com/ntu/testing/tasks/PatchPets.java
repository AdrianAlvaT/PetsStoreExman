package com.ntu.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class PatchPets implements Task {

    private final long id;
    private final String categoryName;
    private final String petName;
    private final String tagName;
    private final String status;
    private final String photoUrl;

    public PatchPets(long id, String categoryName, String petName, String tagName, String status, String photoUrl) {
        this.id = id;
        this.categoryName = categoryName;
        this.petName = petName;
        this.tagName = tagName;
        this.status = status;
        this.photoUrl = photoUrl;
    }

    public static Performable withData(long id, String categoryName, String petName, String tagName, String status, String photoUrl) {
        return instrumented(PatchPets.class, id, categoryName, petName, tagName,  status, photoUrl);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if(categoryName == null || petName == null || tagName == null || status == null || photoUrl == null) {
            throw new IllegalArgumentException("Ningún parámetro puede ser null");
        }

        System.out.println("DEBUG PatchPets -> id=" + id + ", categoryName=" + categoryName
                + ", petName=" + petName + ", tagName=" + tagName
                + ", status=" + status + ", photoUrl=" + photoUrl);

        actor.attemptsTo(Put.to("/pet")
                .with(request -> request
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(String.format(
                                "{"
                                        + "\"id\": %d,"
                                        + "\"category\": {\"name\": \"%s\"},"
                                        + "\"name\": \"%s\","
                                        + "\"photoUrls\": [\"string\"],"
                                        + "\"tags\": [{\"name\": \"%s\"}],"
                                        + "\"status\": \"available\""
                                        + "}",
                                id,
                                categoryName,
                                petName,
                                photoUrl,
                                tagName,
                                status
                        ))
                        .log().all()));
        if(SerenityRest.lastResponse() != null) {
            SerenityRest.lastResponse().body().prettyPrint();
        }

        System.out.println("✅ Mascota actualizada: ID=" + id);
    }
}
