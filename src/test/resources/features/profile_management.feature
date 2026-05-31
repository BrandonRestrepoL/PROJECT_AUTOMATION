# language: es
Característica: Gestión del Perfil de Usuario
  Como un usuario autenticado en la plataforma de Bon-Bonite
  Quiero actualizar mis datos de contacto y envío
  Para garantizar que las áreas de producción y logística procesen correctamente mis entregas

  Antecedentes:
    Dado que el actor se ha autenticado previamente en la plataforma con sus credenciales

  @HappyPath @ActualizarPerfil
  Escenario: Modificación exitosa de la información de contacto y envío
    Cuando ingreso a datos y mi nombre
    Entonces el sistema debería mostrar el mensaje de confirmación "Datos actualizados correctamente"

  @SadPath @PerfilEmailDuplicado
  Escenario: Intento de modificación del perfil con correo electrónico duplicado
    Cuando Ingreso a datos e intento guardar poniendo un email asociado a otra cuenta
    Entonces el sistema no debería procesar la actualización