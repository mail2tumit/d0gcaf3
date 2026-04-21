# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build and Test Commands
- Build project: `./gradlew build`
- Run tests: `./gradlew test`
- Run single test: `./gradlew test --tests "xyz.tumit.d0gcaf3.D0gcaf3ApplicationTests"`
- Run application: `./gradlew bootRun`

## Architecture
- Spring Boot 4.0.5 application.
- Configured as a Spring Cloud Config Server.
- Java 25 toolchain.
- Package structure: `xyz.tumit.d0gcaf3`.
