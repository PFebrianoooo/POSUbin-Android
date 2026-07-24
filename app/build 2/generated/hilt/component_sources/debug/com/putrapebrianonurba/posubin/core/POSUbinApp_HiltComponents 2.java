package com.putrapebrianonurba.posubin.core;

import com.putrapebrianonurba.posubin.di.NetworkingModule;
import com.putrapebrianonurba.posubin.di.RepositoryModule;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandCartViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandEoqViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_store.presentation.DashboardStoreOrderHistoryViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesNewTileViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_tiles.presentation.DashboardTilesTileDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseDemandHistoryViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.administration.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierAnalyticsViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierCartViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_cashier.presentation.DashboardCashierFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_reception.presentation.DashboardReceptionFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.marketing.dash_transaction.presentation.DashboardTransactionFeedViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandDetailViewModel_HiltModules;
import com.putrapebrianonurba.posubin.features.root.presentation.RootViewModel_HiltModules;
import dagger.Binds;
import dagger.Component;
import dagger.Module;
import dagger.Subcomponent;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.components.FragmentComponent;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.components.ViewComponent;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_DefaultViewModelFactories_ActivityModule;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint;
import dagger.hilt.android.internal.lifecycle.HiltWrapper_HiltViewModelFactory_ViewModelModule;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint;
import dagger.hilt.android.internal.managers.HiltWrapper_ActivityRetainedComponentManager_LifecycleModule;
import dagger.hilt.android.internal.managers.HiltWrapper_SavedStateHandleModule;
import dagger.hilt.android.internal.managers.ServiceComponentManager;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.HiltWrapper_ActivityModule;
import dagger.hilt.android.scopes.ActivityRetainedScoped;
import dagger.hilt.android.scopes.ActivityScoped;
import dagger.hilt.android.scopes.FragmentScoped;
import dagger.hilt.android.scopes.ServiceScoped;
import dagger.hilt.android.scopes.ViewModelScoped;
import dagger.hilt.android.scopes.ViewScoped;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.migration.DisableInstallInCheck;
import javax.annotation.processing.Generated;
import javax.inject.Singleton;

@Generated("dagger.hilt.processor.internal.root.RootProcessor")
public final class POSUbinApp_HiltComponents {
  private POSUbinApp_HiltComponents() {
  }

  @Module(
      subcomponents = ServiceC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ServiceCBuilderModule {
    @Binds
    ServiceComponentBuilder bind(ServiceC.Builder builder);
  }

  @Module(
      subcomponents = ActivityRetainedC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityRetainedCBuilderModule {
    @Binds
    ActivityRetainedComponentBuilder bind(ActivityRetainedC.Builder builder);
  }

  @Module(
      subcomponents = ActivityC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ActivityCBuilderModule {
    @Binds
    ActivityComponentBuilder bind(ActivityC.Builder builder);
  }

  @Module(
      subcomponents = ViewModelC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewModelCBuilderModule {
    @Binds
    ViewModelComponentBuilder bind(ViewModelC.Builder builder);
  }

  @Module(
      subcomponents = ViewC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewCBuilderModule {
    @Binds
    ViewComponentBuilder bind(ViewC.Builder builder);
  }

  @Module(
      subcomponents = FragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface FragmentCBuilderModule {
    @Binds
    FragmentComponentBuilder bind(FragmentC.Builder builder);
  }

  @Module(
      subcomponents = ViewWithFragmentC.class
  )
  @DisableInstallInCheck
  @Generated("dagger.hilt.processor.internal.root.RootProcessor")
  abstract interface ViewWithFragmentCBuilderModule {
    @Binds
    ViewWithFragmentComponentBuilder bind(ViewWithFragmentC.Builder builder);
  }

  @Component(
      modules = {
          ApplicationContextModule.class,
          HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule.class,
          NetworkingModule.class,
          ActivityRetainedCBuilderModule.class,
          ServiceCBuilderModule.class,
          RepositoryModule.class
      }
  )
  @Singleton
  public abstract static class SingletonC implements POSUbinApp_GeneratedInjector,
      FragmentGetContextFix.FragmentGetContextFixEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedComponentBuilderEntryPoint,
      ServiceComponentManager.ServiceComponentBuilderEntryPoint,
      SingletonComponent,
      GeneratedComponent {
  }

  @Subcomponent
  @ServiceScoped
  public abstract static class ServiceC implements ServiceComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ServiceComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          DashboardCashierAnalyticsViewModel_HiltModules.KeyModule.class,
          DashboardCashierCartViewModel_HiltModules.KeyModule.class,
          DashboardCashierFeedViewModel_HiltModules.KeyModule.class,
          DashboardDemandCartViewModel_HiltModules.KeyModule.class,
          DashboardDemandDetailViewModel_HiltModules.KeyModule.class,
          DashboardDemandEoqViewModel_HiltModules.KeyModule.class,
          DashboardDemandFeedViewModel_HiltModules.KeyModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules.KeyModule.class,
          DashboardReceptionDetailViewModel_HiltModules.KeyModule.class,
          DashboardReceptionFeedViewModel_HiltModules.KeyModule.class,
          DashboardStoreAnalyticsViewModel_HiltModules.KeyModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules.KeyModule.class,
          DashboardStoreFeedViewModel_HiltModules.KeyModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules.KeyModule.class,
          DashboardStoreOrderHistoryDetailViewModel_HiltModules.KeyModule.class,
          DashboardStoreOrderHistoryViewModel_HiltModules.KeyModule.class,
          DashboardTilesFeedViewModel_HiltModules.KeyModule.class,
          DashboardTilesNewTileViewModel_HiltModules.KeyModule.class,
          DashboardTilesTileDetailViewModel_HiltModules.KeyModule.class,
          DashboardTransactionDetailViewModel_HiltModules.KeyModule.class,
          DashboardTransactionFeedViewModel_HiltModules.KeyModule.class,
          DashboardWarehouseDemandHistoryDetailViewModel_HiltModules.KeyModule.class,
          DashboardWarehouseDemandHistoryViewModel_HiltModules.KeyModule.class,
          DashboardWarehouseFeedViewModel_HiltModules.KeyModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules.KeyModule.class,
          HiltWrapper_ActivityRetainedComponentManager_LifecycleModule.class,
          HiltWrapper_SavedStateHandleModule.class,
          LoginViewModel_HiltModules.KeyModule.class,
          ActivityCBuilderModule.class,
          ViewModelCBuilderModule.class,
          RootViewModel_HiltModules.KeyModule.class
      }
  )
  @ActivityRetainedScoped
  public abstract static class ActivityRetainedC implements ActivityRetainedComponent,
      ActivityComponentManager.ActivityComponentBuilderEntryPoint,
      HiltWrapper_ActivityRetainedComponentManager_ActivityRetainedLifecycleEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityRetainedComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          HiltWrapper_ActivityModule.class,
          HiltWrapper_DefaultViewModelFactories_ActivityModule.class,
          FragmentCBuilderModule.class,
          ViewCBuilderModule.class
      }
  )
  @ActivityScoped
  public abstract static class ActivityC implements MainActivity_GeneratedInjector,
      ActivityComponent,
      DefaultViewModelFactories.ActivityEntryPoint,
      HiltWrapper_HiltViewModelFactory_ActivityCreatorEntryPoint,
      FragmentComponentManager.FragmentComponentBuilderEntryPoint,
      ViewComponentManager.ViewComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ActivityComponentBuilder {
    }
  }

  @Subcomponent(
      modules = {
          DashboardCashierAnalyticsViewModel_HiltModules.BindsModule.class,
          DashboardCashierCartViewModel_HiltModules.BindsModule.class,
          DashboardCashierFeedViewModel_HiltModules.BindsModule.class,
          DashboardDemandCartViewModel_HiltModules.BindsModule.class,
          DashboardDemandDetailViewModel_HiltModules.BindsModule.class,
          DashboardDemandEoqViewModel_HiltModules.BindsModule.class,
          DashboardDemandFeedViewModel_HiltModules.BindsModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_demand.presentation.DashboardDemandFeedViewModel_HiltModules.BindsModule.class,
          DashboardReceptionDetailViewModel_HiltModules.BindsModule.class,
          DashboardReceptionFeedViewModel_HiltModules.BindsModule.class,
          DashboardStoreAnalyticsViewModel_HiltModules.BindsModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreAnalyticsViewModel_HiltModules.BindsModule.class,
          DashboardStoreFeedViewModel_HiltModules.BindsModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_store.presentation.DashboardStoreFeedViewModel_HiltModules.BindsModule.class,
          DashboardStoreOrderHistoryDetailViewModel_HiltModules.BindsModule.class,
          DashboardStoreOrderHistoryViewModel_HiltModules.BindsModule.class,
          DashboardTilesFeedViewModel_HiltModules.BindsModule.class,
          DashboardTilesNewTileViewModel_HiltModules.BindsModule.class,
          DashboardTilesTileDetailViewModel_HiltModules.BindsModule.class,
          DashboardTransactionDetailViewModel_HiltModules.BindsModule.class,
          DashboardTransactionFeedViewModel_HiltModules.BindsModule.class,
          DashboardWarehouseDemandHistoryDetailViewModel_HiltModules.BindsModule.class,
          DashboardWarehouseDemandHistoryViewModel_HiltModules.BindsModule.class,
          DashboardWarehouseFeedViewModel_HiltModules.BindsModule.class,
          com.putrapebrianonurba.posubin.features.production.dash_warehouse.presentation.DashboardWarehouseFeedViewModel_HiltModules.BindsModule.class,
          HiltWrapper_HiltViewModelFactory_ViewModelModule.class,
          LoginViewModel_HiltModules.BindsModule.class,
          RootViewModel_HiltModules.BindsModule.class
      }
  )
  @ViewModelScoped
  public abstract static class ViewModelC implements ViewModelComponent,
      HiltViewModelFactory.ViewModelFactoriesEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewModelComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewC implements ViewComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewComponentBuilder {
    }
  }

  @Subcomponent(
      modules = ViewWithFragmentCBuilderModule.class
  )
  @FragmentScoped
  public abstract static class FragmentC implements FragmentComponent,
      DefaultViewModelFactories.FragmentEntryPoint,
      ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends FragmentComponentBuilder {
    }
  }

  @Subcomponent
  @ViewScoped
  public abstract static class ViewWithFragmentC implements ViewWithFragmentComponent,
      GeneratedComponent {
    @Subcomponent.Builder
    abstract interface Builder extends ViewWithFragmentComponentBuilder {
    }
  }
}
