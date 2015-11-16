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
import com.android.tools.idea.structure.services.DeveloperServiceCreators;
import com.android.tools.idea.structure.services.ServiceBundle;
import com.intellij.util.ArrayUtil;
import org.jetbrains.annotations.NotNull;

import javax.xml.bind.JAXBException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Generic {@code DeveloperServiceCreators} that populates based on an XML resource. To use this class extend it and implement
 * {@code getResourceConfigFileName()}.
 */
public abstract class FileServiceCreators implements DeveloperServiceCreators {

  /**
   * XML file resource name that will be used to configure the creators returned from this class.
   */
  protected abstract String getResourceConfigFileName();

  @Override
  @NotNull
  public final Collection<? extends DeveloperServiceCreator> getCreators() {
    try {
      return loadCreators();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Read list of {@code GoogleServiceCreators} from {@code getResourceConfigFileName()}.
   */
  private Collection<DeveloperServiceCreator> loadCreators() throws FileNotFoundException {
    String fileName = getResourceConfigFileName();

    URL resource = getClass().getResource(fileName);
    if (resource == null) {
      throw new FileNotFoundException(String.format("Could not find service file %1$s", fileName));
    }

    InputStream inputStream = null;
    InputStreamReader inputStreamReader = null;
    try {
      inputStream = resource.openStream();
      inputStreamReader = new InputStreamReader(inputStream);
      ServiceBundle servicebundle = ServiceBundle.parse(inputStreamReader);
      return generateCreators(servicebundle);
    }
    catch (IOException e) {
      throw new RuntimeException("Unable to parse " + fileName + " to read services configuration.", e);
    }
    catch (JAXBException e) {
      throw new RuntimeException(e);
    }
    finally {
      try { if (inputStreamReader != null) inputStreamReader.close(); } catch (Exception ignored) {}
      try { if (inputStream != null) inputStream.close(); } catch (Exception ignored) {}
    }
  }

  private static List<DeveloperServiceCreator> generateCreators(@NotNull ServiceBundle serviceBundle) {
    ArrayList<DeveloperServiceCreator> creators = new ArrayList<DeveloperServiceCreator>();
    for (ServiceBundle.Service service : serviceBundle.getServices()) {
      creators.add(createAnonStaticClass(service.getResourceRoot(), service.getResources()));
    }
    return creators;
  }

  /**
   * This approach is required because {@code DeveloperServiceCreators} abstract class has a constructor that sets final member variables
   * based on abstract getter methods. A subclasses' constructor therefore can't initialize member variables for the implemented abstract
   * methods to use, therefore an anonymouse class was needed for now.
   *
   * TODO: Refactor the DeveloperServiceCreator class to make this unnecessary.
   */
  private static DeveloperServiceCreator createAnonStaticClass(final String resourceRoot,
                                                               final List<String> resources) {
    // Ensure only one copy of array is created despite multiple calls to getResources().
    final String[] resourceArray = ArrayUtil.toStringArray(resources);
    return new GoogleServiceCreator() {
      @NotNull
      @Override
      protected String getResourceRoot() {
        return resourceRoot;
      }
      @NotNull
      @Override
      protected String[] getResources() {
        return resourceArray;
      }
    };
  }
}
