package com.ccam.core.data.work;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import javax.annotation.processing.Generated;

@Generated("androidx.hilt.AndroidXHiltProcessor")
@Module
@InstallIn(SingletonComponent.class)
@OriginatingElement(
    topLevelClass = CameraRefreshWorker.class
)
public interface CameraRefreshWorker_HiltModule {
  @Binds
  @IntoMap
  @StringKey("com.ccam.core.data.work.CameraRefreshWorker")
  WorkerAssistedFactory<? extends ListenableWorker> bind(
      CameraRefreshWorker_AssistedFactory factory);
}
