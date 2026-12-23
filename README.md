# AlAdhan calendar and prayer time API checks

[![CI](https://github.com/sammostafijurr/RestAssured_AladhanAPi_Test/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/sammostafijurr/RestAssured_AladhanAPi_Test/actions/workflows/ci.yml)

GitHub Actions runs `mvn -Dtest=AlAdhanSmokeTest test` on pushes and pull requests. The two live API checks cover calculation method metadata and sunrise and sunset formats for Dhaka. They do not validate the astronomical accuracy of the times.

I used Java and REST Assured to send GET requests to AlAdhan. The checks assert HTTP 200 and log the response body for review. A successful request tells me the endpoint responded. I still need to check the returned dates, time zone and prayer times separately.

## Requests covered

| Area | Inputs |
| --- | --- |
| Date, time and Unix timestamp | Europe/London |
| Prayer times | City and country, plus a separate request for calculation methods |
| Gregorian calendar | Coordinates, city and country, or street address |
| Hijri calendar | Coordinates or city and country |

The [shared request definitions](src/main/java/uti/Baseuri.java) contain the URLs and sample inputs. The [Hijri calendar test](src/test/java/Times/Hijri_Calendar.java) is a short example of a coordinate-based request.

## What to check before running

The project uses Java 11, Maven and REST Assured 4.4.0. It calls the live API and needs internet access. Most checks are under `src/main/java`. The CI suite uses JUnit 4 under `src/test/java`. The older examples under `src/main/java` are outside the smoke suite.

I counted coverage by the URL each check actually calls. The address-based Hijri class calls a Gregorian endpoint, and two timing classes call the timestamp endpoint. Those classes don’t add coverage for the endpoints their names suggest.
