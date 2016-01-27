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
import javax.swing.border.AbstractBorder;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Renders a single step inside of a tutorial.
 *
 * TODO: Move render properties to a form.
 */
public class TutorialStep extends JPanel {
  private static final Logger logger = Logger.getLogger(TutorialStep.class.getName());

  private final int myIndex;
  private final TutorialBundle.Step myStep;
  private final JPanel myContents;

  TutorialStep(TutorialBundle.Step step, int index) {
    myIndex = index;
    myStep = step;
    myContents = new JPanel();
    setOpaque(false);

    setLayout(new GridBagLayout());

    initStepNumber();
    initLabel();

    for (TutorialBundle.StepElement element : step.getStepElements()) {
      // element is a wrapping node to preserve order in a heterogenous list,
      // hence switching over type.
      switch (element.getType()) {
        case SECTION:
          JTextPane section = new JTextPane();
          section.setEditable(false);
          section.setOpaque(false);
          section.setBorder(BorderFactory.createEmptyBorder());
          section.setContentType("text/html");
          section.setMargin(new Insets(0, 0, 0, 0));
          section.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true);
          HTMLDocument doc = (HTMLDocument)section.getDocument();
          HTMLEditorKit editorKit = (HTMLEditorKit)section.getEditorKit();
          String text = "<html><head><style>body { font-family: " + getFont().getFamily() + "; margin: 0px;}</head><body>" +
                        element.getSection() + "</body></html>";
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
          section.addHyperlinkListener(BrowserHyperlinkListener.INSTANCE);
          myContents.add(section);
          break;
        case ACTION:
          // TODO: Make the button actually do something based on action props.
          JButton actionButton = new JButton(element.getAction().getLabel());
          myContents.add(actionButton);
          break;
        case CODE:
          JTextPane code = new JTextPane();
          code.setEditable(false);
          code.setBackground(Color.WHITE);
          code.setPreferredSize(new Dimension(10000, 100));
          code.setText(element.getCode());
          code.setMargin(new Insets(5, 5, 5, 5));
          code.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 10));

          JBScrollPane codeScroller = new JBScrollPane(code);
          codeScroller.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, Color.lightGray));
          // TODO: Determine why the scroller is not expanding with the height
          // of the inner content.
          // Fix the height at 100px for now.
          codeScroller.setMinimumSize(new Dimension(1, 100));
          myContents.add(codeScroller);
          break;
        default:
          logger.log(Level.SEVERE, "Found a StepElement of unknown type. " + element.toString());
      }
      // Add 10px spacing between elements.
      myContents.add(Box.createRigidArea(new Dimension(0, 10)));
    }
    initStepContentsContainer();
  }

  /**
   * Create and add the step label.
   */
  private void initLabel() {
    JLabel label = new JLabel(myStep.getLabel());
    Font font = label.getFont();
    Font boldFont = new Font(font.getFontName(), Font.BOLD, font.getSize());
    label.setFont(boldFont);

    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 1;
    c.gridy = 0;
    c.weightx = 1;
    c.fill = GridBagConstraints.HORIZONTAL;
    c.anchor = GridBagConstraints.NORTHWEST;
    c.insets = new Insets(7, 0, 10, 5);

    add(label, c);
  }

  /**
   * Configure and add the container holding the set of step elements.
   */
  private void initStepContentsContainer() {
    myContents.setLayout(new BoxLayout(myContents, BoxLayout.Y_AXIS));
    myContents.setOpaque(false);
    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 1;
    c.gridy = 1;
    c.weightx = 1;
    c.fill = GridBagConstraints.HORIZONTAL;
    c.anchor = GridBagConstraints.NORTHWEST;
    c.insets = new Insets(0, 0, 0, 5);

    add(myContents, c);
  }

  /**
   * Create and add the step number indicator. Note that this is a custom
   * display that surrounds the number with a circle thus has some tricky
   * display characteristics. It's unclear if a form can be leveraged for this.
   */
  private void initStepNumber() {
    JTextPane stepNumber = new JTextPane();
    stepNumber.setEditable(false);
    stepNumber.setText(myIndex + "");
    Font font = stepNumber.getFont();
    Font boldFont = new Font(font.getFontName(), Font.BOLD, 11);
    stepNumber.setFont(boldFont);
    stepNumber.setOpaque(false);
    // TODO: Get correct color from UX.
    stepNumber.setBorder(new NumberBorder());
    Dimension size = new Dimension(20, 20);
    stepNumber.setSize(size);
    stepNumber.setPreferredSize(size);
    stepNumber.setMinimumSize(size);
    stepNumber.setMaximumSize(size);

    StyledDocument doc = stepNumber.getStyledDocument();
    SimpleAttributeSet center = new SimpleAttributeSet();
    StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
    doc.setParagraphAttributes(0, doc.getLength(), center, false);

    GridBagConstraints c = new GridBagConstraints();
    c.gridx = 0;
    c.gridy = 0;
    c.weightx = 0;
    c.fill = GridBagConstraints.NONE;
    c.anchor = GridBagConstraints.CENTER;
    c.insets = new Insets(5, 5, 5, 5);

    add(stepNumber, c);
  }

  /**
   * A custom border used to create a circle around a specificly sized step number.
   * TODO: Adjust values further to match specs.
   */
  class NumberBorder extends AbstractBorder {
    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
      Graphics2D g2 = (Graphics2D)g.create();
      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      int r = height - 1;
      RoundRectangle2D round = new RoundRectangle2D.Float(x, y, width - 1, height - 1, r, r);
      Container parent = c.getParent();
      if (parent != null) {
        g2.setColor(Color.WHITE);
        Area corner = new Area(new Rectangle2D.Float(x, y, width, height));
        corner.subtract(new Area(round));
        g2.fill(corner);
      }
      g2.setColor(new Color(182, 194, 225));
      g2.draw(round);
      g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
      return new Insets(2, 2, 2, 2);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
      insets.left = insets.right = 2;
      insets.top = insets.bottom = 2;
      return insets;
    }
  }
}
