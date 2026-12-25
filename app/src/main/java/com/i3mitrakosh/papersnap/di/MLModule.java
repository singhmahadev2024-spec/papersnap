/*
 * Copyright 2026 Christian Kierdorf
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
package com.i3mitrakosh.papersnap.di;

// Modified 2026 by i3 mitrakosh: renamed from MakeACopy to PaperSnap.

import android.content.Context;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import com.i3mitrakosh.papersnap.ml.corners.DocQuadDetector;
import com.i3mitrakosh.papersnap.ml.docquad.DocQuadRunner;
import javax.inject.Singleton;

/** Hilt module that provides ML-related dependencies as singletons. */
@Module
@InstallIn(SingletonComponent.class)
public class MLModule {

  @Provides
  @Singleton
  DocQuadRunner provideDocQuadRunner(@ApplicationContext Context context) {
    try {
      return DocQuadRunner.getInstance(context, DocQuadDetector.DEFAULT_MODEL_ASSET_PATH);
    } catch (Exception e) {
      throw new RuntimeException("DocQuad model load failed", e);
    }
  }
}
