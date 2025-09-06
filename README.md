## prerequisitos

## on windows
- install scoop

- pwsh
`Set-ExecutionPolicy RemoteSigned -scope CurrentUser`
`iwr -useb get.scoop.sh | iex`

- update
`scoop update`

- verify
`scoop --version`

- install versions
- create bucket
`scoop bucket add java`
`scoop install openjdk17`
`scoop install openjdk24`

- install maven
`scoop install maven`

- change version
`scoop reset openjdk21`

- verify instalations
`java -version`
`mvn -v`

- crear una base de datos mysql con docker
```bash
 docker run -dp 3308:3306 --name some-mysql -e MYSQL_ROOT_PASSWORD=65525526 -d mysql:9.4.0
```

- run
```bash
./mvnw spring-boot:run
```

- output api
`http://localhost:3005`

- clear cache
`./mvnw clean package`

# with dockerfile

- compila
`./mvnw clean package -DskipTests`

- docker build
`docker build -t springboot-docente-app .`

- run
nota enlaza con el nombre del contenedor de la base de datos
`docker run -dp 3005:3005 --link some-mysql:mysql --name springboot-docente-app springboot-docente-app`