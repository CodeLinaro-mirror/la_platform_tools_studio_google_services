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

import com.android.tools.idea.structure.services.DeveloperServiceMap;
import com.google.services.creators.FileServiceCreators;
import com.google.services.firebase.FeaturesPanel;
import com.google.services.firebase.TutorialBundle;
import com.intellij.openapi.diagnostic.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.xml.bind.JAXBException;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

/**
 * Firebase Service Creators that loads creators from a specific xml file.
 */
public class FirebaseServiceCreators extends FileServiceCreators {

  private static final String SERVICE_CONFIG_FILENAME = "/firebase_service_bundle.xml";
  private static final String TUTORIAL_CONFIG_FILENAME = "/firebase_tutorial_bundle.xml";

  private static Logger getLog() {
    return Logger.getInstance(FirebaseServiceCreators.class);
  }

  @NotNull
  @Override
  public Component getPanel(@NotNull DeveloperServiceMap serviceMap) {
    final TutorialBundle bundle = getBundle();
    if (bundle == null) {
      throw new IllegalStateException("Unable to acquire TutorialBundle");
    }
    return new FeaturesPanel(bundle, serviceMap);
  }

  @Nullable
  private TutorialBundle getBundle() {
    TutorialBundle bundle = null;
    URL resource = getClass().getResource(TUTORIAL_CONFIG_FILENAME);
    if (resource == null) {
      throw new RuntimeException(
        String.format("Could not find service file %1$s", TUTORIAL_CONFIG_FILENAME));
    }

    InputStream inputStream = null;
    InputStreamReader inputStreamReader = null;
    try {
      inputStream = resource.openStream();
      inputStreamReader = new InputStreamReader(inputStream);
      bundle = TutorialBundle.parse(inputStreamReader);
    }
    catch (IOException e) {
      throw new RuntimeException("Unable to parse " + TUTORIAL_CONFIG_FILENAME +
                                 " to read services configuration.", e);
    }
    catch (JAXBException e) {
      throw new RuntimeException(e);
    }
    finally {
      try {
        if (inputStreamReader != null) inputStreamReader.close();
      }
      catch (Exception e) {
        getLog().warn(e);
      }
      try {
        if (inputStream != null) inputStream.close();
      }
      catch (Exception e) {
        getLog().warn(e);
      }
    }
    return bundle;
  }

  // TODO: Write integration test to ensure all implementors of
  // {@code DeveloperServiceCreators} are handleable by
  // {@code DeveloperServicesSidePanel}.
  @NotNull
  @Override
  public String getBundleId() {
    return "DeveloperServices.Firebase";
  }

  @Override
  protected String getResourceConfigFileName() {
    return SERVICE_CONFIG_FILENAME;
  }
}

