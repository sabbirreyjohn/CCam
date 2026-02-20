package com.ccam;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.ccam.core.data.di.DataModule_Companion_ProvideCameraDaoFactory;
import com.ccam.core.data.di.DataModule_Companion_ProvideDatabaseFactory;
import com.ccam.core.data.di.DataModule_Companion_ProvideFavoriteDaoFactory;
import com.ccam.core.data.di.UseCaseModule_ProvideGetCameraByIdUseCaseFactory;
import com.ccam.core.data.di.UseCaseModule_ProvideGetCamerasUseCaseFactory;
import com.ccam.core.data.di.UseCaseModule_ProvideGetFavoritesUseCaseFactory;
import com.ccam.core.data.di.UseCaseModule_ProvideRefreshCamerasUseCaseFactory;
import com.ccam.core.data.di.UseCaseModule_ProvideToggleFavoriteUseCaseFactory;
import com.ccam.core.data.local.dao.CameraDao;
import com.ccam.core.data.local.dao.FavoriteDao;
import com.ccam.core.data.local.db.CcamDatabase;
import com.ccam.core.data.repository.CameraRepositoryImpl;
import com.ccam.core.data.repository.FavoritesRepositoryImpl;
import com.ccam.core.data.work.CameraRefreshWorker;
import com.ccam.core.data.work.CameraRefreshWorker_AssistedFactory;
import com.ccam.core.data.work.WorkManagerScheduler;
import com.ccam.core.domain.repository.CameraRepository;
import com.ccam.core.domain.repository.FavoritesRepository;
import com.ccam.core.domain.usecase.GetCameraByIdUseCase;
import com.ccam.core.domain.usecase.GetCamerasUseCase;
import com.ccam.core.domain.usecase.GetFavoritesUseCase;
import com.ccam.core.domain.usecase.RefreshCamerasUseCase;
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase;
import com.ccam.core.network.api.TrafficCameraApiService;
import com.ccam.core.network.di.NetworkModule_ProvideJsonFactory;
import com.ccam.core.network.di.NetworkModule_ProvideOkHttpClientFactory;
import com.ccam.core.network.di.NetworkModule_ProvideRetrofitFactory;
import com.ccam.core.network.di.NetworkModule_ProvideTrafficCameraApiServiceFactory;
import com.ccam.feature.cameras.ui.CameraGridViewModel;
import com.ccam.feature.cameras.ui.CameraGridViewModel_HiltModules;
import com.ccam.feature.cameras.ui.CameraGridViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.ccam.feature.cameras.ui.CameraGridViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.ccam.feature.detail.ui.CameraDetailViewModel;
import com.ccam.feature.detail.ui.CameraDetailViewModel_HiltModules;
import com.ccam.feature.detail.ui.CameraDetailViewModel_HiltModules_BindsModule_Bind_LazyMapKey;
import com.ccam.feature.detail.ui.CameraDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.ccam.feature.favorites.ui.FavoritesViewModel;
import com.ccam.feature.favorites.ui.FavoritesViewModel_HiltModules;
import com.ccam.feature.favorites.ui.FavoritesViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.ccam.feature.favorites.ui.FavoritesViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.ccam.feature.map.ui.MapViewModel;
import com.ccam.feature.map.ui.MapViewModel_HiltModules;
import com.ccam.feature.map.ui.MapViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.ccam.feature.map.ui.MapViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerCcamApplication_HiltComponents_SingletonC {
  private DaggerCcamApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public CcamApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements CcamApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements CcamApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements CcamApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements CcamApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements CcamApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements CcamApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements CcamApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public CcamApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends CcamApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends CcamApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends CcamApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends CcamApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(4).put(CameraDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CameraDetailViewModel_HiltModules.KeyModule.provide()).put(CameraGridViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CameraGridViewModel_HiltModules.KeyModule.provide()).put(FavoritesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, FavoritesViewModel_HiltModules.KeyModule.provide()).put(MapViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MapViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends CcamApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<CameraGridViewModel> cameraGridViewModelProvider;

    private Provider<FavoritesViewModel> favoritesViewModelProvider;

    private Provider<MapViewModel> mapViewModelProvider;

    private Provider<CameraDetailViewModel.Factory> factoryProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.cameraGridViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.favoritesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.mapViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.factoryProvider = SingleCheck.provider(new SwitchingProvider<CameraDetailViewModel.Factory>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3));
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(3).put(CameraGridViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) cameraGridViewModelProvider)).put(FavoritesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) favoritesViewModelProvider)).put(MapViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) mapViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return LazyClassKeyMap.<Object>of(Collections.<String, Object>singletonMap(CameraDetailViewModel_HiltModules_BindsModule_Bind_LazyMapKey.lazyClassKeyName, factoryProvider.get()));
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.ccam.feature.cameras.ui.CameraGridViewModel 
          return (T) new CameraGridViewModel(singletonCImpl.provideGetCamerasUseCaseProvider.get(), singletonCImpl.provideRefreshCamerasUseCaseProvider.get());

          case 1: // com.ccam.feature.favorites.ui.FavoritesViewModel 
          return (T) new FavoritesViewModel(singletonCImpl.provideGetFavoritesUseCaseProvider.get(), singletonCImpl.provideToggleFavoriteUseCaseProvider.get());

          case 2: // com.ccam.feature.map.ui.MapViewModel 
          return (T) new MapViewModel(singletonCImpl.provideGetCamerasUseCaseProvider.get(), singletonCImpl.provideRefreshCamerasUseCaseProvider.get());

          case 3: // com.ccam.feature.detail.ui.CameraDetailViewModel.Factory 
          return (T) new CameraDetailViewModel.Factory() {
            @Override
            public CameraDetailViewModel create(String cameraId) {
              return new CameraDetailViewModel(cameraId, singletonCImpl.provideGetCameraByIdUseCaseProvider.get(), singletonCImpl.provideToggleFavoriteUseCaseProvider.get(), singletonCImpl.provideRefreshCamerasUseCaseProvider.get(), singletonCImpl.bindFavoritesRepositoryProvider.get());
            }
          };

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends CcamApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends CcamApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends CcamApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<WorkManagerScheduler> workManagerSchedulerProvider;

    private Provider<CcamDatabase> provideDatabaseProvider;

    private Provider<Json> provideJsonProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<TrafficCameraApiService> provideTrafficCameraApiServiceProvider;

    private Provider<CameraRepositoryImpl> cameraRepositoryImplProvider;

    private Provider<CameraRepository> bindCameraRepositoryProvider;

    private Provider<CameraRefreshWorker_AssistedFactory> cameraRefreshWorker_AssistedFactoryProvider;

    private Provider<FavoritesRepositoryImpl> favoritesRepositoryImplProvider;

    private Provider<FavoritesRepository> bindFavoritesRepositoryProvider;

    private Provider<GetCamerasUseCase> provideGetCamerasUseCaseProvider;

    private Provider<RefreshCamerasUseCase> provideRefreshCamerasUseCaseProvider;

    private Provider<GetFavoritesUseCase> provideGetFavoritesUseCaseProvider;

    private Provider<ToggleFavoriteUseCase> provideToggleFavoriteUseCaseProvider;

    private Provider<GetCameraByIdUseCase> provideGetCameraByIdUseCaseProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private CameraDao cameraDao() {
      return DataModule_Companion_ProvideCameraDaoFactory.provideCameraDao(provideDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return Collections.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>singletonMap("com.ccam.core.data.work.CameraRefreshWorker", ((Provider) cameraRefreshWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    private FavoriteDao favoriteDao() {
      return DataModule_Companion_ProvideFavoriteDaoFactory.provideFavoriteDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 0));
      this.workManagerSchedulerProvider = DoubleCheck.provider(new SwitchingProvider<WorkManagerScheduler>(singletonCImpl, 1));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<CcamDatabase>(singletonCImpl, 4));
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 7));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 6));
      this.provideTrafficCameraApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<TrafficCameraApiService>(singletonCImpl, 5));
      this.cameraRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 3);
      this.bindCameraRepositoryProvider = DoubleCheck.provider((Provider) cameraRepositoryImplProvider);
      this.cameraRefreshWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<CameraRefreshWorker_AssistedFactory>(singletonCImpl, 2));
      this.favoritesRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 9);
      this.bindFavoritesRepositoryProvider = DoubleCheck.provider((Provider) favoritesRepositoryImplProvider);
      this.provideGetCamerasUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<GetCamerasUseCase>(singletonCImpl, 8));
      this.provideRefreshCamerasUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<RefreshCamerasUseCase>(singletonCImpl, 10));
      this.provideGetFavoritesUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<GetFavoritesUseCase>(singletonCImpl, 11));
      this.provideToggleFavoriteUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<ToggleFavoriteUseCase>(singletonCImpl, 12));
      this.provideGetCameraByIdUseCaseProvider = DoubleCheck.provider(new SwitchingProvider<GetCameraByIdUseCase>(singletonCImpl, 13));
    }

    @Override
    public void injectCcamApplication(CcamApplication ccamApplication) {
      injectCcamApplication2(ccamApplication);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private CcamApplication injectCcamApplication2(CcamApplication instance) {
      CcamApplication_MembersInjector.injectOkHttpClient(instance, provideOkHttpClientProvider.get());
      CcamApplication_MembersInjector.injectWorkManagerScheduler(instance, workManagerSchedulerProvider.get());
      CcamApplication_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 1: // com.ccam.core.data.work.WorkManagerScheduler 
          return (T) new WorkManagerScheduler(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.ccam.core.data.work.CameraRefreshWorker_AssistedFactory 
          return (T) new CameraRefreshWorker_AssistedFactory() {
            @Override
            public CameraRefreshWorker create(Context appContext, WorkerParameters params) {
              return new CameraRefreshWorker(appContext, params, singletonCImpl.bindCameraRepositoryProvider.get());
            }
          };

          case 3: // com.ccam.core.data.repository.CameraRepositoryImpl 
          return (T) new CameraRepositoryImpl(singletonCImpl.cameraDao(), singletonCImpl.provideTrafficCameraApiServiceProvider.get());

          case 4: // com.ccam.core.data.local.db.CcamDatabase 
          return (T) DataModule_Companion_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.ccam.core.network.api.TrafficCameraApiService 
          return (T) NetworkModule_ProvideTrafficCameraApiServiceFactory.provideTrafficCameraApiService(singletonCImpl.provideRetrofitProvider.get());

          case 6: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 7: // kotlinx.serialization.json.Json 
          return (T) NetworkModule_ProvideJsonFactory.provideJson();

          case 8: // com.ccam.core.domain.usecase.GetCamerasUseCase 
          return (T) UseCaseModule_ProvideGetCamerasUseCaseFactory.provideGetCamerasUseCase(singletonCImpl.bindCameraRepositoryProvider.get(), singletonCImpl.bindFavoritesRepositoryProvider.get());

          case 9: // com.ccam.core.data.repository.FavoritesRepositoryImpl 
          return (T) new FavoritesRepositoryImpl(singletonCImpl.favoriteDao());

          case 10: // com.ccam.core.domain.usecase.RefreshCamerasUseCase 
          return (T) UseCaseModule_ProvideRefreshCamerasUseCaseFactory.provideRefreshCamerasUseCase(singletonCImpl.bindCameraRepositoryProvider.get());

          case 11: // com.ccam.core.domain.usecase.GetFavoritesUseCase 
          return (T) UseCaseModule_ProvideGetFavoritesUseCaseFactory.provideGetFavoritesUseCase(singletonCImpl.bindFavoritesRepositoryProvider.get());

          case 12: // com.ccam.core.domain.usecase.ToggleFavoriteUseCase 
          return (T) UseCaseModule_ProvideToggleFavoriteUseCaseFactory.provideToggleFavoriteUseCase(singletonCImpl.bindFavoritesRepositoryProvider.get());

          case 13: // com.ccam.core.domain.usecase.GetCameraByIdUseCase 
          return (T) UseCaseModule_ProvideGetCameraByIdUseCaseFactory.provideGetCameraByIdUseCase(singletonCImpl.bindCameraRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
