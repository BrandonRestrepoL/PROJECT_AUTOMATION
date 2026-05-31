# language: es
Característica: Flujo de Compra de Producto de Extremo a Extremo (E2E)
  Como un cliente de la plataforma de Bon-Bonite
  Quiero seleccionar productos, agregarlos al carrito y proceder a la pasarela
  Para garantizar que las áreas de costos, facturación y logística procesen mi pedido correctamente

  Antecedentes:
    Dado que el actor se ha autenticado previamente en la plataforma con sus credenciales

  @HappyPath @CompraE2E
  Escenario: Compra exitosa de un producto en la sección de Zapatos
    Dado que navega al módulo "Zapatos"
    Cuando selecciona un producto de la lista eligiendo su talla para añadirlo al carrito
    Y decide ingresar al carrito para finalizar la compra como "logueado"
    Entonces debería visualizar el boton Pagar con Wompi en la interfaz de finalizar compra