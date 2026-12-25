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
import com.i3mitrakosh.papersnap.data.library.AppDatabase;
import com.i3mitrakosh.papersnap.data.library.CollectionsDao;
import com.i3mitrakosh.papersnap.data.library.CollectionsRepository;
import com.i3mitrakosh.papersnap.data.library.DefaultCollectionsRepository;
import com.i3mitrakosh.papersnap.data.library.DefaultScansRepository;
import com.i3mitrakosh.papersnap.data.library.OcrSearchIndexer;
import com.i3mitrakosh.papersnap.data.library.ScanCollectionJoinDao;
import com.i3mitrakosh.papersnap.data.library.ScanPageTextDao;
import com.i3mitrakosh.papersnap.data.library.ScansDao;
import com.i3mitrakosh.papersnap.data.library.ScansRepository;
import javax.inject.Singleton;

/** Hilt module that provides database-related dependencies as singletons. */
@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {

  @Provides
  @Singleton
  AppDatabase provideAppDatabase(@ApplicationContext Context context) {
    return AppDatabase.getInstance(context);
  }

  @Provides
  ScansDao provideScansDao(AppDatabase db) {
    return db.scansDao();
  }

  @Provides
  CollectionsDao provideCollectionsDao(AppDatabase db) {
    return db.collectionsDao();
  }

  @Provides
  ScanCollectionJoinDao provideScanCollectionJoinDao(AppDatabase db) {
    return db.scanCollectionJoinDao();
  }

  @Provides
  ScanPageTextDao provideScanPageTextDao(AppDatabase db) {
    return db.scanPageTextDao();
  }

  @Provides
  @Singleton
  ScansRepository provideScansRepository(
      ScansDao scansDao,
      ScanCollectionJoinDao joinDao,
      ScanPageTextDao scanPageTextDao,
      OcrSearchIndexer ocrSearchIndexer) {
    return new DefaultScansRepository(scansDao, joinDao, scanPageTextDao, ocrSearchIndexer);
  }

  @Provides
  @Singleton
  CollectionsRepository provideCollectionsRepository(
      CollectionsDao collectionsDao, ScanCollectionJoinDao joinDao, ScansDao scansDao) {
    return new DefaultCollectionsRepository(collectionsDao, joinDao, scansDao);
  }
}
