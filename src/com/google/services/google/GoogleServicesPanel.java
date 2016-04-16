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
package com.google.services.google;

import com.intellij.uiDesigner.core.GridLayoutManager;

import javax.swing.*;
import java.awt.*;

/**
 * Entry point for Google Services panel. This is currently a sample
 * implementation to ensure that architecture does not tightly couple to
 * Firebase.
 *
 * TODO: Implement a reasonable sample of a different treatment.
 */
public class GoogleServicesPanel extends JTabbedPane {

  private JPanel myRoot;
  private JTextPane myStubText;

  public GoogleServicesPanel() {
    myStubText.setText("Stub content to be replaced");
    add(myRoot);
  }
}
