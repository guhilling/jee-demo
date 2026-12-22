# jee-demo

Show-case project for [cdi-test](https://cdi-test.hilling.de): a Jakarta EE 11 application, tested with cdi-test 6
(currently 6.0.0-RC1) without an application server.

## Demoed features

* Basic test setup
* Using mocks
* Using test alternatives
* Integrating jpa (`cdi-test-jpa`: each test runs in a JTA transaction, a database cleaner empties the tables)
* MicroProfile Config (`cdi-test-microprofile`)

See the unit tests for comments.

## Setup of test

* Uses JDK 17 or newer (tested on 17, 21 and 25).
* Should run "as-is" from maven commandline or IntellIj IDEA.

## Running the application

* Download a WildFly that supports Jakarta EE 11.
* Start default profile.
* build & deploy.