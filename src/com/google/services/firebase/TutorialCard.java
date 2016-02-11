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

import com.intellij.ui.BrowserHyperlinkListener;
import com.intellij.ui.components.JBScrollPane;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.IOException;

/**
 * Generic view for tutorial content. Represents a single view in a collection
 * of tutorials. Content is rendered via XML configured content and couples to
 * {@code TutorialChooser} where each card appears as a line item below their
 * related service.
 *
 * TODO: Attempt to migrate render logic to a form.
 */
public class TutorialCard extends CardViewPanel {

  TutorialCard(ActionListener listener, TutorialBundle.Tutorial tutorial) {
    super(listener);

    // TODO: Migrate this somewhere central.
    String font = getFont().getFamily();

    JTextPane description = new JTextPane();
    description.setOpaque(false);
    description.setContentType("text/html");
    description.setEditable(false);
    description.setMargin(new Insets(0, 0, 0, 0));
    description.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true);
    HTMLDocument doc = (HTMLDocument)description.getDocument();
    HTMLEditorKit editorKit = (HTMLEditorKit)description.getEditorKit();
    // TODO: Migrate common markup and css to a constant somewhere central.
    String text = "<html><head><style>.description { margin: 10px;}\nbody { font-family: " +
                  font +
                  "; margin: 0px;}</head><body><p class=\"description\">" +
                  tutorial.getDescription() +
                  "<br><br><a href=\"" +
                  tutorial.getRemoteLink() +
                  "\" target=\"_blank\">" +
                  tutorial.getRemoteLinkLabel() +
                  "</a></p></body></html>";
    try {
      editorKit.insertHTML(doc, doc.getLength(), text, 0, 0, null);
    }
    catch (BadLocationException e) {
      e.printStackTrace();
    }
    catch (IOException e) {
      e.printStackTrace();
    }
    // Enable links opening in the default browser.
    description.addHyperlinkListener(BrowserHyperlinkListener.INSTANCE);
    add(description, BorderLayout.NORTH);

    JPanel stepContainer = new JPanel();
    stepContainer.setLayout(new GridBagLayout());
    stepContainer.setOpaque(false);

    stepContainer.setAlignmentX(LEFT_ALIGNMENT);
    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 0;
    c.gridy = 0;
    c.weightx = 1;
    c.fill = GridBagConstraints.HORIZONTAL;
    c.anchor = GridBagConstraints.NORTHWEST;
    c.insets = new Insets(0, 0, 5, 0);

    // Add each of the tutorial steps in order.
    int numericLabel = 1;
    for (TutorialBundle.Step step : tutorial.getSteps()) {
      TutorialStep stepDisplay = new TutorialStep(step, numericLabel);
      stepContainer.add(stepDisplay, c);
      c.gridy++;
      numericLabel++;
    }
    // TODO: Common glue treatment for GridBagLayout, move to a helper.
    GridBagConstraints glueConstraints = new GridBagConstraints();
    glueConstraints.gridx = 0;
    glueConstraints.gridy = c.gridy;
    glueConstraints.gridwidth = 1;
    glueConstraints.gridheight = 1;
    glueConstraints.weightx = 0;
    glueConstraints.weighty = 1;
    glueConstraints.anchor = GridBagConstraints.NORTH;
    glueConstraints.fill = GridBagConstraints.BOTH;
    glueConstraints.insets = new Insets(0, 0, 0, 0);
    glueConstraints.ipadx = 0;
    glueConstraints.ipady = 0;
    stepContainer.add(Box.createVerticalGlue(), glueConstraints);

    JBScrollPane contentsScroller = new JBScrollPane();
    contentsScroller.setViewportView(stepContainer);
    contentsScroller.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIUtils.getSeparatorColor()));
    contentsScroller.setViewportBorder(BorderFactory.createEmptyBorder());
    contentsScroller.setOpaque(false);
    contentsScroller.getViewport().setOpaque(false);
    contentsScroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    add(contentsScroller, BorderLayout.CENTER);

    // TODO: Remove this in favor of the header having a back navigation.
    TutorialButton backButton = new TutorialButton("back", "chooser", myListener);
    add(backButton, BorderLayout.SOUTH);
  }
}
