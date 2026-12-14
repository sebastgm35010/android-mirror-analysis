package com.carbit.map.sdk;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.GroupOption;
import com.carbit.group.callback.LogCallback;
import com.carbit.http.data.ResponseTips;
import com.carbit.http.data.RetrofitManager;
import com.carbit.http.data.interceptor.CarbitInterceptor;
import com.carbit.map.sdk.broadcast.ConfigBroadcastReceiver;
import com.carbit.map.sdk.business.TrackObserver;
import com.carbit.map.sdk.entity.GPSLocation;
import com.carbit.map.sdk.entity.GroupMember;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.entity.NavigationInfo;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.enums.DistanceUnitType;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.ShowGroupMode;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.location.FakePointLocationProvider;
import com.carbit.map.sdk.location.FakeRouteLocationProvider;
import com.carbit.map.sdk.location.MapboxLocationProvider;
import com.carbit.map.sdk.service.MapService;
import com.carbit.map.sdk.utils.CarbitMapSearchEngine;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.carbit.map.sdk.utils.SunriseSunsetUtil;
import com.carbit.map.sdk.utils.TrackUtil;
import com.carbit.map.server.MapDataService;
import com.carbit.map.server.MapResourceUtil;
import com.carbit.skin.loader.SkinManager;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import com.umeng.analytics.AnalyticsConfig;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010Ä\u0002\u001a\u00020\u00072\b\u0010Å\u0002\u001a\u00030§\u0002J\u0007\u0010Æ\u0002\u001a\u00020\rJ\u001a\u0010Ç\u0002\u001a\u00020\u00072\b\u0010È\u0002\u001a\u00030É\u00022\u0007\u0010Ê\u0002\u001a\u00020\rJ\u0011\u0010Ë\u0002\u001a\u00020\u00072\b\u0010È\u0002\u001a\u00030É\u0002J%\u0010Ì\u0002\u001a\u00020\u00072\b\u0010Í\u0002\u001a\u00030Î\u00022\u0007\u0010Ï\u0002\u001a\u00020\u00042\t\b\u0002\u0010Ð\u0002\u001a\u00020\rJ\u0011\u0010Ñ\u0002\u001a\u00020\u00072\b\u0010Å\u0002\u001a\u00030§\u0002J0\u0010Ò\u0002\u001a\u00020\u00072\b\u0010Ñ\u0001\u001a\u00030¹\u00012\b\u0010Ð\u0001\u001a\u00030¹\u00012\u0013\u0010Ó\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070+J(\u0010Ô\u0002\u001a\u00020\u00072\b\u0010È\u0002\u001a\u00030É\u00022\u0015\u0010Õ\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010m\u0012\u0004\u0012\u00020\u00070+J\u0011\u0010Ö\u0002\u001a\u00020\u00072\b\u0010×\u0002\u001a\u00030Ø\u0002J\u0007\u0010Ù\u0002\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R4\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR&\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020$8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R7\u0010*\u001a\u001f\u0012\u0013\u0012\u00110$¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u0010\u0011R\u001a\u00106\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 R\u001a\u00109\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010\u0011R\u001a\u0010<\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u000f\"\u0004\b>\u0010\u0011R9\u0010?\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00100\"\u0004\bB\u00102R?\u0010C\u001a'\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020E\u0018\u00010D¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00100\"\u0004\bH\u00102R\u001a\u0010I\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010\u0011R\u001a\u0010L\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010'\"\u0004\bN\u0010)R\u001a\u0010O\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010'\"\u0004\bQ\u0010)R$\u0010R\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010\u0011R$\u0010T\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u000f\"\u0004\bU\u0010\u0011R\u0011\u0010V\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bV\u0010\u000fR\u001a\u0010W\u001a\u00020XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001a\u0010]\u001a\u00020XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010\\R\u001c\u0010`\u001a\u0004\u0018\u00010aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001a\u0010f\u001a\u00020gX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001c\u0010l\u001a\u0004\u0018\u00010mX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010s\u001a\u0004\u0018\u00010r2\b\u0010\u001b\u001a\u0004\u0018\u00010r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR,\u0010x\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\u00070+0yX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R \u0010~\u001a\u0004\u0018\u00010\u007fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R/\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010\u0084\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001d\u0010\u008a\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u001e\"\u0005\b\u008c\u0001\u0010 R/\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00012\t\u0010\u001b\u001a\u0005\u0018\u00010\u008d\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R<\u0010\u0093\u0001\u001a!\u0012\u0015\u0012\u00130\u008d\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u008e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u00100\"\u0005\b\u0095\u0001\u00102R;\u0010\u0096\u0001\u001a \u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u00100\"\u0005\b\u0099\u0001\u00102R:\u0010\u009a\u0001\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(T\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u00100\"\u0005\b\u009c\u0001\u00102RZ\u0010\u009d\u0001\u001a?\u00123\u00121\u0012\u0017\u0012\u0015\u0018\u00010\u0084\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0085\u0001\u0012\u0004\u0012\u00020\u00070+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u00100\"\u0005\b \u0001\u00102RA\u0010¡\u0001\u001a&\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u00100\"\u0005\b£\u0001\u00102R\u001d\u0010¤\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u000f\"\u0005\b¦\u0001\u0010\u0011R\u001f\u0010§\u0001\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u001e\"\u0005\b©\u0001\u0010 R\u001d\u0010ª\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u000f\"\u0005\b¬\u0001\u0010\u0011R\u001f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u001e\"\u0005\b¯\u0001\u0010 Rr\u0010°\u0001\u001aU\u0012\u0015\u0012\u00130²\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(³\u0001\u00121\u0012/\u0012\u0015\u0012\u00130²\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(³\u0001\u0012\u0004\u0012\u00020\u00070+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010±\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001RU\u0010¸\u0001\u001a8\u0012\u0015\u0012\u00130¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(º\u0001\u0012\u0014\u0012\u00120$¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(»\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010±\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010µ\u0001\"\u0006\b½\u0001\u0010·\u0001R'\u0010¾\u0001\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020$@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0001\u0010'\"\u0005\bÀ\u0001\u0010)R\u001d\u0010Á\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010\u000f\"\u0005\bÃ\u0001\u0010\u0011R\u001d\u0010Ä\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÅ\u0001\u0010\u000f\"\u0005\bÆ\u0001\u0010\u0011R\u001d\u0010Ç\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÈ\u0001\u0010\u000f\"\u0005\bÉ\u0001\u0010\u0011R\u001d\u0010Ê\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bË\u0001\u0010\u000f\"\u0005\bÌ\u0001\u0010\u0011RÀ\u0001\u0010Í\u0001\u001a¢\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ï\u0001\u0012I\u0012G\u0012\u0015\u0012\u00130¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ð\u0001\u0012\u0015\u0012\u00130¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ñ\u0001\u0012\u0004\u0012\u00020\u00070±\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ò\u0001\u00124\u00122\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ó\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010Î\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001RÒ\u0001\u0010Ø\u0001\u001a´\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ú\u0001\u0012\u0017\u0012\u0015\u0018\u00010¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ð\u0001\u0012\u0017\u0012\u0015\u0018\u00010¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ñ\u0001\u0012)\u0012'\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Û\u0001\u0018\u00010D\u0012\u0004\u0012\u00020\u00070+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ò\u0001\u00124\u00122\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ó\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010Ù\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÜ\u0001\u0010Ý\u0001\"\u0006\bÞ\u0001\u0010ß\u0001RÒ\u0001\u0010à\u0001\u001a´\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(á\u0001\u0012\u0017\u0012\u0015\u0018\u00010¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ð\u0001\u0012\u0017\u0012\u0015\u0018\u00010¹\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ñ\u0001\u0012)\u0012'\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Û\u0001\u0018\u00010D\u0012\u0004\u0012\u00020\u00070+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ò\u0001\u00124\u00122\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(Ó\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010Ù\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bâ\u0001\u0010Ý\u0001\"\u0006\bã\u0001\u0010ß\u0001R\u001d\u0010ä\u0001\u001a\u00020$X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bå\u0001\u0010'\"\u0005\bæ\u0001\u0010)R\u001d\u0010ç\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bè\u0001\u0010\u000f\"\u0005\bé\u0001\u0010\u0011Rþ\u0002\u0010ò\u0001\u001a«\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ì\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(í\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(î\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ï\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ð\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ñ\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010ê\u00012°\u0001\u0010\u001b\u001a«\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ì\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(í\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(î\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ï\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ð\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ñ\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010ê\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R+\u0010ø\u0001\u001a\u00030÷\u00012\u0007\u0010\u001b\u001a\u00030÷\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001Rg\u0010ý\u0001\u001a\"\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+2&\u0010\u001b\u001a\"\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bþ\u0001\u00100\"\u0005\bÿ\u0001\u00102R\u001d\u0010\u0080\u0002\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0002\u0010\u000f\"\u0005\b\u0082\u0002\u0010\u0011RÄ\u0001\u0010\u0083\u0002\u001a¦\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ì\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(î\u0001\u0012\u0017\u0012\u0015\u0018\u00010ë\u0001¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ï\u0001\u00120\u0012.\u0012\u0014\u0012\u00120g¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0084\u0002\u0012\u0004\u0012\u00020\u00070+¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ð\u0001\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(ñ\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010Ù\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0002\u0010Ý\u0001\"\u0006\b\u0086\u0002\u0010ß\u0001R\u001d\u0010\u0087\u0002\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010\u000f\"\u0005\b\u0089\u0002\u0010\u0011Rc\u0010\u008a\u0002\u001a \u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+2$\u0010\u001b\u001a \u0012\u0014\u0012\u00120\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0002\u00100\"\u0005\b\u008c\u0002\u00102R \u0010\u008d\u0002\u001a\u00030\u008e\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002\"\u0006\b\u0091\u0002\u0010\u0092\u0002R:\u0010\u0093\u0002\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(R\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0002\u00100\"\u0005\b\u0095\u0002\u00102R'\u0010\u0096\u0002\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0002\u0010\u000f\"\u0005\b\u0098\u0002\u0010\u0011R%\u0010\u0099\u0002\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0002\u0010\t\"\u0005\b\u009b\u0002\u0010\u000bR\u000f\u0010\u009c\u0002\u001a\u00020XX\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010\u009d\u0002\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0002\u0010\u000f\"\u0005\b\u009f\u0002\u0010\u0011R\u001d\u0010 \u0002\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0002\u0010\u000f\"\u0005\b¢\u0002\u0010\u0011R\u001d\u0010£\u0002\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0002\u0010\u000f\"\u0005\b¥\u0002\u0010\u0011R$\u0010¦\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020yX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0002\u0010{\"\u0005\b©\u0002\u0010}R%\u0010ª\u0002\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0002\u0010\t\"\u0005\b¬\u0002\u0010\u000bR\u001f\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0002\u0010\u001e\"\u0005\b¯\u0002\u0010 RA\u0010°\u0002\u001a&\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0002\u00100\"\u0005\b²\u0002\u00102RA\u0010³\u0002\u001a&\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0002\u00100\"\u0005\bµ\u0002\u00102Rr\u0010¶\u0002\u001aU\u0012\u0014\u0012\u00120\r¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(·\u0002\u0012\u0016\u0012\u0014\u0018\u00010\u0004¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(¸\u0002\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010Î\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¹\u0002\u0010Õ\u0001\"\u0006\bº\u0002\u0010×\u0001RA\u0010»\u0002\u001a&\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0002\u00100\"\u0005\b½\u0002\u00102RA\u0010¾\u0002\u001a&\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0002\u00100\"\u0005\bÀ\u0002\u00102RY\u0010Á\u0002\u001a<\u0012\u0013\u0012\u00110$¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\r\b,\u0012\t\b-\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010±\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÂ\u0002\u0010µ\u0001\"\u0006\bÃ\u0002\u0010·\u0001¨\u0006Ú\u0002"}, d2 = {"Lcom/carbit/map/sdk/CarbitMapSDK;", "", "()V", "KEY_REQ_ROUTER_TYPE", "", "aboutOnClickListener", "Lkotlin/Function0;", "", "getAboutOnClickListener", "()Lkotlin/jvm/functions/Function0;", "setAboutOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "autoShowKeyboard", "", "getAutoShowKeyboard", "()Z", "setAutoShowKeyboard", "(Z)V", "circularMeter", "getCircularMeter", "setCircularMeter", "defaultMapStyle", "Lcom/carbit/map/sdk/enums/MapStyle;", "getDefaultMapStyle", "()Lcom/carbit/map/sdk/enums/MapStyle;", "setDefaultMapStyle", "(Lcom/carbit/map/sdk/enums/MapStyle;)V", EasyDriveProp.VALUE, "deviceId", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "dismissLoadingCallback", "getDismissLoadingCallback", "setDismissLoadingCallback", "", "distanceUnitType", "getDistanceUnitType", "()I", "setDistanceUnitType", "(I)V", "distanceUnitTypeCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "type", "getDistanceUnitTypeCallback", "()Lkotlin/jvm/functions/Function1;", "setDistanceUnitTypeCallback", "(Lkotlin/jvm/functions/Function1;)V", "fakeNavigation", "getFakeNavigation", "setFakeNavigation", "fileProviderAuthorities", "getFileProviderAuthorities", "setFileProviderAuthorities", "fixedPlaceEnable", "getFixedPlaceEnable", "setFixedPlaceEnable", "groupEnable", "getGroupEnable", "setGroupEnable", "groupInfoCallback", "groupId", "getGroupInfoCallback", "setGroupInfoCallback", "groupMemberCallback", "", "Lcom/carbit/map/sdk/entity/GroupMember;", "list", "getGroupMemberCallback", "setGroupMemberCallback", "groupRadioEnable", "getGroupRadioEnable", "setGroupRadioEnable", "hudLayoutMargin", "getHudLayoutMargin", "setHudLayoutMargin", "hudLayoutWidth", "getHudLayoutWidth", "setHudLayoutWidth", "isDarkMode", "setDarkMode", "isNavigation", "setNavigation", "isSearchBox", "lastGpsLocationTime", "", "getLastGpsLocationTime", "()J", "setLastGpsLocationTime", "(J)V", "lastLocationTime", "getLastLocationTime", "setLastLocationTime", EasyDriveProp.LOC, "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "setLocation", "(Landroid/location/Location;)V", "locationBearing", "", "getLocationBearing", "()F", "setLocationBearing", "(F)V", "locationGps", "Lcom/carbit/map/sdk/entity/GPSLocation;", "getLocationGps", "()Lcom/carbit/map/sdk/entity/GPSLocation;", "setLocationGps", "(Lcom/carbit/map/sdk/entity/GPSLocation;)V", "Lcom/mapbox/geojson/Point;", "locationPoint", "getLocationPoint", "()Lcom/mapbox/geojson/Point;", "setLocationPoint", "(Lcom/mapbox/geojson/Point;)V", "locationPointChangedListeners", "", "getLocationPointChangedListeners", "()Ljava/util/List;", "setLocationPointChangedListeners", "(Ljava/util/List;)V", "locationProvider", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "getLocationProvider", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "setLocationProvider", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;)V", "Lcom/carbit/map/sdk/entity/LoginUserInfo;", "loginUserInfo", "getLoginUserInfo", "()Lcom/carbit/map/sdk/entity/LoginUserInfo;", "setLoginUserInfo", "(Lcom/carbit/map/sdk/entity/LoginUserInfo;)V", "mapboxAccessToken", "getMapboxAccessToken", "setMapboxAccessToken", "Lcom/carbit/map/sdk/entity/NavigationInfo;", "navigationInfo", "getNavigationInfo", "()Lcom/carbit/map/sdk/entity/NavigationInfo;", "setNavigationInfo", "(Lcom/carbit/map/sdk/entity/NavigationInfo;)V", "navigationInfoCallback", "getNavigationInfoCallback", "setNavigationInfoCallback", "navigationSpeechCallback", NotificationCompat.CATEGORY_MESSAGE, "getNavigationSpeechCallback", "setNavigationSpeechCallback", "navigationStateCallback", "getNavigationStateCallback", "setNavigationStateCallback", "needAccountLogin", "doNext", "getNeedAccountLogin", "setNeedAccountLogin", "needDeviceLogin", "getNeedDeviceLogin", "setNeedDeviceLogin", "offlineEnable", "getOfflineEnable", "setOfflineEnable", "offlinePeriod", "getOfflinePeriod", "setOfflinePeriod", "onlineEnable", "getOnlineEnable", "setOnlineEnable", "onlinePeriod", "getOnlinePeriod", "setOnlinePeriod", "openFileManager", "Lkotlin/Function2;", "Landroid/content/Intent;", "intent", "getOpenFileManager", "()Lkotlin/jvm/functions/Function2;", "setOpenFileManager", "(Lkotlin/jvm/functions/Function2;)V", "radioSettingCallback", "", "frequency", "colorCode", "getRadioSettingCallback", "setRadioSettingCallback", "requestRouteType", "getRequestRouteType", "setRequestRouteType", "rightLimit", "getRightLimit", "setRightLimit", "routeTypeEnable", "getRouteTypeEnable", "setRouteTypeEnable", "saveNavigationRecorder", "getSaveNavigationRecorder", "setSaveNavigationRecorder", "saveNavigationRecorderLimit", "getSaveNavigationRecorderLimit", "setSaveNavigationRecorderLimit", "searchPointByIdCallback", "Lkotlin/Function3;", "id", EasyDriveProp.LAT, EasyDriveProp.LIT, "onResponse", "onError", "getSearchPointByIdCallback", "()Lkotlin/jvm/functions/Function3;", "setSearchPointByIdCallback", "(Lkotlin/jvm/functions/Function3;)V", "searchResultByCategoryCallback", "Lkotlin/Function5;", "category", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "getSearchResultByCategoryCallback", "()Lkotlin/jvm/functions/Function5;", "setSearchResultByCategoryCallback", "(Lkotlin/jvm/functions/Function5;)V", "searchResultByKeyCallback", "key", "getSearchResultByKeyCallback", "setSearchResultByKeyCallback", "settingStyleSpanCount", "getSettingStyleSpanCount", "setSettingStyleSpanCount", "showAbout", "getShowAbout", "setShowAbout", "Lkotlin/Function6;", "", H5PersonalNormalWebCover.KEY_TITLE, "content", "confirmBtnText", "cancelBtnText", "confirmListener", "cancelListener", "showConfirmDialog", "getShowConfirmDialog", "()Lkotlin/jvm/functions/Function6;", "setShowConfirmDialog", "(Lkotlin/jvm/functions/Function6;)V", "Lcom/carbit/map/sdk/enums/ShowGroupMode;", "showGroupMode", "getShowGroupMode", "()Lcom/carbit/map/sdk/enums/ShowGroupMode;", "setShowGroupMode", "(Lcom/carbit/map/sdk/enums/ShowGroupMode;)V", "showLoadingCallback", "getShowLoadingCallback", "setShowLoadingCallback", "showMapUpdate", "getShowMapUpdate", "setShowMapUpdate", "showRatingBarConfirmDialog", "rating", "getShowRatingBarConfirmDialog", "setShowRatingBarConfirmDialog", "showSettingDistanceUnit", "getShowSettingDistanceUnit", "setShowSettingDistanceUnit", "showToastCallback", "getShowToastCallback", "setShowToastCallback", "showTrackMode", "Lcom/carbit/map/sdk/enums/ShowTrackMode;", "getShowTrackMode", "()Lcom/carbit/map/sdk/enums/ShowTrackMode;", "setShowTrackMode", "(Lcom/carbit/map/sdk/enums/ShowTrackMode;)V", "skinChangedListeners", "getSkinChangedListeners", "setSkinChangedListeners", "skinEnable", "getSkinEnable", "setSkinEnable", "startNaviOnclickListener", "getStartNaviOnclickListener", "setStartNaviOnclickListener", AnalyticsConfig.RTD_START_TIME, "supportAutoTrack", "getSupportAutoTrack", "setSupportAutoTrack", "supportDem3D", "getSupportDem3D", "setSupportDem3D", "trackFollowEnable", "getTrackFollowEnable", "setTrackFollowEnable", "trackObservers", "Lcom/carbit/map/sdk/business/TrackObserver;", "getTrackObservers", "setTrackObservers", "userAgreementOnClickListener", "getUserAgreementOnClickListener", "setUserAgreementOnClickListener", "uuid", "getUuid", "setUuid", "verifyGroupPermissionBlock", "getVerifyGroupPermissionBlock", "setVerifyGroupPermissionBlock", "verifyNavigationPermissionBlock", "getVerifyNavigationPermissionBlock", "setVerifyNavigationPermissionBlock", "verifyOfflineRightsBlock", "verifyWifi", "verifyWifiMsg", "getVerifyOfflineRightsBlock", "setVerifyOfflineRightsBlock", "verifyOnlineRightsBlock", "getVerifyOnlineRightsBlock", "setVerifyOnlineRightsBlock", "verifyStoragePermissionBlock", "getVerifyStoragePermissionBlock", "setVerifyStoragePermissionBlock", "verifyTrackPermissionBlock", "getVerifyTrackPermissionBlock", "setVerifyTrackPermissionBlock", "addTrackObserver", "trackObserver", "hasLocation", "initLogConfig", "context", "Landroid/content/Context;", javax.jmdns.BuildConfig.BUILD_TYPE, "initMapResource", "initializeMapbox", "app", "Landroid/app/Application;", "token", "isDebug", "removeTrackObserver", "searchAddressForPoint", "callback", "startLocationOnce", "fuc", "startMapDataService", EasyDriveProp.ACTIVITY, "Landroid/app/Activity;", "stopTracking", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarbitMapSDK {

    @NotNull
    public static final String KEY_REQ_ROUTER_TYPE = "key_req_router_type";

    @Nullable
    private static Function0<Unit> aboutOnClickListener;
    private static boolean circularMeter;

    @Nullable
    private static String deviceId;

    @Nullable
    private static Function0<Unit> dismissLoadingCallback;
    private static int distanceUnitType;

    @Nullable
    private static Function1<? super Integer, Unit> distanceUnitTypeCallback;
    private static boolean fakeNavigation;
    private static boolean fixedPlaceEnable;

    @Nullable
    private static Function1<? super String, Unit> groupInfoCallback;

    @Nullable
    private static Function1<? super List<GroupMember>, Unit> groupMemberCallback;
    private static boolean groupRadioEnable;
    private static int hudLayoutMargin;
    private static int hudLayoutWidth;
    private static boolean isDarkMode;
    private static boolean isNavigation;

    @Nullable
    private static Location location;
    private static float locationBearing;

    @Nullable
    private static GPSLocation locationGps;

    @Nullable
    private static Point locationPoint;

    @Nullable
    private static LocationProvider locationProvider;

    @Nullable
    private static LoginUserInfo loginUserInfo;

    @Nullable
    private static NavigationInfo navigationInfo;

    @Nullable
    private static Function1<? super NavigationInfo, Unit> navigationInfoCallback;

    @Nullable
    private static Function1<? super String, Unit> navigationSpeechCallback;

    @Nullable
    private static Function1<? super Boolean, Unit> navigationStateCallback;

    @Nullable
    private static Function1<? super Function1<? super LoginUserInfo, Unit>, Unit> needAccountLogin;

    @Nullable
    private static Function1<? super Function0<Unit>, Unit> needDeviceLogin;

    @Nullable
    private static String offlinePeriod;

    @Nullable
    private static String onlinePeriod;

    @Nullable
    private static Function2<? super Intent, ? super Function1<? super Intent, Unit>, Unit> openFileManager;

    @Nullable
    private static Function2<? super Double, ? super Integer, Unit> radioSettingCallback;
    private static int requestRouteType;
    private static boolean routeTypeEnable;
    private static boolean saveNavigationRecorder;
    private static boolean saveNavigationRecorderLimit;

    @Nullable
    private static Function3<? super String, ? super Function2<? super Double, ? super Double, Unit>, ? super Function1<? super String, Unit>, Unit> searchPointByIdCallback;

    @Nullable
    private static Function5<? super String, ? super Double, ? super Double, ? super Function1<? super List<SearchResultItem>, Unit>, ? super Function1<? super String, Unit>, Unit> searchResultByCategoryCallback;

    @Nullable
    private static Function5<? super String, ? super Double, ? super Double, ? super Function1<? super List<SearchResultItem>, Unit>, ? super Function1<? super String, Unit>, Unit> searchResultByKeyCallback;
    private static boolean showAbout;

    @Nullable
    private static Function6<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function0<Unit>, ? super Function0<Unit>, Unit> showConfirmDialog;

    @Nullable
    private static Function1<? super String, Unit> showLoadingCallback;

    @Nullable
    private static Function5<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function1<? super Float, Unit>, ? super Function0<Unit>, Unit> showRatingBarConfirmDialog;

    @Nullable
    private static Function1<? super String, Unit> showToastCallback;

    @Nullable
    private static Function1<? super Boolean, Unit> skinChangedListeners;
    private static boolean skinEnable;

    @Nullable
    private static Function0<Boolean> startNaviOnclickListener;
    private static long startTime;

    @Nullable
    private static Function0<Unit> userAgreementOnClickListener;

    @Nullable
    private static String uuid;

    @Nullable
    private static Function1<? super Function0<Unit>, Unit> verifyGroupPermissionBlock;

    @Nullable
    private static Function1<? super Function0<Unit>, Unit> verifyNavigationPermissionBlock;

    @Nullable
    private static Function3<? super Boolean, ? super String, ? super Function0<Unit>, Unit> verifyOfflineRightsBlock;

    @Nullable
    private static Function1<? super Function0<Unit>, Unit> verifyOnlineRightsBlock;

    @Nullable
    private static Function1<? super Function0<Unit>, Unit> verifyStoragePermissionBlock;

    @Nullable
    private static Function2<? super Integer, ? super Function0<Unit>, Unit> verifyTrackPermissionBlock;

    @NotNull
    public static final CarbitMapSDK INSTANCE = new CarbitMapSDK();

    @NotNull
    private static String mapboxAccessToken = "";
    private static boolean offlineEnable = true;
    private static boolean onlineEnable = true;
    private static boolean rightLimit = true;
    private static boolean groupEnable = true;
    private static int settingStyleSpanCount = 4;
    private static boolean supportDem3D = true;

    @NotNull
    private static ShowTrackMode showTrackMode = ShowTrackMode.NONE;

    @NotNull
    private static ShowGroupMode showGroupMode = ShowGroupMode.NONE;
    private static boolean trackFollowEnable = true;

    @NotNull
    private static String fileProviderAuthorities = "";
    private static boolean autoShowKeyboard = true;
    private static long lastLocationTime = new Date().getTime();
    private static long lastGpsLocationTime = new Date().getTime();
    private static boolean supportAutoTrack = true;

    @NotNull
    private static List<Function1<Point, Unit>> locationPointChangedListeners = new ArrayList();

    @NotNull
    private static MapStyle defaultMapStyle = MapStyle.DEFAULT;
    private static boolean showSettingDistanceUnit = true;
    private static boolean showMapUpdate = true;

    @NotNull
    private static List<TrackObserver> trackObservers = new ArrayList();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkinType.values().length];
            iArr[SkinType.AUTOMATIC.ordinal()] = 1;
            iArr[SkinType.DARK.ordinal()] = 2;
            iArr[SkinType.LIGHT.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CarbitMapSDK() {
    }

    public static /* synthetic */ void initializeMapbox$default(CarbitMapSDK carbitMapSDK, Application application, String str, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        carbitMapSDK.initializeMapbox(application, str, z6);
    }

    public final void addTrackObserver(@NotNull TrackObserver trackObserver) {
        Intrinsics.j(trackObserver, "trackObserver");
        trackObservers.add(trackObserver);
    }

    @Nullable
    public final Function0<Unit> getAboutOnClickListener() {
        return aboutOnClickListener;
    }

    public final boolean getAutoShowKeyboard() {
        return autoShowKeyboard;
    }

    public final boolean getCircularMeter() {
        return circularMeter;
    }

    @NotNull
    public final MapStyle getDefaultMapStyle() {
        return defaultMapStyle;
    }

    @Nullable
    public final String getDeviceId() {
        String string = SPUtils.getInstance().getString(ConfigBroadcastReceiver.KEY_CONFIG_DEVICE_ID, null);
        if (string == null) {
            string = "";
        }
        CarbitInterceptor.deviceId = string;
        return string;
    }

    @Nullable
    public final Function0<Unit> getDismissLoadingCallback() {
        return dismissLoadingCallback;
    }

    public final int getDistanceUnitType() {
        return MapSettingUtil.INSTANCE.getDistanceUnit().ordinal();
    }

    @Nullable
    public final Function1<Integer, Unit> getDistanceUnitTypeCallback() {
        return distanceUnitTypeCallback;
    }

    public final boolean getFakeNavigation() {
        return fakeNavigation;
    }

    @NotNull
    public final String getFileProviderAuthorities() {
        return fileProviderAuthorities;
    }

    public final boolean getFixedPlaceEnable() {
        return fixedPlaceEnable;
    }

    public final boolean getGroupEnable() {
        return groupEnable;
    }

    @Nullable
    public final Function1<String, Unit> getGroupInfoCallback() {
        return groupInfoCallback;
    }

    @Nullable
    public final Function1<List<GroupMember>, Unit> getGroupMemberCallback() {
        return groupMemberCallback;
    }

    public final boolean getGroupRadioEnable() {
        return groupRadioEnable;
    }

    public final int getHudLayoutMargin() {
        return hudLayoutMargin;
    }

    public final int getHudLayoutWidth() {
        return hudLayoutWidth;
    }

    public final long getLastGpsLocationTime() {
        return lastGpsLocationTime;
    }

    public final long getLastLocationTime() {
        return lastLocationTime;
    }

    @Nullable
    public final Location getLocation() {
        return location;
    }

    public final float getLocationBearing() {
        return locationBearing;
    }

    @Nullable
    public final GPSLocation getLocationGps() {
        return locationGps;
    }

    @Nullable
    public final Point getLocationPoint() {
        return locationPoint;
    }

    @NotNull
    public final List<Function1<Point, Unit>> getLocationPointChangedListeners() {
        return locationPointChangedListeners;
    }

    @Nullable
    public final LocationProvider getLocationProvider() {
        return locationProvider;
    }

    @Nullable
    public final LoginUserInfo getLoginUserInfo() {
        return loginUserInfo;
    }

    @NotNull
    public final String getMapboxAccessToken() {
        return mapboxAccessToken;
    }

    @Nullable
    public final NavigationInfo getNavigationInfo() {
        return navigationInfo;
    }

    @Nullable
    public final Function1<NavigationInfo, Unit> getNavigationInfoCallback() {
        return navigationInfoCallback;
    }

    @Nullable
    public final Function1<String, Unit> getNavigationSpeechCallback() {
        return navigationSpeechCallback;
    }

    @Nullable
    public final Function1<Boolean, Unit> getNavigationStateCallback() {
        return navigationStateCallback;
    }

    @Nullable
    public final Function1<Function1<? super LoginUserInfo, Unit>, Unit> getNeedAccountLogin() {
        return needAccountLogin;
    }

    @Nullable
    public final Function1<Function0<Unit>, Unit> getNeedDeviceLogin() {
        return needDeviceLogin;
    }

    public final boolean getOfflineEnable() {
        return offlineEnable;
    }

    @Nullable
    public final String getOfflinePeriod() {
        return offlinePeriod;
    }

    public final boolean getOnlineEnable() {
        return onlineEnable;
    }

    @Nullable
    public final String getOnlinePeriod() {
        return onlinePeriod;
    }

    @Nullable
    public final Function2<Intent, Function1<? super Intent, Unit>, Unit> getOpenFileManager() {
        return openFileManager;
    }

    @Nullable
    public final Function2<Double, Integer, Unit> getRadioSettingCallback() {
        return radioSettingCallback;
    }

    public final int getRequestRouteType() {
        return requestRouteType;
    }

    public final boolean getRightLimit() {
        return rightLimit;
    }

    public final boolean getRouteTypeEnable() {
        return routeTypeEnable;
    }

    public final boolean getSaveNavigationRecorder() {
        return saveNavigationRecorder;
    }

    public final boolean getSaveNavigationRecorderLimit() {
        return saveNavigationRecorderLimit;
    }

    @Nullable
    public final Function3<String, Function2<? super Double, ? super Double, Unit>, Function1<? super String, Unit>, Unit> getSearchPointByIdCallback() {
        return searchPointByIdCallback;
    }

    @Nullable
    public final Function5<String, Double, Double, Function1<? super List<SearchResultItem>, Unit>, Function1<? super String, Unit>, Unit> getSearchResultByCategoryCallback() {
        return searchResultByCategoryCallback;
    }

    @Nullable
    public final Function5<String, Double, Double, Function1<? super List<SearchResultItem>, Unit>, Function1<? super String, Unit>, Unit> getSearchResultByKeyCallback() {
        return searchResultByKeyCallback;
    }

    public final int getSettingStyleSpanCount() {
        return settingStyleSpanCount;
    }

    public final boolean getShowAbout() {
        return showAbout;
    }

    @Nullable
    public final Function6<CharSequence, CharSequence, CharSequence, CharSequence, Function0<Unit>, Function0<Unit>, Unit> getShowConfirmDialog() {
        return showConfirmDialog;
    }

    @NotNull
    public final ShowGroupMode getShowGroupMode() {
        return showGroupMode;
    }

    @Nullable
    public final Function1<String, Unit> getShowLoadingCallback() {
        return showLoadingCallback;
    }

    public final boolean getShowMapUpdate() {
        return showMapUpdate;
    }

    @Nullable
    public final Function5<CharSequence, CharSequence, CharSequence, Function1<? super Float, Unit>, Function0<Unit>, Unit> getShowRatingBarConfirmDialog() {
        return showRatingBarConfirmDialog;
    }

    public final boolean getShowSettingDistanceUnit() {
        return showSettingDistanceUnit;
    }

    @Nullable
    public final Function1<String, Unit> getShowToastCallback() {
        return showToastCallback;
    }

    @NotNull
    public final ShowTrackMode getShowTrackMode() {
        return showTrackMode;
    }

    @Nullable
    public final Function1<Boolean, Unit> getSkinChangedListeners() {
        return skinChangedListeners;
    }

    public final boolean getSkinEnable() {
        return skinEnable;
    }

    @Nullable
    public final Function0<Boolean> getStartNaviOnclickListener() {
        return startNaviOnclickListener;
    }

    public final boolean getSupportAutoTrack() {
        return supportAutoTrack;
    }

    public final boolean getSupportDem3D() {
        return supportDem3D;
    }

    public final boolean getTrackFollowEnable() {
        return trackFollowEnable;
    }

    @NotNull
    public final List<TrackObserver> getTrackObservers() {
        return trackObservers;
    }

    @Nullable
    public final Function0<Unit> getUserAgreementOnClickListener() {
        return userAgreementOnClickListener;
    }

    @Nullable
    public final String getUuid() {
        return uuid;
    }

    @Nullable
    public final Function1<Function0<Unit>, Unit> getVerifyGroupPermissionBlock() {
        return verifyGroupPermissionBlock;
    }

    @Nullable
    public final Function1<Function0<Unit>, Unit> getVerifyNavigationPermissionBlock() {
        return verifyNavigationPermissionBlock;
    }

    @Nullable
    public final Function3<Boolean, String, Function0<Unit>, Unit> getVerifyOfflineRightsBlock() {
        return verifyOfflineRightsBlock;
    }

    @Nullable
    public final Function1<Function0<Unit>, Unit> getVerifyOnlineRightsBlock() {
        return verifyOnlineRightsBlock;
    }

    @Nullable
    public final Function1<Function0<Unit>, Unit> getVerifyStoragePermissionBlock() {
        return verifyStoragePermissionBlock;
    }

    @Nullable
    public final Function2<Integer, Function0<Unit>, Unit> getVerifyTrackPermissionBlock() {
        return verifyTrackPermissionBlock;
    }

    public final boolean hasLocation() {
        return locationPoint != null;
    }

    public final void initLogConfig(@NotNull Context context, boolean debug) {
        Intrinsics.j(context, "context");
        L.init(context);
        L.setLogLevel(2);
        L.enableLogcat(debug);
    }

    public final void initMapResource(@NotNull Context context) {
        Intrinsics.j(context, "context");
        MapResourceUtil.INSTANCE.init(context);
    }

    public final void initializeMapbox(@NotNull Application app, @NotNull String token, boolean isDebug) {
        HashMap map;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.j(app, "app");
        Intrinsics.j(token, "token");
        Utils.init(app);
        x.b(app);
        mapboxAccessToken = token;
        if (SPUtils.getInstance().getBoolean(ConfigBroadcastReceiver.KEY_CONFIG_FAKE_LOCATION, false)) {
            locationProvider = SPUtils.getInstance().getInt(ConfigBroadcastReceiver.KEY_CONFIG_FAKE_LOCATION_TYPE, 0) == 1 ? new FakePointLocationProvider() : new FakeRouteLocationProvider();
        }
        fakeNavigation = SPUtils.getInstance().getBoolean(ConfigBroadcastReceiver.KEY_CONFIG_FAKE_NAVIGATION, false);
        GroupOption.Builder baseUrl = null;
        try {
            InputStream inputStreamOpen = app.getAssets().open(isDebug ? "map_api_config_sandbox.json" : "map_api_config.json");
            Intrinsics.i(inputStreamOpen, "app.assets.open(if (isDe…se \"map_api_config.json\")");
            Object objFromJson = GsonUtils.fromJson(MapSettingUtilKt.readToString(inputStreamOpen), (Class<Object>) HashMap.class);
            if (objFromJson == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.String> }");
            }
            map = (HashMap) objFromJson;
            if (map != null && (str5 = (String) map.get("base_url")) != null) {
                RetrofitManager.init(str5);
            }
            if (map != null && (str4 = (String) map.get("track_url")) != null) {
                MapService.INSTANCE.setMTrackBaseUrl(str4);
            }
            ResponseTips.INSTANCE.setShowTips(new Function1<Throwable, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDK.initializeMapbox.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Throwable it) {
                    Intrinsics.j(it, "it");
                    XPopupUtil.INSTANCE.showToast(R.string.network_error);
                }
            });
            GroupManager groupManager = GroupManager.INSTANCE;
            groupManager.setLogPrint(true);
            if (map != null && (str3 = (String) map.get("encode_type")) != null) {
                CarbitInterceptor.encodeType = str3;
            }
            GroupOption.Builder builder = new GroupOption.Builder(app);
            if (map != null && (str2 = (String) map.get("group_url")) != null) {
                baseUrl = builder.setBaseUrl(str2);
            }
            if (baseUrl == null) {
                builder.setBaseUrl("https://stalkiesdk.carbit.cn");
            }
            String str6 = "CFDL02";
            if (map != null && (str = (String) map.get("group_project")) != null) {
                str6 = str;
            }
            builder.setProject(str6);
            groupManager.setOption(builder.build());
            groupManager.setLogCallback(new LogCallback() { // from class: com.carbit.map.sdk.CarbitMapSDK.initializeMapbox.7
                @Override // com.carbit.group.callback.LogCallback
                public void log(int level, @NotNull String tag, @NotNull String msg) {
                    Intrinsics.j(tag, "tag");
                    Intrinsics.j(msg, "msg");
                    if (level == 2) {
                        L.v(tag, msg);
                        return;
                    }
                    if (level == 3) {
                        L.d(tag, msg);
                        return;
                    }
                    if (level == 4) {
                        L.i(tag, msg);
                        return;
                    }
                    if (level == 5) {
                        L.w(tag, msg);
                    } else if (level != 6) {
                        L.v(tag, msg);
                    } else {
                        L.e(tag, msg);
                    }
                }

                @Override // com.carbit.group.callback.LogCallback
                public void log(@NotNull String tag, @NotNull Throwable throwable) {
                    Intrinsics.j(tag, "tag");
                    Intrinsics.j(throwable, "throwable");
                    L.e(tag, throwable);
                }
            });
            setRequestRouteType(SPUtils.getInstance().getInt(KEY_REQ_ROUTER_TYPE, 0));
        } catch (Exception unused) {
            map = null;
        }
    }

    public final boolean isDarkMode() {
        return isDarkMode;
    }

    public final boolean isNavigation() {
        return isNavigation;
    }

    public final boolean isSearchBox() {
        return (searchResultByKeyCallback == null || searchResultByCategoryCallback == null || searchPointByIdCallback == null) ? false : true;
    }

    public final void removeTrackObserver(@NotNull TrackObserver trackObserver) {
        Intrinsics.j(trackObserver, "trackObserver");
        trackObservers.remove(trackObserver);
    }

    public final void searchAddressForPoint(double longitude, double latitude, @NotNull final Function1<? super String, Unit> callback) {
        Intrinsics.j(callback, "callback");
        CarbitMapSearchEngine carbitMapSearchEngine = CarbitMapSearchEngine.INSTANCE;
        Point pointFromLngLat = Point.fromLngLat(longitude, latitude);
        Intrinsics.i(pointFromLngLat, "fromLngLat(\n            …   latitude\n            )");
        CarbitMapSearchEngine.queryForPoint$default(carbitMapSearchEngine, pointFromLngLat, null, new Function1<SearchResultItem, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDK.searchAddressForPoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SearchResultItem) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull SearchResultItem searchResultItem) {
                Intrinsics.j(searchResultItem, "searchResultItem");
                Function1<String, Unit> function1 = callback;
                String descriptionText = searchResultItem.getDescriptionText();
                if (descriptionText == null) {
                    descriptionText = "";
                }
                function1.invoke(descriptionText);
            }
        }, 2, null);
    }

    public final void setAboutOnClickListener(@Nullable Function0<Unit> function0) {
        aboutOnClickListener = function0;
    }

    public final void setAutoShowKeyboard(boolean z6) {
        autoShowKeyboard = z6;
    }

    public final void setCircularMeter(boolean z6) {
        circularMeter = z6;
    }

    public final void setDarkMode(boolean z6) {
        XPopupUtil.INSTANCE.setDarkMode(z6);
        isDarkMode = z6;
    }

    public final void setDefaultMapStyle(@NotNull MapStyle mapStyle) {
        Intrinsics.j(mapStyle, "<set-?>");
        defaultMapStyle = mapStyle;
    }

    public final void setDeviceId(@Nullable String str) {
        if (str != null) {
            CarbitInterceptor.deviceId = str;
            SPUtils.getInstance().put(ConfigBroadcastReceiver.KEY_CONFIG_DEVICE_ID, str);
        }
        deviceId = str;
    }

    public final void setDismissLoadingCallback(@Nullable Function0<Unit> function0) {
        XPopupUtil.INSTANCE.setDismissLoadingCallback(function0);
        dismissLoadingCallback = function0;
    }

    public final void setDistanceUnitType(int i7) {
        MapSettingUtil.INSTANCE.setDistanceUnit(DistanceUnitType.values()[i7]);
        distanceUnitType = i7;
        EventBus.getDefault().post(new MessageEvent(MessageType.CHANGE_DISTANCE_UNIT));
    }

    public final void setDistanceUnitTypeCallback(@Nullable Function1<? super Integer, Unit> function1) {
        distanceUnitTypeCallback = function1;
    }

    public final void setFakeNavigation(boolean z6) {
        fakeNavigation = z6;
    }

    public final void setFileProviderAuthorities(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        fileProviderAuthorities = str;
    }

    public final void setFixedPlaceEnable(boolean z6) {
        fixedPlaceEnable = z6;
    }

    public final void setGroupEnable(boolean z6) {
        groupEnable = z6;
    }

    public final void setGroupInfoCallback(@Nullable Function1<? super String, Unit> function1) {
        groupInfoCallback = function1;
    }

    public final void setGroupMemberCallback(@Nullable Function1<? super List<GroupMember>, Unit> function1) {
        groupMemberCallback = function1;
    }

    public final void setGroupRadioEnable(boolean z6) {
        groupRadioEnable = z6;
    }

    public final void setHudLayoutMargin(int i7) {
        hudLayoutMargin = i7;
    }

    public final void setHudLayoutWidth(int i7) {
        hudLayoutWidth = i7;
    }

    public final void setLastGpsLocationTime(long j7) {
        lastGpsLocationTime = j7;
    }

    public final void setLastLocationTime(long j7) {
        lastLocationTime = j7;
    }

    public final void setLocation(@Nullable Location location2) {
        location = location2;
    }

    public final void setLocationBearing(float f7) {
        locationBearing = f7;
    }

    public final void setLocationGps(@Nullable GPSLocation gPSLocation) {
        locationGps = gPSLocation;
    }

    public final void setLocationPoint(@Nullable Point point) {
        Point point2;
        long time = new Date().getTime() - lastLocationTime;
        if (time > 1000) {
            if (point != null) {
                CarbitMapSDK carbitMapSDK = INSTANCE;
                Location location2 = new Location("gps");
                location2.setLatitude(point.latitude());
                location2.setLongitude(point.longitude());
                location2.setAltitude(Double.isNaN(point.altitude()) ? 0.0d : point.altitude());
                location2.setBearing(carbitMapSDK.getLocationBearing());
                Unit unit = Unit.f48771a;
                carbitMapSDK.setLocation(location2);
                carbitMapSDK.setLastLocationTime(new Date().getTime());
                MapSettingUtil.INSTANCE.setLocation(point);
                Iterator<T> it = carbitMapSDK.getLocationPointChangedListeners().iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(point);
                }
                TrackUtil trackUtil = TrackUtil.INSTANCE;
                if (!trackUtil.isTracking() && !trackUtil.isStopped() && !INSTANCE.isNavigation() && MapSettingUtil.INSTANCE.getAutoTrackSwitch() && (point2 = locationPoint) != null && DistanceCalculator.INSTANCE.distanceFrom(point2, point) / ((double) ((time / 1000.0f) / 3600.0f)) > 5.0d) {
                    EventBus.getDefault().post(new MessageEvent(MessageType.START_AUTO_TRACKING));
                }
            }
            startTime = new Date().getTime();
            locationPoint = point;
        }
    }

    public final void setLocationPointChangedListeners(@NotNull List<Function1<Point, Unit>> list) {
        Intrinsics.j(list, "<set-?>");
        locationPointChangedListeners = list;
    }

    public final void setLocationProvider(@Nullable LocationProvider locationProvider2) {
        locationProvider = locationProvider2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public final void setLoginUserInfo(@Nullable LoginUserInfo loginUserInfo2) {
        if (loginUserInfo2 == null) {
            CarbitInterceptor.userToken = "";
            GroupManager.INSTANCE.setLoginResponse(null);
            EventBus.getDefault().post(new MessageEvent(MessageType.EXIT_LOGIN));
        } else {
            LoginUserInfo loginUserInfo3 = loginUserInfo;
            if (!Intrinsics.e(loginUserInfo3 == null ? null : loginUserInfo3.getId(), loginUserInfo2.getId())) {
                CarbitInterceptor.userToken = "";
                GroupManager.INSTANCE.setLoginResponse(null);
                EventBus.getDefault().post(new MessageEvent(MessageType.EXIT_LOGIN));
            }
        }
        loginUserInfo = loginUserInfo2;
    }

    public final void setMapboxAccessToken(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        mapboxAccessToken = str;
    }

    public final void setNavigation(boolean z6) {
        Function1<? super Boolean, Unit> function1 = navigationStateCallback;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z6));
        }
        isNavigation = z6;
    }

    public final void setNavigationInfo(@Nullable NavigationInfo navigationInfo2) {
        Function1<NavigationInfo, Unit> navigationInfoCallback2;
        if (navigationInfo2 != null && (navigationInfoCallback2 = INSTANCE.getNavigationInfoCallback()) != null) {
            navigationInfoCallback2.invoke(navigationInfo2);
        }
        navigationInfo = navigationInfo2;
    }

    public final void setNavigationInfoCallback(@Nullable Function1<? super NavigationInfo, Unit> function1) {
        navigationInfoCallback = function1;
    }

    public final void setNavigationSpeechCallback(@Nullable Function1<? super String, Unit> function1) {
        navigationSpeechCallback = function1;
    }

    public final void setNavigationStateCallback(@Nullable Function1<? super Boolean, Unit> function1) {
        navigationStateCallback = function1;
    }

    public final void setNeedAccountLogin(@Nullable Function1<? super Function1<? super LoginUserInfo, Unit>, Unit> function1) {
        needAccountLogin = function1;
    }

    public final void setNeedDeviceLogin(@Nullable Function1<? super Function0<Unit>, Unit> function1) {
        needDeviceLogin = function1;
    }

    public final void setOfflineEnable(boolean z6) {
        offlineEnable = z6;
    }

    public final void setOfflinePeriod(@Nullable String str) {
        offlinePeriod = str;
    }

    public final void setOnlineEnable(boolean z6) {
        onlineEnable = z6;
    }

    public final void setOnlinePeriod(@Nullable String str) {
        onlinePeriod = str;
    }

    public final void setOpenFileManager(@Nullable Function2<? super Intent, ? super Function1<? super Intent, Unit>, Unit> function2) {
        openFileManager = function2;
    }

    public final void setRadioSettingCallback(@Nullable Function2<? super Double, ? super Integer, Unit> function2) {
        radioSettingCallback = function2;
    }

    public final void setRequestRouteType(int i7) {
        if (i7 < 0 || i7 > 4) {
            i7 = 0;
        }
        requestRouteType = i7;
    }

    public final void setRightLimit(boolean z6) {
        rightLimit = z6;
    }

    public final void setRouteTypeEnable(boolean z6) {
        routeTypeEnable = z6;
    }

    public final void setSaveNavigationRecorder(boolean z6) {
        saveNavigationRecorder = z6;
    }

    public final void setSaveNavigationRecorderLimit(boolean z6) {
        saveNavigationRecorderLimit = z6;
    }

    public final void setSearchPointByIdCallback(@Nullable Function3<? super String, ? super Function2<? super Double, ? super Double, Unit>, ? super Function1<? super String, Unit>, Unit> function3) {
        searchPointByIdCallback = function3;
    }

    public final void setSearchResultByCategoryCallback(@Nullable Function5<? super String, ? super Double, ? super Double, ? super Function1<? super List<SearchResultItem>, Unit>, ? super Function1<? super String, Unit>, Unit> function5) {
        searchResultByCategoryCallback = function5;
    }

    public final void setSearchResultByKeyCallback(@Nullable Function5<? super String, ? super Double, ? super Double, ? super Function1<? super List<SearchResultItem>, Unit>, ? super Function1<? super String, Unit>, Unit> function5) {
        searchResultByKeyCallback = function5;
    }

    public final void setSettingStyleSpanCount(int i7) {
        settingStyleSpanCount = i7;
    }

    public final void setShowAbout(boolean z6) {
        showAbout = z6;
    }

    public final void setShowConfirmDialog(@Nullable Function6<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function0<Unit>, ? super Function0<Unit>, Unit> function6) {
        XPopupUtil.INSTANCE.setShowConfirmDialog(function6);
        showConfirmDialog = function6;
    }

    public final void setShowGroupMode(@NotNull ShowGroupMode value) {
        Intrinsics.j(value, "value");
        groupEnable = value != ShowGroupMode.NONE;
        showGroupMode = value;
    }

    public final void setShowLoadingCallback(@Nullable Function1<? super String, Unit> function1) {
        XPopupUtil.INSTANCE.setShowLoadingCallback(function1);
        showLoadingCallback = function1;
    }

    public final void setShowMapUpdate(boolean z6) {
        showMapUpdate = z6;
    }

    public final void setShowRatingBarConfirmDialog(@Nullable Function5<? super CharSequence, ? super CharSequence, ? super CharSequence, ? super Function1<? super Float, Unit>, ? super Function0<Unit>, Unit> function5) {
        showRatingBarConfirmDialog = function5;
    }

    public final void setShowSettingDistanceUnit(boolean z6) {
        showSettingDistanceUnit = z6;
    }

    public final void setShowToastCallback(@Nullable Function1<? super String, Unit> function1) {
        XPopupUtil.INSTANCE.setShowToastCallback(function1);
        showToastCallback = function1;
    }

    public final void setShowTrackMode(@NotNull ShowTrackMode showTrackMode2) {
        Intrinsics.j(showTrackMode2, "<set-?>");
        showTrackMode = showTrackMode2;
    }

    public final void setSkinChangedListeners(@Nullable Function1<? super Boolean, Unit> function1) {
        skinChangedListeners = function1;
    }

    public final void setSkinEnable(boolean z6) {
        if (z6) {
            SkinManager.getInstance().init();
            int i7 = WhenMappings.$EnumSwitchMapping$0[MapSettingUtil.INSTANCE.getSkinType().ordinal()];
            if (i7 == 1) {
                SunriseSunsetUtil.startTimer$default(SunriseSunsetUtil.INSTANCE, 0L, 1, null);
            } else if (i7 == 2) {
                setDarkMode(true);
            } else if (i7 == 3) {
                setDarkMode(false);
            }
        }
        skinEnable = z6;
    }

    public final void setStartNaviOnclickListener(@Nullable Function0<Boolean> function0) {
        startNaviOnclickListener = function0;
    }

    public final void setSupportAutoTrack(boolean z6) {
        MapSettingUtil.INSTANCE.setAutoTrackSwitch(z6);
        supportAutoTrack = z6;
    }

    public final void setSupportDem3D(boolean z6) {
        supportDem3D = z6;
    }

    public final void setTrackFollowEnable(boolean z6) {
        trackFollowEnable = z6;
    }

    public final void setTrackObservers(@NotNull List<TrackObserver> list) {
        Intrinsics.j(list, "<set-?>");
        trackObservers = list;
    }

    public final void setUserAgreementOnClickListener(@Nullable Function0<Unit> function0) {
        userAgreementOnClickListener = function0;
    }

    public final void setUuid(@Nullable String str) {
        uuid = str;
    }

    public final void setVerifyGroupPermissionBlock(@Nullable Function1<? super Function0<Unit>, Unit> function1) {
        verifyGroupPermissionBlock = function1;
    }

    public final void setVerifyNavigationPermissionBlock(@Nullable Function1<? super Function0<Unit>, Unit> function1) {
        verifyNavigationPermissionBlock = function1;
    }

    public final void setVerifyOfflineRightsBlock(@Nullable Function3<? super Boolean, ? super String, ? super Function0<Unit>, Unit> function3) {
        verifyOfflineRightsBlock = function3;
    }

    public final void setVerifyOnlineRightsBlock(@Nullable Function1<? super Function0<Unit>, Unit> function1) {
        verifyOnlineRightsBlock = function1;
    }

    public final void setVerifyStoragePermissionBlock(@Nullable Function1<? super Function0<Unit>, Unit> function1) {
        verifyStoragePermissionBlock = function1;
    }

    public final void setVerifyTrackPermissionBlock(@Nullable Function2<? super Integer, ? super Function0<Unit>, Unit> function2) {
        verifyTrackPermissionBlock = function2;
    }

    public final void startLocationOnce(@NotNull Context context, @NotNull final Function1<? super GPSLocation, Unit> fuc) {
        GPSLocation gPSLocation;
        Intrinsics.j(context, "context");
        Intrinsics.j(fuc, "fuc");
        if (lastGpsLocationTime - new Date().getTime() >= 1500 || (gPSLocation = locationGps) == null) {
            new MapboxLocationProvider(context).onceLocationConsumer(new LocationConsumer() { // from class: com.carbit.map.sdk.CarbitMapSDK.startLocationOnce.1
                @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
                public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
                    Intrinsics.j(bearing, "bearing");
                }

                @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
                public void onLocationUpdated(@NotNull Point[] location2, @Nullable Function1<? super ValueAnimator, Unit> options) {
                    Intrinsics.j(location2, "location");
                    CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                    GPSLocation gPSLocation2 = new GPSLocation("gps");
                    gPSLocation2.setLatitude(location2[0].latitude());
                    gPSLocation2.setLongitude(location2[0].longitude());
                    gPSLocation2.setAltitude(location2[0].altitude());
                    Unit unit = Unit.f48771a;
                    carbitMapSDK.setLocationGps(gPSLocation2);
                    CarbitMapSearchEngine carbitMapSearchEngine = CarbitMapSearchEngine.INSTANCE;
                    Point point = location2[0];
                    final Function1<GPSLocation, Unit> function1 = fuc;
                    carbitMapSearchEngine.queryName(point, new Function2<SearchResultItem, Integer, Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDK$startLocationOnce$1$onLocationUpdated$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((SearchResultItem) obj, ((Number) obj2).intValue());
                            return Unit.f48771a;
                        }

                        public final void invoke(@Nullable SearchResultItem searchResultItem, int i7) {
                            GPSLocation locationGps2;
                            if (searchResultItem != null && (locationGps2 = CarbitMapSDK.INSTANCE.getLocationGps()) != null) {
                                locationGps2.setLocationName(searchResultItem.getDescriptionText());
                            }
                            L.d("CarbitMapSDK", Intrinsics.s("searchResultItem :", searchResultItem));
                            Function1<GPSLocation, Unit> function2 = function1;
                            CarbitMapSDK carbitMapSDK2 = CarbitMapSDK.INSTANCE;
                            function2.invoke(carbitMapSDK2.getLocationGps());
                            carbitMapSDK2.setLastGpsLocationTime(new Date().getTime());
                        }
                    });
                }

                @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
                public void onPuckBearingAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                    Intrinsics.j(options, "options");
                }

                @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
                public void onPuckLocationAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                    Intrinsics.j(options, "options");
                }
            });
        } else {
            L.d("CarbitMapSDK", Intrinsics.s("locationGps :", gPSLocation));
            fuc.invoke(locationGps);
        }
    }

    public final void startMapDataService(@NotNull Activity activity) {
        Intrinsics.j(activity, "activity");
        activity.startService(new Intent(activity, (Class<?>) MapDataService.class));
    }

    public final void stopTracking() {
        XPopupUtil.showConfirm$default(XPopupUtil.INSTANCE, null, StringUtils.getString(R.string.finish_track_record), StringUtils.getString(R.string.finish_track_saved), StringUtils.getString(R.string.mapbox_cancel), false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.CarbitMapSDK.stopTracking.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1359invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1359invoke() {
                TrackUtil.stopTracking$default(TrackUtil.INSTANCE, false, 1, null);
            }
        }, 32, null);
    }
}
