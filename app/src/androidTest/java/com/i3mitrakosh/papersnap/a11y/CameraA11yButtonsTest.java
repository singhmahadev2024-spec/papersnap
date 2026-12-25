package com.i3mitrakosh.papersnap.a11y;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import android.Manifest;
import androidx.lifecycle.Lifecycle;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.rule.GrantPermissionRule;
import com.i3mitrakosh.papersnap.R;
import com.i3mitrakosh.papersnap.testutil.HiltFragmentScenario;
import com.i3mitrakosh.papersnap.testutil.ViewAssertionsEx;
import com.i3mitrakosh.papersnap.ui.camera.CameraFragment;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class CameraA11yButtonsTest {

  @Rule public GrantPermissionRule camPerm = GrantPermissionRule.grant(Manifest.permission.CAMERA);

  @Test
  public void options_button_hasContentDescription_andMinTouchTarget() {
    HiltFragmentScenario.launchInHiltContainer(
        CameraFragment.class, null, R.style.Theme_PaperSnap, Lifecycle.State.RESUMED);

    Espresso.onView(ViewMatchers.withId(R.id.button_camera_options))
        .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
        .check(ViewAssertionsEx.minTouchTargetAndContentDescription(48));
  }
}
