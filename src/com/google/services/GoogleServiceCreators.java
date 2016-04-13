/*
 * Copyright (C) 2015 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.google.services;

import com.android.tools.idea.structure.services.DeveloperServiceCreator;
import com.android.tools.idea.structure.services.DeveloperServiceMap;
import com.google.services.creators.FileServiceCreators;
import com.google.services.creators.GoogleServiceCreator;
import com.google.services.google.GoogleServicesPanel;
import com.intellij.util.ArrayUtil;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.util.List;

/**
 * Extension for Android Studio which provides helpers that initialize developer services related
 * to the Google brand.
 */
public final class GoogleServiceCreators extends FileServiceCreators {

  private static final String SERVICE_CONFIG_FILENAME = "/google_service_bundle.xml";

  /**
   * This approach is required because {@code DeveloperServiceCreators} abstract class has a constructor that sets final member variables
   * based on abstract getter methods. A subclasses' constructor therefore can't initialize member variables for the implemented abstract
   * methods to use, therefore an anonymouse class was needed for now.
   *
   * TODO: Refactor the DeveloperServiceCreator class to make this unnecessary.
   */
  @Override
  protected DeveloperServiceCreator getServiceCreator(String resourceRoot, List<String> resources) {
      // Ensure only one copy of array is created despite multiple calls to getResources().
      final String[] resourceArray = ArrayUtil.toStringArray(resources);
      return new GoogleServiceCreator() {
        @NotNull
        @Override
        protected String getResourceRoot() {
          return resourceRoot;
        }
        @NotNull
        @Override
        protected String[] getResources() {
          return resourceArray;
        }
      };
  }

  @Override
  protected String getResourceConfigFileName() {
    return SERVICE_CONFIG_FILENAME;
  }

  @Override
  public String getBundleId() {
    return "DeveloperServices.Google";
  }

  @NotNull
  @Override
  public JTabbedPane getPanel(@NotNull DeveloperServiceMap serviceMap) {
    // Stub.
    return new GoogleServicesPanel();
  }
}
