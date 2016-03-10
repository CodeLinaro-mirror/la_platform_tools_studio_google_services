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

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.android.tools.idea.structure.services.datamodel.ActionData;
import com.android.tools.idea.structure.services.datamodel.FeatureData;
import com.android.tools.idea.structure.services.datamodel.StepData;
import com.android.tools.idea.structure.services.datamodel.StepElementData;
import com.android.tools.idea.structure.services.datamodel.StepElementType;
import com.android.tools.idea.structure.services.datamodel.TutorialBundleData;
import com.android.tools.idea.structure.services.datamodel.TutorialData;
import org.jetbrains.annotations.NotNull;

import javax.xml.bind.*;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElements;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Reader;
import java.util.List;

/**
 * JAXB enabled POJO representing a group of features specific to Firebase.
 * NOTE: The xml file will update independently of this class. Files should
 * indicate their min {@code TutorialBundle} version prior to overwriting the
 * previous version.
 *
 * Also, a set of related data is instead found in a shared xml file,
 * encapsulated in a {@code ServiceBundle}. This data is interleaved at a
 * higher level prior to render.
 */
@XmlRootElement(name = "tutorialBundle")
public class TutorialBundle implements TutorialBundleData {
  private static final int VERSION = 1;

  // @formatter:off
  @XmlAttribute(name="minPluginVersion")
  private Integer myMinPluginVersion;

  @XmlAttribute(name="name")
  private String myName;

  @XmlAttribute(name="id")
  private String myId;

  @XmlAttribute(name="contentRoot")
  private String myContentRoot;

  @XmlElement(name="welcome")
  private String myWelcome;

  @XmlElement(name="learnMoreLink")
  private String myLearnMoreLink;

  @XmlElements({
    @XmlElement(name = "feature", type = Feature.class)
  })
  private List<Feature> myFeatures = Lists.newArrayList();
  // @formatter:on

  public TutorialBundle() {
  }

  /**
   * Parse a bundle XML.
   */
  public static TutorialBundle parse(@NotNull Reader xmlReader) throws JAXBException {
    return unmarshal(xmlReader);
  }

  private static TutorialBundle unmarshal(@NotNull Reader xmlReader) throws JAXBException {
    Unmarshaller unmarshaller = JAXBContext.newInstance(TutorialBundle.class).createUnmarshaller();
    unmarshaller.setEventHandler(new ValidationEventHandler() {
      @Override
      public boolean handleEvent(ValidationEvent event) {
        throw new RuntimeException(event.getLinkedException());
      }
    });
    return (TutorialBundle)unmarshaller.unmarshal(xmlReader);
  }

  @Override
  public String getName() {
    return myName;
  }

  @Override
  public String getId() {
    return myId;
  }

  @Override
  public String getContentRoot() {
    return myContentRoot;
  }

  @Override
  public List<Feature> getFeatures() {
    return ImmutableList.copyOf(myFeatures);
  }

  @Override
  public Integer getMinPluginVersion() {
    return myMinPluginVersion;
  }

  @Override
  public String getWelcome() {
    return myWelcome;
  }

  @Override
  public String getLearnMoreLink() {
    return myLearnMoreLink;
  }

  @Override
  public String toString() {
    return "TutorialBundle{" +
           "myName='" + myName + "'" +
           ", myFeatures=" + myFeatures +
           '}';
  }

  /**
   * Individual feature configuration declaration that represents a single
   * feature that will be created within a {@code TutorialBundle}.
   */
  @SuppressWarnings({"NullableProblems"})
  public static final class Feature implements FeatureData {

    // @formatter:off
    // TODO: Make this be an internal only designation and get the display
    // name from the child service.xml.
    @XmlAttribute(name="name")
    @NotNull
    @SuppressWarnings("unused")
    private String myName;

    @XmlAttribute(name="resourceRoot")
    @NotNull
    @SuppressWarnings("unused")
    private String myResourceRoot;

    @XmlElements({
      @XmlElement(name = "resource", type = String.class)
    })
    private List<String> myResources = Lists.newArrayList();

    // TODO: Remove this and get the value from the child service.xml.
    @XmlElement(name="description")
    private String myDescription;

    @XmlElements({
      @XmlElement(name = "tutorial", type = Tutorial.class)
    })
    private List<Tutorial> myTutorials = Lists.newArrayList();
    // @formatter:on

    @Override
    public List<String> getResources() {
      return ImmutableList.copyOf(myResources);
    }

    @Override
    public String getResourceRoot() {
      return myResourceRoot;
    }

    @Override
    @NotNull
    public String getName() {
      return myName;
    }

    @Override
    public String getDescription() {
      return myDescription;
    }

    @Override
    public List<Tutorial> getTutorials() {
      return ImmutableList.copyOf(myTutorials);
    }

    @Override
    public String toString() {
      return "Feature{" +
             "myName='" + myName + "'" +
             ", myResourceRoot='" + myResourceRoot + "'" +
             ", myResources=" + myResources +
             '}';
    }
  }

  public static final class Tutorial implements TutorialData {
    // @formatter:off
    // NOTE: Intended both as a title of the tutorial view as well as the label
    // to navigate to the view.
    @XmlAttribute(name="label")
    private String myLabel;

    @XmlElement(name="description")
    private String myDescription;

    @XmlAttribute(name="remoteLink")
    private String myRemoteLink;

    @XmlAttribute(name="remoteLinkLabel")
    private String myRemoteLinkLabel;

    // Used for retrieval of view programatically. Navigating from one tutorial
    // to another will need to leverage this value.
    @XmlAttribute(name="key")
    private String myKey;

    @XmlElements({
      @XmlElement(name = "step", type = Step.class)
    })
    private List<Step> mySteps = Lists.newArrayList();
    // @formatter:on

    @Override
    public String getLabel() {
      return myLabel;
    }

    @Override
    public String getDescription() {
      return myDescription;
    }

    @Override
    public String getRemoteLink() {
      return myRemoteLink;
    }

    @Override
    public String getRemoteLinkLabel() {
      return myRemoteLinkLabel;
    }

    @Override
    public String getKey() {
      return myKey;
    }

    @Override
    public List<Step> getSteps() {
      return ImmutableList.copyOf(mySteps);
    }

    @Override
    public String toString() {
      return "Tutorial{" +
             "myLabel='" + myLabel + "'" +
             ", myKey='" + myKey + "'" +
             ", myDescription='" + myDescription + "'" +
             '}';
    }
  }

  public static final class Step implements StepData {
    // @formatter:off
    @XmlElements({
      @XmlElement(name = "stepElement", type = StepElement.class)
    })
    private List<StepElement> myStepElements = Lists.newArrayList();

    @XmlAttribute(name="label")
    private String myLabel;
    // @formatter:on

    @Override
    public List<StepElement> getStepElements() {
      return ImmutableList.copyOf(myStepElements);
    }

    @Override
    public String getLabel() {
      return myLabel;
    }

    @Override
    public String toString() {
      return "Step{" +
             "myLabel='" + myLabel + "'" +
             '}';
    }
  }

  /**
   * Wrapper class for all ordered elements living inside of a step. This is
   * less than ideal,  an ideal solution would be some way of binding to
   * a heterogeneous ordered collection, but this doesn't appear to be possible
   * at this time.
   *
   * TODO: Determine if there's a way to enforce one and only one child
   * element.
   */
  public static final class StepElement implements StepElementData {
    private StepElementType myType;

    // @formatter:off
    @XmlElement(name="code")
    private String myCode;

    @XmlElement(name="section")
    private String mySection;

    @XmlElement(name="action", type = Action.class)
    private Action myAction;
    // @formatter:on

    @Override
    public StepElementType getType() {
      if (myType != null) {
        return myType;
      }

      // Infer type by what sub element is present.
      if (myAction != null) {
        myType = StepElementType.ACTION;
      }
      else if (mySection != null) {
        myType = StepElementType.SECTION;
      }
      else if (myCode != null) {
        myType = StepElementType.CODE;
      }
      if (myType == null) {
        throw new RuntimeException("Unsupported StepElement.");
      }
      return myType;
    }

    @Override
    public String getCode() {
      return myCode;
    }

    @Override
    public String getSection() {
      return mySection;
    }

    @Override
    public Action getAction() {
      return myAction;
    }

    @Override
    public String toString() {
      return "StepElement{" +
             "myType='" + getType() + "'" +
             '}';
    }
  }

  // TODO: Verify necessary properties to support wiring.
  public static final class Action implements ActionData {
    @XmlAttribute(name = "label") private String myLabel;

    @XmlAttribute(name = "key") private String myKey;

    @XmlAttribute(name = "actionArgument") private String myActionArgument;

    @XmlAttribute(name = "successMessage") private String mySuccessMessage;

    @XmlAttribute(name = "editAction") private String myEditAction;

    @Override
    public String getLabel() {
      return myLabel;
    }

    @Override
    public String getKey() {
      return myKey;
    }

    @Override
    public String getActionArgument() {
      return myActionArgument;
    }

    @Override
    public String getSuccessMessage() {
      return mySuccessMessage;
    }

    @Override
    public String getEditAction() {
      return myEditAction;
    }

    @Override
    public String toString() {
      return "Action{" +
             "myLabel='" + myLabel + "'" +
             ", myKey='" + myKey + "'" +
             ", myActionArgument='" + myActionArgument + "'" +
             ", mySuccessMessage='" + mySuccessMessage + "'" +
             ", myEditAction='" + myEditAction + "'" +
             '}';
    }
  }
}
