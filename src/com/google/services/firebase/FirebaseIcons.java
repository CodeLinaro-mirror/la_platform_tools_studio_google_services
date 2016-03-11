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
package com.google.services.firebase;

import com.intellij.openapi.util.IconLoader;

import javax.swing.*;

/**
 * Firebase specific icons.
 */
public interface FirebaseIcons {
  // Optimized for both light and dark themes.
  Icon TOOL_WINDOW_ICON = IconLoader.getIcon("/firebase/firebase_plugin_13.png"); // 13x13
  // Optimized for both light and dark themes.
  Icon ACTION_ICON = IconLoader.getIcon("/firebase/firebase_plugin_16.png"); // 16X16
}
