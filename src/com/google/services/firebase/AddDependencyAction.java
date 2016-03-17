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

import com.android.tools.idea.structure.services.AssistActionHandler;
import com.android.tools.idea.structure.services.DeveloperService;
import com.intellij.openapi.diagnostic.Logger;
import org.jetbrains.annotations.NotNull;

/**
 * Adds the dependencies associated with the given module.
 */
public class AddDependencyAction implements AssistActionHandler {

  protected static final String ACTION_KEY = "firebase.add_dependencies";

  private static Logger getLog() {
    return Logger.getInstance(AssistActionHandler.class);
  }

  @NotNull
  @Override
  public String getId() {
    return ACTION_KEY;
  }

  @Override
  public void handleAction(@NotNull String actionArgument, @NotNull DeveloperService service) {

    DependencyDialog dependencyDialog = new DependencyDialog(service.getModule().getProject(), service.getMetadata());
    dependencyDialog.pack();
    if (!dependencyDialog.showAndGet()) {
      return;
    }
    // TODO: Add the apply plugin note (can be static for now as it will be the same for all)
    // TODO: Determine how we're going to add the core dependency (may already be done even if part of the dependencies are missing)
    // TODO: Add the project level dependency info (can be static since won't change, but we want to know if done...)
    service.install();
    if (!service.isInstalled()) {
      // TODO: Use notification bubbles.
      // TODO: Error will allow users to file bug reports, appropriate given that this represents a system error?
      getLog().error("Attempted to add dependencies and no errors occurred but dependencies were not found.");
    }
  }
}
