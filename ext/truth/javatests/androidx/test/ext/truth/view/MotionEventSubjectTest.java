/*
 * Copyright (C) 2026 The Android Open Source Project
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
package androidx.test.ext.truth.view;

import static androidx.test.ext.truth.view.MotionEventSubject.assertThat;

import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.MotionEvent.PointerCoords;
import android.view.MotionEvent.PointerProperties;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public final class MotionEventSubjectTest {

  @Test
  public void size() {
    MotionEvent event = twoPointerEvent(0.25f, 0.5f);
    try {
      assertThat(event).size().isEqualTo(0.25f);
    } finally {
      event.recycle();
    }
  }

  @Test
  public void size_pointerIndex() {
    MotionEvent event = twoPointerEvent(0.25f, 0.5f);
    try {
      assertThat(event).size(0).isEqualTo(0.25f);
      assertThat(event).size(1).isEqualTo(0.5f);
    } finally {
      event.recycle();
    }
  }

  /** Creates an event with two pointers that have the given sizes. */
  private static MotionEvent twoPointerEvent(float firstSize, float secondSize) {
    PointerProperties[] properties = {pointerProperties(0), pointerProperties(1)};
    PointerCoords[] coords = {pointerCoords(firstSize), pointerCoords(secondSize)};
    return MotionEvent.obtain(
        /* downTime= */ 0,
        /* eventTime= */ 0,
        MotionEvent.ACTION_MOVE,
        /* pointerCount= */ 2,
        properties,
        coords,
        /* metaState= */ 0,
        /* buttonState= */ 0,
        /* xPrecision= */ 1,
        /* yPrecision= */ 1,
        /* deviceId= */ 0,
        /* edgeFlags= */ 0,
        InputDevice.SOURCE_TOUCHSCREEN,
        /* flags= */ 0);
  }

  private static PointerProperties pointerProperties(int id) {
    PointerProperties properties = new PointerProperties();
    properties.id = id;
    properties.toolType = MotionEvent.TOOL_TYPE_FINGER;
    return properties;
  }

  private static PointerCoords pointerCoords(float size) {
    PointerCoords coords = new PointerCoords();
    coords.size = size;
    return coords;
  }
}
