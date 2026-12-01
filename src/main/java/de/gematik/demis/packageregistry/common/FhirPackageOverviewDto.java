package de.gematik.demis.packageregistry.common;

/*-
 * #%L
 * package-registry
 * %%
 * Copyright (C) 2025 - 2026 gematik GmbH
 * %%
 * Licensed under the EUPL, Version 1.2 or - as soon they will be approved by the
 * European Commission – subsequent versions of the EUPL (the "Licence").
 * You may not use this work except in compliance with the Licence.
 *
 * You find a copy of the Licence in the "Licence" file or at
 * https://joinup.ec.europa.eu/collection/eupl/eupl-text-eupl-12
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the Licence is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either expressed or implied.
 * In case of changes by gematik find details in the "Readme" file.
 *
 * See the Licence for the specific language governing permissions and limitations under the Licence.
 *
 * *******
 *
 * For additional notes and disclaimer from gematik and in case of changes by gematik,
 * find details in the "Readme" file.
 * #L%
 */

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class FhirPackageOverviewDto {

  @NotNull
  @JsonProperty("_id")
  String id;

  @NotNull String name;

  @NotNull
  @JsonProperty("dist-tags")
  Map<String, String> distTags;

  @NotNull Map<String, FhirPackageVersion> versions;

  public record FhirPackageVersion(
      @NotNull String name,
      @NotNull String version,
      @NotNull Dist dist,
      @JsonInclude(JsonInclude.Include.NON_NULL) Map<String, String> dependencies) {}

  public record Dist(@NotNull String tarball) {}
}
