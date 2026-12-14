package com.mapbox.navigation.ui.utils.internal.configuration;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import com.umeng.analytics.pro.bc;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner;", "", "Lkotlinx/coroutines/flow/e;", "Landroid/content/res/Configuration;", "config", "()Lkotlinx/coroutines/flow/e;", "", bc.N, "configuration", "Ljava/util/Locale;", "toLocale", "(Landroid/content/res/Configuration;)Ljava/util/Locale;", "Lkotlinx/coroutines/flow/v;", "appConfigFlow", "Lkotlinx/coroutines/flow/v;", "com/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner$componentCallbacks$1", "componentCallbacks", "Lcom/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner$componentCallbacks$1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "libnavui-util_release"}, k = 1, mv = {1, 5, 1})
public final class NavigationConfigOwner {
    private v appConfigFlow;

    @NotNull
    private final NavigationConfigOwner$componentCallbacks$1 componentCallbacks;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.ComponentCallbacks, com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$componentCallbacks$1] */
    public NavigationConfigOwner(@NotNull Context context) {
        Intrinsics.j(context, "context");
        ?? r6 = new ComponentCallbacks() { // from class: com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$componentCallbacks$1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(@NotNull Configuration newConfig) {
                Intrinsics.j(newConfig, "newConfig");
                v vVar = this.this$0.appConfigFlow;
                if (vVar == null) {
                    Intrinsics.B("appConfigFlow");
                    vVar = null;
                }
                vVar.setValue(newConfig);
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        this.componentCallbacks = r6;
        Configuration configuration = context.getResources().getConfiguration();
        Intrinsics.i(configuration, "context.resources.configuration");
        this.appConfigFlow = k0.a(configuration);
        context.registerComponentCallbacks(r6);
    }

    @NotNull
    public final e config() {
        v vVar = this.appConfigFlow;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.B("appConfigFlow");
        return null;
    }

    @NotNull
    public final e language() {
        final e eVarConfig = config();
        return g.l(new e() { // from class: com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$language$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$language$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ f $this_unsafeFlow$inlined;
                final /* synthetic */ NavigationConfigOwner this$0;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$language$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner$language$$inlined$map$1$2", f = "NavigationConfigOwner.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(f fVar, NavigationConfigOwner navigationConfigOwner) {
                    this.$this_unsafeFlow$inlined = fVar;
                    this.this$0 = navigationConfigOwner;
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
                        String language = this.this$0.toLocale((Configuration) obj).getLanguage();
                        anonymousClass1.label = 1;
                        if (fVar.emit(language, anonymousClass1) == objC) {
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
                Object objCollect = eVarConfig.collect(new AnonymousClass2(fVar, this), continuation);
                return objCollect == a.c() ? objCollect : Unit.f48771a;
            }
        });
    }

    @NotNull
    public final Locale toLocale(@NotNull Configuration configuration) {
        Intrinsics.j(configuration, "configuration");
        Locale locale = configuration.getLocales().get(0);
        Intrinsics.i(locale, "{\n            configurat….locales.get(0)\n        }");
        return locale;
    }
}
