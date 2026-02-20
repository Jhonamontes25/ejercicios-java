¿Qué es Markdown?
R/
MarkDown es un lenguaje de marcado ligero que permite dar formato a texto usando símbolos simples.
Se usa para documentación, README de Git, foros, blogs y notas.

1.	¿Qué es un repositorio en Git y diferencia con proyecto “normal”?
R/
Un repositorio Git es una carpeta con archivos + historial de cambios + ramas + configuración.
Un proyecto normal solo tiene archivos sin control de versiones ni historial.

2.	¿Cuáles son las tres áreas principales de Git (working directory, staging area/index y repository) y qué papel cumple cada una?

•	Working directory → donde editas archivos

•	Staging area (index) → donde preparas cambios antes del commit

•	Repositorio (.git) → donde Git guarda historial y commits

3.	¿Cómo representa Git los cambios internamente? (objetos blob, tree, commit y tag).
R/
Git usa objetos:
•	blob → contenido del archivo
•	tree → estructura de carpetas
•	commit → snapshot del proyecto + autor + mensaje
•	tag → etiqueta a un commit específico


4.	¿Cómo se crea un commit y qué información almacena un objeto commit?
R/
Se crea con:
git add archivo
git commit -m "mensaje"

Un commit guarda:
•	snapshot de archivos
•	autor
•	fecha
•	mensaje
•	referencia al commit anterior

5.	¿Cuál es la diferencia entre git pull y git fetch?
R/
•	fetch → descarga cambios remotos SIN fusionarlos
•	pull → descarga + hace merge automático

6.	¿Qué es un branch (rama) en Git y cómo Git gestiona los punteros a commits?
R/
Un branch es un puntero a un commit.
Git no copia archivos, solo mueve ese puntero al nuevo commit.




7.	¿Cómo se realiza un merge y qué conflictos pueden surgir? ¿Cómo se resuelven?
R/
git checkout main
git merge rama
Conflictos aparecen cuando:
•	dos ramas editan la misma línea
•	un archivo se borra en una y se modifica en otra
Se resuelven editando el archivo y luego:
git add archivo
git commit

8.	¿Cómo funciona el área de staging (git add) y qué pasa si omito este paso?
R/
git add mueve cambios al área de preparación.
Si lo omites:
•	Git NO incluye ese archivo en el commit.

9.	¿Qué es el archivo .gitignore y cómo influye en el seguimiento de archivos?
R/
Archivo que indica a Git qué archivos NO rastrear.
Ejemplo:
node_modules/
*.log
.env
Sirve para ignorar temporales, contraseñas o archivos generados.
10.	¿Cuál es la diferencia entre un “commit amend” (--amend) y un nuevo commit? 
R/
•	Nuevo commit = agrega otro cambio al historial
•	--amend = modifica el último commit (mensaje o archivos)

11.	¿Cómo se utiliza git stash y en qué escenarios es útil? 
R/
Guarda cambios temporales sin hacer commit:
git stash
git stash pop
Útil cuando:
•	necesitas cambiar de rama rápido
•	tu trabajo aún no está listo para commit

12.	¿Qué mecanismos ofrece Git para deshacer cambios (por ejemplo, git reset, git revert, git checkout)? 
R/
•	git reset → mueve commits o saca archivos del staging
•	git revert → crea commit que deshace otro (seguro para repos compartidos)
•	git checkout archivo → restaura archivo a versión anterior

13.	¿Cómo funciona la configuración de remotos (origin, upstream) y qué comandos uso para gestión de forks? 
R/
origin =  tu repositorio principal (normalmente tu fork)
upstream =  repositorio original del proyecto

Comandos:
git remote -v
git remote add upstream URL
git fetch upstream
git push origin rama

14.	¿Cómo puedo inspeccionar el historial de commits (por ejemplo, git log, git diff, git show)?
R/
git log = historial de commits
git diff = ver cambios entre versiones
git show HASH = ver detalle de un commit

Programación: 

15.	¿Cuáles son los tipos de datos primitivos en Java? 
R/
Java tiene 8 tipos primitivos:
•	byte = entero pequeño
•	short = entero corto
•	int = entero normal
•	long = entero largo
•	float = decimal simple
•	double = decimal doble precisión
•	char = un carácter
•	boolean = verdadero o falso




16.	¿Cómo funcionan las estructuras de control de flujo como if, else, switch y bucles en Java? 
R/
Controlan el orden de ejecución del programa:
Condicionales
•	if = ejecuta si la condición es verdadera
•	else = ejecuta alternativa
•	switch = selecciona entre varios casos
Bucles
•	for = repite un número definido de veces
•	while = repite mientras la condición sea verdadera
•	do while = ejecuta al menos una vez


17.	¿Por qué es importante usar nombres significativos para variables y métodos? 
R/
Porque:
•	hacen el código más fácil de entender
•	reducen errores
•	facilitan mantenimiento
•	ayudan al trabajo en equipo
•	documentan el propósito del código

18.	¿Qué es la Programación Orientada a Objetos (POO)? 
R/
Es un paradigma que organiza el software en objetos que contienen:
•	datos (atributos)

•	comportamientos (métodos)
Busca que el código sea:
•	reutilizable
•	modular
•	mantenible

19.	¿Cuáles son los cuatro pilares de la Programación Orientada a Objetos? 
R/
•	Encapsulación = ocultar datos internos y acceder con métodos
•	Abstracción = mostrar solo lo necesario del objeto
•	Herencia = una clase hereda propiedades de otra
•	Polimorfismo = un método puede comportarse diferente según el objeto

20.	¿Qué es la herencia en POO y cómo se utiliza en Java? 
R/
Permite que una clase hija reutilice atributos y métodos de una clase padre.
Se usa con extends:
class Animal {
    void hacerSonido() {
        System.out.println("Sonido");
    }
}

class Perro extends Animal {
}
El Perro hereda el método de Animal.

21.	¿Qué son los modificadores de acceso y cuáles son los más comunes en Java? 
R/
Controlan quién puede usar una clase, atributo o método:
•	public = accesible desde cualquier lugar
•	private = solo dentro de la clase
•	protected = dentro del paquete y clases hijas
•	(sin modificador) = acceso solo dentro del paquete

22.	¿Qué es una variable de entorno y por qué son importantes para Java o la programación en general?
R/
Es una variable del sistema operativo que guarda configuraciones usadas por programas.
Ejemplos:
•	ruta del JDK (JAVA_HOME)
•	rutas de ejecución (PATH)
•	credenciales o configuraciones
Son importantes porque:
•	permiten configurar programas sin modificar código
•	facilitan despliegues
•	mejoran seguridad
•	hacen el software portable
