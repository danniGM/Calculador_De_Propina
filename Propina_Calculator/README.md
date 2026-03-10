## Calculadora de propinas en Kotlin Multiplatform
Hola, este es mi proyecto de la calculadora de propinas. Como apenas voy empezando, 
al principio me costó entender la estructura y para qué servían tantos archivos, pero ya metiéndome
al código le fui agarrando la onda.

## Mis conclusiones:
Me quedó mucho más claro por qué es importante usar el 
ViewModel. Antes se me hacía fácil poner todo el código 
revuelto, pero separar la lógica matemática de la pantalla
hace que todo sea más ordenado.

También hice la prueba del ciclo de vida. Puse los mensajes
y pude comprobar en la consola cuándo se crea la pantalla y
cuándo se destruye el ViewModel al cerrar la app en la compu.
Está muy loco ver que un solo código de diseño sirve para
escritorio y celular, sin tener que programar doble.

## -----------------------CORRER EL PROYECTO--------------------
## Para escritorio (Desktop):
Abre el proyecto en IntelliJ IDEA, busca en los archivos de 
la izquierda la carpeta jvmMain > kotlin > main.kt. Dale 
clic al botón de play verde junto al código y ya al cerrar
la ventana, puedes checar la consola abajo para ver los mensajes
del ciclo de vida.

## Para Android:
Abre el proyecto en Android Studio, conecta el celular o abre el emulador y dale al botón
de play normal como con cualquier otra app.