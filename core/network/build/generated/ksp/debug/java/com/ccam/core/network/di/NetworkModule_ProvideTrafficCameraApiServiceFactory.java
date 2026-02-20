package com.ccam.core.network.di;

import com.ccam.core.network.api.TrafficCameraApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideTrafficCameraApiServiceFactory implements Factory<TrafficCameraApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideTrafficCameraApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public TrafficCameraApiService get() {
    return provideTrafficCameraApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideTrafficCameraApiServiceFactory create(
      javax.inject.Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideTrafficCameraApiServiceFactory(Providers.asDaggerProvider(retrofitProvider));
  }

  public static NetworkModule_ProvideTrafficCameraApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideTrafficCameraApiServiceFactory(retrofitProvider);
  }

  public static TrafficCameraApiService provideTrafficCameraApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideTrafficCameraApiService(retrofit));
  }
}
