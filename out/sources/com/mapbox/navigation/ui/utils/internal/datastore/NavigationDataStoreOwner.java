package com.mapbox.navigation.ui.utils.internal.datastore;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreOwner;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;", "key", "Lkotlinx/coroutines/flow/e;", "read", "(Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;)Lkotlinx/coroutines/flow/e;", EasyDriveProp.VALUE, "", "write", "(Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "libnavui-util_release"}, k = 1, mv = {1, 5, 1})
public final class NavigationDataStoreOwner {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String NAVIGATION_DATA_STORE_NAME = "mapbox_navigation_preferences";

    @Deprecated
    @NotNull
    private static final ReadOnlyProperty<Context, DataStore<Preferences>> dataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore$default(NAVIGATION_DATA_STORE_NAME, null, null, null, 14, null);

    @NotNull
    private final DataStore<Preferences> dataStore;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreOwner$Companion;", "", "()V", "NAVIGATION_DATA_STORE_NAME", "", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "Landroid/content/Context;", "getDataStore", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.k(new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DataStore<Preferences> getDataStore(Context context) {
            return (DataStore) NavigationDataStoreOwner.dataStore$delegate.getValue(context, $$delegatedProperties[0]);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$write$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$write$2", f = "NavigationDataStoreOwner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ NavigationDataStoreKey<T> $key;
        final /* synthetic */ T $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(NavigationDataStoreKey<T> navigationDataStoreKey, T t6, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$key = navigationDataStoreKey;
            this.$value = t6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$key, this.$value, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull MutablePreferences mutablePreferences, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(mutablePreferences, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            Preferences.Key preferenceKey = this.$key.getPreferenceKey();
            Object defaultValue = this.$value;
            if (defaultValue == null) {
                defaultValue = this.$key.getDefaultValue();
            }
            mutablePreferences.set(preferenceKey, defaultValue);
            return Unit.f48771a;
        }
    }

    public NavigationDataStoreOwner(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.dataStore = Companion.getDataStore(context);
    }

    @NotNull
    public final <T> e read(@NotNull final NavigationDataStoreKey<T> key) {
        Intrinsics.j(key, "key");
        final e data = this.dataStore.getData();
        return new e() { // from class: com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$read$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$read$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ NavigationDataStoreKey $key$inlined;
                final /* synthetic */ f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$read$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner$read$$inlined$map$1$2", f = "NavigationDataStoreOwner.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(f fVar, NavigationDataStoreKey navigationDataStoreKey) {
                    this.$this_unsafeFlow$inlined = fVar;
                    this.$key$inlined = navigationDataStoreKey;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i7 = anonymousClass1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i7 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objC = a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        f fVar = this.$this_unsafeFlow$inlined;
                        Object defaultValue = ((Preferences) obj).get(this.$key$inlined.getPreferenceKey());
                        if (defaultValue == null) {
                            defaultValue = this.$key$inlined.getDefaultValue();
                        }
                        anonymousClass1.label = 1;
                        if (fVar.emit(defaultValue, anonymousClass1) == objC) {
                            return objC;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull f fVar, @NotNull Continuation continuation) {
                Object objCollect = data.collect(new AnonymousClass2(fVar, key), continuation);
                return objCollect == a.c() ? objCollect : Unit.f48771a;
            }
        };
    }

    @Nullable
    public final <T> Object write(@NotNull NavigationDataStoreKey<T> navigationDataStoreKey, @Nullable T t6, @NotNull Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new AnonymousClass2(navigationDataStoreKey, t6, null), continuation);
        return objEdit == a.c() ? objEdit : Unit.f48771a;
    }
}
