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
import com.android.tools.idea.structure.services.view.UIUtils;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog and confirmation flow for the addition of dependencies.
 *
 * TODO: Add a checkbox about removing the confirmation step in the future (requires storing a local flag)
 */
public class DependencyDialog extends DialogWrapper {

  private ProjectChangesPanel myContentPanel;

  DependencyDialog(@NotNull Project project, @NotNull DeveloperServiceMetadata metadata) {
    super(project, false);
    myContentPanel = new ProjectChangesPanel(metadata);
    init();
    setTitle("Add " + metadata.getName());
    Action okAction = getOKAction();
    okAction.putValue(Action.NAME, "Accept Changes");
  }

  @Nullable
  @Override
  protected JComponent createCenterPanel() {
    return myContentPanel;
  }

  public static class ProjectChangesPanel extends JPanel {

    public ProjectChangesPanel(@NotNull DeveloperServiceMetadata metadata) {
      super(new BorderLayout());
      final String serviceName = metadata.getName();

      JLabel summary = new JLabel();
      summary.setOpaque(false);
      summary.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
      summary.setText("Adding " + serviceName + " will make the following changes to your project.");
      add(summary, BorderLayout.NORTH);

      StringBuilder detailsBuilder = new StringBuilder();
      // TODO: Make the project level dependencies and the plugin name pull from metatadata.
      detailsBuilder.append("<html><head><style>.dependency { color: green; font-weight: bold; font-family: monospace; }\n")
        .append("body {padding: 10px}</style></head>")
        .append("<body><pre><b>build.gradle (project-level)</b>\n\n")
        .append("    Add Firebase Gradle buildscript dependency\n")
        .append("        classpath <font class=\"dependency\">'com.google.firebase:firebase-gradle-plugin:2.0.0'</font>\n")
        .append("</pre><div style=\"height: 1px; font-size: 0; background: #cccccc;\"></div><pre>")
        .append("\n\n<b>app/build.gradle</b>\n\n")
        .append("    Add Firebase plugin for Gradle\n")
        .append("        apply plugin: <font class=\"dependency\">'com.google.firebase'</font>\n\n")
        .append("    <b>build.gradle</b> will include these new dependencies:\n");
      for (String dependency : metadata.getDependencies()) {
        detailsBuilder.append("        compile <font class=\"dependency\">'" + dependency + "'</font>");
      }
      detailsBuilder.append("</pre></body></html>");

      JTextPane details = new JTextPane();
      details.setBackground(UIUtils.getBackgroundColor());
      details.setMargin(new Insets(10, 10, 10, 10));
      details.setEditable(false);
      details.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, UIUtils.getSeparatorColor()));
      details.setContentType("text/html");
      details.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true);
      details.setText(detailsBuilder.toString());
      add(details, BorderLayout.CENTER);
    }
  }
}
