package com.ccam;

import androidx.hilt.work.HiltWorkerFactory;
import com.ccam.core.data.work.WorkManagerScheduler;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class CcamApplication_MembersInjector implements MembersInjector<CcamApplication> {
  private final Provider<OkHttpClient> okHttpClientProvider;

  private final Provider<WorkManagerScheduler> workManagerSchedulerProvider;

  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public CcamApplication_MembersInjector(Provider<OkHttpClient> okHttpClientProvider,
      Provider<WorkManagerScheduler> workManagerSchedulerProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.okHttpClientProvider = okHttpClientProvider;
    this.workManagerSchedulerProvider = workManagerSchedulerProvider;
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<CcamApplication> create(Provider<OkHttpClient> okHttpClientProvider,
      Provider<WorkManagerScheduler> workManagerSchedulerProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new CcamApplication_MembersInjector(okHttpClientProvider, workManagerSchedulerProvider, workerFactoryProvider);
  }

  public static MembersInjector<CcamApplication> create(
      javax.inject.Provider<OkHttpClient> okHttpClientProvider,
      javax.inject.Provider<WorkManagerScheduler> workManagerSchedulerProvider,
      javax.inject.Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new CcamApplication_MembersInjector(Providers.asDaggerProvider(okHttpClientProvider), Providers.asDaggerProvider(workManagerSchedulerProvider), Providers.asDaggerProvider(workerFactoryProvider));
  }

  @Override
  public void injectMembers(CcamApplication instance) {
    injectOkHttpClient(instance, okHttpClientProvider.get());
    injectWorkManagerScheduler(instance, workManagerSchedulerProvider.get());
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.ccam.CcamApplication.okHttpClient")
  public static void injectOkHttpClient(CcamApplication instance, OkHttpClient okHttpClient) {
    instance.okHttpClient = okHttpClient;
  }

  @InjectedFieldSignature("com.ccam.CcamApplication.workManagerScheduler")
  public static void injectWorkManagerScheduler(CcamApplication instance,
      WorkManagerScheduler workManagerScheduler) {
    instance.workManagerScheduler = workManagerScheduler;
  }

  @InjectedFieldSignature("com.ccam.CcamApplication.workerFactory")
  public static void injectWorkerFactory(CcamApplication instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
