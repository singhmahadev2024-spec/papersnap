package com.i3mitrakosh.papersnap.utils;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import com.i3mitrakosh.papersnap.utils.export.PdfCreator;
import com.i3mitrakosh.papersnap.utils.export.PdfCreator.PdfImageOutput;
import com.i3mitrakosh.papersnap.utils.image.DocumentCleanupMode;
import com.i3mitrakosh.papersnap.utils.image.DocumentCleanupOptions;
import org.junit.Test;

/** Unit tests for how {@link PdfCreator} picks the image output and cleanup options. */
public class PdfCreatorTest {

  @Test
  public void pdfOutputKeepsColorWhenNoOutputFilterIsRequested() {
    assertEquals(PdfImageOutput.COLOR, PdfCreator.resolvePdfImageOutput(false, false));
  }

  @Test
  public void pdfOutputAppliesGrayscaleAfterCleanupWhenRequested() {
    assertEquals(PdfImageOutput.GRAYSCALE, PdfCreator.resolvePdfImageOutput(true, false));
  }

  @Test
  public void pdfOutputAppliesBlackWhiteAfterCleanupWhenRequested() {
    assertEquals(PdfImageOutput.BLACK_WHITE, PdfCreator.resolvePdfImageOutput(false, true));
  }

  @Test
  public void pdfOutputBlackWhiteDominatesGrayscaleForNormalizedCleanTextAndBwCombinations() {
    assertEquals(PdfImageOutput.BLACK_WHITE, PdfCreator.resolvePdfImageOutput(true, true));
  }

  @Test
  public void pdfBlackWhiteOutputUsesNonColorCleanupOptionsForAllCleanupModes() {
    for (DocumentCleanupMode mode : DocumentCleanupMode.values()) {
      DocumentCleanupOptions options =
          PdfCreator.buildCleanupOptions(mode, PdfImageOutput.BLACK_WHITE);

      assertEquals(mode, options.mode);
      assertFalse(options.preserveColor);
    }
  }
}
