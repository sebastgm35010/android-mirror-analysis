package com.carbit.map.server;

import android.content.Context;
import com.blankj.utilcode.util.GsonUtils;
import com.carbit.http.data.ApiResponse;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.TrackDao;
import com.carbit.map.sdk.db.dao.WayPointDao;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.umeng.analytics.pro.f;
import fi.iki.elonen.a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.k;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.apache.ftpserver.ftplet.FtpReply;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/carbit/map/server/MapTrackHttpServer;", "Lfi/iki/elonen/a;", "Lfi/iki/elonen/a$k;", f.aC, "Lfi/iki/elonen/a$m;", "serve", "(Lfi/iki/elonen/a$k;)Lfi/iki/elonen/a$m;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "port", "<init>", "(Landroid/content/Context;I)V", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1})
public final class MapTrackHttpServer extends a {

    @NotNull
    private static final String TAG = "HttpServer";

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$1", f = "MapTrackHttpServer.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TrackEntity $trackItem;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$1$1", f = "MapTrackHttpServer.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
        static final class C01081 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ TrackEntity $trackItem;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01081(TrackEntity trackEntity, Continuation<? super C01081> continuation) {
                super(2, continuation);
                this.$trackItem = trackEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C01081(this.$trackItem, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                    TrackEntity trackItem = this.$trackItem;
                    Intrinsics.i(trackItem, "trackItem");
                    this.label = 1;
                    if (trackDao.insert(new TrackEntity[]{trackItem}, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((C01081) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TrackEntity trackEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$trackItem = trackEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$trackItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new C01081(this.$trackItem, null), 3, null);
                this.label = 1;
                if (u0VarB.c(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$2", f = "MapTrackHttpServer.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TrackEntity $trackItem;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$2$1", f = "MapTrackHttpServer.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ TrackEntity $trackItem;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TrackEntity trackEntity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$trackItem = trackEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$trackItem, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                    TrackEntity trackItem = this.$trackItem;
                    Intrinsics.i(trackItem, "trackItem");
                    this.label = 1;
                    if (trackDao.update(new TrackEntity[]{trackItem}, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TrackEntity trackEntity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$trackItem = trackEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$trackItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$trackItem, null), 3, null);
                this.label = 1;
                if (u0VarB.c(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljava/lang/Void;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Void;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$3", f = "MapTrackHttpServer.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Void>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljava/lang/Void;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Void;"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$3$1", f = "MapTrackHttpServer.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Void>, Object> {
            final /* synthetic */ String $id;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$id, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                    String str = this.$id;
                    this.label = 1;
                    obj = trackDao.deleteById(str, this);
                    if (obj == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Void> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$id, null), 3, null);
                this.label = 1;
                obj = u0VarB.c(this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Void> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$4", f = "MapTrackHttpServer.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WayPointEntity $wayPointItem;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$4$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$4$1", f = "MapTrackHttpServer.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ WayPointEntity $wayPointItem;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WayPointEntity wayPointEntity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$wayPointItem = wayPointEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$wayPointItem, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                    WayPointEntity wayPointItem = this.$wayPointItem;
                    Intrinsics.i(wayPointItem, "wayPointItem");
                    this.label = 1;
                    if (wayPointDao.insert(new WayPointEntity[]{wayPointItem}, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(WayPointEntity wayPointEntity, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$wayPointItem = wayPointEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass4(this.$wayPointItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$wayPointItem, null), 3, null);
                this.label = 1;
                if (u0VarB.c(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$5", f = "MapTrackHttpServer.kt", i = {}, l = {FtpReply.REPLY_220_SERVICE_READY}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WayPointEntity $wayPointItem;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$5$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$5$1", f = "MapTrackHttpServer.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ WayPointEntity $wayPointItem;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WayPointEntity wayPointEntity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$wayPointItem = wayPointEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$wayPointItem, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                    WayPointEntity wayPointItem = this.$wayPointItem;
                    Intrinsics.i(wayPointItem, "wayPointItem");
                    this.label = 1;
                    if (wayPointDao.update(new WayPointEntity[]{wayPointItem}, this) == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(WayPointEntity wayPointEntity, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$wayPointItem = wayPointEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass5(this.$wayPointItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$wayPointItem, null), 3, null);
                this.label = 1;
                if (u0VarB.c(this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljava/lang/Void;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Void;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$6", f = "MapTrackHttpServer.kt", i = {}, l = {PsExtractor.VIDEO_STREAM_MASK}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<n0, Continuation<? super Void>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX INFO: renamed from: com.carbit.map.server.MapTrackHttpServer$serve$6$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljava/lang/Void;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Void;"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "com.carbit.map.server.MapTrackHttpServer$serve$6$1", f = "MapTrackHttpServer.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Void>, Object> {
            final /* synthetic */ String $id;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$id, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.label;
                if (i7 == 0) {
                    ResultKt.b(obj);
                    WayPointDao wayPointDao = DatabaseManager.INSTANCE.getDb().getWayPointDao();
                    String str = this.$id;
                    this.label = 1;
                    obj = wayPointDao.deleteById(str, this);
                    if (obj == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Void> continuation) {
                return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(String str, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass6(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                u0 u0VarB = l.b(o0.a(d1.b()), null, null, new AnonymousClass1(this.$id, null), 3, null);
                this.label = 1;
                obj = u0VarB.c(this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Void> continuation) {
            return ((AnonymousClass6) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapTrackHttpServer(@NotNull Context context, int i7) {
        super(i7);
        Intrinsics.j(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // fi.iki.elonen.a
    @NotNull
    public a.m serve(@NotNull a.k session) {
        Intrinsics.j(session, "session");
        String uri = session.getUri();
        L.d(TAG, "map uri is: " + ((Object) uri) + ", Method: " + session.getMethod());
        Intrinsics.i(uri, "uri");
        List listD0 = StringsKt__StringsKt.D0(StringsKt__StringsKt.Z0(uri, '/'), new String[]{"/"}, false, 0, 6, null);
        if (listD0.size() < 2) {
            a.m mVarNewFixedLengthResponse = a.newFixedLengthResponse(a.m.c.NOT_FOUND, null, null);
            Intrinsics.i(mVarNewFixedLengthResponse, "newFixedLengthResponse(\n…       null\n            )");
            return mVarNewFixedLengthResponse;
        }
        String str = (String) listD0.get(0);
        String str2 = (String) listD0.get(1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        session.a(linkedHashMap);
        String str3 = (String) linkedHashMap.get("postData");
        if (!Intrinsics.e(str, "track")) {
            if (Intrinsics.e(str, "waypoint")) {
                switch (str2.hashCode()) {
                    case -838846263:
                        if (str2.equals("update")) {
                            WayPointEntity wayPointEntity = (WayPointEntity) GsonUtils.fromJson(str3, WayPointEntity.class);
                            k.b(null, new AnonymousClass5(wayPointEntity, null), 1, null);
                            EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_WAY_POINT_DETAIL).put(wayPointEntity.getId()));
                            a.m mVarNewFixedLengthResponse2 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                            Intrinsics.i(mVarNewFixedLengthResponse2, "newFixedLengthResponse(\n…                        )");
                            return mVarNewFixedLengthResponse2;
                        }
                        break;
                    case 96417:
                        if (str2.equals(EasyDriveProp.APP_ADD)) {
                            WayPointEntity wayPointEntity2 = (WayPointEntity) GsonUtils.fromJson(str3, WayPointEntity.class);
                            k.b(null, new AnonymousClass4(wayPointEntity2, null), 1, null);
                            EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_WAY_POINT_DETAIL).put(wayPointEntity2.getId()));
                            a.m mVarNewFixedLengthResponse3 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                            Intrinsics.i(mVarNewFixedLengthResponse3, "newFixedLengthResponse(\n…                        )");
                            return mVarNewFixedLengthResponse3;
                        }
                        break;
                    case 99339:
                        if (str2.equals(EasyDriveProp.APP_DEL)) {
                            String str4 = (String) listD0.get(2);
                            k.b(null, new AnonymousClass6(str4, null), 1, null);
                            EventBus.getDefault().post(new MessageEvent(MessageType.DELETE_WAY_POINT).put(str4));
                            a.m mVarNewFixedLengthResponse4 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                            Intrinsics.i(mVarNewFixedLengthResponse4, "newFixedLengthResponse(\n…                        )");
                            return mVarNewFixedLengthResponse4;
                        }
                        break;
                    case 102230:
                        if (str2.equals("get")) {
                            a.m mVarNewFixedLengthResponse5 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "", (WayPointEntity) k.b(null, new MapTrackHttpServer$serve$wayPointItem$1((String) listD0.get(2), null), 1, null))));
                            Intrinsics.i(mVarNewFixedLengthResponse5, "newFixedLengthResponse(\n…                        )");
                            return mVarNewFixedLengthResponse5;
                        }
                        break;
                    case 3322014:
                        if (str2.equals("list")) {
                            a.m mVarNewFixedLengthResponse6 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "", (List) k.b(null, new MapTrackHttpServer$serve$wayPointList$1(null), 1, null))));
                            Intrinsics.i(mVarNewFixedLengthResponse6, "newFixedLengthResponse(\n…                        )");
                            return mVarNewFixedLengthResponse6;
                        }
                        break;
                }
            }
        } else {
            switch (str2.hashCode()) {
                case -838846263:
                    if (str2.equals("update")) {
                        TrackEntity trackEntity = (TrackEntity) GsonUtils.fromJson(str3, TrackEntity.class);
                        k.b(null, new AnonymousClass2(trackEntity, null), 1, null);
                        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_TRACK_DETAIL).put(trackEntity.getId()));
                        a.m mVarNewFixedLengthResponse7 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                        Intrinsics.i(mVarNewFixedLengthResponse7, "newFixedLengthResponse(\n…                        )");
                        return mVarNewFixedLengthResponse7;
                    }
                    break;
                case 96417:
                    if (str2.equals(EasyDriveProp.APP_ADD)) {
                        TrackEntity trackEntity2 = (TrackEntity) GsonUtils.fromJson(str3, TrackEntity.class);
                        k.b(null, new AnonymousClass1(trackEntity2, null), 1, null);
                        EventBus.getDefault().post(new MessageEvent(MessageType.MODIFY_TRACK_DETAIL).put(trackEntity2.getId()));
                        a.m mVarNewFixedLengthResponse8 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                        Intrinsics.i(mVarNewFixedLengthResponse8, "newFixedLengthResponse(\n…                        )");
                        return mVarNewFixedLengthResponse8;
                    }
                    break;
                case 99339:
                    if (str2.equals(EasyDriveProp.APP_DEL)) {
                        String str5 = (String) listD0.get(2);
                        k.b(null, new AnonymousClass3(str5, null), 1, null);
                        EventBus.getDefault().post(new MessageEvent(MessageType.DELETE_TRACK).put(str5));
                        a.m mVarNewFixedLengthResponse9 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "")));
                        Intrinsics.i(mVarNewFixedLengthResponse9, "newFixedLengthResponse(\n…                        )");
                        return mVarNewFixedLengthResponse9;
                    }
                    break;
                case 102230:
                    if (str2.equals("get")) {
                        a.m mVarNewFixedLengthResponse10 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "", (TrackEntity) k.b(null, new MapTrackHttpServer$serve$trackItem$1((String) listD0.get(2), null), 1, null))));
                        Intrinsics.i(mVarNewFixedLengthResponse10, "newFixedLengthResponse(\n…                        )");
                        return mVarNewFixedLengthResponse10;
                    }
                    break;
                case 3322014:
                    if (str2.equals("list")) {
                        a.m mVarNewFixedLengthResponse11 = a.newFixedLengthResponse(a.m.c.OK, "application/json", GsonUtils.toJson(new ApiResponse(0, "", (List) k.b(null, new MapTrackHttpServer$serve$trackList$1(null), 1, null))));
                        Intrinsics.i(mVarNewFixedLengthResponse11, "newFixedLengthResponse(\n…                        )");
                        return mVarNewFixedLengthResponse11;
                    }
                    break;
            }
        }
        a.m mVarNewChunkedResponse = a.newChunkedResponse(a.m.c.NOT_FOUND, null, null);
        Intrinsics.i(mVarNewChunkedResponse, "newChunkedResponse(\n    …           null\n        )");
        return mVarNewChunkedResponse;
    }
}
