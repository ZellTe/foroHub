# ForoHub API
API REST desarrollada con Spring Boot para la gestion de topicos de un foro, permite crear, listar, consultar, actualizar y eliminar topicos, con autenticacion basada en JWT.

### Tecnologias
* Java 17
* Spring Boot
* Spring Security
* JWT
* MySQL
* Maven
* Flyway

### Funcionalidades
La API implementa las operaciones basicas de un crud sobre topicos, ejemplo:

crear 

`POST /topicos`
```json
{
	"titulo": "omg",
	"mensaje": "msg omg",
	"autor": "Mensajero",
	"curso": "spring"
}
```
Respuesta 
`201 Created`

### Autenticacion
Login

`POST /login`
```json
{
	"login": "user",
	"clave": "12345678"
}
```
Respuesta:
{
	"jwTtoken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJp......."
}

para acceder a los endpoints se debe agregar el bearer token de autenticacion


