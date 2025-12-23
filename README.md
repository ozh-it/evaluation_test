# Read me

This file contains some details, technical choices and related motivations, in order to provide a general overview of the project structure and the reasons behind some constructs/choices made.

## Spring Reactive (Webflux lib)

The entire application is developed in a non-blocking reactive manner.
In the controllers, `Mono` or `Flux` are returned directly; `RestEntity` are not needed in this case, as we do not need to explicitly modify the status or header values.

## Swagger

Swagger link: [Swagger UI](http://localhost:8080/webjars/swagger-ui/index.html)

## Log

`logbook` is used in combination with `logback`.

## Git

Only `main` in this case, in a real project we can use some branch strategy (e.g. git-flow).

## Dto/Mapping

We map only what is necessary in the DTOs; the rest is intentionally ignored. 
All the mapper are written using the library `mapstruct`

## Security

It was not required; all APIs are open in this case.

## Date formatting

All dates are automatically formatted in `YYYY-MM-DD`, being the default format for `LocalDate`.

## Properties

Only the default profile is used, consequently all properties are reported in the `application.yaml` file, without the use of any `application-{env}.yaml`.

## Cache/DB

Cache is used for data maintenance, obviously in a non-persistent manner, as optimization of calculations (we keep in cache for a certain period, retrieving the result directly without recalculation).
Here, Spring's in-memory cache is used, but Redis could be used in a real case.

## Test

Tests are unit tests in the appropriate test classes, also with the support of AI tools for generation. 
Test classes are split into Controller and Service classes.

## Task 1

`AsteroidsPathController.java`

## Task 2

`AirportsAndStationsController`
<br>**IMPORTANT** : `awc` services return always 0 result with "too specific" latitude/longitude.
<br>We have to use 0.1 in order to retrieve the element in same position
