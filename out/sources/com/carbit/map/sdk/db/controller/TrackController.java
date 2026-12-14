package com.carbit.map.sdk.db.controller;

import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.db.DatabaseManager;
import com.carbit.map.sdk.db.dao.TrackDao;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.TrackEntityKt;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.enums.LayerColorType;
import com.carbit.map.sdk.utils.TrackUtil;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\\\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fJ\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0004J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0019J\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/carbit/map/sdk/db/controller/TrackController;", "", "()V", "TAG", "", TrackController.TRACK_INDEX, EasyDriveProp.APP_ADD, "", "id", "name", "distance", "", "duration", "", "trackingRoute", "", "Lcom/mapbox/geojson/Point;", "owner", "nickname", HttpConstants.AVATAR, "time", "feature", "isPlan", "", "getAll", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "getAllVisible", "getEntityById", "getEntityByLogAndPlan", "isLog", "remove", "entity", "update", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TrackController {

    @NotNull
    public static final TrackController INSTANCE = new TrackController();

    @NotNull
    private static final String TAG = "TrackController";

    @NotNull
    public static final String TRACK_INDEX = "TRACK_INDEX";

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$add$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$add$1", f = "TrackController.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $distance;
        final /* synthetic */ long $duration;
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;
        final /* synthetic */ List<Point> $trackingRoute;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, List<Point> list, String str2, long j7, double d7, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$trackingRoute = list;
            this.$name = str2;
            this.$duration = j7;
            this.$distance = d7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$id, this.$trackingRoute, this.$name, this.$duration, this.$distance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            String id;
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                long time = new Date().getTime();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("id", this.$id);
                TrackUtil trackUtil = TrackUtil.INSTANCE;
                jsonObject.addProperty("distance", Boxing.b(trackUtil.getDistance()));
                jsonObject.addProperty("duration", Boxing.e(trackUtil.getDuration()));
                jsonObject.addProperty("time", Boxing.e(time));
                Feature feature = Feature.fromGeometry(LineString.fromLngLats(this.$trackingRoute), jsonObject, this.$id);
                Intrinsics.i(feature, "feature");
                TrackEntityKt.setTrackName(feature, this.$name);
                TrackEntityKt.setTrackColor(feature, LayerColorType.BLUE);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                TrackEntity[] trackEntityArr = new TrackEntity[1];
                String str = this.$id;
                String str2 = this.$name;
                CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
                if (loginUserInfo == null || (id = loginUserInfo.getId()) == null) {
                    id = "";
                }
                LoginUserInfo loginUserInfo2 = carbitMapSDK.getLoginUserInfo();
                String nickName = loginUserInfo2 == null ? null : loginUserInfo2.getNickName();
                LoginUserInfo loginUserInfo3 = carbitMapSDK.getLoginUserInfo();
                String avatar = loginUserInfo3 != null ? loginUserInfo3.getAvatar() : null;
                long j7 = this.$duration;
                double d7 = this.$distance;
                String json = feature.toJson();
                Intrinsics.i(json, "feature.toJson()");
                trackEntityArr[0] = new TrackEntity(str, str2, id, nickName, avatar, time, j7, d7, json, true, true, false, time);
                this.label = 1;
                if (trackDao.insert(trackEntityArr, this) == objC) {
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

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$add$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$add$2", f = "TrackController.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $avatar;
        final /* synthetic */ double $distance;
        final /* synthetic */ long $duration;
        final /* synthetic */ String $feature;
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isPlan;
        final /* synthetic */ String $name;
        final /* synthetic */ String $nickname;
        final /* synthetic */ String $owner;
        final /* synthetic */ long $time;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, String str5, long j7, long j8, double d7, String str6, boolean z6, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$name = str2;
            this.$owner = str3;
            this.$nickname = str4;
            this.$avatar = str5;
            this.$time = j7;
            this.$duration = j8;
            this.$distance = d7;
            this.$feature = str6;
            this.$isPlan = z6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$id, this.$name, this.$owner, this.$nickname, this.$avatar, this.$time, this.$duration, this.$distance, this.$feature, this.$isPlan, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                String str = this.$id;
                String str2 = this.$name;
                String str3 = this.$owner;
                String str4 = this.$nickname;
                String str5 = this.$avatar;
                long j7 = this.$time;
                TrackEntity[] trackEntityArr = {new TrackEntity(str, str2, str3, str4, str5, j7, this.$duration, this.$distance, this.$feature, false, false, this.$isPlan, j7, 1536, null)};
                this.label = 1;
                if (trackDao.insert(trackEntityArr, this) == objC) {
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

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$getAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$getAll$1", f = "TrackController.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class C04761 extends SuspendLambda implements Function2<n0, Continuation<? super List<TrackEntity>>, Object> {
        int label;

        C04761(Continuation<? super C04761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04761(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                this.label = 1;
                obj = trackDao.selectAll(this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<TrackEntity>> continuation) {
            return ((C04761) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$getAllVisible$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$getAllVisible$1", f = "TrackController.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    static final class C04771 extends SuspendLambda implements Function2<n0, Continuation<? super List<TrackEntity>>, Object> {
        int label;

        C04771(Continuation<? super C04771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04771(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                this.label = 1;
                obj = trackDao.selectByVisible(true, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                String geojson = ((TrackEntity) obj2).getGeojson();
                if (!(geojson == null || geojson.length() == 0)) {
                    arrayList.add(obj2);
                }
            }
            return CollectionsKt___CollectionsKt.U0(arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<TrackEntity>> continuation) {
            return ((C04771) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$getEntityById$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/carbit/map/sdk/db/entity/TrackEntity;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$getEntityById$1", f = "TrackController.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    static final class C04781 extends SuspendLambda implements Function2<n0, Continuation<? super TrackEntity>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04781(String str, Continuation<? super C04781> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04781(this.$id, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                String str = this.$id;
                this.label = 1;
                obj = trackDao.selectById(str, this);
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
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super TrackEntity> continuation) {
            return ((C04781) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$getEntityByLogAndPlan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$getEntityByLogAndPlan$1", f = "TrackController.kt", i = {}, l = {125, 127, 129}, m = "invokeSuspend", n = {}, s = {})
    static final class C04791 extends SuspendLambda implements Function2<n0, Continuation<? super List<TrackEntity>>, Object> {
        final /* synthetic */ boolean $isLog;
        final /* synthetic */ boolean $isPlan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04791(boolean z6, boolean z7, Continuation<? super C04791> continuation) {
            super(2, continuation);
            this.$isLog = z6;
            this.$isPlan = z7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04791(this.$isLog, this.$isPlan, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 != 0) {
                if (i7 == 1) {
                    ResultKt.b(obj);
                    return (List) obj;
                }
                if (i7 == 2) {
                    ResultKt.b(obj);
                    return (List) obj;
                }
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return (List) obj;
            }
            ResultKt.b(obj);
            boolean z6 = this.$isLog;
            if (z6 && this.$isPlan) {
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                boolean z7 = this.$isLog;
                boolean z8 = this.$isPlan;
                this.label = 1;
                obj = trackDao.selectByLogAndPlan(z7, z8, this);
                if (obj == objC) {
                    return objC;
                }
                return (List) obj;
            }
            if (z6) {
                TrackDao trackDao2 = DatabaseManager.INSTANCE.getDb().getTrackDao();
                boolean z9 = this.$isLog;
                this.label = 2;
                obj = trackDao2.selectByLog(z9, this);
                if (obj == objC) {
                    return objC;
                }
                return (List) obj;
            }
            if (!this.$isPlan) {
                return new ArrayList();
            }
            TrackDao trackDao3 = DatabaseManager.INSTANCE.getDb().getTrackDao();
            boolean z10 = this.$isPlan;
            this.label = 3;
            obj = trackDao3.selectByPlan(z10, this);
            if (obj == objC) {
                return objC;
            }
            return (List) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<TrackEntity>> continuation) {
            return ((C04791) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$remove$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$remove$1", f = "TrackController.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    static final class C04801 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TrackEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04801(TrackEntity trackEntity, Continuation<? super C04801> continuation) {
            super(2, continuation);
            this.$entity = trackEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04801(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                TrackEntity[] trackEntityArr = {this.$entity};
                this.label = 1;
                if (trackDao.delete(trackEntityArr, this) == objC) {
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
            return ((C04801) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.controller.TrackController$update$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.db.controller.TrackController$update$1", f = "TrackController.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class C04811 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TrackEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04811(TrackEntity trackEntity, Continuation<? super C04811> continuation) {
            super(2, continuation);
            this.$entity = trackEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04811(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                this.$entity.setUpdateTime(new Date().getTime());
                TrackDao trackDao = DatabaseManager.INSTANCE.getDb().getTrackDao();
                TrackEntity[] trackEntityArr = {this.$entity};
                this.label = 1;
                if (trackDao.update(trackEntityArr, this) == objC) {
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
            return ((C04811) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private TrackController() {
    }

    public final void add(@NotNull String id, @NotNull String name, double distance, long duration, @NotNull List<Point> trackingRoute) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(trackingRoute, "trackingRoute");
        k.b(null, new AnonymousClass1(id, trackingRoute, name, duration, distance, null), 1, null);
    }

    @NotNull
    public final List<TrackEntity> getAll() {
        return (List) k.b(null, new C04761(null), 1, null);
    }

    @NotNull
    public final List<TrackEntity> getAllVisible() {
        return (List) k.b(null, new C04771(null), 1, null);
    }

    @NotNull
    public final TrackEntity getEntityById(@NotNull String id) {
        Intrinsics.j(id, "id");
        return (TrackEntity) k.b(null, new C04781(id, null), 1, null);
    }

    @NotNull
    public final List<TrackEntity> getEntityByLogAndPlan(boolean isLog, boolean isPlan) {
        return (List) k.b(null, new C04791(isLog, isPlan, null), 1, null);
    }

    public final void remove(@NotNull TrackEntity entity) {
        Intrinsics.j(entity, "entity");
        k.b(null, new C04801(entity, null), 1, null);
    }

    public final void update(@NotNull TrackEntity entity) {
        Intrinsics.j(entity, "entity");
        k.b(null, new C04811(entity, null), 1, null);
    }

    public final void add(@NotNull String id, @NotNull String name, @NotNull String owner, @Nullable String nickname, @Nullable String avatar, long time, double distance, long duration, @NotNull String feature, boolean isPlan) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(owner, "owner");
        Intrinsics.j(feature, "feature");
        k.b(null, new AnonymousClass2(id, name, owner, nickname, avatar, time, duration, distance, feature, isPlan, null), 1, null);
    }
}
