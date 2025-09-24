@PetStoreAll
Feature: APIS from PetsStore

  Como usuario de PetStore
  Quiero obtener la lista de mascotas
  Para poder verificar las mascotas existentes

  @CP01_PetStore @PetStore
  Scenario: Listar una mascotas exitosamente
    Given el actor establece el endpoint de PetStore
    When el actor realiza una solicitud GET con id 5
    Then el codigo de respuesta debe ser 200

  @CP02_PetStore @AllPets @PetStore
  Scenario: Listar todas las mascotas disponibles
    Given el actor establece el endpoint de PetStore
    When el actor realiza una solicitud GET de mascotas con status "available"
    Then el codigo de respuesta debe ser 200

  @CP03_PetStore @Patch_Pets @PetStore
  Scenario Outline: Crear una mascota
    Given el actor establece el endpoint de PetStore
    When el actor crea una mascota con el "<name>" "<photoUrls>" "<status>"
    And el actor consulta la mascota creada
    Then el codigo de respuesta debe ser 200
    Examples:
      | name  | photoUrls          | status    |
      | Kiya  | http://example.com | available |

  @CP04_PetStore @Patch_Pets @PetStore
  Scenario Outline: Actualizar datos de una mascota exitosamente
    Given el actor establece el endpoint de PetStore
    When el actor actualiza la mascota con id <id> "<categoryName>" "<petName>" "<tagName>"
    Then el codigo de respuesta debe ser 200
    And el actor consulta la mascota actualizada con id <id>

    Examples:
      | id      | categoryName | petName | tagName |
      | 5       | Hola         | Perro   | Perro   |
