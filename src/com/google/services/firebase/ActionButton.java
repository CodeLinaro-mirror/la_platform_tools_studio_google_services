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

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.event.ActionListener;

/**
 * Generic button used for handling arbitrary actions. No display properties should be overridden here as this class purely addresses
 * logical handling and is not opinionated about display. Action buttons may have a variety of visual styles which will either be added
 * inline where used or by subclassing this class.
 */
public class ActionButton extends JButton {
  private String myActionPerformed;
  private String myActionArgument;

  public ActionButton(@NotNull String label, @NotNull String actionPerformed, @NotNull ActionListener listener) {
    this(label, actionPerformed, null, listener);
  }

  /**
   * @param label           Button label.
   * @param actionPerformed Key of the type of action to complete. Used generically for event dispatching.
   * @param actionArgument  Optional secondary key for the action performed (such as which dependency to add).
   * @param listener        The common listener used across all action buttons.
   */
  public ActionButton(@NotNull String label,
                      @NotNull String actionPerformed,
                      @Nullable String actionArgument,
                      @NotNull ActionListener listener) {
    super(label);

    myActionPerformed = actionPerformed;
    myActionArgument = actionArgument;
    addActionListener(listener);
  }

  public String getActionPerformed() {
    return myActionPerformed;
  }

  public String getActionArgument() {
    return myActionArgument;
  }
}
