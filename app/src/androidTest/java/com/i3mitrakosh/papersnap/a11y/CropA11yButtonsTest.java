package com.i3mitrakosh.papersnap.a11y;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import androidx.lifecycle.Lifecycle;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.i3mitrakosh.papersnap.R;
import com.i3mitrakosh.papersnap.testutil.HiltFragmentScenario;
import com.i3mitrakosh.papersnap.testutil.ViewAssertionsEx;
import com.i3mitrakosh.papersnap.ui.crop.CropFragment;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class CropA11yButtonsTest {

  @Test
  public void rotate_buttons_haveContentDescription_andMinTouchTarget() {
    HiltFragmentScenario.launchInHiltContainer(
        CropFragment.class, null, R.style.Theme_PaperSnap, Lifecycle.State.RESUMED);

    int[] ids = new int[] {R.id.button_rotate_left, R.id.button_rotate_right};
    for (int id : ids) {
      Espresso.onView(ViewMatchers.withId(id))
          .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
          .check(ViewAssertionsEx.minTouchTargetAndContentDescription(48));
    }
  }
}
