# GymFit Manager · Tarea 6-7

**Desarrollo de Interfaces · Temas 6 y 7 (Usabilidad)**
**Alumno:** Alberto Larios Espina
**RA 4** · Diseña interfaces gráficas identificando y aplicando criterios de usabilidad · CE a) – h)

---

## Parte 1 · Evaluación heurística

**Pantalla evaluada:** *Alta de socio nuevo* de GymFit Manager v2.3 (`[Ventana 1 de 4] - socios_DEF_bueno2.dat`), usada en recepción para dar de alta socios.

**Escala de gravedad (Tema 6):** 0 = No es problema · 1 = Estético · 2 = Menor · 3 = Grave · 4 = Catastrófico

**Pautas de referencia:**

- **Tema 6:** principios de diseño centrado en el usuario (conoce al usuario, minimiza la memoria, agiliza lo frecuente, evita y explica errores) y normas ISO 9241 (-12 presentación de la información, -14 diálogos por menús, -17 diálogos por formularios).
- **Tema 7:** pautas de diseño. Estructura clara (punto focal, consistencia, relación, legibilidad y flujo), menús intuitivos, colores y diseño, tipografía legible, elementos interactivos, control del usuario (regla de los 3 clics, mensajes claros y positivos, poder deshacer), y el control adecuado para cada dato.

### Ficha de evaluación

| # | Problema detectado | Dónde | Pauta que incumple | Gravedad (0-4) | Propuesta de mejora |
|:-:|---|---|---|:-:|---|
| 1 | Los menús están desordenados y tienen nombres vagos. «Ayuda» va el primero, «Archivo» está en medio y «Editar» casi al final. «COSAS», «Opciones2», «Varios» y «Otros» no dicen qué contienen, y «Salir» es un menú en lugar de una opción. | Barra de menús | **Menús intuitivos** (orden estándar, acciones claras) · **Consistencia** · ISO 9241-14 | 3 | Usar el orden estándar: Archivo · Editar · Ver · Socios · Cuotas · Informes · Ayuda. Repartir el contenido de «COSAS», «Opciones2», «Varios» y «Otros» en el menú que le corresponda. «Salir» pasa a ser la última opción de Archivo. |
| 2 | Las acciones más frecuentes están enterradas. Para dar de alta hay que recorrer cuatro niveles en cascada («Socios ▸ Gestión ▸ Altas ▸ Nuevo ▸»). Para guardar hay que seguir seis pasos («Archivo ▸ Opciones2 ▸ Datos ▸ Persistencia ▸ Guardar socio ▸ Confirmar»), que solo aparecen escritos en la barra de estado. No hay atajos de teclado. | Barra de menús y barra de estado | **Regla de los 3 clics** · **Menús intuitivos** (evitar cascadas complejas) · **Agiliza lo frecuente** · **Atajos de teclado** | 3 | Dejar «Socios ▸ Nuevo socio» (**Ctrl+N**) y «Archivo ▸ Guardar socio» (**Ctrl+S**) a un solo nivel, también como botones en la barra de herramientas y en el formulario. Mostrar los atajos junto a cada opción del menú (Ctrl+N, Ctrl+S, Ctrl+F, Ctrl+Z, Supr, Esc). |
| 3 | El menú contextual tiene 17 opciones y 6 submenús en cascada («Imprimir ▸», «Exportar ▸», «Enviar ▸», «Historial ▸», «Pagos ▸», «Etiquetas ▸»). Además, solo se descubre por un texto escrito bajo la tabla. | Menú contextual de la lista de socios (clic derecho) | **Menús contextuales:** 7 opciones como máximo (enunciado; 7-10 en los temas) y sin cascadas · **Sobrecarga visual** | 3 | Reducirlo a 7 opciones sin cascadas: Editar · Renovar cuota · Congelar · Pagos · Notas · Imprimir ficha · Dar de baja… Copiar, Cortar y Pegar pasan al menú Editar. Exportar, Enviar, Etiquetas e Historial pasan a Socios o Informes, para que todo siga siendo accesible desde otro sitio. |
| 4 | «Dar de baja» está mezclada entre «Enviar» y «Editar», sin separador y sin confirmación. Explica que *«algunos han borrado fichas sin querer»*. | Menú contextual de la lista de socios | **Evita y explica errores** · **Supr = eliminar con confirmación** · **Poder deshacer acciones** | 4 | Ponerla la última, tras un separador y en rojo. Pedir confirmación con el nombre del socio («¿Dar de baja a Ana Ruiz?» con los botones «Dar de baja» y «Cancelar») y permitir reactivar o deshacer. |
| 5 | Dos datos de una sola opción entre pocas usan el control equivocado. El sexo se escribe a mano («escriba H, M u O»), así que se puede escribir cualquier cosa. El tipo de cuota usa casillas, así que se pueden marcar varias cuotas aunque un socio solo tiene una. | Formulario de alta · «Sexo» y «Tipo cuota» | **El control adecuado para cada dato** (una opción entre pocas → botones de radio) · **Minimiza la memoria** · ISO 9241-17 | 3 | Usar botones de radio en los dos campos: Hombre · Mujer · Otro, y Básica · Plus · Premium · Joven · Senior, cada grupo con una sola selección. |
| 6 | La fecha y la provincia obligan a recordar formatos y códigos. La fecha es un campo de texto que admite dos formatos («dd/mm/aaaa o mm-dd-aa»), y la tabla ya muestra el efecto: «07-21-01» junto a «12/03/99». La provincia se introduce con su código INE, y en la tabla aparecen números (41, 21, 29) en lugar del nombre. | Formulario de alta · «F. nac» y «Prov. (cód. INE)» | **Minimiza la memoria** («Sevilla» en vez de «41») · **El control adecuado para cada dato** (fecha → DatePicker; una entre muchas → ComboBox) · **Evita errores** | 3 | Usar un selector de fecha (DatePicker) con formato único dd/mm/aaaa y ejemplo visible («ej.: 14/05/2003»), y un ComboBox con el nombre de las provincias y autocompletado. |
| 7 | La botonera destaca lo peligroso y confunde lo demás. «BORRAR TODO» es el elemento más grande y llamativo del formulario, rojo intenso y pegado a «OK», y no pide confirmación. Además, «OK» y «Aceptar» parecen hacer lo mismo y «Cancel» está en inglés. | Formulario de alta · botonera inferior | **Punto focal** (destacar lo importante) · **Botones con verbos** («Guardar», no «OK») · **Evita errores** · **Consistencia** | 4 | Destacar la acción principal, «Guardar socio», junto a «Cancelar». Separar «Borrar formulario…» con un estilo discreto (solo borde rojo) y confirmación. Todo en castellano y con verbos. |
| 8 | El aspecto no ayuda a leer ni a entender. Hay texto rojo y naranja sobre fondo oliva oscuro, y texto rojo sobre verde en la tabla: poco contraste y un rojo usado para todo. El título «ALTA DE SOCIO NUEVO!!!» va en mayúsculas, subrayado y con triple exclamación, en una fuente informal. Los iconos de la barra (⚙ ☼ ⌘ ✿ ⚑ ☢) no se reconocen ni tienen texto ni tooltip. | Pantalla completa · formulario, tabla, título y barra de herramientas | **Colores y diseño** (paleta coherente, no abusar del color) · **Tipografía legible** (fuentes familiares, texto oscuro sobre claro, sin exceso de negritas o subrayados) · **Iconos sencillos y reconocibles; si dudas, icono + texto** | 3 | Usar una paleta de 3-4 colores con contraste ≥ 4,5:1: fondo claro, texto oscuro, un color de acento para la acción principal y el rojo solo para peligro. Título «Alta de socio» en una sans-serif del sistema (Segoe UI). Iconos estándar (nuevo, guardar, buscar, imprimir, ayuda) con texto o tooltip que incluya el atajo. |
| 9 | El mensaje de error «⚠ ERROR 0x45 · Dato inválido. Operación abortada por el usuario. ¿Desea no cancelar?» tiene varios fallos. Usa un código interno y no dice qué dato falla. Culpa al usuario. Tiene una doble negación y botones ambiguos («Sí» / «No»). Además aparece en un panel lejos del campo erróneo. | Panel de error (bajo la tabla) | **Mensajes claros, positivos y con salida** · **Lenguaje del usuario, nunca códigos internos** · **Sin culpar** · **Botones con verbos** · **Relación** | 4 | Reescribirlo: «Revisa la fecha de nacimiento. Escríbela con el formato dd/mm/aaaa, por ejemplo 14/05/2003.» con el botón «Corregir». Mostrarlo junto al campo afectado y llevar el foco a él. |

### Cobertura de las categorías pedidas

| Categoría exigida | Problemas |
|---|---|
| Menús | 1, 2 |
| Menú contextual | 3, 4 |
| Controles | 5, 6, 7 |
| Color o tipografía | 8 |
| Mensajes | 9 |

### Resumen por gravedad

| Gravedad | Nº | Problemas |
|---|:-:|---|
| 4 · Catastrófico | 3 | 4, 7, 9 |
| 3 · Grave | 6 | 1, 2, 3, 5, 6, 8 |

Los tres problemas catastróficos explican las quejas de recepción. Por el 4 y el 7 se borran fichas sin querer, y por el 9 el usuario no sabe qué ha fallado ni cómo seguir. Los graves de menús y controles (2, 5 y 6) explican que tarden mucho y se equivoquen al rellenar los datos.
