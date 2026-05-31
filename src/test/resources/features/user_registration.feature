# language: es
Característica: Registro de nuevos usuarios en la plataforma

  Antecedentes:
    Dado que el actor se encuentra en la página de inicio de Bon-Bonite
    Y navega hacia la sección de registro en el módulo Account

  @HappyPath
  Escenario: Registro de nuevo usuario exitoso
    Cuando completa el formulario de registro con datos válidos
    Entonces debería ser redirigido automáticamente al Dashboard de Mi Cuenta

  @SadPath @CorreoDuplicado
  Escenario: Intento de registro con correo electrónico o cédula duplicada
    Cuando intenta registrarse utilizando un correo electrónico que ya existe
    Entonces debería mostrar el mensaje de error que de a entender Este correo ya se encuentra registrado

  @SadPath @ContrasenaDebil
  Escenario: Intento de registro con contraseña débil
    Cuando ingresa una contraseña que no cumple con las políticas de seguridad
    Entonces el formulario debería bloquear el envío en el frontend