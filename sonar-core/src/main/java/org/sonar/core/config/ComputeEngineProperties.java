/*
 * SonarQube
 * Copyright (C) 2009-2025 SonarSource Sàrl
 * mailto:info AT sonarsource DOT com
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */
package org.sonar.core.config;

import java.util.List;
import org.sonar.api.config.PropertyDefinition;

import static org.sonar.api.PropertyType.INTEGER;
import static org.sonar.api.config.PropertyDefinition.ConfigScope.SYSTEM;
import static org.sonar.core.config.CorePropertyDefinitions.CATEGORY_GENERAL;
import static org.sonar.core.config.CorePropertyDefinitions.SUBCATEGORY_COMPUTE_ENGINE;

public class ComputeEngineProperties {

  private ComputeEngineProperties() {
  }

  public static final String CE_PARALLEL_PROJECT_TASKS_ENABLED = "sonar.ce.parallelProjectTasks";
  public static final String COMMUNITY_CE_WORKER_COUNT = "sonar.community.ce.workerCount";

  public static List<PropertyDefinition> all() {
    return List.of(
      PropertyDefinition.builder(COMMUNITY_CE_WORKER_COUNT)
        .name("Community Compute Engine workers")
        .description("Maximum number of Compute Engine workers in Community mode. Valid values are between 1 and 10.")
        .type(INTEGER)
        .defaultValue("1")
        .category(CATEGORY_GENERAL)
        .subCategory(SUBCATEGORY_COMPUTE_ENGINE)
        .onConfigScopes(SYSTEM)
        .build());
  }

}
