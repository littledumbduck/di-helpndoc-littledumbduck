# Validación de los datos

GymFit incorpora un sistema de validación preventiva para garantizar que la información almacenada sea correcta y evitar registros incompletos:

&nbsp;

1. **Campos obligatorios**: Si intentas guardar un socio dejando algún campo esencial vacío, la aplicación mostrará un aviso visual y bloqueará el registro hasta que se complete.
1. **Formato de datos**: El sistema comprueba que la fecha de nacimiento tenga el formato dd/mm/aaaa y no sea posterior a hoy, y que el IBAN, si lo escribes, empiece por ES seguido de 22 números.
1. **Corrección de errores**: Si aparece un mensaje de advertencia, revisa el campo resaltado en el formulario, corrige el dato erróneo y vuelve a pulsar Guardar socio.

&nbsp;

![Image](<lib/validacion.png>)

***
_Creado con el Personal Edition de HelpNDoc: [Transforma tu documento de Word en un libro electrónico de calidad profesional con HelpNDoc](<https://www.helpndoc.com/es/guias-paso-a-paso/c%C3%B3mo-convertir-un-archivo-docx-de-word-en-un-ebook-epub-o-kindle/>)_
