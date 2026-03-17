# language: es
@compra @regresion
Característica: Product - Store

  Esquema del escenario: Validación del precio de un producto
    Dado estoy en la página de la tienda
    Y me logueo con mi email "<email>" y clave "<contraseña>"
    Cuando navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo de precios en el carrito

    Ejemplos:
      | email        | contraseña    | categoria   | subcategoria |
      | test@e2e.com | Testing90#### | Clothes     | Men          |
      | bad@user.com | wrongpass     | Clothes     | Men          |
      | test@e2e.com | Testing90#### | Autos       | Men          |
