package com.i3mitrakosh.papersnap.a11y.util;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import android.content.Context;

public final class TestPrefs {
  private TestPrefs() {}

  public static void setAccessibilityMode(Context ctx, boolean enabled) {
    android.content.SharedPreferences prefs =
        ctx.getSharedPreferences("export_options", Context.MODE_PRIVATE);
    prefs
        .edit()
        .putBoolean(
            com.i3mitrakosh.papersnap.ui.options.OptionsDialogFragment.BUNDLE_ACCESSIBILITY_MODE,
            enabled)
        .apply();
  }

  public static void setAnalysisEnabled(Context ctx, boolean enabled) {
    android.content.SharedPreferences prefs =
        ctx.getSharedPreferences("export_options", Context.MODE_PRIVATE);
    prefs.edit().putBoolean("analysis_enabled", enabled).apply();
  }
}
