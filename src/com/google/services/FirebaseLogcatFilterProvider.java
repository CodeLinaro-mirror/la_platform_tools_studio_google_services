/*
 * Copyright (C) 2016 The Android Open Source Project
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

import com.android.ddmlib.ClientData;
import com.android.tools.idea.logcat.AndroidLogcatFilter;
import com.android.tools.idea.logcat.LogcatFilterProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.regex.Pattern;


public final class FirebaseLogcatFilterProvider implements LogcatFilterProvider {

  private static final AndroidLogcatFilter FILTER = new AndroidLogcatFilter("Firebase",
                                                                            null,
                                                                            null,
                                                                            Pattern.compile("com\\.google\\.firebase\\..*"),
                                                                            (String)null,
                                                                            null);

  @NotNull
  @Override
  public AndroidLogcatFilter getFilter(@Nullable ClientData client) {
    return FILTER;
  }
}
