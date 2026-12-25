/*
 * Copyright 2026 Christian Kierdorf
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
package com.i3mitrakosh.papersnap.data.library;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

/** Projection returned by local OCR full-text search queries. */
public class ScanSearchResult {
  public String scanId;
  public String title;
  public long createdAt;
  public String coverPath;
  public int pageIndex;
  public String snippet;
  public double rank;
}
