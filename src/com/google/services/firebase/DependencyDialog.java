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

import com.android.tools.idea.structure.services.DeveloperServiceMetadata;
import com.android.utils.HtmlBuilder;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import com.intellij.ui.components.JBLabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog and confirmation flow for the addition of dependencies.
 */
public class DependencyDialog extends DialogWrapper {

  private ProjectChangesPanel myContentPanel;

  DependencyDialog(@NotNull Project project, @NotNull DeveloperServiceMetadata metadata) {
    super(project, false);
    myContentPanel = new ProjectChangesPanel(metadata);
    init();
    setTitle("Add " + metadata.getName());
  }

  @Nullable
  @Override
  protected JComponent createCenterPanel() {
    return myContentPanel;
  }

  public static class ProjectChangesPanel extends JPanel {
    private JPanel myRootPanel;
    private JEditorPane myDetailsPane;
    private JBLabel mySummaryLabel;

    public ProjectChangesPanel(@NotNull DeveloperServiceMetadata metadata) {
      super(new BorderLayout());
      final String serviceName = metadata.getName();

      mySummaryLabel.setText("Adding " + serviceName + " will make the following changes to your project.");

      // TODO: Break out dialog contents to separate builder
      // Changes to build.gradle
      HtmlBuilder builder = new HtmlBuilder();
      builder.openHtmlBody();
      builder.addBold("build.gradle");
      builder.add(" will include these new dependencies:");
      builder.newline();

      builder.beginDiv("font-family:monospace;");  // Begin font-family:monospace;
      for (String dependency : metadata.getDependencies()) {
        builder.add("compile ");
        builder.beginSpan("color:green;font-weight:bold;");
        builder.add(dependency);
        builder.endSpan();
        builder.endDiv();  // End color:green;font-weight:bold;display:inline;
      }
      builder.endDiv();  // End font-family:monospace;
      builder.addHtml("<hr>");  // Horizontal line between sections.

      // Configuration file.
      builder.addBold("firebase-project.json");
      builder.add(" will be added to the project root directory");
      builder.addHtml("<hr>");  // Horizontal line between sections.
      builder.closeHtmlBody();

      //System.out.println(builder.getHtml());
      myDetailsPane.setText(builder.getHtml());
      add(myRootPanel);
    }
  }
}
