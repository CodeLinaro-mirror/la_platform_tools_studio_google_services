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

import com.android.annotations.VisibleForTesting;
import com.google.gct.login.GoogleLogin;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBList;
import com.intellij.ui.components.JBRadioButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Swing User Interface that provides functionality to link or create an online Firebase project
 * to a local Android project.
 * TODO: TODO items below are resolved in other CLs already out for review.
 */
public class ConnectToOnlineProjectPanel extends JFrame {
  JBRadioButton myExistingProjectSelector;
  JButton myConnectProjectButton;
  JButton myCancelButton;
  JBRadioButton myCreateNewProjectSelector;
  JButton myMoreInfoButton;
  JButton mySignOutButton;
  JPanel myMainPanel;
  JBLabel mySignedInTextPane;
  JBList myExistingProjectSelectList;
  JBList myCreateProjectName;
  GoogleLogin myGoogleLogin;
  //TODO: WhatsFirebaseInfoWindow myWhatsFirebaseInfoWindow;

  /**
   * Reusing this ensures users are only bothered with a single window/dialog.
   */
  //TODO: SimpleWarningWindow mySimpleWarningWindow = new SimpleWarningWindow();
  public ConnectToOnlineProjectPanel() throws IllegalStateException {
    this(GoogleLogin.getInstance());

    Cursor handCursor = Cursor.getPredefinedCursor(Cursor.HAND_CURSOR);
    // These next fields aren't available in IntelliJ form designer at time of development.
    myMoreInfoButton.setBorder(null); // Disables the outline of the button.
    myMoreInfoButton.setCursor(handCursor);

    // These next fields aren't available in IntelliJ form designer at time of development.
    mySignOutButton.setBorder(null); // Disables the outline of the button.
    mySignOutButton.setCursor(handCursor);

  }

  @VisibleForTesting
  ConnectToOnlineProjectPanel(GoogleLogin googleLogin) throws IllegalStateException {
    super();
    myGoogleLogin = googleLogin;

    boolean isUserSelected = googleLogin.isConnected();
    if (isUserSelected) {

      String displayText = FirebaseBundle.message("SignedInAsUserNameHtml", googleLogin.getEmail());
      mySignedInTextPane.setText(displayText);
    }
    else {
      throw new IllegalStateException("At least one Google Account must be signed in prior to " +
                                      "using this window");
    }

    initializeActionButtons();
    initializeRadioButtonActionListeners();

    // Create New Project is the default mode.
    enableCreateProjectMode();

    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    setName(FirebaseBundle.message("PanelTitle"));
    setContentPane(myMainPanel);
    pack();
  }

  /**
   * Radio button listeners to switch the window between "Create New" and "Modify Existing"
   * project modes.
   */
  private void initializeRadioButtonActionListeners() {
    myExistingProjectSelector.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        enableConnectExitingMode();
      }
    });
    myCreateNewProjectSelector.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        enableCreateProjectMode();
      }
    });
  }

  private void enableCreateProjectMode() {
    myCreateProjectName.setEnabled(true);
    myExistingProjectSelectList.setEnabled(false);
  }

  private void enableConnectExitingMode() {
    myCreateProjectName.setEnabled(false);
    myExistingProjectSelectList.setEnabled(true);
  }

  /**
   * Register all button listeners for this form.
   */
  private void initializeActionButtons() {
    mySignOutButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        myGoogleLogin.logOut(true);
      }
    });
    myMoreInfoButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
          /* TODO: if (myWhatsFirebaseInfoWindow == null) {
            myWhatsFirebaseInfoWindow = new WhatsFirebaseInfoWindow();
          }
          // Make it disappear if it was previously displayed.
          myWhatsFirebaseInfoWindow.setVisible(false);
          myWhatsFirebaseInfoWindow.setVisible(true); */
      }
    });
    myConnectProjectButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        //TODO: mySimpleWarningWindow.displayMessage("Connecting not yet supported.");
      }
    });
    myCancelButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        ConnectToOnlineProjectPanel.this.dispose();
      }
    });
  }

  /**
   * Method called by the code injected into this class by the .form file. This method allows
   * for Swing component initialization when the IntelliJ form designer doesn't provider setters
   * for fields. Only use this method to initialize fields set to "customCreate" in the .form file.
   */
  private void createUIComponents() {
    // Leaving this method empty because sometimes IntelliJ won't recreate it when it's needed if
    // it was created for a form before.
  }

  private void displayMessage(String message) {
    //TODO: mySimpleWarningWindow.displayMessage(message);
  }
}
