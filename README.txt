Descripción del proyecto: 

Este proyecto, tiene como objetivo, realizar una breve validacion de varias funcionalidades y modulos de la
pagina Web (demo) "https://www.automationexercise.com/", donde probara funciones como Registro de cuenta,
Login de cuenta, Compra y Eliminacion de cuenta.

Consta de 9 escenarios en total, donde 8 pasan de forma exitosa y 1 queda fallido con el objetivo de probar
capturas de pantalla para casos fallidos.

Al iniciar la ejecucion, se instalar en el driver, la extension AdBlock, esto debido a que la publicidad de
la pagina, esconde los elementos usados y genera errores en la ejecucion.

Versiones:

Java 21.0.10
Apache Maven 3.9.8
Intellij IDE 2025.3.4

Uso:

Para iniciar la automatizacion, se debe ejecutar el archivo RunTest.java ubicado en:
	src/test/java/com/automationexercise/demo/runners/RunTest.java

Una vez finalizada la ejecucion, se genera un reporte de Selenium, el cual quedará guardado en la ruta:
	target\cucumber-report.html 

Para visualizar las capturas de pantalla, se debe desplegar los comentarios Hooks en el reporte.
