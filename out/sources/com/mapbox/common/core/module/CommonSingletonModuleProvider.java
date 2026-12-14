package com.mapbox.common.core.module;

import com.mapbox.annotation.module.MapboxModuleType;
import com.mapbox.base.common.logger.Logger;
import com.mapbox.common.HttpServiceInterface;
import com.mapbox.common.UploadServiceInterface;
import com.mapbox.common.module.LibraryLoader;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001dR!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR!\u0010\u000f\u001a\u00020\u00108FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\t\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/mapbox/common/core/module/CommonSingletonModuleProvider;", "", "()V", "httpServiceInstance", "Lcom/mapbox/common/HttpServiceInterface;", "getHttpServiceInstance$annotations", "getHttpServiceInstance", "()Lcom/mapbox/common/HttpServiceInterface;", "httpServiceInstance$delegate", "Lkotlin/Lazy;", "loaderInstance", "Lcom/mapbox/common/module/LibraryLoader;", "getLoaderInstance", "()Lcom/mapbox/common/module/LibraryLoader;", "loaderInstance$delegate", "loggerInstance", "Lcom/mapbox/base/common/logger/Logger;", "getLoggerInstance$annotations", "getLoggerInstance", "()Lcom/mapbox/base/common/logger/Logger;", "loggerInstance$delegate", "createHttpService", "createUploadService", "Lcom/mapbox/common/UploadServiceInterface;", "paramsProvider", "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "type", "Lcom/mapbox/annotation/module/MapboxModuleType;", "(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonSingletonModuleProvider {

    @NotNull
    public static final CommonSingletonModuleProvider INSTANCE = new CommonSingletonModuleProvider();

    /* JADX INFO: renamed from: httpServiceInstance$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy httpServiceInstance = LazyKt__LazyJVMKt.b(new Function0<HttpServiceInterface>() { // from class: com.mapbox.common.core.module.CommonSingletonModuleProvider$httpServiceInstance$2

        /* JADX INFO: renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$httpServiceInstance$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MapboxModuleType, ModuleProviderArgument[]> {
            AnonymousClass1(Object obj) {
                super(1, obj, CommonSingletonModuleProvider.class, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType p6) {
                Intrinsics.j(p6, "p0");
                return ((CommonSingletonModuleProvider) this.receiver).paramsProvider(p6);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HttpServiceInterface invoke() {
            return (HttpServiceInterface) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.CommonHttpClient, new AnonymousClass1(CommonSingletonModuleProvider.INSTANCE));
        }
    });

    /* JADX INFO: renamed from: loggerInstance$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy loggerInstance = LazyKt__LazyJVMKt.b(new Function0<Logger>() { // from class: com.mapbox.common.core.module.CommonSingletonModuleProvider$loggerInstance$2

        /* JADX INFO: renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$loggerInstance$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MapboxModuleType, ModuleProviderArgument[]> {
            AnonymousClass1(Object obj) {
                super(1, obj, CommonSingletonModuleProvider.class, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType p6) {
                Intrinsics.j(p6, "p0");
                return ((CommonSingletonModuleProvider) this.receiver).paramsProvider(p6);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Logger invoke() {
            return (Logger) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.CommonLogger, new AnonymousClass1(CommonSingletonModuleProvider.INSTANCE));
        }
    });

    /* JADX INFO: renamed from: loaderInstance$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy loaderInstance = LazyKt__LazyJVMKt.b(new Function0<LibraryLoader>() { // from class: com.mapbox.common.core.module.CommonSingletonModuleProvider$loaderInstance$2

        /* JADX INFO: renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$loaderInstance$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MapboxModuleType, ModuleProviderArgument[]> {
            AnonymousClass1(Object obj) {
                super(1, obj, CommonSingletonModuleProvider.class, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType p6) {
                Intrinsics.j(p6, "p0");
                return ((CommonSingletonModuleProvider) this.receiver).paramsProvider(p6);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LibraryLoader invoke() {
            return (LibraryLoader) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.CommonLibraryLoader, new AnonymousClass1(CommonSingletonModuleProvider.INSTANCE));
        }
    });

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapboxModuleType.values().length];
            iArr[MapboxModuleType.CommonHttpClient.ordinal()] = 1;
            iArr[MapboxModuleType.CommonLogger.ordinal()] = 2;
            iArr[MapboxModuleType.CommonLibraryLoader.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$createHttpService$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<MapboxModuleType, ModuleProviderArgument[]> {
        AnonymousClass1(Object obj) {
            super(1, obj, CommonSingletonModuleProvider.class, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType p6) {
            Intrinsics.j(p6, "p0");
            return ((CommonSingletonModuleProvider) this.receiver).paramsProvider(p6);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$createUploadService$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class C06641 extends FunctionReferenceImpl implements Function1<MapboxModuleType, ModuleProviderArgument[]> {
        C06641(Object obj) {
            super(1, obj, CommonSingletonModuleProvider.class, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType p6) {
            Intrinsics.j(p6, "p0");
            return ((CommonSingletonModuleProvider) this.receiver).paramsProvider(p6);
        }
    }

    private CommonSingletonModuleProvider() {
    }

    @Deprecated(message = "This singleton is going to be removed in the next version of Common SDK", replaceWith = @ReplaceWith(expression = "HttpServiceFactory::getInstance()", imports = {}))
    public static /* synthetic */ void getHttpServiceInstance$annotations() {
    }

    @Deprecated(message = "This singleton is going to be removed in the next version of Common SDK, use Log class from Logging API instead as it wires to this implementation by default.")
    public static /* synthetic */ void getLoggerInstance$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModuleProviderArgument[] paramsProvider(MapboxModuleType type) {
        int i7 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            return new ModuleProviderArgument[0];
        }
        throw new IllegalArgumentException(Intrinsics.s("unsupported module type - ", type));
    }

    @NotNull
    public final HttpServiceInterface createHttpService() {
        return (HttpServiceInterface) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.CommonHttpClient, new AnonymousClass1(this));
    }

    @NotNull
    public final UploadServiceInterface createUploadService() {
        return (UploadServiceInterface) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.CommonHttpClient, new C06641(this));
    }

    @NotNull
    public final HttpServiceInterface getHttpServiceInstance() {
        return (HttpServiceInterface) httpServiceInstance.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final LibraryLoader getLoaderInstance() {
        return (LibraryLoader) loaderInstance.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final Logger getLoggerInstance() {
        return (Logger) loggerInstance.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }
}
