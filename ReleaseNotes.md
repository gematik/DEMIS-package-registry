<div style="text-align:right"><img src="https://raw.githubusercontent.com/gematik/gematik.github.io/master/Gematik_Logo_Flag_With_Background.png" width="250" height="47" alt="gematik GmbH Logo"/> <br/> </div> <br/> 

# Release notes
## Release 1.3.0
- optimized custom environment variables handling in helm chart
- updated docker base image to gematik1/osadl-alpine-openjdk25-jre:1.1.4
- upgraded to Spring Boot 4
- arranged jvm options and resource limits
- fixed handling of falsy custom environment variables (false, 0) in helm chart
- added VEX documents to repository
- removed FEATURE_FLAG_PR_PKG_TTL
- Updated minor/patch versions of dependencies
- switched to jackson 3

## Release 1.2.0
- implemented time to live after last use for packages in RAM behind FEATURE_FLAG_PR_PKG_TTL
- added additional logging for errors while loading packages

## Release 1.1.0 
- updated base-image and updated from java 21 to java 25
- Removed istio helm chart

## Release 1.0.3
- activated openapi documentation generation
- improved documentation
- updated spring-parent to 2.14.20

## Release 1.0.2
- internal release adjustments

## Release 1.0.1
- updated dependencies

## Release 1.0.0
- The Package Registry provides centralized access to FHIR packages for internal services
  within the Kubernetes cluster, simplifying package distribution and reducing redundant downloads from source
  registry.
- 3 types of source registries are supported: Google Artifact Registry (GAR) with or without authentication, as well as
  any generic public npm registry.
- Supply chain security: supports signature and stage attestation verification (scope depending on source registry
  type).
- The registry can be configured to resolve and download package dependencies recursively (incl. versions with wildcard
  like foo@1.0.x).
- The registry can be configured to pre-load packages at startup. Regardless of startup configuration, any requested
  package not found in the registry will be retrieved on demand from the source.