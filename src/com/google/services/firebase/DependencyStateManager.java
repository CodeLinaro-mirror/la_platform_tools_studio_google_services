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

import com.android.tools.idea.structure.services.AssistActionStateManager;
import com.android.tools.idea.structure.services.DeveloperService;
import com.android.tools.idea.structure.services.view.StatefulButtonMessage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * State management for dependencies being added to the current module. Currently only supports dependencies being present or not. There are
 * no supported error conditions.
 */
public class DependencyStateManager implements AssistActionStateManager {

  @NotNull
  @Override
  public String getId() {
    return AddDependencyAction.ACTION_KEY;
  }

  @Override
  public void init(@NotNull DeveloperService service) {
    // no-op
  }

  @Override
  public boolean isCompletable(@NotNull DeveloperService service) {
    return !service.isInstalled();
  }

  @Nullable
  @Override
  public StatefulButtonMessage getStateDisplay(@NotNull DeveloperService service, @Nullable String successMessage) {
    // TODO: Fix the message to be the correct dependency name and format. Requires argument substitution.
    // TODO: Add the edit action when implemented. Note that we may need more configuration than just a string though.
    return new StatefulButtonMessage(successMessage, StatefulButtonMessage.ActionState.SUCCESS, null);
  }
}
