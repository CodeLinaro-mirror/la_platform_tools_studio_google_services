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
package com.google.services.creators;

import com.android.tools.idea.structure.services.DeveloperServiceCreator;
import com.android.tools.idea.structure.services.ServiceContext;
import com.android.tools.idea.ui.properties.core.ObservableBool;
import com.android.tools.idea.ui.properties.core.StringValueProperty;
import com.google.gct.login.GoogleLogin;
import com.google.gct.login.InvalidThreadTypeException;
import com.google.services.GoogleServiceLoginListener;
import org.jetbrains.annotations.NotNull;

import static com.android.tools.idea.ui.properties.expressions.bool.BooleanExpressions.not;

/**
 * Base class for any developer service creator that relies on some additional Google specific
 * values and actions (such as logging into Google and latest play repository version).
 */
public abstract class GoogleServiceCreator extends DeveloperServiceCreator {
  @Override
  protected final void initializeContext(@NotNull ServiceContext serviceContext) {
    String version = DeveloperServiceCreator.getHighestVersion("com.google.android.gms", "play-services");
    if (version == null) {
      version = "+";
    }
    serviceContext.putValue("google.play.version", new StringValueProperty(version));
    ObservableBool loggedIn = GoogleServiceLoginListener.getInstance().loggedIn();
    serviceContext.putValue("google.isLoggedIn", loggedIn);
    serviceContext.putValue("google.isLoggedOut", not(loggedIn));

    serviceContext.putAction("google.login", new Runnable() {
      @Override
      public void run() {
        try {
          GoogleLogin.promptToLogIn();
        }
        catch (InvalidThreadTypeException e) {
          // Never happens - we always call this on the dispatch thread
          throw new RuntimeException(e);
        }
      }
    });

    initializeAdditionalContext(serviceContext);
  }

  protected void initializeAdditionalContext(@NotNull ServiceContext serviceContext) {}
}
