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
import com.android.tools.idea.structure.services.DeveloperServiceCreators;
import com.google.common.collect.ImmutableSet;
import com.google.services.creators.*;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Extension for Android Studio which provides helpers that initialize developer services related
 * to the Google brand.
 */
public final class GoogleServiceCreators extends FileServiceCreators {
  @Override
  protected String getResourceConfigFileName() {
    return "/google_service_bundle.xml";
  }

  @Override
  public String getBundleId() {
    return "DeveloperServices.Google";
  }

  @Override
  public String getBundleName() {
    return "Google Services";
  }

  @Override
  public String getBundleContentRoot() {
    return "https://developers.google.com/experimental/";
  }
}
