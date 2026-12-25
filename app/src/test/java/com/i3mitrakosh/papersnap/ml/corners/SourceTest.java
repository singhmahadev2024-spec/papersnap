package com.i3mitrakosh.papersnap.ml.corners;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import static org.junit.Assert.*;

import org.junit.Test;

/** Unit tests for the {@link Source} enum. */
public class SourceTest {

  @Test
  public void allValues_present() {
    Source[] values = Source.values();
    assertEquals(1, values.length);
    assertEquals(Source.DOCQUAD, Source.valueOf("DOCQUAD"));
  }

  @Test
  public void values_order() {
    Source[] values = Source.values();
    assertEquals(Source.DOCQUAD, values[0]);
  }

  @Test(expected = IllegalArgumentException.class)
  public void valueOf_invalid_throws() {
    Source.valueOf("INVALID");
  }
}
