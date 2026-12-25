package com.i3mitrakosh.papersnap.utils.export;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tests where the PDF text layer puts its baseline inside an OCR box. */
public class PdfTextLayerBaselineTest {

  @Test
  public void baselineSitsInsideTheBoxAboveItsBottom() {
    float top = 200f;
    float bottom = 240f;
    float baseline = PdfTextLayer.baselineInBox(bottom, bottom - top);
    assertEquals(232f, baseline, 1e-4f);
    // Image Y grows downward: inside the box means between top and bottom, never below it.
    assertTrue(baseline > top);
    assertTrue(baseline < bottom);
  }
}
