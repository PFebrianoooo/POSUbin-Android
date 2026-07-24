package com.putrapebrianonurba.posubin.core;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.putrapebrianonurba.posubin.core.utils.network.AuthAuthenticator;
import com.putrapebrianonurba.posubin.core.utils.network.AuthInterceptor;
import com.putrapebrianonurba.posubin.data.local.SessionManager;
import com.putrapebrianonurba.posubin.data.remote.api.AnalyticsApi;
import com.putrapebrianonurba.posubin.data.remote.api.AuthApi;
import com.putrapebrianonurba.posubin.data.remote.api.CartApi;
import com.putrapebrianonurba.posubin.data.remote.api.InventoryApi;
import com.putrapebrianonurba.posubin.data.remote.api.OrderApi;
import com.putrapebrianonurba.posubin.data.remote.api.ProductApi;
import com.putrapebrianonurba.posubin.data.remote.api.PurchaseOrdersApi;
import com.putrapebrianonurba.posubin.data.repository.AnalyticsRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.AuthRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.CartRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.InventoryRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.OrderRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.ProductRepositoryImpl;
import com.putrapebrianonurba.posubin.data.repository.PurchaseOrderRepositoryImpl;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideAnalyticsApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideAuthApiServiceFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideCartApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideInventoryApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideOkHttpClientFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideOrderApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideProductApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvidePurchaseOrdersApiFactory;
import com.putrapebrianonurba.posubin.di.NetworkingModule_ProvideRetrofitFactory;
import com.putrapebrianonurba.posubin.domain.repository.AnalyticsRepository;
import com.putrapebrianonurba.posubin.domain.repository.AuthRepository;
import com.putrapebrianonurba.posubin.domain.repository.CartRepository;
import com.putrapebrianonurba.posubin.domain.repository.InventoryRepository;
import com.putrapebrianonurba.posubin.domain.repository.OrderRepository;
import com.putrapebrianonurba.posubin.domain.repository.ProductRepository;
import com.putrapebrianonurba.posubin.domain.repository.PurchaseOrderRepository;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel;
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel;
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel;
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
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
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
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
public final class DaggerPOSUbinApp_HiltComponents_SingletonC {
  private DaggerPOSUbinApp_HiltComponents_SingletonC() {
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

    public POSUbinApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements POSUbinApp_HiltComponents.ActivityRetainedC.Builder {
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
    public POSUbinApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements POSUbinApp_HiltComponents.ActivityC.Builder {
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
    public POSUbinApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements POSUbinApp_HiltComponents.FragmentC.Builder {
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
    public POSUbinApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements POSUbinApp_HiltComponents.ViewWithFragmentC.Builder {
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
    public POSUbinApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements POSUbinApp_HiltComponents.ViewC.Builder {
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
    public POSUbinApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements POSUbinApp_HiltComponents.ViewModelC.Builder {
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
    public POSUbinApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements POSUbinApp_HiltComponents.ServiceC.Builder {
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
    public POSUbinApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends POSUbinApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends POSUbinApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, Fragment fragmentParam) {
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

  private static final class ViewCImpl extends POSUbinApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends POSUbinApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        Activity activityParam) {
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
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(27).put(DashboardCashierAnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardCashierAnalyticsViewModel_HiltModules.KeyModule.provide()).put(DashboardCashierCartViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardCashierCartViewModel_HiltModules.KeyModule.provide()).put(DashboardCashierFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardCashierFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardDemandCartViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardDemandCartViewModel_HiltModules.KeyModule.provide()).put(DashboardDemandDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardDemandDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardDemandEoqViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardDemandEoqViewModel_HiltModules.KeyModule.provide()).put(DashboardDemandFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardDemandFeedViewModel_HiltModules.KeyModule.provide()).put(com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardReceptionDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardReceptionDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardReceptionFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardReceptionFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardStoreAnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardStoreAnalyticsViewModel_HiltModules.KeyModule.provide()).put(com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules.KeyModule.provide()).put(DashboardStoreFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardStoreFeedViewModel_HiltModules.KeyModule.provide()).put(com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardStoreOrderHistoryDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardStoreOrderHistoryDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardStoreOrderHistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardStoreOrderHistoryViewModel_HiltModules.KeyModule.provide()).put(DashboardTilesFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardTilesFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardTilesNewTileViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardTilesNewTileViewModel_HiltModules.KeyModule.provide()).put(DashboardTilesTileDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardTilesTileDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardTransactionDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardTransactionDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardTransactionFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardTransactionFeedViewModel_HiltModules.KeyModule.provide()).put(DashboardWarehouseDemandHistoryDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardWarehouseDemandHistoryDetailViewModel_HiltModules.KeyModule.provide()).put(DashboardWarehouseDemandHistoryViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardWarehouseDemandHistoryViewModel_HiltModules.KeyModule.provide()).put(DashboardWarehouseFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DashboardWarehouseFeedViewModel_HiltModules.KeyModule.provide()).put(com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules.KeyModule.provide()).put(LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, LoginViewModel_HiltModules.KeyModule.provide()).put(RootViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, RootViewModel_HiltModules.KeyModule.provide()).build());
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

  private static final class ViewModelCImpl extends POSUbinApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    Provider<DashboardCashierAnalyticsViewModel> dashboardCashierAnalyticsViewModelProvider;

    Provider<DashboardCashierCartViewModel> dashboardCashierCartViewModelProvider;

    Provider<DashboardCashierFeedViewModel> dashboardCashierFeedViewModelProvider;

    Provider<DashboardDemandCartViewModel> dashboardDemandCartViewModelProvider;

    Provider<DashboardDemandDetailViewModel> dashboardDemandDetailViewModelProvider;

    Provider<DashboardDemandEoqViewModel> dashboardDemandEoqViewModelProvider;

    Provider<DashboardDemandFeedViewModel> dashboardDemandFeedViewModelProvider;

    Provider<com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel> dashboardDemandFeedViewModelProvider2;

    Provider<DashboardReceptionDetailViewModel> dashboardReceptionDetailViewModelProvider;

    Provider<DashboardReceptionFeedViewModel> dashboardReceptionFeedViewModelProvider;

    Provider<DashboardStoreAnalyticsViewModel> dashboardStoreAnalyticsViewModelProvider;

    Provider<com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel> dashboardStoreAnalyticsViewModelProvider2;

    Provider<DashboardStoreFeedViewModel> dashboardStoreFeedViewModelProvider;

    Provider<com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel> dashboardStoreFeedViewModelProvider2;

    Provider<DashboardStoreOrderHistoryDetailViewModel> dashboardStoreOrderHistoryDetailViewModelProvider;

    Provider<DashboardStoreOrderHistoryViewModel> dashboardStoreOrderHistoryViewModelProvider;

    Provider<DashboardTilesFeedViewModel> dashboardTilesFeedViewModelProvider;

    Provider<DashboardTilesNewTileViewModel> dashboardTilesNewTileViewModelProvider;

    Provider<DashboardTilesTileDetailViewModel> dashboardTilesTileDetailViewModelProvider;

    Provider<DashboardTransactionDetailViewModel> dashboardTransactionDetailViewModelProvider;

    Provider<DashboardTransactionFeedViewModel> dashboardTransactionFeedViewModelProvider;

    Provider<DashboardWarehouseDemandHistoryDetailViewModel> dashboardWarehouseDemandHistoryDetailViewModelProvider;

    Provider<DashboardWarehouseDemandHistoryViewModel> dashboardWarehouseDemandHistoryViewModelProvider;

    Provider<DashboardWarehouseFeedViewModel> dashboardWarehouseFeedViewModelProvider;

    Provider<com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel> dashboardWarehouseFeedViewModelProvider2;

    Provider<LoginViewModel> loginViewModelProvider;

    Provider<RootViewModel> rootViewModelProvider;

    ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);
      initialize2(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.dashboardCashierAnalyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.dashboardCashierCartViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.dashboardCashierFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.dashboardDemandCartViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.dashboardDemandDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.dashboardDemandEoqViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.dashboardDemandFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.dashboardDemandFeedViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.dashboardReceptionDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.dashboardReceptionFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.dashboardStoreAnalyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.dashboardStoreAnalyticsViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.dashboardStoreFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.dashboardStoreFeedViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.dashboardStoreOrderHistoryDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.dashboardStoreOrderHistoryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
      this.dashboardTilesFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 16);
      this.dashboardTilesNewTileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 17);
      this.dashboardTilesTileDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 18);
      this.dashboardTransactionDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 19);
      this.dashboardTransactionFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 20);
      this.dashboardWarehouseDemandHistoryDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 21);
      this.dashboardWarehouseDemandHistoryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 22);
      this.dashboardWarehouseFeedViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 23);
      this.dashboardWarehouseFeedViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 24);
    }

    @SuppressWarnings("unchecked")
    private void initialize2(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 25);
      this.rootViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 26);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(27).put(DashboardCashierAnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardCashierAnalyticsViewModelProvider)).put(DashboardCashierCartViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardCashierCartViewModelProvider)).put(DashboardCashierFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardCashierFeedViewModelProvider)).put(DashboardDemandCartViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardDemandCartViewModelProvider)).put(DashboardDemandDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardDemandDetailViewModelProvider)).put(DashboardDemandEoqViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardDemandEoqViewModelProvider)).put(DashboardDemandFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardDemandFeedViewModelProvider)).put(com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardDemandFeedViewModelProvider2)).put(DashboardReceptionDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardReceptionDetailViewModelProvider)).put(DashboardReceptionFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardReceptionFeedViewModelProvider)).put(DashboardStoreAnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreAnalyticsViewModelProvider)).put(com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreAnalyticsViewModelProvider2)).put(DashboardStoreFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreFeedViewModelProvider)).put(com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreFeedViewModelProvider2)).put(DashboardStoreOrderHistoryDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreOrderHistoryDetailViewModelProvider)).put(DashboardStoreOrderHistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardStoreOrderHistoryViewModelProvider)).put(DashboardTilesFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardTilesFeedViewModelProvider)).put(DashboardTilesNewTileViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardTilesNewTileViewModelProvider)).put(DashboardTilesTileDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardTilesTileDetailViewModelProvider)).put(DashboardTransactionDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardTransactionDetailViewModelProvider)).put(DashboardTransactionFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardTransactionFeedViewModelProvider)).put(DashboardWarehouseDemandHistoryDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardWarehouseDemandHistoryDetailViewModelProvider)).put(DashboardWarehouseDemandHistoryViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardWarehouseDemandHistoryViewModelProvider)).put(DashboardWarehouseFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardWarehouseFeedViewModelProvider)).put(com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dashboardWarehouseFeedViewModelProvider2)).put(LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) loginViewModelProvider)).put(RootViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) rootViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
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
          case 0: // com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel
          return (T) new DashboardCashierAnalyticsViewModel(singletonCImpl.bindAnalyticsRepositoryProvider.get());

          case 1: // com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel
          return (T) new DashboardCashierCartViewModel(singletonCImpl.bindCartRepositoryProvider.get(), singletonCImpl.bindOrderRepositoryProvider.get());

          case 2: // com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel
          return (T) new DashboardCashierFeedViewModel(singletonCImpl.bindProductRepositoryProvider.get(), singletonCImpl.bindCartRepositoryProvider.get());

          case 3: // com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel
          return (T) new DashboardDemandCartViewModel(singletonCImpl.bindCartRepositoryProvider.get(), singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 4: // com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel
          return (T) new DashboardDemandDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 5: // com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel
          return (T) new DashboardDemandEoqViewModel(singletonCImpl.bindProductRepositoryProvider.get());

          case 6: // com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel
          return (T) new DashboardDemandFeedViewModel(singletonCImpl.bindProductRepositoryProvider.get(), singletonCImpl.bindCartRepositoryProvider.get());

          case 7: // com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel
          return (T) new com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel(singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 8: // com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel
          return (T) new DashboardReceptionDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 9: // com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel
          return (T) new DashboardReceptionFeedViewModel(singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 10: // com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel
          return (T) new DashboardStoreAnalyticsViewModel(singletonCImpl.bindAnalyticsRepositoryProvider.get());

          case 11: // com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel
          return (T) new com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel(singletonCImpl.bindAnalyticsRepositoryProvider.get());

          case 12: // com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel
          return (T) new DashboardStoreFeedViewModel(singletonCImpl.bindInventoryRepositoryProvider.get());

          case 13: // com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel
          return (T) new com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel(singletonCImpl.bindInventoryRepositoryProvider.get());

          case 14: // com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel
          return (T) new DashboardStoreOrderHistoryDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindOrderRepositoryProvider.get());

          case 15: // com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel
          return (T) new DashboardStoreOrderHistoryViewModel(singletonCImpl.bindOrderRepositoryProvider.get());

          case 16: // com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel
          return (T) new DashboardTilesFeedViewModel(singletonCImpl.bindProductRepositoryProvider.get());

          case 17: // com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel
          return (T) new DashboardTilesNewTileViewModel(singletonCImpl.bindProductRepositoryProvider.get());

          case 18: // com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel
          return (T) new DashboardTilesTileDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindProductRepositoryProvider.get());

          case 19: // com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel
          return (T) new DashboardTransactionDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindOrderRepositoryProvider.get());

          case 20: // com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel
          return (T) new DashboardTransactionFeedViewModel(singletonCImpl.bindOrderRepositoryProvider.get());

          case 21: // com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel
          return (T) new DashboardWarehouseDemandHistoryDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 22: // com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel
          return (T) new DashboardWarehouseDemandHistoryViewModel(singletonCImpl.bindPurchaseOrdersRepositoryProvider.get());

          case 23: // com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel
          return (T) new DashboardWarehouseFeedViewModel(singletonCImpl.bindInventoryRepositoryProvider.get());

          case 24: // com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel
          return (T) new com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel(singletonCImpl.bindInventoryRepositoryProvider.get());

          case 25: // com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel
          return (T) new LoginViewModel(singletonCImpl.bindAuthRepositoryProvider.get());

          case 26: // com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel
          return (T) new RootViewModel(singletonCImpl.sessionManager());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends POSUbinApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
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

  private static final class ServiceCImpl extends POSUbinApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends POSUbinApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    Provider<OkHttpClient> provideOkHttpClientProvider;

    Provider<Retrofit> provideRetrofitProvider;

    Provider<AnalyticsApi> provideAnalyticsApiProvider;

    Provider<AnalyticsRepositoryImpl> analyticsRepositoryImplProvider;

    Provider<AnalyticsRepository> bindAnalyticsRepositoryProvider;

    Provider<CartApi> provideCartApiProvider;

    Provider<CartRepositoryImpl> cartRepositoryImplProvider;

    Provider<CartRepository> bindCartRepositoryProvider;

    Provider<OrderApi> provideOrderApiProvider;

    Provider<OrderRepositoryImpl> orderRepositoryImplProvider;

    Provider<OrderRepository> bindOrderRepositoryProvider;

    Provider<ProductApi> provideProductApiProvider;

    Provider<ProductRepositoryImpl> productRepositoryImplProvider;

    Provider<ProductRepository> bindProductRepositoryProvider;

    Provider<PurchaseOrdersApi> providePurchaseOrdersApiProvider;

    Provider<PurchaseOrderRepositoryImpl> purchaseOrderRepositoryImplProvider;

    Provider<PurchaseOrderRepository> bindPurchaseOrdersRepositoryProvider;

    Provider<InventoryApi> provideInventoryApiProvider;

    Provider<InventoryRepositoryImpl> inventoryRepositoryImplProvider;

    Provider<InventoryRepository> bindInventoryRepositoryProvider;

    Provider<AuthApi> provideAuthApiServiceProvider;

    Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    Provider<AuthRepository> bindAuthRepositoryProvider;

    SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    SessionManager sessionManager() {
      return new SessionManager(ApplicationContextModule_ProvideContextFactory.provideContext(applicationContextModule));
    }

    AuthInterceptor authInterceptor() {
      return new AuthInterceptor(sessionManager());
    }

    AuthAuthenticator authAuthenticator() {
      return new AuthAuthenticator(sessionManager());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideAnalyticsApiProvider = DoubleCheck.provider(new SwitchingProvider<AnalyticsApi>(singletonCImpl, 1));
      this.analyticsRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 0);
      this.bindAnalyticsRepositoryProvider = DoubleCheck.provider((Provider) analyticsRepositoryImplProvider);
      this.provideCartApiProvider = DoubleCheck.provider(new SwitchingProvider<CartApi>(singletonCImpl, 5));
      this.cartRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 4);
      this.bindCartRepositoryProvider = DoubleCheck.provider((Provider) cartRepositoryImplProvider);
      this.provideOrderApiProvider = DoubleCheck.provider(new SwitchingProvider<OrderApi>(singletonCImpl, 7));
      this.orderRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 6);
      this.bindOrderRepositoryProvider = DoubleCheck.provider((Provider) orderRepositoryImplProvider);
      this.provideProductApiProvider = DoubleCheck.provider(new SwitchingProvider<ProductApi>(singletonCImpl, 9));
      this.productRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 8);
      this.bindProductRepositoryProvider = DoubleCheck.provider((Provider) productRepositoryImplProvider);
      this.providePurchaseOrdersApiProvider = DoubleCheck.provider(new SwitchingProvider<PurchaseOrdersApi>(singletonCImpl, 11));
      this.purchaseOrderRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 10);
      this.bindPurchaseOrdersRepositoryProvider = DoubleCheck.provider((Provider) purchaseOrderRepositoryImplProvider);
      this.provideInventoryApiProvider = DoubleCheck.provider(new SwitchingProvider<InventoryApi>(singletonCImpl, 13));
      this.inventoryRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 12);
      this.bindInventoryRepositoryProvider = DoubleCheck.provider((Provider) inventoryRepositoryImplProvider);
      this.provideAuthApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<AuthApi>(singletonCImpl, 15));
      this.authRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 14);
      this.bindAuthRepositoryProvider = DoubleCheck.provider((Provider) authRepositoryImplProvider);
    }

    @Override
    public void injectPOSUbinApp(POSUbinApp arg0) {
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
          case 0: // com.putrapebrianonurba.posubin.data.repository.AnalyticsRepositoryImpl
          return (T) new AnalyticsRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideAnalyticsApiProvider.get());

          case 1: // com.putrapebrianonurba.posubin.data.remote.api.AnalyticsApi
          return (T) NetworkingModule_ProvideAnalyticsApiFactory.provideAnalyticsApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit
          return (T) NetworkingModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 3: // okhttp3.OkHttpClient
          return (T) NetworkingModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.authInterceptor(), singletonCImpl.authAuthenticator());

          case 4: // com.putrapebrianonurba.posubin.data.repository.CartRepositoryImpl
          return (T) new CartRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideCartApiProvider.get());

          case 5: // com.putrapebrianonurba.posubin.data.remote.api.CartApi
          return (T) NetworkingModule_ProvideCartApiFactory.provideCartApi(singletonCImpl.provideRetrofitProvider.get());

          case 6: // com.putrapebrianonurba.posubin.data.repository.OrderRepositoryImpl
          return (T) new OrderRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideOrderApiProvider.get());

          case 7: // com.putrapebrianonurba.posubin.data.remote.api.OrderApi
          return (T) NetworkingModule_ProvideOrderApiFactory.provideOrderApi(singletonCImpl.provideRetrofitProvider.get());

          case 8: // com.putrapebrianonurba.posubin.data.repository.ProductRepositoryImpl
          return (T) new ProductRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideProductApiProvider.get());

          case 9: // com.putrapebrianonurba.posubin.data.remote.api.ProductApi
          return (T) NetworkingModule_ProvideProductApiFactory.provideProductApi(singletonCImpl.provideRetrofitProvider.get());

          case 10: // com.putrapebrianonurba.posubin.data.repository.PurchaseOrderRepositoryImpl
          return (T) new PurchaseOrderRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.providePurchaseOrdersApiProvider.get());

          case 11: // com.putrapebrianonurba.posubin.data.remote.api.PurchaseOrdersApi
          return (T) NetworkingModule_ProvidePurchaseOrdersApiFactory.providePurchaseOrdersApi(singletonCImpl.provideRetrofitProvider.get());

          case 12: // com.putrapebrianonurba.posubin.data.repository.InventoryRepositoryImpl
          return (T) new InventoryRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideInventoryApiProvider.get());

          case 13: // com.putrapebrianonurba.posubin.data.remote.api.InventoryApi
          return (T) NetworkingModule_ProvideInventoryApiFactory.provideInventoryApi(singletonCImpl.provideRetrofitProvider.get());

          case 14: // com.putrapebrianonurba.posubin.data.repository.AuthRepositoryImpl
          return (T) new AuthRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideAuthApiServiceProvider.get(), singletonCImpl.sessionManager());

          case 15: // com.putrapebrianonurba.posubin.data.remote.api.AuthApi
          return (T) NetworkingModule_ProvideAuthApiServiceFactory.provideAuthApiService(singletonCImpl.provideRetrofitProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
