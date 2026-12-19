
@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  @anulacion_exitosa
  Scenario: Anular exitosamente un envío registrado
    When registra un envío con los siguientes datos
      | destino      | Cusco               |
      | peso         | 2.3                 |
      | servicio     | Exprés              |
      | destinatario | Pedro Salas         |
      | dni          | 45678912            |
      | celular      | 987654321           |
      | entrega      | Entrega a domicilio |
      | direccion    | Av. El Sol 315      |
      | cupon        | ENVIO10             |
      | pago         | Yape                |
    Then debería recibir una constancia por "S/ 33.30"
    When rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When anula el envío aceptando el diálogo
    Then el envío debería estar "Anulado"

  @anulacion_restringida
  Scenario Outline: No permitir anular envíos que no cumplen las condiciones
    When rastrea el envío con el código "<codigo>"
    Then debería registrar su estado actual
    When intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el estado del envío debería mantenerse sin cambios

    Examples:
      | codigo    | mensaje                                  |
      | ENV-204518 | Solo se puede anular un envío registrado |
      | ENV-198342 | Solo se puede anular un envío registrado |
      | ENV-201877 | El envío ya está anulado                 |
