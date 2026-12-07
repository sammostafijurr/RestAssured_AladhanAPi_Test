# AlAdhan API Test Automation

A Java API testing project that uses REST Assured to check the AlAdhan API. The checks send HTTP GET requests, assert an HTTP `200 OK` response, and log the responses for inspection.

## What I implemented

- Added checks for the current date, time, and Unix timestamp using the `Europe/London` time zone.
- Added a check for the prayer-time calculation methods endpoint.
- Added calendar checks using geographic coordinates, a city and country, and a street address. Hijri calendar checks use coordinates and city/country.
- Added a prayer-time lookup by city and country.
- Centralized request URLs and sample inputs in `src/main/java/uti/Baseuri.java`.

## Tech stack

- Java 11
- REST Assured 4.4.0
- Maven
- JUnit annotations in the test code; TestNG is declared in the Maven configuration

## Project layout

- `src/main/java/`: Most endpoint checks, grouped by API feature, plus the shared request URLs.
- `src/test/java/Times/Hijri_Calendar.java`: An active check for the Hijri calendar by coordinates.

## Running the checks

The current checkout needs test-runner cleanup before it can be documented as a one-command Maven suite. Align the JUnit imports with the Maven configuration, move checks into `src/test/java/`, and configure Maven to discover them. The checks call the live AlAdhan API and require internet access.

## Current scope

The active assertions check HTTP status codes, not response fields or schemas. A few class names suggest additional coverage, but the address-based Hijri check currently calls the Gregorian calendar endpoint, and two timing classes are wired to the timestamp endpoint. Those are not counted as separate endpoint coverage.
