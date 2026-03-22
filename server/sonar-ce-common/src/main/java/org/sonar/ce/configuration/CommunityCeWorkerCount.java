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
package org.sonar.ce.configuration;

import org.sonar.api.config.Configuration;
import org.sonar.api.utils.MessageException;

import static java.lang.String.format;

public final class CommunityCeWorkerCount {
  public static final String PROPERTY_KEY = "sonar.community.ce.workerCount";
  public static final int MIN_WORKER_COUNT = 1;
  public static final int MAX_WORKER_COUNT = 10;

  private CommunityCeWorkerCount() {
    // only static methods
  }

  public static int read(Configuration configuration) {
    int value = configuration.getInt(PROPERTY_KEY).orElse(MIN_WORKER_COUNT);
    if (value < MIN_WORKER_COUNT || value > MAX_WORKER_COUNT) {
      throw parsingError(value);
    }
    return value;
  }

  private static MessageException parsingError(int value) {
    return MessageException.of(format(
      "Property '%s' has invalid value '%s'. It must be an integer between %s and %s.",
      PROPERTY_KEY, value, MIN_WORKER_COUNT, MAX_WORKER_COUNT));
  }
}
