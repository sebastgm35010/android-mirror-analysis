package com.carbit.map.sdk.ui.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ServiceUtils;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.group.GroupManager;
import com.carbit.group.bean.Group;
import com.carbit.group.bean.GroupUser;
import com.carbit.group.bean.http.LoginResponse;
import com.carbit.http.data.ApiResponse;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.CarbitMapSDKKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.NavigationPresenter;
import com.carbit.map.sdk.business.RoutePresenter;
import com.carbit.map.sdk.databinding.ViewCarbitMapBinding;
import com.carbit.map.sdk.db.controller.GroupHistoryController;
import com.carbit.map.sdk.db.controller.TrackController;
import com.carbit.map.sdk.db.controller.WayPointController;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.TrackEntityKt;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.enums.MapStyle;
import com.carbit.map.sdk.enums.OsmLanguage;
import com.carbit.map.sdk.enums.OsmMapStyle;
import com.carbit.map.sdk.enums.PreviewMapType;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.enums.SkinType;
import com.carbit.map.sdk.enums.TrackingMode;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.eventbus.MessageTypeKt;
import com.carbit.map.sdk.listen.OnCarbitModeChangeListen;
import com.carbit.map.sdk.ui.view.common.CommonInputView;
import com.carbit.map.sdk.ui.view.common.PreviewMapView;
import com.carbit.map.sdk.ui.view.group.GroupDestinationFloatingView;
import com.carbit.map.sdk.ui.view.group.GroupFloatingView;
import com.carbit.map.sdk.ui.view.group.GroupListView;
import com.carbit.map.sdk.ui.view.group.GroupPassInputView;
import com.carbit.map.sdk.ui.view.group.GroupSettingView;
import com.carbit.map.sdk.ui.view.search.SearchResultView;
import com.carbit.map.sdk.ui.view.search.SearchRouteView;
import com.carbit.map.sdk.ui.view.track.ExploreView;
import com.carbit.map.sdk.ui.view.track.TrackFloatingView;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import com.carbit.map.sdk.utils.CarbitMapSearchEngine;
import com.carbit.map.sdk.utils.GroupUtil;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.sdk.utils.MapSettingUtilKt;
import com.carbit.map.sdk.utils.TrackUtil;
import com.carbit.map.server.MapDataService;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.badge.BadgeDrawable;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.android.gestures.StandardScaleGestureDetector;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapDebugOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ResourceOptionsManager;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.extension.observable.eventdata.MapLoadingErrorEventData;
import com.mapbox.maps.extension.observable.eventdata.SourceDataLoadedEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.CameraAnimatorChangeListener;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener;
import com.mapbox.maps.plugin.gestures.GesturesUtils;
import com.mapbox.maps.plugin.gestures.OnMapClickListener;
import com.mapbox.maps.plugin.gestures.OnMapLongClickListener;
import com.mapbox.maps.plugin.gestures.OnMoveListener;
import com.mapbox.maps.plugin.gestures.OnScaleListener;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.maps.plugin.scalebar.ScaleBarPlugin;
import com.mapbox.maps.plugin.scalebar.ScaleBarUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.jmdns.BuildConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000§\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0001Z\u0018\u0000 ®\u00022\u00020\u00012\u00020\u0002:\u0002®\u0002BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0002\u0010\u000eJ\u0007\u0010×\u0001\u001a\u00020'J\u0012\u0010Ø\u0001\u001a\u00020'2\u0007\u0010Ù\u0001\u001a\u00020\bH\u0016J\u0012\u0010Ú\u0001\u001a\u00020'2\u0007\u0010Û\u0001\u001a\u00020\bH\u0016J\t\u0010Ü\u0001\u001a\u00020'H\u0002J\u001a\u0010Ý\u0001\u001a\u00020'2\u0011\b\u0002\u0010Þ\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&J\u0007\u0010ß\u0001\u001a\u00020'J\u0014\u0010à\u0001\u001a\u00020'2\t\b\u0002\u0010á\u0001\u001a\u00020\bH\u0002J\"\u0010â\u0001\u001a\u00020'2\u0007\u0010ã\u0001\u001a\u00020\f2\u0007\u0010ä\u0001\u001a\u00020\f2\u0007\u0010å\u0001\u001a\u00020\fJ\n\u0010æ\u0001\u001a\u0005\u0018\u00010ç\u0001J\u0007\u0010è\u0001\u001a\u00020'J\t\u0010é\u0001\u001a\u00020\bH\u0002J\u0011\u0010ê\u0001\u001a\u00020'2\b\u0010ë\u0001\u001a\u00030ì\u0001J\u0007\u0010í\u0001\u001a\u00020\bJ\u0007\u0010î\u0001\u001a\u00020'J\u0013\u0010ï\u0001\u001a\u00020'2\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0007J\u0013\u0010ò\u0001\u001a\u00020'2\b\u0010ó\u0001\u001a\u00030ô\u0001H\u0002J\u0013\u0010õ\u0001\u001a\u00020'2\b\u0010ó\u0001\u001a\u00030ô\u0001H\u0002J\u0007\u0010ö\u0001\u001a\u00020'J\u0007\u0010÷\u0001\u001a\u00020'J\u0007\u0010ø\u0001\u001a\u00020'J\u0007\u0010ù\u0001\u001a\u00020'J\u0007\u0010ú\u0001\u001a\u00020'J\u0007\u0010û\u0001\u001a\u00020'J\u0007\u0010ü\u0001\u001a\u00020'J\u0010\u0010ý\u0001\u001a\u00020'2\u0007\u0010þ\u0001\u001a\u00020\bJ\u001b\u0010ÿ\u0001\u001a\u00020'2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0003\u0010\u008b\u0001J\u0007\u0010\u0080\u0002\u001a\u00020'J?\u0010\u0081\u0002\u001a\u00020'2\f\b\u0002\u0010ó\u0001\u001a\u0005\u0018\u00010\u0082\u00022(\b\u0002\u0010\u0083\u0002\u001a!\u0012\u0015\u0012\u00130ô\u0001¢\u0006\r\b \u0012\t\b!\u0012\u0005\b\b(ó\u0001\u0012\u0004\u0012\u00020'\u0018\u00010.J\u001a\u0010\u0084\u0002\u001a\u00020'2\u0011\b\u0002\u0010Þ\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&J+\u0010\u0085\u0002\u001a\u00020'2\u0007\u0010\u0086\u0002\u001a\u00020\u00152\u0007\u0010\u0087\u0002\u001a\u00020\u00152\u0007\u0010\u0088\u0002\u001a\u00020\u00152\u0007\u0010\u0089\u0002\u001a\u00020\u0015J\u0010\u0010\u008a\u0002\u001a\u00020'2\u0007\u0010\u008b\u0002\u001a\u00020\u0015J\u0012\u0010\u008c\u0002\u001a\u00020\b2\t\b\u0001\u0010å\u0001\u001a\u00020\fJ\u0007\u0010\u008d\u0002\u001a\u00020'J\t\u0010\u008e\u0002\u001a\u00020'H\u0002J\u0010\u0010\u008f\u0002\u001a\u00020'2\u0007\u0010\u0090\u0002\u001a\u00020IJ#\u0010\u0091\u0002\u001a\u00020'2\u000b\b\u0002\u0010\u0092\u0002\u001a\u0004\u0018\u00010#2\u000b\b\u0002\u0010\u0093\u0002\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010\u0094\u0002\u001a\u00020'2\u0007\u0010\u0095\u0002\u001a\u00020#J\u0014\u0010\u0096\u0002\u001a\u00020'2\u000b\b\u0002\u0010\u0097\u0002\u001a\u0004\u0018\u00010#J\u0007\u0010\u0098\u0002\u001a\u00020'J\u0011\u0010\u0099\u0002\u001a\u00020'2\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002J\u0007\u0010\u009c\u0002\u001a\u00020'J\u0010\u0010\u009d\u0002\u001a\u00020'2\u0007\u0010\u0095\u0002\u001a\u00020#J\u0007\u0010\u009e\u0002\u001a\u00020'J/\u0010\u009f\u0002\u001a\u00020'2&\u0010Þ\u0001\u001a!\u0012\u0017\u0012\u0015\u0018\u00010 \u0002¢\u0006\r\b \u0012\t\b!\u0012\u0005\b\b(¡\u0002\u0012\u0004\u0012\u00020'0.J\u0012\u0010\u009f\u0002\u001a\u00020'2\u0007\u0010\u0095\u0002\u001a\u00020#H\u0002J\t\u0010¢\u0002\u001a\u00020'H\u0002J\u0007\u0010£\u0002\u001a\u00020'J(\u0010¤\u0002\u001a\u00020'2\f\u0010¥\u0002\u001a\u0007\u0012\u0002\b\u00030¦\u00022\u000b\b\u0002\u0010§\u0002\u001a\u0004\u0018\u00010\u0015¢\u0006\u0003\u0010¨\u0002J\u0007\u0010©\u0002\u001a\u00020'J\u0007\u0010ª\u0002\u001a\u00020'J\u0007\u0010«\u0002\u001a\u00020'J\u0007\u0010¬\u0002\u001a\u00020'J\u0010\u0010å\u0001\u001a\u00020\b2\u0007\u0010\u00ad\u0002\u001a\u00020\bR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0080\u0001\u0010\u001d\u001ah\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010#¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020'\u0018\u00010&¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b((\u0012\u0004\u0012\u00020'\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R7\u0010-\u001a\u001f\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020'\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010\u0013R\"\u00106\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0011\u0010;\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0017R$\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0011\"\u0004\b@\u0010\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0011\"\u0004\bB\u0010\u0013R\u001a\u0010C\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0011\"\u0004\bD\u0010\u0013R\u001a\u0010E\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0011\"\u0004\bF\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0011R\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010T\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0010\u0010Y\u001a\u00020ZX\u0082\u0004¢\u0006\u0004\n\u0002\u0010[R(\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010=\u001a\u0004\u0018\u00010\\@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001a\u0010b\u001a\u00020cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR0\u0010i\u001a\b\u0012\u0002\b\u0003\u0018\u00010h2\f\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010h@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR(\u0010o\u001a\u0004\u0018\u00010n2\b\u0010=\u001a\u0004\u0018\u00010n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u000e\u0010t\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010vX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010w\u001a\u0004\u0018\u00010xX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010z\u001a\u0004\u0018\u00010y2\b\u0010=\u001a\u0004\u0018\u00010y@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001f\u0010\u007f\u001a\u00030\u0080\u0001X\u0086.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R%\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u00108\"\u0005\b\u0087\u0001\u0010:R'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u008c\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0010\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u008f\u0001\u001a\u00030\u0090\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u00108\"\u0005\b\u0093\u0001\u0010:R%\u0010\u0094\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u00108\"\u0005\b\u0096\u0001\u0010:R+\u0010\u0097\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u00100\"\u0005\b\u0099\u0001\u00102R%\u0010\u009a\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u00108\"\u0005\b\u009c\u0001\u0010:R%\u0010\u009d\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u00108\"\u0005\b\u009f\u0001\u0010:R'\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\t\u0010=\u001a\u0005\u0018\u00010 \u0001@BX\u0082\u000e¢\u0006\n\n\u0000\"\u0006\b¢\u0001\u0010£\u0001R\u001d\u0010¤\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0017\"\u0005\b¦\u0001\u0010\u0019R\u001d\u0010§\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u0017\"\u0005\b©\u0001\u0010\u0019R\u001d\u0010ª\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u0017\"\u0005\b¬\u0001\u0010\u0019R\u001d\u0010\u00ad\u0001\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u0017\"\u0005\b¯\u0001\u0010\u0019R[\u0010°\u0001\u001a>\u0012\u0015\u0012\u00130²\u0001¢\u0006\r\b \u0012\t\b!\u0012\u0005\b\b(³\u0001\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020'0&¢\u0006\r\b \u0012\t\b!\u0012\u0005\b\b(´\u0001\u0012\u0004\u0012\u00020'\u0018\u00010±\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R\u001c\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¹\u0001\u0010\u0011\"\u0005\bº\u0001\u0010\u0013R'\u0010»\u0001\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010\u0011\"\u0005\b½\u0001\u0010\u0013R'\u0010¾\u0001\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0001\u0010\u0011\"\u0005\bÀ\u0001\u0010\u0013R'\u0010Á\u0001\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010\u0011\"\u0005\bÃ\u0001\u0010\u0013R\u001f\u0010Ä\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R\u001f\u0010É\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÊ\u0001\u0010Æ\u0001\"\u0006\bË\u0001\u0010È\u0001R\u0012\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010Î\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0011\"\u0005\bÐ\u0001\u0010\u0013R\u001d\u0010Ñ\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010\u0011\"\u0005\bÓ\u0001\u0010\u0013R'\u0010Ô\u0001\u001a\u00020O2\u0006\u0010=\u001a\u00020O@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÕ\u0001\u0010Q\"\u0005\bÖ\u0001\u0010S¨\u0006¯\u0002"}, d2 = {"Lcom/carbit/map/sdk/ui/view/CarbitMapView;", "Landroid/widget/FrameLayout;", "Lcom/carbit/map/sdk/listen/OnCarbitModeChangeListen;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "inoperable", "", "land", "offsets", "", "", "showCompassIcon", "(Landroid/content/Context;Landroid/util/AttributeSet;ZZ[Ljava/lang/Double;Z)V", "autoFly", "getAutoFly", "()Z", "setAutoFly", "(Z)V", "checkLastTrackStatus", "", "getCheckLastTrackStatus", "()I", "setCheckLastTrackStatus", "(I)V", "debugOptions", "", "Lcom/mapbox/maps/MapDebugOptions;", "editTextAttachCallback", "Lkotlin/Function4;", "Landroid/widget/EditText;", "Lkotlin/ParameterName;", "name", "edt", "", "btnText", "minLin", "Lkotlin/Function0;", "", "callback", "getEditTextAttachCallback", "()Lkotlin/jvm/functions/Function4;", "setEditTextAttachCallback", "(Lkotlin/jvm/functions/Function4;)V", "editTextDetachCallback", "Lkotlin/Function1;", "getEditTextDetachCallback", "()Lkotlin/jvm/functions/Function1;", "setEditTextDetachCallback", "(Lkotlin/jvm/functions/Function1;)V", "flying", "getFlying", "setFlying", "homeButtonEvent", "getHomeButtonEvent", "()Lkotlin/jvm/functions/Function0;", "setHomeButtonEvent", "(Lkotlin/jvm/functions/Function0;)V", "identity", "getIdentity", EasyDriveProp.VALUE, "immersionBar", "getImmersionBar", "setImmersionBar", "is3DMode", "set3DMode", "isNavigation", "setNavigation", "isOffline", "setOffline", "getLand", "lastTime", "", "getLastTime", "()J", "setLastTime", "(J)V", "lastTrackingMode", "Lcom/carbit/map/sdk/enums/TrackingMode;", "getLastTrackingMode", "()Lcom/carbit/map/sdk/enums/TrackingMode;", "setLastTrackingMode", "(Lcom/carbit/map/sdk/enums/TrackingMode;)V", "locationBearing", "getLocationBearing", "()D", "setLocationBearing", "(D)V", "locationConsumer", "com/carbit/map/sdk/ui/view/CarbitMapView$locationConsumer$1", "Lcom/carbit/map/sdk/ui/view/CarbitMapView$locationConsumer$1;", "Lcom/mapbox/geojson/Point;", "locationPoint", "getLocationPoint", "()Lcom/mapbox/geojson/Point;", "setLocationPoint", "(Lcom/mapbox/geojson/Point;)V", "mBinding", "Lcom/carbit/map/sdk/databinding/ViewCarbitMapBinding;", "getMBinding", "()Lcom/carbit/map/sdk/databinding/ViewCarbitMapBinding;", "setMBinding", "(Lcom/carbit/map/sdk/databinding/ViewCarbitMapBinding;)V", "Lcom/carbit/map/sdk/ui/view/FloatingView;", "mFloatingView", "getMFloatingView", "()Lcom/carbit/map/sdk/ui/view/FloatingView;", "setMFloatingView", "(Lcom/carbit/map/sdk/ui/view/FloatingView;)V", "Lcom/carbit/map/sdk/ui/view/group/GroupFloatingView;", "mGroupFloatingView", "getMGroupFloatingView", "()Lcom/carbit/map/sdk/ui/view/group/GroupFloatingView;", "setMGroupFloatingView", "(Lcom/carbit/map/sdk/ui/view/group/GroupFloatingView;)V", "mStartType", "mTimer", "Ljava/util/Timer;", "mTimerTask", "Ljava/util/TimerTask;", "Lcom/carbit/map/sdk/ui/view/track/TrackFloatingView;", "mTrackFloatingView", "getMTrackFloatingView", "()Lcom/carbit/map/sdk/ui/view/track/TrackFloatingView;", "setMTrackFloatingView", "(Lcom/carbit/map/sdk/ui/view/track/TrackFloatingView;)V", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "setMapboxMap", "(Lcom/mapbox/maps/MapboxMap;)V", "mirrorButtonEvent", "getMirrorButtonEvent", "setMirrorButtonEvent", "getOffsets", "()[Ljava/lang/Double;", "setOffsets", "([Ljava/lang/Double;)V", "[Ljava/lang/Double;", "onIndicatorBearingChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "onIndicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "onMapClickListener", "getOnMapClickListener", "setOnMapClickListener", "onSettingClickListener", "getOnSettingClickListener", "setOnSettingClickListener", "onShowToolBarListener", "getOnShowToolBarListener", "setOnShowToolBarListener", "onStyleLoadedListener", "getOnStyleLoadedListener", "setOnStyleLoadedListener", "onThemeRefreshForHudListener", "getOnThemeRefreshForHudListener", "setOnThemeRefreshForHudListener", "Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;", "previewMapView", "setPreviewMapView", "(Lcom/carbit/map/sdk/ui/view/common/PreviewMapView;)V", "safeAreaMarginBottom", "getSafeAreaMarginBottom", "setSafeAreaMarginBottom", "safeAreaMarginEnd", "getSafeAreaMarginEnd", "setSafeAreaMarginEnd", "safeAreaMarginStart", "getSafeAreaMarginStart", "setSafeAreaMarginStart", "safeAreaMarginTop", "getSafeAreaMarginTop", "setSafeAreaMarginTop", "shareImageCallback", "Lkotlin/Function2;", "Ljava/io/File;", "file", "done", "getShareImageCallback", "()Lkotlin/jvm/functions/Function2;", "setShareImageCallback", "(Lkotlin/jvm/functions/Function2;)V", "getShowCompassIcon", "setShowCompassIcon", "showHomeButtonWidget", "getShowHomeButtonWidget", "setShowHomeButtonWidget", "showMirrorWidget", "getShowMirrorWidget", "setShowMirrorWidget", "showZoomWidget", "getShowZoomWidget", "setShowZoomWidget", "snapShotId", "getSnapShotId", "()Ljava/lang/String;", "setSnapShotId", "(Ljava/lang/String;)V", "snapShotSource", "getSnapShotSource", "setSnapShotSource", "snapshotMapView", "Lcom/mapbox/maps/MapView;", "snapshoting", "getSnapshoting", "setSnapshoting", "supportSharePlatform", "getSupportSharePlatform", "setSupportSharePlatform", "trackingMode", "getTrackingMode", "setTrackingMode", "cancelAllAnimators", "changeMode", "isOffLine", "changeNavi", "isNav", "checkLastTrack", "checkOnlineNavigationMode", "doNext", "checkShowStatusBarOrNot", "exitNavigationMode", "toOnline", "flyTo", EasyDriveProp.LIT, EasyDriveProp.LAT, "zoom", "getNavigationView", "Lcom/carbit/map/sdk/ui/view/NavigationView;", "goSetting", "hasGroupDestinationFloatingView", "localizeOsmLanguage", "lang", "Lcom/carbit/map/sdk/enums/OsmLanguage;", "onBackPressed", "onDestroy", "onMessageEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/carbit/map/sdk/eventbus/MessageEvent;", "onOfflineStyleLoaded", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "onOnlineStyleLoaded", "onPause", "onResume", "onStart", "onStop", "onThemeUpdate", "openGroupList", "resetManeuverViewWidth", "setDebug", BuildConfig.BUILD_TYPE, "setLocationOffsets", "setNavigationMode", "setOfflineMode", "Lcom/carbit/map/sdk/enums/OsmMapStyle;", "onStyleLoaded", "setOnlineMode", "setSafeArea", "top", "bottom", TtmlNode.START, TtmlNode.END, "setStartType", "startType", "setZoomLevel", "setupMapView", "setupSnapshotMap", "showGroupFloatingView", "groupId", "showSnapshot", "trackId", "pointId", "showTrackDetail", "id", "showTrackMenu", NotificationCompat.CATEGORY_MESSAGE, "showTrackingRoute", "showTrailDetail", "feature", "Lcom/mapbox/geojson/Feature;", "showTrailOnline", "showWayPointDetail", "showWayPointEdit", "snapshot", "Landroid/graphics/Bitmap;", "bm", "snapshotMapLoadStyle", "startTimer", "startView", "view", "Lcom/carbit/map/sdk/ui/view/CustomView;", "index", "(Lcom/carbit/map/sdk/ui/view/CustomView;Ljava/lang/Integer;)V", "stopTimer", "switchMap", "switchTrackingMode", "unpdateMarginSetting", "zoomUp", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarbitMapView extends FrameLayout implements OnCarbitModeChangeListen {

    @NotNull
    private static final String TAG = "CarbitMapView";
    private static boolean hasCheckedLastTrack;
    private boolean autoFly;
    private int checkLastTrackStatus;

    @NotNull
    private final List<MapDebugOptions> debugOptions;

    @Nullable
    private Function4<? super EditText, ? super String, ? super Integer, ? super Function0<Unit>, Unit> editTextAttachCallback;

    @Nullable
    private Function1<? super EditText, Unit> editTextDetachCallback;
    private boolean flying;

    @Nullable
    private Function0<Unit> homeButtonEvent;
    private final int identity;
    private boolean immersionBar;
    private final boolean inoperable;
    private boolean is3DMode;
    private boolean isNavigation;
    private boolean isOffline;
    private final boolean land;
    private long lastTime;

    @NotNull
    private TrackingMode lastTrackingMode;
    private double locationBearing;

    @NotNull
    private final CarbitMapView$locationConsumer$1 locationConsumer;

    @Nullable
    private Point locationPoint;

    @NotNull
    private ViewCarbitMapBinding mBinding;

    @Nullable
    private FloatingView<?> mFloatingView;

    @Nullable
    private GroupFloatingView mGroupFloatingView;
    private int mStartType;

    @Nullable
    private Timer mTimer;

    @Nullable
    private TimerTask mTimerTask;

    @Nullable
    private TrackFloatingView mTrackFloatingView;
    public MapboxMap mapboxMap;

    @Nullable
    private Function0<Unit> mirrorButtonEvent;

    @NotNull
    private Double[] offsets;

    @NotNull
    private final OnIndicatorBearingChangedListener onIndicatorBearingChangedListener;

    @NotNull
    private final OnIndicatorPositionChangedListener onIndicatorPositionChangedListener;

    @Nullable
    private Function0<Unit> onMapClickListener;

    @Nullable
    private Function0<Unit> onSettingClickListener;

    @Nullable
    private Function1<? super Boolean, Unit> onShowToolBarListener;

    @Nullable
    private Function0<Unit> onStyleLoadedListener;

    @Nullable
    private Function0<Unit> onThemeRefreshForHudListener;

    @Nullable
    private PreviewMapView previewMapView;
    private int safeAreaMarginBottom;
    private int safeAreaMarginEnd;
    private int safeAreaMarginStart;
    private int safeAreaMarginTop;

    @Nullable
    private Function2<? super File, ? super Function0<Unit>, Unit> shareImageCallback;
    private boolean showCompassIcon;
    private boolean showHomeButtonWidget;
    private boolean showMirrorWidget;
    private boolean showZoomWidget;

    @NotNull
    private String snapShotId;

    @NotNull
    private String snapShotSource;

    @Nullable
    private MapView snapshotMapView;
    private boolean snapshoting;
    private boolean supportSharePlatform;

    @NotNull
    private TrackingMode trackingMode;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TrackingMode.values().length];
            iArr[TrackingMode.NO_TRACKING.ordinal()] = 1;
            iArr[TrackingMode.TRACKING_NORTH.ordinal()] = 2;
            iArr[TrackingMode.TRACKING.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MessageType.values().length];
            iArr2[MessageType.EXIT_LOGIN.ordinal()] = 1;
            iArr2[MessageType.START_AUTO_TRACKING.ordinal()] = 2;
            iArr2[MessageType.GROUP_TOKEN_INVALID.ordinal()] = 3;
            iArr2[MessageType.MODIFY_TRACK_DETAIL.ordinal()] = 4;
            iArr2[MessageType.MODIFY_TRACK_VISIABLE.ordinal()] = 5;
            iArr2[MessageType.DELETE_TRACK.ordinal()] = 6;
            iArr2[MessageType.FOLLOW_TRACK.ordinal()] = 7;
            iArr2[MessageType.MODIFY_WAY_POINT_DETAIL.ordinal()] = 8;
            iArr2[MessageType.SNAPSHOT_WAY_POINT_IMAGE.ordinal()] = 9;
            iArr2[MessageType.SNAPSHOT_TRACK_IMAGE.ordinal()] = 10;
            iArr2[MessageType.MODIFY_WAY_POINT_VISIABLE.ordinal()] = 11;
            iArr2[MessageType.DELETE_WAY_POINT.ordinal()] = 12;
            iArr2[MessageType.SHOW_TRACKING_ROUTE.ordinal()] = 13;
            iArr2[MessageType.GO_SEARCH_ROUTE.ordinal()] = 14;
            iArr2[MessageType.GO_SEARCH_RESULT.ordinal()] = 15;
            iArr2[MessageType.GO_SEARCH_RESULT_BY_CATEGORY.ordinal()] = 16;
            iArr2[MessageType.GO_ADD_HOME_COMPANY_SEARCH_RESULT.ordinal()] = 17;
            iArr2[MessageType.SHOW_EXPLORE_TRACK.ordinal()] = 18;
            iArr2[MessageType.SHOW_EXPLORE_POINT.ordinal()] = 19;
            iArr2[MessageType.STOP_TRACKING.ordinal()] = 20;
            iArr2[MessageType.STOP_NAVIGATION.ordinal()] = 21;
            iArr2[MessageType.START_NAVIGATION_FORM_ROUTE.ordinal()] = 22;
            iArr2[MessageType.START_NAVIGATION_FORM_POINT.ordinal()] = 23;
            iArr2[MessageType.CHANGE_MAP_STYLE.ordinal()] = 24;
            iArr2[MessageType.CHANGE_DISTANCE_UNIT.ordinal()] = 25;
            iArr2[MessageType.SWITCH_3D.ordinal()] = 26;
            iArr2[MessageType.SWITCH_TRAFFIC.ordinal()] = 27;
            iArr2[MessageType.GO_GROUP.ordinal()] = 28;
            iArr2[MessageType.SHOW_GROUP_MEMBER.ordinal()] = 29;
            iArr2[MessageType.HIDE_GROUP_MEMBER.ordinal()] = 30;
            iArr2[MessageType.SETTING_GROUP_DESTINATION_START.ordinal()] = 31;
            iArr2[MessageType.SHOW_GROUP_DESTINATION_DETAIL.ordinal()] = 32;
            iArr2[MessageType.CHANGE_CELLULAR_NETWORK.ordinal()] = 33;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$checkOnlineNavigationMode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<Style, Unit> {
        final /* synthetic */ Function0<Unit> $doNext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Unit> function0) {
            super(1);
            this.$doNext = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-1$lambda-0, reason: not valid java name */
        public static final void m1412invoke$lambda1$lambda0(CarbitMapView this$0, List it) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(it, "$it");
            MapView mapView = this$0.getMBinding().mapView;
            Intrinsics.i(mapView, "mBinding.mapView");
            MapExtensionsKt.setDefaultLocationType(mapView);
            this$0.setNavigationMode();
            FloatingView<?> mFloatingView = this$0.getMFloatingView();
            if (mFloatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) mFloatingView).addRouteLineOnMap(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Style) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull Style style) {
            Intrinsics.j(style, "style");
            Context context = CarbitMapView.this.getContext();
            Intrinsics.i(context, "context");
            MapExtensionsKt.loadAvatarDefaultImages(style, context);
            final List<DirectionsRoute> route = NavigationPresenter.INSTANCE.getRoute();
            if (route != null) {
                final CarbitMapView carbitMapView = CarbitMapView.this;
                carbitMapView.getMBinding().mapView.post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        CarbitMapView.AnonymousClass1.m1412invoke$lambda1$lambda0(carbitMapView, route);
                    }
                });
            }
            Function0<Unit> function0 = this.$doNext;
            if (function0 != null) {
                function0.invoke();
            }
            CarbitMapView.this.onOnlineStyleLoaded(style);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$onThemeUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$onThemeUpdate$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04941 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        int label;

        C04941(Continuation<? super C04941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CarbitMapView.this.new C04941(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (!CarbitMapView.this.getIsOffline()) {
                MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
                if (mapSettingUtil.getMapStyle() == MapStyle.DEFAULT) {
                    MapboxMap mapboxMap = CarbitMapView.this.getMapboxMap();
                    Context context = CarbitMapView.this.getContext();
                    Intrinsics.i(context, "context");
                    MapStyle mapStyle = mapSettingUtil.getMapStyle();
                    boolean z6 = CarbitMapView.this.getIsNavigation() ? false : mapSettingUtil.get3DSwitch();
                    SkinType skinType = mapSettingUtil.getSkinType();
                    final CarbitMapView carbitMapView = CarbitMapView.this;
                    MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapStyle, z6, skinType, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onThemeUpdate.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Style) obj2);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Style it) {
                            Intrinsics.j(it, "it");
                            carbitMapView.onOnlineStyleLoaded(it);
                        }
                    });
                }
            }
            CarbitMapView.this.getMBinding().invalidateAll();
            CarbitMapView.this.getMBinding().vgSetting.onThemeUpdate();
            FloatingView<?> mFloatingView = CarbitMapView.this.getMFloatingView();
            if (mFloatingView != null) {
                mFloatingView.onThemeUpdate();
            }
            TrackFloatingView mTrackFloatingView = CarbitMapView.this.getMTrackFloatingView();
            if (mTrackFloatingView != null) {
                mTrackFloatingView.onThemeUpdate();
            }
            GroupFloatingView mGroupFloatingView = CarbitMapView.this.getMGroupFloatingView();
            if (mGroupFloatingView != null) {
                mGroupFloatingView.onThemeUpdate();
            }
            FloatingView<?> mFloatingView2 = CarbitMapView.this.getMFloatingView();
            if (mFloatingView2 != null) {
                mFloatingView2.setTrackingDrawable(CarbitMapView.this.getTrackingMode());
            }
            FrameLayout frameLayout = CarbitMapView.this.getMBinding().vgNext;
            Intrinsics.i(frameLayout, "mBinding.vgNext");
            for (View view : ViewGroupKt.getChildren(frameLayout)) {
                if (view instanceof CustomView) {
                    ((CustomView) view).onThemeUpdate();
                }
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C04941) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$setZoomLevel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$setZoomLevel$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C04981 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $zoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04981(double d7, Continuation<? super C04981> continuation) {
            super(2, continuation);
            this.$zoom = d7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CarbitMapView.this.new C04981(this.$zoom, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MapboxMap mapboxMap = CarbitMapView.this.getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Boxing.b(this.$zoom)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().zoom(zoom).build()");
            CameraAnimationsUtils.easeTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C04981) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$zoom$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$zoom$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05021 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.DoubleRef $zoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05021(Ref.DoubleRef doubleRef, Continuation<? super C05021> continuation) {
            super(2, continuation);
            this.$zoom = doubleRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CarbitMapView.this.new C05021(this.$zoom, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MapboxMap mapboxMap = CarbitMapView.this.getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Boxing.b(this.$zoom.f49115b)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().zoom(zoom).build()");
            CameraAnimationsUtils.easeTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C05021) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context) {
        this(context, null, false, false, null, false, 62, null);
        Intrinsics.j(context, "context");
    }

    private final void checkLastTrack() {
        Unit unit;
        if (hasCheckedLastTrack || !CarbitMapSDK.INSTANCE.getGroupEnable()) {
            return;
        }
        TrackUtil trackUtil = TrackUtil.INSTANCE;
        if (trackUtil.isTracking()) {
            return;
        }
        hasCheckedLastTrack = true;
        if (this.checkLastTrackStatus > 0) {
            return;
        }
        this.checkLastTrackStatus = 1;
        if (trackUtil.getLastTrack() == null) {
            unit = null;
        } else {
            XPopupUtil.INSTANCE.showConfirm(null, getResources().getString(R.string.continue_track_text), getResources().getString(R.string.continue_track), getResources().getString(R.string.finish_track_saved), false, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$checkLastTrack$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1410invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1410invoke() {
                    TrackUtil trackUtil2 = TrackUtil.INSTANCE;
                    trackUtil2.saveLastTrackToDB();
                    trackUtil2.setStopped(true);
                    this.this$0.setCheckLastTrackStatus(2);
                }
            }, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$checkLastTrack$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1411invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1411invoke() {
                    EventBus.getDefault().post(new MessageEvent(MessageType.START_TRACKING));
                    this.this$0.setCheckLastTrackStatus(2);
                }
            });
            unit = Unit.f48771a;
        }
        if (unit == null) {
            setCheckLastTrackStatus(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void checkOnlineNavigationMode$default(CarbitMapView carbitMapView, Function0 function0, int i7, Object obj) throws Throwable {
        if ((i7 & 1) != 0) {
            function0 = null;
        }
        carbitMapView.checkOnlineNavigationMode(function0);
    }

    private final void exitNavigationMode(final boolean toOnline) {
        L.d(TAG, Intrinsics.s("exitNavigationMode: ", Boolean.valueOf(toOnline)));
        this.mBinding.setShowCompass(Boolean.valueOf(this.inoperable && !CarbitMapSDK.INSTANCE.getCircularMeter() && this.showCompassIcon));
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).onDestroy();
        }
        this.mBinding.vgFloating.removeAllViews();
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        LocationComponentPlugin locationComponent = LocationComponentUtils.getLocationComponent(mapView);
        LocationProvider locationProvider = CarbitMapSDK.INSTANCE.getLocationProvider();
        if (locationProvider != null) {
            locationComponent.setLocationProvider(locationProvider);
        }
        CarbitMapModeManager.getInstance().changeNavi(false);
        MapboxMap mapboxMap = getMapboxMap();
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(16.0d)).padding(new EdgeInsets(this.offsets[0].doubleValue(), this.offsets[1].doubleValue(), this.offsets[2].doubleValue(), this.offsets[3].doubleValue())).bearing(Double.valueOf(0.0d)).pitch(Double.valueOf(MapSettingUtil.INSTANCE.get3DSwitch() ? 85.0d : 0.0d)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().zoom(16.0)\n   …)) 85.0 else 0.0).build()");
        CameraAnimationsUtils.flyTo(mapboxMap, cameraOptionsBuild, new MapAnimationOptions.Builder().duration(500L).animatorListener(new Animator.AnimatorListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.exitNavigationMode.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@Nullable Animator p6) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@Nullable Animator p6) throws Throwable {
                CarbitMapView.this.setNavigation(false);
                if (toOnline) {
                    CarbitMapView.setOnlineMode$default(CarbitMapView.this, null, 1, null);
                } else {
                    CarbitMapView.setOfflineMode$default(CarbitMapView.this, null, null, 3, null);
                }
                CarbitMapView.this.setTrackingMode(TrackingMode.TRACKING_NORTH);
                if (CarbitMapView.this.inoperable) {
                    CarbitMapView.this.setMFloatingView(null);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@Nullable Animator p6) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@Nullable Animator p6) {
            }
        }).build());
    }

    static /* synthetic */ void exitNavigationMode$default(CarbitMapView carbitMapView, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        carbitMapView.exitNavigationMode(z6);
    }

    private final boolean hasGroupDestinationFloatingView() {
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        Iterator f52632a = ViewGroupKt.getChildren(frameLayout).getF52632a();
        while (f52632a.hasNext()) {
            if (((View) f52632a.next()) instanceof GroupDestinationFloatingView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onIndicatorBearingChangedListener$lambda-3, reason: not valid java name */
    public static final void m1391onIndicatorBearingChangedListener$lambda3(CarbitMapView this$0, double d7) {
        Intrinsics.j(this$0, "this$0");
        this$0.setLocationBearing(d7);
        CarbitMapSDK.INSTANCE.setLocationBearing((float) d7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onIndicatorPositionChangedListener$lambda-2, reason: not valid java name */
    public static final void m1392onIndicatorPositionChangedListener$lambda2(CarbitMapView this$0, Point it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.setLocationPoint(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-36, reason: not valid java name */
    public static final void m1393onMessageEvent$lambda36(Style style) {
        Intrinsics.j(style, "style");
        List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            arrayList.add(Feature.fromJson(((TrackEntity) it.next()).getGeojson()));
        }
        MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-38, reason: not valid java name */
    public static final void m1394onMessageEvent$lambda38(Style style) {
        Intrinsics.j(style, "style");
        List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            arrayList.add(Feature.fromJson(((TrackEntity) it.next()).getGeojson()));
        }
        MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-41$lambda-40, reason: not valid java name */
    public static final void m1395onMessageEvent$lambda41$lambda40(String str, Style style) {
        Intrinsics.j(style, "style");
        List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            Feature feature = Feature.fromJson(((TrackEntity) it.next()).getGeojson());
            if (Intrinsics.e(feature.id(), str)) {
                Intrinsics.i(feature, "feature");
                TrackEntityKt.setFollowed(feature, true);
            }
            arrayList.add(feature);
        }
        MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
        EventBus.getDefault().post(new MessageEvent(MessageType.START_TRACKING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-43, reason: not valid java name */
    public static final void m1396onMessageEvent$lambda43(Style style) {
        Intrinsics.j(style, "style");
        List<WayPointEntity> allVisible = WayPointController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            arrayList.add(((WayPointEntity) it.next()).getFeature());
        }
        MapExtensionsKt.showPoints$default(style, arrayList, false, 0.0d, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-45, reason: not valid java name */
    public static final void m1397onMessageEvent$lambda45(Style style) {
        Intrinsics.j(style, "style");
        List<WayPointEntity> allVisible = WayPointController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            arrayList.add(((WayPointEntity) it.next()).getFeature());
        }
        MapExtensionsKt.showPoints$default(style, arrayList, false, 0.0d, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMessageEvent$lambda-53, reason: not valid java name */
    public static final void m1398onMessageEvent$lambda53(Style style) {
        Intrinsics.j(style, "style");
        MapExtensionsKt.removeTrackingRoute(style);
        List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
        Iterator<T> it = allVisible.iterator();
        while (it.hasNext()) {
            arrayList.add(Feature.fromJson(((TrackEntity) it.next()).getGeojson()));
        }
        MapExtensionsKt.showTrackRoutes$default(style, CollectionsKt___CollectionsKt.U0(arrayList), false, 0.0d, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOfflineStyleLoaded(Style style) {
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        ScaleBarUtils.getScaleBar(mapView).setTextColor(getResources().getColor(android.R.color.black));
        MapExtensionsKt.showTrailOffline(style);
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.onStyleLoaded(style);
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.OFFLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
            List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
            Iterator<T> it = allVisible.iterator();
            while (it.hasNext()) {
                arrayList.add(((TrackEntity) it.next()).getFeature());
            }
            MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
            List<WayPointEntity> allVisible2 = WayPointController.INSTANCE.getAllVisible();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(allVisible2, 10));
            Iterator<T> it2 = allVisible2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((WayPointEntity) it2.next()).getFeature());
            }
            MapExtensionsKt.showPoints$default(style, arrayList2, false, 0.0d, 6, null);
        }
        MapExtensionsKt.switch3dMode(getMapboxMap(), false);
        MapExtensionsKt.loadGeojson(style);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOnlineStyleLoaded(Style style) {
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        ScaleBarUtils.getScaleBar(mapView).setTextColor(getResources().getColor(Intrinsics.e(style.getStyleURI(), "mapbox://styles/carbit/ckphmfaac2t5y17qnbt11jkn7") ? android.R.color.white : android.R.color.black));
        Function0<Unit> function0 = this.onStyleLoadedListener;
        if (function0 != null) {
            function0.invoke();
        }
        MapExtensionsKt.switchTraffic(getMapboxMap(), Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.onStyleLoaded(style);
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView instanceof NavigationView) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).onStyleLoaded();
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.ONLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
            List<TrackEntity> allVisible = TrackController.INSTANCE.getAllVisible();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(allVisible, 10));
            Iterator<T> it = allVisible.iterator();
            while (it.hasNext()) {
                arrayList.add(((TrackEntity) it.next()).getFeature());
            }
            MapExtensionsKt.showTrackRoutes$default(style, arrayList, false, 0.0d, 6, null);
            List<WayPointEntity> allVisible2 = WayPointController.INSTANCE.getAllVisible();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(allVisible2, 10));
            Iterator<T> it2 = allVisible2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((WayPointEntity) it2.next()).getFeature());
            }
            MapExtensionsKt.showPoints$default(style, arrayList2, false, 0.0d, 6, null);
            if (TrackUtil.INSTANCE.isTracking()) {
                showTrackingRoute();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setOfflineMode$default(CarbitMapView carbitMapView, OsmMapStyle osmMapStyle, Function1 function1, int i7, Object obj) throws Throwable {
        if ((i7 & 1) != 0) {
            osmMapStyle = null;
        }
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        carbitMapView.setOfflineMode(osmMapStyle, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setOnlineMode$default(CarbitMapView carbitMapView, Function0 function0, int i7, Object obj) throws Throwable {
        if ((i7 & 1) != 0) {
            function0 = null;
        }
        carbitMapView.setOnlineMode(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setOnlineMode$lambda-27, reason: not valid java name */
    public static final void m1399setOnlineMode$lambda27(CarbitMapView this$0) {
        Intrinsics.j(this$0, "this$0");
        GroupFloatingView mGroupFloatingView = this$0.getMGroupFloatingView();
        if (mGroupFloatingView == null) {
            return;
        }
        boolean showGroupInfo = mGroupFloatingView.getShowGroupInfo();
        FloatingView<?> mFloatingView = this$0.getMFloatingView();
        if (mFloatingView == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OnlineFloatingView");
        }
        ((OnlineFloatingView) mFloatingView).showGroupInfo(showGroupInfo);
    }

    private final void setPreviewMapView(PreviewMapView previewMapView) {
        if (previewMapView != null) {
            this.previewMapView = previewMapView;
            Intrinsics.g(previewMapView);
            startView$default(this, previewMapView, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-10, reason: not valid java name */
    public static final boolean m1400setupMapView$lambda10(final CarbitMapView this$0, Point it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (this$0.getOnMapClickListener() != null) {
            Function0<Unit> onMapClickListener = this$0.getOnMapClickListener();
            Intrinsics.g(onMapClickListener);
            onMapClickListener.invoke();
            return true;
        }
        if (this$0.getIsNavigation() || this$0.hasGroupDestinationFloatingView()) {
            return true;
        }
        MapExtensionsKt.onMapClick(this$0.getMapboxMap(), it, kotlin.collections.f.n(MapExtensionsKt.CUSTOM_TRACK_LINE_LAYER, MapExtensionsKt.CUSTOM_POINT_LAYER, MapExtensionsKt.MEMBER_LAYER, MapExtensionsKt.DESTINATION_LAYER), new Function2<String, Feature, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$7$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Feature) obj2);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull String source, @NotNull Feature feature) {
                Function3<String, Feature, String, Boolean> onMapClickCallback;
                TrackFloatingView mTrackFloatingView;
                Function3<String, Feature, String, Boolean> onMapClickCallback2;
                Function3<String, Feature, String, Boolean> onMapClickCallback3;
                Intrinsics.j(source, "source");
                Intrinsics.j(feature, "feature");
                String strId = feature.id();
                if (strId == null) {
                    strId = feature.getStringProperty("id");
                }
                L.d("CarbitMapView", "click feature id:" + ((Object) strId) + ", properties:" + feature.properties());
                if (this.this$0.getMGroupFloatingView() == null) {
                    TrackFloatingView mTrackFloatingView2 = this.this$0.getMTrackFloatingView();
                    if (mTrackFloatingView2 == null || (onMapClickCallback3 = mTrackFloatingView2.getOnMapClickCallback()) == null) {
                        return;
                    }
                    return;
                }
                GroupFloatingView mGroupFloatingView = this.this$0.getMGroupFloatingView();
                if (mGroupFloatingView == null || (onMapClickCallback = mGroupFloatingView.getOnMapClickCallback()) == null || !((Boolean) onMapClickCallback.invoke(source, feature, strId)).booleanValue() || (mTrackFloatingView = this.this$0.getMTrackFloatingView()) == null || (onMapClickCallback2 = mTrackFloatingView.getOnMapClickCallback()) == null) {
                    return;
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-11, reason: not valid java name */
    public static final void m1401setupMapView$lambda11(double d7) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-12, reason: not valid java name */
    public static final boolean m1402setupMapView$lambda12(final CarbitMapView this$0, final Point it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        if (!this$0.getIsOffline() && !this$0.getIsNavigation() && this$0.getMGroupFloatingView() == null && !this$0.hasGroupDestinationFloatingView()) {
            if (!NetworkUtils.isConnected()) {
                XPopupUtil.INSTANCE.showToast(R.string.network_error);
                return true;
            }
            CarbitMapSDKKt.verifyNavigationPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$9$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1420invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1420invoke() {
                    final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
                    CarbitMapSearchEngine carbitMapSearchEngine = CarbitMapSearchEngine.INSTANCE;
                    Point point = it;
                    final CarbitMapView carbitMapView = this$0;
                    Function1<ApiResponse<Object>, Unit> function1 = new Function1<ApiResponse<Object>, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$9$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((ApiResponse<Object>) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@Nullable ApiResponse<Object> apiResponse) {
                            XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                            xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                            String string = carbitMapView.getResources().getString(R.string.destination_query_failed_hint);
                            Intrinsics.i(string, "resources.getString(R.st…nation_query_failed_hint)");
                            XPopupUtil.showToast$default(xPopupUtil, string, 0L, 2, null);
                        }
                    };
                    final Point point2 = it;
                    final CarbitMapView carbitMapView2 = this$0;
                    carbitMapSearchEngine.queryForPoint(point, function1, new Function1<SearchResultItem, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$9$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                            searchResultItem.setCoordinate(point2);
                            CarbitMapView carbitMapView3 = carbitMapView2;
                            Context context = carbitMapView2.getContext();
                            Intrinsics.i(context, "context");
                            CarbitMapView.startView$default(carbitMapView3, new SearchRouteView(context, null, searchResultItem, carbitMapView2.getLand(), 2, null), null, 2, null);
                        }
                    });
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-13, reason: not valid java name */
    public static final void m1403setupMapView$lambda13(CarbitMapView this$0, int i7) {
        Intrinsics.j(this$0, "this$0");
        this$0.checkShowStatusBarOrNot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupMapView$lambda-9, reason: not valid java name */
    public static final void m1404setupMapView$lambda9(CarbitMapView this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new CarbitMapView$setupMapView$6$1(this$0, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupSnapshotMap() {
        MapboxMap mapboxMap;
        if (CarbitMapSDK.INSTANCE.getShowTrackMode() == ShowTrackMode.NONE || this.inoperable) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapView mapView = new MapView(context, null, 2, 0 == true ? 1 : 0);
        this.snapshotMapView = mapView;
        this.mBinding.vgSnapshot.addView(mapView);
        MapView mapView2 = this.snapshotMapView;
        if (mapView2 != null) {
            MapSettingUtilKt.initViewSettings(mapView2);
        }
        MapView mapView3 = this.snapshotMapView;
        if (mapView3 == null || (mapboxMap = mapView3.getMapboxMap()) == null) {
            return;
        }
        mapboxMap.addOnSourceDataLoadedListener(new OnSourceDataLoadedListener() { // from class: com.carbit.map.sdk.ui.view.t
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener
            public final void onSourceDataLoaded(SourceDataLoadedEventData sourceDataLoadedEventData) {
                CarbitMapView.m1405setupSnapshotMap$lambda14(this.f2135a, sourceDataLoadedEventData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setupSnapshotMap$lambda-14, reason: not valid java name */
    public static final void m1405setupSnapshotMap$lambda14(CarbitMapView this$0, SourceDataLoadedEventData eventData) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(eventData, "eventData");
        if (Intrinsics.e(eventData.getId(), this$0.getSnapShotSource()) && Intrinsics.e(eventData.getLoaded(), Boolean.TRUE)) {
            this$0.snapshot(this$0.getSnapShotId());
        }
    }

    private final void showSnapshot(String trackId, String pointId) {
        final MapboxMap mapboxMap;
        final MapboxMap mapboxMap2;
        MapboxMap mapboxMap3;
        Style style;
        if (this.snapshoting) {
            return;
        }
        this.snapshoting = true;
        MapView mapView = this.snapshotMapView;
        if (mapView != null && (mapboxMap3 = mapView.getMapboxMap()) != null && (style = mapboxMap3.getStyle()) != null) {
            MapExtensionsKt.removeTrackRoutes(style);
            MapExtensionsKt.removePoints(style);
        }
        if (trackId != null) {
            setSnapShotSource(MapExtensionsKt.TRACK_SOURCE);
            setSnapShotId(trackId);
            final Feature feature = TrackController.INSTANCE.getEntityById(trackId).getFeature();
            MapView mapView2 = this.snapshotMapView;
            if (mapView2 != null && (mapboxMap2 = mapView2.getMapboxMap()) != null) {
                Context context = getContext();
                Intrinsics.i(context, "context");
                MapExtensionsKt.cameraForTrack$default(mapboxMap2, context, feature, 0.0d, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$2$1$1

                    /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$2$1$1$1, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
                    @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$2$1$1$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Feature $feature;
                        final /* synthetic */ MapboxMap $this_apply;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(MapboxMap mapboxMap, Feature feature, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$this_apply = mapboxMap;
                            this.$feature = feature;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new AnonymousClass1(this.$this_apply, this.$feature, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                            kotlin.coroutines.intrinsics.a.c();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.b(obj);
                            Style style = this.$this_apply.getStyle();
                            if (style != null) {
                                MapExtensionsKt.showTrackRoutes$default(style, kotlin.collections.e.e(this.$feature), true, 0.0d, 4, null);
                            }
                            return Unit.f48771a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1421invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1421invoke() {
                        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new AnonymousClass1(mapboxMap2, feature, null), 2, null);
                    }
                }, 4, null);
            }
        }
        if (pointId == null) {
            return;
        }
        setSnapShotSource(MapExtensionsKt.POINT_SOURCE);
        setSnapShotId(pointId);
        final Feature feature2 = WayPointController.INSTANCE.getEntityById(pointId).getFeature();
        MapView mapView3 = this.snapshotMapView;
        if (mapView3 == null || (mapboxMap = mapView3.getMapboxMap()) == null) {
            return;
        }
        MapExtensionsKt.cameraForPoint(mapboxMap, feature2, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$3$1$1

            /* JADX INFO: renamed from: com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$3$1$1$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
            @DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$showSnapshot$3$1$1$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
                final /* synthetic */ Feature $feature;
                final /* synthetic */ MapboxMap $this_apply;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(MapboxMap mapboxMap, Feature feature, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$this_apply = mapboxMap;
                    this.$feature = feature;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$this_apply, this.$feature, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    kotlin.coroutines.intrinsics.a.c();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    Style style = this.$this_apply.getStyle();
                    if (style != null) {
                        MapExtensionsKt.showPoints$default(style, kotlin.collections.e.e(this.$feature), true, 0.0d, 4, null);
                    }
                    return Unit.f48771a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1422invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1422invoke() {
                kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new AnonymousClass1(mapboxMap, feature2, null), 2, null);
            }
        });
    }

    static /* synthetic */ void showSnapshot$default(CarbitMapView carbitMapView, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        carbitMapView.showSnapshot(str, str2);
    }

    public static /* synthetic */ void showTrackMenu$default(CarbitMapView carbitMapView, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        carbitMapView.showTrackMenu(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showTrackingRoute$lambda-56, reason: not valid java name */
    public static final void m1406showTrackingRoute$lambda56(String geoJsonResult, Style it) {
        Intrinsics.j(it, "it");
        Intrinsics.i(geoJsonResult, "geoJsonResult");
        MapExtensionsKt.showTrackingRoute(it, geoJsonResult);
    }

    private final void snapshot(final String id) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.carbit.map.sdk.ui.view.j
            @Override // java.lang.Runnable
            public final void run() {
                CarbitMapView.m1407snapshot$lambda23(this.f2070b, id);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-23, reason: not valid java name */
    public static final void m1407snapshot$lambda23(final CarbitMapView this$0, final String id) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(id, "$id");
        MapView mapView = this$0.snapshotMapView;
        if (mapView == null) {
            return;
        }
        mapView.snapshot(new MapView.OnSnapshotReady() { // from class: com.carbit.map.sdk.ui.view.f
            @Override // com.mapbox.maps.MapView.OnSnapshotReady
            public final void onSnapshotReady(Bitmap bitmap) {
                CarbitMapView.m1408snapshot$lambda23$lambda22(id, this$0, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-23$lambda-22, reason: not valid java name */
    public static final void m1408snapshot$lambda23$lambda22(String id, CarbitMapView this$0, Bitmap bitmap) {
        Intrinsics.j(id, "$id");
        Intrinsics.j(this$0, "this$0");
        if (bitmap == null) {
            return;
        }
        L.e(TAG, Intrinsics.s("截图:", id));
        ImageUtil.saveLocal$default(ImageUtil.INSTANCE, bitmap, id, null, 2, null);
        EventBus.getDefault().post(new MessageEvent(MessageType.UPDATE_IMG));
        this$0.setSnapshoting(false);
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-69, reason: not valid java name */
    public static final void m1409snapshot$lambda69(Function1 doNext, Bitmap bitmap) {
        Intrinsics.j(doNext, "$doNext");
        doNext.invoke(bitmap);
    }

    private final void snapshotMapLoadStyle() throws Throwable {
        MapView mapView;
        MapboxMap mapboxMap;
        if (CarbitMapSDK.INSTANCE.getShowTrackMode() == ShowTrackMode.NONE || this.inoperable || (mapView = this.snapshotMapView) == null || (mapboxMap = mapView.getMapboxMap()) == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapExtensionsKt.loadStyle(mapboxMap, context, getIsOffline(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$snapshotMapLoadStyle$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style it) {
                Intrinsics.j(it, "it");
                MapExtensionsKt.removeTrailRoute(it);
            }
        });
    }

    public static /* synthetic */ void startView$default(CarbitMapView carbitMapView, CustomView customView, Integer num, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            num = null;
        }
        carbitMapView.startView(customView, num);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void cancelAllAnimators() {
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        CameraAnimationsPlugin.DefaultImpls.cancelAllAnimators$default(CameraAnimationsUtils.getCamera(mapView), null, 1, null);
    }

    @Override // com.carbit.map.sdk.listen.OnCarbitModeChangeListen
    public void changeMode(boolean isOffLine) throws Throwable {
        if (isOffLine) {
            if (this.isOffline) {
                return;
            }
            setOfflineMode$default(this, null, null, 3, null);
        } else if (this.isOffline) {
            setOnlineMode$default(this, null, 1, null);
        }
    }

    @Override // com.carbit.map.sdk.listen.OnCarbitModeChangeListen
    public void changeNavi(boolean isNav) {
    }

    public final void checkOnlineNavigationMode(@Nullable Function0<Unit> doNext) throws Throwable {
        if (NavigationPresenter.INSTANCE.isNavigationDestroyed()) {
            L.d(TAG, "MapboxNavigation is destroyed");
            setOnlineMode(doNext);
            return;
        }
        MapboxMap mapboxMap = getMapboxMap();
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapSettingUtil.getMapStyle(), mapSettingUtil.get3DSwitch(), mapSettingUtil.getSkinType(), new AnonymousClass1(doNext));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    public final void checkShowStatusBarOrNot() {
        boolean z6;
        boolean z7 = false;
        if (this.mBinding.vgNext.getChildCount() > 0) {
            FrameLayout frameLayout = this.mBinding.vgNext;
            Intrinsics.i(frameLayout, "mBinding.vgNext");
            if (!(SequencesKt___SequencesKt.y(ViewGroupKt.getChildren(frameLayout)) instanceof GroupDestinationFloatingView)) {
                z6 = true;
            } else if (this.mBinding.vgSetting.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (this.mBinding.vgSetting.getVisibility() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        ViewCarbitMapBinding viewCarbitMapBinding = this.mBinding;
        if (z6 && this.immersionBar) {
            z7 = true;
        }
        viewCarbitMapBinding.setShowStatusBar(Boolean.valueOf(z7));
        Function1<? super Boolean, Unit> function1 = this.onShowToolBarListener;
        if (function1 == null) {
            return;
        }
        function1.invoke(Boolean.valueOf(z6));
    }

    public final void flyTo(double longitude, double latitude, double zoom) {
        MapboxMap mapboxMap = getMapboxMap();
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(Point.fromLngLat(longitude, latitude)).zoom(Double.valueOf(zoom)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().center(Point.f…tude)).zoom(zoom).build()");
        CameraAnimationsUtils.flyTo$default(mapboxMap, cameraOptionsBuild, null, 2, null);
    }

    public final boolean getAutoFly() {
        return this.autoFly;
    }

    public final int getCheckLastTrackStatus() {
        return this.checkLastTrackStatus;
    }

    @Nullable
    public final Function4<EditText, String, Integer, Function0<Unit>, Unit> getEditTextAttachCallback() {
        return this.editTextAttachCallback;
    }

    @Nullable
    public final Function1<EditText, Unit> getEditTextDetachCallback() {
        return this.editTextDetachCallback;
    }

    public final boolean getFlying() {
        return this.flying;
    }

    @Nullable
    public final Function0<Unit> getHomeButtonEvent() {
        return this.homeButtonEvent;
    }

    public final int getIdentity() {
        return this.identity;
    }

    public final boolean getImmersionBar() {
        return this.immersionBar;
    }

    public final boolean getLand() {
        return this.land;
    }

    public final long getLastTime() {
        return this.lastTime;
    }

    @NotNull
    public final TrackingMode getLastTrackingMode() {
        return this.lastTrackingMode;
    }

    public final double getLocationBearing() {
        return this.locationBearing;
    }

    @Nullable
    public final Point getLocationPoint() {
        return this.locationPoint;
    }

    @NotNull
    public final ViewCarbitMapBinding getMBinding() {
        return this.mBinding;
    }

    @Nullable
    public final FloatingView<?> getMFloatingView() {
        return this.mFloatingView;
    }

    @Nullable
    public final GroupFloatingView getMGroupFloatingView() {
        return this.mGroupFloatingView;
    }

    @Nullable
    public final TrackFloatingView getMTrackFloatingView() {
        return this.mTrackFloatingView;
    }

    @NotNull
    public final MapboxMap getMapboxMap() {
        MapboxMap mapboxMap = this.mapboxMap;
        if (mapboxMap != null) {
            return mapboxMap;
        }
        Intrinsics.B("mapboxMap");
        return null;
    }

    @Nullable
    public final Function0<Unit> getMirrorButtonEvent() {
        return this.mirrorButtonEvent;
    }

    @Nullable
    public final NavigationView getNavigationView() {
        if (this.isNavigation) {
            FloatingView<?> floatingView = this.mFloatingView;
            if (floatingView instanceof NavigationView) {
                if (floatingView != null) {
                    return (NavigationView) floatingView;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
        }
        return null;
    }

    @NotNull
    public final Double[] getOffsets() {
        return this.offsets;
    }

    @Nullable
    public final Function0<Unit> getOnMapClickListener() {
        return this.onMapClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnSettingClickListener() {
        return this.onSettingClickListener;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnShowToolBarListener() {
        return this.onShowToolBarListener;
    }

    @Nullable
    public final Function0<Unit> getOnStyleLoadedListener() {
        return this.onStyleLoadedListener;
    }

    @Nullable
    public final Function0<Unit> getOnThemeRefreshForHudListener() {
        return this.onThemeRefreshForHudListener;
    }

    public final int getSafeAreaMarginBottom() {
        return this.safeAreaMarginBottom;
    }

    public final int getSafeAreaMarginEnd() {
        return this.safeAreaMarginEnd;
    }

    public final int getSafeAreaMarginStart() {
        return this.safeAreaMarginStart;
    }

    public final int getSafeAreaMarginTop() {
        return this.safeAreaMarginTop;
    }

    @Nullable
    public final Function2<File, Function0<Unit>, Unit> getShareImageCallback() {
        return this.shareImageCallback;
    }

    public final boolean getShowCompassIcon() {
        return this.showCompassIcon;
    }

    public final boolean getShowHomeButtonWidget() {
        return this.showHomeButtonWidget;
    }

    public final boolean getShowMirrorWidget() {
        return this.showMirrorWidget;
    }

    public final boolean getShowZoomWidget() {
        return this.showZoomWidget;
    }

    @NotNull
    public final String getSnapShotId() {
        return this.snapShotId;
    }

    @NotNull
    public final String getSnapShotSource() {
        return this.snapShotSource;
    }

    public final boolean getSnapshoting() {
        return this.snapshoting;
    }

    public final boolean getSupportSharePlatform() {
        return this.supportSharePlatform;
    }

    @NotNull
    public final TrackingMode getTrackingMode() {
        return this.trackingMode;
    }

    public final void goSetting() {
        Unit unit;
        Function0<Unit> function0 = this.onSettingClickListener;
        if (function0 == null) {
            unit = null;
        } else {
            function0.invoke();
            unit = Unit.f48771a;
        }
        if (unit == null) {
            getMBinding().vgSetting.setVisibility(0);
            checkShowStatusBarOrNot();
        }
    }

    /* JADX INFO: renamed from: is3DMode, reason: from getter */
    public final boolean getIs3DMode() {
        return this.is3DMode;
    }

    /* JADX INFO: renamed from: isNavigation, reason: from getter */
    public final boolean getIsNavigation() {
        return this.isNavigation;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    public final void localizeOsmLanguage(@NotNull OsmLanguage lang) {
        Intrinsics.j(lang, "lang");
        Style style = getMapboxMap().getStyle();
        if (style == null) {
            return;
        }
        MapSettingUtilKt.localizeOsmLanguage(style, lang.getValue());
    }

    public final boolean onBackPressed() {
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        if (!CustomViewKt.onBackPressed$default(frameLayout, 0, 1, null)) {
            return false;
        }
        if (this.mBinding.vgSetting.getVisibility() == 0) {
            return this.mBinding.vgSetting.onBackPressed();
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView instanceof NavigationView) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).onBackPressed();
        }
        return true;
    }

    public final void onDestroy() {
        L.d(TAG, "onDestroy");
        CarbitMapModeManager.getInstance().removeCarbitModeChangeListen(this);
        this.safeAreaMarginTop = 0;
        this.safeAreaMarginBottom = 0;
        this.safeAreaMarginStart = 0;
        this.safeAreaMarginEnd = 0;
        EventBus.getDefault().unregister(this);
        this.mBinding.mapView.onDestroy();
        MapView mapView = this.snapshotMapView;
        if (mapView != null) {
            mapView.onDestroy();
        }
        this.mBinding.vgSetting.onDestroy();
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.onDestroy();
        }
        TrackFloatingView trackFloatingView = this.mTrackFloatingView;
        if (trackFloatingView != null) {
            trackFloatingView.onDestroy();
        }
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.onDestroy();
        }
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        for (View view : ViewGroupKt.getChildren(frameLayout)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onDestroy();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent event) throws Throwable {
        Unit unit;
        Unit unit2;
        MapView mapView;
        MapboxMap mapboxMap;
        Intrinsics.j(event, "event");
        if (!this.inoperable || MessageTypeKt.isInoperableSupport(event.getType())) {
            L.d(TAG, Intrinsics.s("onMessageEvent: ", event.getType()));
            switch (WhenMappings.$EnumSwitchMapping$1[event.getType().ordinal()]) {
                case 1:
                    setMGroupFloatingView(null);
                    GroupUtil groupUtil = GroupUtil.INSTANCE;
                    if (groupUtil.isConnected()) {
                        groupUtil.exitGroup();
                    }
                    FrameLayout frameLayout = this.mBinding.vgNext;
                    Intrinsics.i(frameLayout, "mBinding.vgNext");
                    for (View view : ViewGroupKt.getChildren(frameLayout)) {
                        if (view instanceof ExploreView) {
                            getMBinding().vgNext.removeView(view);
                        }
                        if (view instanceof PreviewMapView) {
                            PreviewMapView previewMapView = (PreviewMapView) view;
                            if (previewMapView.getType() == PreviewMapType.EXPLORE_TRACK || previewMapView.getType() == PreviewMapType.EXPLORE_POINT) {
                                getMBinding().vgNext.removeView(view);
                            }
                        }
                    }
                    return;
                case 2:
                    if (this.mBinding.vgNext.getChildCount() == 0 && this.mGroupFloatingView == null && this.checkLastTrackStatus == 2) {
                        EventBus.getDefault().post(new MessageEvent(MessageType.START_TRACKING));
                        return;
                    }
                    return;
                case 3:
                    setMGroupFloatingView(null);
                    FrameLayout frameLayout2 = this.mBinding.vgNext;
                    Intrinsics.i(frameLayout2, "mBinding.vgNext");
                    for (View view2 : ViewGroupKt.getChildren(frameLayout2)) {
                        if ((view2 instanceof GroupListView) || (view2 instanceof GroupPassInputView) || (view2 instanceof GroupSettingView) || (view2 instanceof CommonInputView)) {
                            ((CustomView) view2).finish();
                        }
                    }
                    return;
                case 4:
                    showSnapshot$default(this, event.getString(), null, 2, null);
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.v
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1393onMessageEvent$lambda36(style);
                        }
                    });
                    return;
                case 5:
                case 6:
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.w
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1394onMessageEvent$lambda38(style);
                        }
                    });
                    return;
                case 7:
                    this.mBinding.vgNext.removeAllViews();
                    final String string = event.getString();
                    if (string == null) {
                        return;
                    }
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.x
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1395onMessageEvent$lambda41$lambda40(string, style);
                        }
                    });
                    Unit unit3 = Unit.f48771a;
                    return;
                case 8:
                    showSnapshot$default(this, null, event.getString(), 1, null);
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.g
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1396onMessageEvent$lambda43(style);
                        }
                    });
                    return;
                case 9:
                    showSnapshot$default(this, null, event.getString(), 1, null);
                    return;
                case 10:
                    showSnapshot$default(this, event.getString(), null, 2, null);
                    return;
                case 11:
                case 12:
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.h
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1397onMessageEvent$lambda45(style);
                        }
                    });
                    return;
                case 13:
                    showTrackingRoute();
                    return;
                case 14:
                    SearchResultItem searchResultItem = (SearchResultItem) event.getSerializable();
                    Context context = getContext();
                    Intrinsics.i(context, "context");
                    startView$default(this, new SearchRouteView(context, null, searchResultItem, this.land, 2, null), null, 2, null);
                    return;
                case 15:
                    String string2 = event.getString();
                    String string3 = event.getString("searchKeyWord");
                    boolean z6 = event.getBoolean();
                    int i7 = event.getInt();
                    L.d(TAG, Intrinsics.s("titleRes = ", Integer.valueOf(i7)));
                    if (string2 == null) {
                        return;
                    }
                    if (string3 == null) {
                        unit = null;
                    } else {
                        Context context2 = getContext();
                        Intrinsics.i(context2, "context");
                        startView$default(this, new SearchResultView(context2, null, string3, string2, null, i7, z6, getLand(), false, 274, null), null, 2, null);
                        unit = Unit.f48771a;
                    }
                    if (unit == null) {
                        Context context3 = getContext();
                        Intrinsics.i(context3, "context");
                        startView$default(this, new SearchResultView(context3, null, string2, null, null, i7, z6, getLand(), false, 282, null), null, 2, null);
                    }
                    Unit unit4 = Unit.f48771a;
                    return;
                case 16:
                    String string4 = event.getString();
                    boolean z7 = event.getBoolean();
                    int i8 = event.getInt();
                    L.d(TAG, Intrinsics.s("titleRes = ", Integer.valueOf(i8)));
                    if (string4 == null) {
                        return;
                    }
                    Context context4 = getContext();
                    Intrinsics.i(context4, "context");
                    startView$default(this, new SearchResultView(context4, null, null, null, string4, i8, z7, getLand(), false, SubsamplingScaleImageView.ORIENTATION_270, null), null, 2, null);
                    Unit unit5 = Unit.f48771a;
                    return;
                case 17:
                    String string5 = event.getString();
                    String string6 = event.getString("searchKeyWord");
                    boolean z8 = event.getBoolean();
                    int i9 = event.getInt();
                    L.d(TAG, Intrinsics.s("titleRes = ", Integer.valueOf(i9)));
                    if (string5 == null) {
                        return;
                    }
                    if (string6 == null) {
                        unit2 = null;
                    } else {
                        Context context5 = getContext();
                        Intrinsics.i(context5, "context");
                        startView$default(this, new SearchResultView(context5, null, string6, string5, null, i9, z8, getLand(), true, 18, null), null, 2, null);
                        unit2 = Unit.f48771a;
                    }
                    if (unit2 == null) {
                        Context context6 = getContext();
                        Intrinsics.i(context6, "context");
                        startView$default(this, new SearchResultView(context6, null, string5, null, null, i9, z8, getLand(), true, 26, null), null, 2, null);
                    }
                    Unit unit6 = Unit.f48771a;
                    return;
                case 18:
                    String string7 = event.getString();
                    Context context7 = getContext();
                    Intrinsics.i(context7, "context");
                    setPreviewMapView(new PreviewMapView(context7, null, PreviewMapType.EXPLORE_TRACK, string7, null, null, this.isOffline, this.land, 50, null));
                    return;
                case 19:
                    String string8 = event.getString();
                    Context context8 = getContext();
                    Intrinsics.i(context8, "context");
                    setPreviewMapView(new PreviewMapView(context8, null, PreviewMapType.EXPLORE_POINT, string8, null, null, this.isOffline, this.land, 50, null));
                    return;
                case 20:
                    String string9 = event.getString();
                    if (string9 != null) {
                        showSnapshot$default(this, string9, null, 2, null);
                        Unit unit7 = Unit.f48771a;
                    }
                    getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.i
                        @Override // com.mapbox.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            CarbitMapView.m1398onMessageEvent$lambda53(style);
                        }
                    });
                    return;
                case 21:
                    MapSettingUtil.INSTANCE.saveDestinationPoint(null);
                    exitNavigationMode$default(this, false, 1, null);
                    if (this.mGroupFloatingView == null) {
                        return;
                    }
                    MapView mapView2 = getMBinding().mapView;
                    Intrinsics.i(mapView2, "mBinding.mapView");
                    MapExtensionsKt.setGroupLocationType(mapView2);
                    Unit unit8 = Unit.f48771a;
                    return;
                case 22:
                    this.mBinding.vgNext.removeAllViews();
                    setNavigationMode();
                    DirectionsRoute directionsRoute = (DirectionsRoute) event.getSerializable();
                    FloatingView<?> floatingView = this.mFloatingView;
                    if (floatingView == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
                    }
                    ((NavigationView) floatingView).setRouteAndStartNavigation(kotlin.collections.e.e(directionsRoute));
                    MapView mapView3 = this.mBinding.mapView;
                    Intrinsics.i(mapView3, "mBinding.mapView");
                    MapExtensionsKt.setDefaultLocationType(mapView3);
                    return;
                case 23:
                    CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
                    Point locationPoint = carbitMapSDK.getLocationPoint();
                    if (locationPoint == null) {
                        return;
                    }
                    if (getIsOffline()) {
                        setOnlineMode$default(this, null, 1, null);
                    }
                    if (getMFloatingView() instanceof NavigationView) {
                        L.d(TAG, "current is in navigation view");
                    } else {
                        final Point point = (Point) event.getSerializable();
                        final LoadingPopupView loadingPopupViewShowLoadingDialog$default = XPopupUtil.showLoadingDialog$default(XPopupUtil.INSTANCE, null, 1, null);
                        RoutePresenter.INSTANCE.requestRoutes(locationPoint, point, carbitMapSDK.getRequestRouteType(), new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$onMessageEvent$14$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1413invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1413invoke() {
                                XPopupUtil xPopupUtil = XPopupUtil.INSTANCE;
                                xPopupUtil.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                String string10 = this.getContext().getString(R.string.route_failed);
                                String string11 = this.getContext().getString(R.string.mapbox_ok);
                                String string12 = this.getContext().getString(R.string.mapbox_cancel);
                                final Point point2 = point;
                                XPopupUtil.showConfirm$default(xPopupUtil, null, string10, string11, string12, false, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$onMessageEvent$14$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1414invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1414invoke() {
                                        EventBus.getDefault().post(new MessageEvent(MessageType.START_NAVIGATION_FORM_POINT).put(point2));
                                    }
                                }, 32, null);
                            }
                        }, new Function1<List<? extends DirectionsRoute>, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$onMessageEvent$14$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((List<? extends DirectionsRoute>) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull List<? extends DirectionsRoute> routes) {
                                Intrinsics.j(routes, "routes");
                                XPopupUtil.INSTANCE.dismissLoadingDialog(loadingPopupViewShowLoadingDialog$default);
                                this.setNavigationMode();
                                FloatingView<?> mFloatingView = this.getMFloatingView();
                                if (mFloatingView == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
                                }
                                ((NavigationView) mFloatingView).setRouteAndStartNavigation(routes);
                            }
                        });
                    }
                    Unit unit9 = Unit.f48771a;
                    return;
                case 24:
                    if (this.isOffline) {
                        return;
                    }
                    MapboxMap mapboxMap2 = getMapboxMap();
                    Context context9 = getContext();
                    Intrinsics.i(context9, "context");
                    MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
                    MapSettingUtilKt.loadMyStyle(mapboxMap2, context9, mapSettingUtil.getMapStyle(), this.isNavigation ? false : mapSettingUtil.get3DSwitch(), mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.15
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Style) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull Style it) {
                            Intrinsics.j(it, "it");
                            CarbitMapView.this.onOnlineStyleLoaded(it);
                        }
                    });
                    CarbitMapSDK carbitMapSDK2 = CarbitMapSDK.INSTANCE;
                    if ((carbitMapSDK2.getShowTrackMode() != ShowTrackMode.ONLINE && carbitMapSDK2.getShowTrackMode() != ShowTrackMode.BOTH) || (mapView = this.snapshotMapView) == null || (mapboxMap = mapView.getMapboxMap()) == null) {
                        return;
                    }
                    Context context10 = getContext();
                    Intrinsics.i(context10, "context");
                    MapSettingUtilKt.loadMyStyle$default(mapboxMap, context10, mapSettingUtil.getMapStyle(), false, mapSettingUtil.getSkinType(), null, 16, null);
                    Unit unit10 = Unit.f48771a;
                    return;
                case 25:
                    MapView mapView4 = this.mBinding.mapView;
                    Intrinsics.i(mapView4, "mBinding.mapView");
                    ScaleBarUtils.getScaleBar(mapView4).setMetricUnits(MapSettingUtil.INSTANCE.isMetricUnits());
                    return;
                case 26:
                    if (this.isOffline || this.isNavigation) {
                        return;
                    }
                    boolean z9 = this.is3DMode;
                    MapSettingUtil mapSettingUtil2 = MapSettingUtil.INSTANCE;
                    if (z9 == mapSettingUtil2.get3DSwitch()) {
                        return;
                    }
                    this.is3DMode = mapSettingUtil2.get3DSwitch();
                    MapExtensionsKt.switch3dMode(getMapboxMap(), this.is3DMode);
                    MapView mapView5 = this.mBinding.mapView;
                    Intrinsics.i(mapView5, "mBinding.mapView");
                    GesturesUtils.getGestures(mapView5).setRotateEnabled(this.is3DMode);
                    MapView mapView6 = this.mBinding.mapView;
                    Intrinsics.i(mapView6, "mBinding.mapView");
                    GesturesUtils.getGestures(mapView6).setPitchEnabled(this.is3DMode);
                    return;
                case 27:
                    if (this.isOffline) {
                        return;
                    }
                    MapExtensionsKt.switchTraffic(getMapboxMap(), Boolean.valueOf(MapSettingUtil.INSTANCE.getTrafficSwitch()));
                    return;
                case 28:
                    CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.16
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1415invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1415invoke() {
                            final CarbitMapView carbitMapView = CarbitMapView.this;
                            CarbitMapSDKKt.verifyNetWork$default(null, null, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.16.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1416invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1416invoke() {
                                    final CarbitMapView carbitMapView2 = carbitMapView;
                                    CarbitMapSDKKt.verifyGroupPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.16.1.1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m1417invoke();
                                            return Unit.f48771a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m1417invoke() {
                                            final CarbitMapView carbitMapView3 = carbitMapView2;
                                            CarbitMapSDKKt.needAccountLogin(new Function3<String, String, String, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.16.1.1.1
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((String) obj, (String) obj2, (String) obj3);
                                                    return Unit.f48771a;
                                                }

                                                /* JADX WARN: Multi-variable type inference failed */
                                                public final void invoke(@NotNull String userId, @Nullable String str, @Nullable String str2) {
                                                    GroupUser user;
                                                    GroupUser user2;
                                                    Intrinsics.j(userId, "userId");
                                                    LoginResponse loginResponse = GroupManager.INSTANCE.getLoginResponse();
                                                    boolean zE = Intrinsics.e(userId, SPUtils.getInstance().getString(GroupUtil.LAST_ACCOUNT_ID));
                                                    AttributeSet attributeSet = null;
                                                    Object[] objArr = 0;
                                                    boolean zE2 = Intrinsics.e(str, (loginResponse == null || (user = loginResponse.getUser()) == null) ? null : user.getNickName());
                                                    boolean zE3 = Intrinsics.e(str2, (loginResponse == null || (user2 = loginResponse.getUser()) == null) ? null : user2.getAvatar());
                                                    L.d(CarbitMapView.TAG, "isLastID:" + zE + ",isLastName:" + zE2 + ",isLastAvatar:" + zE3);
                                                    if (loginResponse != null && zE && zE2 && zE3) {
                                                        GroupUtil groupUtil2 = GroupUtil.INSTANCE;
                                                        groupUtil2.setUserId(loginResponse.getUser().getUserId());
                                                        L.d(CarbitMapView.TAG, Intrinsics.s("GroupUtil.userId:", Long.valueOf(groupUtil2.getUserId())));
                                                        CarbitMapView carbitMapView4 = carbitMapView3;
                                                        Context context11 = carbitMapView3.getContext();
                                                        Intrinsics.i(context11, "context");
                                                        CarbitMapView.startView$default(carbitMapView4, new GroupListView(context11, attributeSet, 2, objArr == true ? 1 : 0), null, 2, null);
                                                        return;
                                                    }
                                                    if (str != null) {
                                                        if (!zE) {
                                                            GroupHistoryController.INSTANCE.removeAll();
                                                        }
                                                        L.d(CarbitMapView.TAG, "userId:" + userId + ",name:" + ((Object) str) + ",avatar:" + ((Object) str2));
                                                        GroupUtil groupUtil3 = GroupUtil.INSTANCE;
                                                        Context context12 = carbitMapView3.getContext();
                                                        Intrinsics.i(context12, "context");
                                                        final CarbitMapView carbitMapView5 = carbitMapView3;
                                                        groupUtil3.login(context12, userId, str, str2, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.onMessageEvent.16.1.1.1.1
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function0
                                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                                m1418invoke();
                                                                return Unit.f48771a;
                                                            }

                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                            public final void m1418invoke() {
                                                                CarbitMapView carbitMapView6 = carbitMapView5;
                                                                Context context13 = carbitMapView5.getContext();
                                                                Intrinsics.i(context13, "context");
                                                                CarbitMapView.startView$default(carbitMapView6, new GroupListView(context13, null, 2, 0 == true ? 1 : 0), null, 2, null);
                                                            }
                                                        });
                                                    }
                                                }
                                            });
                                        }
                                    });
                                }
                            }, 3, null);
                        }
                    });
                    return;
                case 29:
                    showGroupFloatingView(event.getLong());
                    return;
                case 30:
                    setMGroupFloatingView(null);
                    if (!event.getBoolean() || this.isNavigation) {
                        return;
                    }
                    MapboxMap mapboxMap3 = getMapboxMap();
                    CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(this.locationPoint).build();
                    Intrinsics.i(cameraOptionsBuild, "Builder().center(locationPoint).build()");
                    CameraAnimationsUtils.flyTo$default(mapboxMap3, cameraOptionsBuild, null, 2, null);
                    return;
                case 31:
                    setTrackingMode(TrackingMode.NO_TRACKING);
                    Context context11 = getContext();
                    Intrinsics.i(context11, "context");
                    MapView mapView7 = this.mBinding.mapView;
                    Intrinsics.i(mapView7, "mBinding.mapView");
                    startView$default(this, new GroupDestinationFloatingView(context11, mapView7, true, this.isOffline, this.land), null, 2, null);
                    return;
                case 32:
                    setTrackingMode(TrackingMode.NO_TRACKING);
                    Context context12 = getContext();
                    Intrinsics.i(context12, "context");
                    MapView mapView8 = this.mBinding.mapView;
                    Intrinsics.i(mapView8, "mBinding.mapView");
                    startView$default(this, new GroupDestinationFloatingView(context12, mapView8, false, this.isOffline, this.land), null, 2, null);
                    return;
                case 33:
                    if (this.isOffline) {
                        return;
                    }
                    XPopupUtil.INSTANCE.showToast(R.string.no_wifi);
                    GroupUtil.INSTANCE.exitGroup();
                    if (this.isNavigation) {
                        exitNavigationMode(false);
                        return;
                    } else {
                        setOfflineMode$default(this, null, null, 3, null);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    public final void onPause() {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView instanceof NavigationView) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).onPause();
        }
    }

    public final void onResume() {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView instanceof NavigationView) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).onResume();
        }
    }

    public final void onStart() {
        this.mBinding.mapView.onStart();
        MapView mapView = this.snapshotMapView;
        if (mapView != null) {
            mapView.onStart();
        }
        MapView mapView2 = this.mBinding.mapView;
        Intrinsics.i(mapView2, "mBinding.mapView");
        LocationComponentUtils.getLocationComponent(mapView2).addOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        LocationComponentUtils.getLocationComponent(mapView3).addOnIndicatorBearingChangedListener(this.onIndicatorBearingChangedListener);
        MapView mapView4 = this.mBinding.mapView;
        Intrinsics.i(mapView4, "mBinding.mapView");
        LocationProvider locationProvider = LocationComponentUtils.getLocationComponent(mapView4).getLocationProvider();
        L.d(TAG, Intrinsics.s("locationProvidver is ", locationProvider == null ? com.google.maps.android.BuildConfig.TRAVIS : locationProvider.getClass().getName()));
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getLocationProvider() == null) {
            MapView mapView5 = this.mBinding.mapView;
            Intrinsics.i(mapView5, "mBinding.mapView");
            carbitMapSDK.setLocationProvider(LocationComponentUtils.getLocationComponent(mapView5).getLocationProvider());
        }
        LocationProvider locationProvider2 = carbitMapSDK.getLocationProvider();
        if (locationProvider2 != null) {
            locationProvider2.registerLocationConsumer(this.locationConsumer);
        }
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(this.mFloatingView, 0);
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.onStart();
        }
        TrackFloatingView trackFloatingView = this.mTrackFloatingView;
        if (trackFloatingView != null) {
            trackFloatingView.onStart();
        }
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.onStart();
        }
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        for (View view : ViewGroupKt.getChildren(frameLayout)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onStart();
            }
        }
    }

    public final void onStop() {
        this.mBinding.mapView.onStop();
        MapView mapView = this.snapshotMapView;
        if (mapView != null) {
            mapView.onStop();
        }
        MapView mapView2 = this.mBinding.mapView;
        Intrinsics.i(mapView2, "mBinding.mapView");
        LocationComponentUtils.getLocationComponent(mapView2).removeOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        LocationComponentUtils.getLocationComponent(mapView3).removeOnIndicatorBearingChangedListener(this.onIndicatorBearingChangedListener);
        LocationProvider locationProvider = CarbitMapSDK.INSTANCE.getLocationProvider();
        if (locationProvider != null) {
            locationProvider.unRegisterLocationConsumer(this.locationConsumer);
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.onStop();
        }
        TrackFloatingView trackFloatingView = this.mTrackFloatingView;
        if (trackFloatingView != null) {
            trackFloatingView.onStop();
        }
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.onStop();
        }
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        for (View view : ViewGroupKt.getChildren(frameLayout)) {
            if (view instanceof CustomView) {
                ((CustomView) view).onStop();
            }
        }
    }

    public final void onThemeUpdate() {
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new C04941(null), 2, null);
    }

    public final void openGroupList() {
        if (CarbitMapSDK.INSTANCE.getGroupEnable()) {
            CarbitMapSDKKt.verifyGroupPermission(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.openGroupList.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1419invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1419invoke() {
                    CarbitMapView.this.getMBinding().vgNext.removeAllViews();
                    CarbitMapView.this.getMBinding().vgSetting.setVisibility(8);
                    EventBus.getDefault().post(new MessageEvent(MessageType.GO_GROUP));
                }
            });
        }
    }

    public final void resetManeuverViewWidth() {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView instanceof NavigationView) {
            if (floatingView == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
            }
            ((NavigationView) floatingView).resetManeuverViewWidth();
        }
    }

    public final void set3DMode(boolean z6) {
        this.is3DMode = z6;
    }

    public final void setAutoFly(boolean z6) {
        this.autoFly = z6;
    }

    public final void setCheckLastTrackStatus(int i7) {
        this.checkLastTrackStatus = i7;
    }

    public final void setDebug(boolean debug) {
        this.mBinding.setIsDebug(Boolean.valueOf(debug));
        getMapboxMap().setDebug(this.debugOptions, debug);
    }

    public final void setEditTextAttachCallback(@Nullable Function4<? super EditText, ? super String, ? super Integer, ? super Function0<Unit>, Unit> function4) {
        this.editTextAttachCallback = function4;
    }

    public final void setEditTextDetachCallback(@Nullable Function1<? super EditText, Unit> function1) {
        this.editTextDetachCallback = function1;
    }

    public final void setFlying(boolean z6) {
        this.flying = z6;
    }

    public final void setHomeButtonEvent(@Nullable Function0<Unit> function0) {
        this.homeButtonEvent = function0;
    }

    public final void setImmersionBar(boolean z6) {
        L.d(TAG, Intrinsics.s("mBinding.paddingTop:", Integer.valueOf(BarUtils.getStatusBarHeight())));
        this.mBinding.setPaddingTop(z6 ? Integer.valueOf(BarUtils.getStatusBarHeight()) : 0);
        ViewGroup.LayoutParams layoutParams = this.mBinding.vStatusBar.getLayoutParams();
        layoutParams.height = z6 ? BarUtils.getStatusBarHeight() : 0;
        this.mBinding.vStatusBar.setLayoutParams(layoutParams);
        this.immersionBar = z6;
    }

    public final void setLastTime(long j7) {
        this.lastTime = j7;
    }

    public final void setLastTrackingMode(@NotNull TrackingMode trackingMode) {
        Intrinsics.j(trackingMode, "<set-?>");
        this.lastTrackingMode = trackingMode;
    }

    public final void setLocationBearing(double d7) {
        if (!this.isNavigation && this.trackingMode == TrackingMode.TRACKING && !this.flying) {
            MapboxMap mapboxMap = getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().bearing(Double.valueOf(d7)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().bearing(value).build()");
            mapboxMap.setCamera(cameraOptionsBuild);
        }
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.setLocationBearing(d7);
        }
        this.locationBearing = d7;
    }

    public final void setLocationOffsets(@NotNull Double[] offsets) {
        Intrinsics.j(offsets, "offsets");
        this.offsets = offsets;
    }

    public final void setLocationPoint(@Nullable Point point) {
        if (point != null) {
            if (point.latitude() > 90.0d || point.latitude() < -90.0d || point.longitude() > 180.0d || point.longitude() < -180.0d) {
                XPopupUtil.INSTANCE.showToast(R.string.point_error);
                return;
            }
            GroupFloatingView mGroupFloatingView = getMGroupFloatingView();
            if (mGroupFloatingView != null) {
                mGroupFloatingView.setLocationPoint(point);
            }
            if (!getIsNavigation() && ((getTrackingMode() == TrackingMode.TRACKING || getTrackingMode() == TrackingMode.TRACKING_NORTH) && !getFlying())) {
                MapboxMap mapboxMap = getMapboxMap();
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(point).padding(new EdgeInsets(getOffsets()[0].doubleValue(), getOffsets()[1].doubleValue(), getOffsets()[2].doubleValue(), getOffsets()[3].doubleValue())).build();
                Intrinsics.i(cameraOptionsBuild, "Builder().center(value)\n…                 .build()");
                mapboxMap.setCamera(cameraOptionsBuild);
            }
            if (!this.inoperable) {
                checkLastTrack();
            }
        }
        this.locationPoint = point;
    }

    public final void setMBinding(@NotNull ViewCarbitMapBinding viewCarbitMapBinding) {
        Intrinsics.j(viewCarbitMapBinding, "<set-?>");
        this.mBinding = viewCarbitMapBinding;
    }

    public final void setMFloatingView(@Nullable FloatingView<?> floatingView) {
        this.mBinding.vgFloating.removeAllViews();
        if (floatingView != null) {
            floatingView.setShowHomeButtonWidget(this.showHomeButtonWidget);
            this.mBinding.vgFloating.addView(floatingView);
        }
        this.mFloatingView = floatingView;
    }

    public final void setMGroupFloatingView(@Nullable GroupFloatingView groupFloatingView) {
        if (groupFloatingView == null) {
            this.mBinding.vgGroup.removeView(this.mGroupFloatingView);
            GroupFloatingView groupFloatingView2 = this.mGroupFloatingView;
            if (groupFloatingView2 != null) {
                groupFloatingView2.onStop();
            }
            GroupFloatingView groupFloatingView3 = this.mGroupFloatingView;
            if (groupFloatingView3 != null) {
                groupFloatingView3.onDestroy();
            }
            FloatingView<?> floatingView = this.mFloatingView;
            if (floatingView instanceof OnlineFloatingView) {
                if (floatingView == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OnlineFloatingView");
                }
                ((OnlineFloatingView) floatingView).showGroupType(false);
            } else if (floatingView instanceof OfflineFloatingView) {
                if (floatingView == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OfflineFloatingView");
                }
                ((OfflineFloatingView) floatingView).showGroupType(false);
            }
            MapView mapView = this.mBinding.mapView;
            Intrinsics.i(mapView, "mBinding.mapView");
            MapExtensionsKt.setDefaultLocationType(mapView);
        } else {
            this.mBinding.vgGroup.removeView(this.mGroupFloatingView);
            GroupFloatingView groupFloatingView4 = this.mGroupFloatingView;
            if (groupFloatingView4 != null) {
                groupFloatingView4.onStop();
            }
            this.mBinding.vgGroup.addView(groupFloatingView);
            groupFloatingView.onStart();
            FloatingView<?> floatingView2 = this.mFloatingView;
            if (floatingView2 instanceof OnlineFloatingView) {
                if (floatingView2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OnlineFloatingView");
                }
                ((OnlineFloatingView) floatingView2).showGroupType(true);
            } else if (floatingView2 instanceof OfflineFloatingView) {
                if (floatingView2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OfflineFloatingView");
                }
                ((OfflineFloatingView) floatingView2).showGroupType(true);
            }
            if (this.isNavigation) {
                MapView mapView2 = this.mBinding.mapView;
                Intrinsics.i(mapView2, "mBinding.mapView");
                MapExtensionsKt.setDefaultLocationType(mapView2);
                groupFloatingView.setVisibility(8);
            } else {
                MapView mapView3 = this.mBinding.mapView;
                Intrinsics.i(mapView3, "mBinding.mapView");
                MapExtensionsKt.setGroupLocationType(mapView3);
                groupFloatingView.setVisibility(0);
            }
        }
        this.mGroupFloatingView = groupFloatingView;
    }

    public final void setMTrackFloatingView(@Nullable TrackFloatingView trackFloatingView) {
        if (trackFloatingView == null) {
            this.mBinding.vgTrack.removeView(this.mTrackFloatingView);
        } else {
            this.mBinding.vgTrack.removeAllViews();
            this.mBinding.vgTrack.addView(trackFloatingView);
        }
        this.mTrackFloatingView = trackFloatingView;
    }

    public final void setMapboxMap(@NotNull MapboxMap mapboxMap) {
        Intrinsics.j(mapboxMap, "<set-?>");
        this.mapboxMap = mapboxMap;
    }

    public final void setMirrorButtonEvent(@Nullable Function0<Unit> function0) {
        this.mirrorButtonEvent = function0;
    }

    public final void setNavigation(boolean z6) {
        this.isNavigation = z6;
    }

    public final void setNavigationMode() {
        TrackUtil trackUtil = TrackUtil.INSTANCE;
        if (trackUtil.isTracking()) {
            TrackUtil.stopTracking$default(trackUtil, false, 1, null);
        }
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        setMFloatingView(new NavigationView(context, mapView, this.inoperable, this.land, new Rect(this.safeAreaMarginStart, this.safeAreaMarginTop, this.safeAreaMarginEnd, this.safeAreaMarginBottom)));
        Function0<Unit> function0 = this.onThemeRefreshForHudListener;
        if (function0 != null) {
            function0.invoke();
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setShowZoomWidget(this.showZoomWidget);
        }
        FloatingView<?> floatingView2 = this.mFloatingView;
        if (floatingView2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.NavigationView");
        }
        ((NavigationView) floatingView2).showMirror(this.showMirrorWidget);
        this.mBinding.vgSetting.setNavigationMode();
        MapView mapView2 = this.mBinding.mapView;
        Intrinsics.i(mapView2, "mBinding.mapView");
        GesturesUtils.getGestures(mapView2).setRotateEnabled(false);
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        GesturesUtils.getGestures(mapView3).setPitchEnabled(false);
        this.isNavigation = true;
        GroupFloatingView groupFloatingView = this.mGroupFloatingView;
        if (groupFloatingView != null) {
            groupFloatingView.setVisibility(8);
        }
        TrackFloatingView trackFloatingView = this.mTrackFloatingView;
        if (trackFloatingView != null) {
            trackFloatingView.setVisibility(8);
        }
        this.mBinding.setShowCompass(Boolean.FALSE);
        CarbitMapModeManager.getInstance().changeNavi(true);
    }

    public final void setOffline(boolean z6) {
        this.isOffline = z6;
    }

    public final void setOfflineMode(@Nullable OsmMapStyle style, @Nullable final Function1<? super Style, Unit> onStyleLoaded) throws Throwable {
        TrackFloatingView trackFloatingView;
        Group joinedGroup;
        this.mBinding.vgSetting.setOfflineMode();
        this.isOffline = true;
        CarbitMapModeManager.isOffLine = true;
        MapboxMap mapboxMap = getMapboxMap();
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtilKt.loadOfflineStyle(mapboxMap, context, style, new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.setOfflineMode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style2) {
                Intrinsics.j(style2, "style");
                Context context2 = CarbitMapView.this.getContext();
                Intrinsics.i(context2, "context");
                MapExtensionsKt.loadAvatarDefaultImages(style2, context2);
                CarbitMapView.this.onOfflineStyleLoaded(style2);
                Function1<Style, Unit> function1 = onStyleLoaded;
                if (function1 == null) {
                    return;
                }
                function1.invoke(style2);
            }
        });
        CarbitMapModeManager.getInstance().changeCarbitMode(this.isOffline);
        if (this.inoperable) {
            return;
        }
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        setMFloatingView(new OfflineFloatingView(context2, mapView, this.trackingMode));
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(this.mFloatingView, 0);
        }
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setShowZoomWidget(this.showZoomWidget);
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.OFFLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) {
            Context context3 = getContext();
            Intrinsics.i(context3, "context");
            MapView mapView2 = this.mBinding.mapView;
            Intrinsics.i(mapView2, "mBinding.mapView");
            trackFloatingView = new TrackFloatingView(context3, mapView2, this.land);
        } else {
            trackFloatingView = null;
        }
        setMTrackFloatingView(trackFloatingView);
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (groupUtil.isConnected() && (joinedGroup = groupUtil.getJoinedGroup()) != null) {
            showGroupFloatingView(joinedGroup.getRoomId());
        }
        snapshotMapLoadStyle();
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        ScaleBarUtils.getScaleBar(mapView3).setTextColor(getResources().getColor(android.R.color.black));
    }

    public final void setOffsets(@NotNull Double[] dArr) {
        Intrinsics.j(dArr, "<set-?>");
        this.offsets = dArr;
    }

    public final void setOnMapClickListener(@Nullable Function0<Unit> function0) {
        this.onMapClickListener = function0;
    }

    public final void setOnSettingClickListener(@Nullable Function0<Unit> function0) {
        this.onSettingClickListener = function0;
    }

    public final void setOnShowToolBarListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onShowToolBarListener = function1;
    }

    public final void setOnStyleLoadedListener(@Nullable Function0<Unit> function0) {
        this.onStyleLoadedListener = function0;
    }

    public final void setOnThemeRefreshForHudListener(@Nullable Function0<Unit> function0) {
        this.onThemeRefreshForHudListener = function0;
    }

    public final void setOnlineMode(@Nullable final Function0<Unit> doNext) throws Throwable {
        Group joinedGroup;
        this.mBinding.vgSetting.setOnlineMode();
        this.isOffline = false;
        CarbitMapModeManager.isOffLine = false;
        MapboxMap mapboxMap = getMapboxMap();
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        MapSettingUtilKt.loadMyStyle(mapboxMap, context, mapSettingUtil.getMapStyle(), mapSettingUtil.get3DSwitch(), mapSettingUtil.getSkinType(), new Function1<Style, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.setOnlineMode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Style) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Style style) {
                Intrinsics.j(style, "style");
                Context context2 = CarbitMapView.this.getContext();
                Intrinsics.i(context2, "context");
                MapExtensionsKt.loadAvatarDefaultImages(style, context2);
                Function0<Unit> function0 = doNext;
                if (function0 != null) {
                    function0.invoke();
                }
                CarbitMapView.this.onOnlineStyleLoaded(style);
                MapExtensionsKt.loadGeojson(style);
            }
        });
        CarbitMapModeManager.getInstance().changeCarbitMode(this.isOffline);
        GroupUtil groupUtil = GroupUtil.INSTANCE;
        if (groupUtil.isConnected() && (joinedGroup = groupUtil.getJoinedGroup()) != null) {
            showGroupFloatingView(joinedGroup.getRoomId());
        }
        if (this.inoperable) {
            return;
        }
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        GesturesUtils.getGestures(mapView).setRotateEnabled(mapSettingUtil.get3DSwitch());
        MapView mapView2 = this.mBinding.mapView;
        Intrinsics.i(mapView2, "mBinding.mapView");
        GesturesUtils.getGestures(mapView2).setPitchEnabled(mapSettingUtil.get3DSwitch());
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        setMFloatingView(new OnlineFloatingView(context2, mapView3, this.trackingMode, this.land));
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setShowZoomWidget(this.showZoomWidget);
        }
        FloatingView<?> floatingView2 = this.mFloatingView;
        if (floatingView2 != null) {
            floatingView2.setShowHomeButtonWidget(this.showHomeButtonWidget);
        }
        post(new Runnable() { // from class: com.carbit.map.sdk.ui.view.p
            @Override // java.lang.Runnable
            public final void run() {
                CarbitMapView.m1399setOnlineMode$lambda27(this.f2085b);
            }
        });
        if (CarbitMapModeManager.isFullView) {
            TranslucentStatusUtil.applyStatusBarMargin(this.mFloatingView, 0);
        }
        if (this.mGroupFloatingView != null) {
            FloatingView<?> floatingView3 = this.mFloatingView;
            if (floatingView3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OnlineFloatingView");
            }
            ((OnlineFloatingView) floatingView3).showGroupType(true);
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if ((carbitMapSDK.getShowTrackMode() == ShowTrackMode.ONLINE || carbitMapSDK.getShowTrackMode() == ShowTrackMode.BOTH) && !this.inoperable) {
            if (this.mTrackFloatingView == null) {
                Context context3 = getContext();
                Intrinsics.i(context3, "context");
                MapView mapView4 = this.mBinding.mapView;
                Intrinsics.i(mapView4, "mBinding.mapView");
                setMTrackFloatingView(new TrackFloatingView(context3, mapView4, this.land));
            }
            TrackFloatingView trackFloatingView = this.mTrackFloatingView;
            if (trackFloatingView != null) {
                trackFloatingView.setVisibility(0);
            }
        } else {
            setMTrackFloatingView(null);
        }
        snapshotMapLoadStyle();
    }

    public final void setSafeArea(int top2, int bottom, int start, int end) {
        L.d(TAG, "setSafeArea top : " + top2 + "  bottom : " + bottom + "   start : " + start + "   end : " + end);
        this.mBinding.setSafeAreaMarginTop(Integer.valueOf(top2));
        this.mBinding.setSafeAreaMarginBottom(Integer.valueOf(bottom));
        this.mBinding.setSafeAreaMarginStart(Integer.valueOf(start));
        this.mBinding.setSafeAreaMarginEnd(Integer.valueOf(end));
        this.safeAreaMarginTop = top2;
        this.safeAreaMarginBottom = bottom;
        this.safeAreaMarginStart = start;
        this.safeAreaMarginEnd = end;
    }

    public final void setSafeAreaMarginBottom(int i7) {
        this.safeAreaMarginBottom = i7;
    }

    public final void setSafeAreaMarginEnd(int i7) {
        this.safeAreaMarginEnd = i7;
    }

    public final void setSafeAreaMarginStart(int i7) {
        this.safeAreaMarginStart = i7;
    }

    public final void setSafeAreaMarginTop(int i7) {
        this.safeAreaMarginTop = i7;
    }

    public final void setShareImageCallback(@Nullable Function2<? super File, ? super Function0<Unit>, Unit> function2) {
        this.shareImageCallback = function2;
    }

    public final void setShowCompassIcon(boolean z6) {
        this.showCompassIcon = z6;
    }

    public final void setShowHomeButtonWidget(boolean z6) {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setShowHomeButtonWidget(z6);
        }
        this.showHomeButtonWidget = z6;
    }

    public final void setShowMirrorWidget(boolean z6) {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null && (floatingView instanceof NavigationView)) {
            ((NavigationView) floatingView).showMirror(z6);
        }
        this.showMirrorWidget = z6;
    }

    public final void setShowZoomWidget(boolean z6) {
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setShowZoomWidget(z6);
        }
        this.showZoomWidget = z6;
    }

    public final void setSnapShotId(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.snapShotId = str;
    }

    public final void setSnapShotSource(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.snapShotSource = str;
    }

    public final void setSnapshoting(boolean z6) {
        this.snapshoting = z6;
    }

    public final void setStartType(int startType) {
        this.mStartType = startType;
    }

    public final void setSupportSharePlatform(boolean z6) {
        this.supportSharePlatform = z6;
    }

    public final void setTrackingMode(@NotNull final TrackingMode value) {
        Intrinsics.j(value, "value");
        FloatingView<?> floatingView = this.mFloatingView;
        if (floatingView != null) {
            floatingView.setTrackingDrawable(value);
        }
        MapAnimationOptions.Builder builderAnimatorListener = new MapAnimationOptions.Builder().duration(1000L).animatorListener(new Animator.AnimatorListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$trackingMode$animationOptions$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@Nullable Animator p6) {
                this.this$0.setFlying(false);
                this.this$0.trackingMode = value;
                L.d("CarbitMapView", "onAnimationCancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@Nullable Animator p6) {
                this.this$0.setFlying(false);
                this.this$0.trackingMode = value;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@Nullable Animator p6) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@Nullable Animator p6) {
                this.this$0.setFlying(true);
            }
        });
        L.d(TAG, Intrinsics.s("trackingMode: ", this.trackingMode));
        int i7 = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i7 == 1) {
            startTimer();
            this.trackingMode = value;
            return;
        }
        if (i7 != 2) {
            if (i7 != 3) {
                return;
            }
            stopTimer();
            CameraOptions cameraOptions = new CameraOptions.Builder().center(this.locationPoint).padding(new EdgeInsets(this.offsets[0].doubleValue(), this.offsets[1].doubleValue(), this.offsets[2].doubleValue(), this.offsets[3].doubleValue())).bearing(Double.valueOf(this.locationBearing)).zoom(Double.valueOf(16.0d)).build();
            try {
                MapboxMap mapboxMap = getMapboxMap();
                Intrinsics.i(cameraOptions, "cameraOptions");
                CameraAnimationsUtils.flyTo(mapboxMap, cameraOptions, builderAnimatorListener.build());
                GroupFloatingView groupFloatingView = this.mGroupFloatingView;
                if (groupFloatingView == null) {
                    return;
                }
                groupFloatingView.setFollow(false);
                return;
            } catch (Exception unused) {
                MapboxMap mapboxMap2 = getMapboxMap();
                Intrinsics.i(cameraOptions, "cameraOptions");
                mapboxMap2.setCamera(cameraOptions);
                this.trackingMode = value;
                return;
            }
        }
        stopTimer();
        CameraOptions cameraOptions2 = new CameraOptions.Builder().center(this.locationPoint).zoom(Double.valueOf(16.0d)).padding(new EdgeInsets(this.offsets[0].doubleValue(), this.offsets[1].doubleValue(), this.offsets[2].doubleValue(), this.offsets[3].doubleValue())).bearing(Double.valueOf(0.0d)).build();
        try {
            MapboxMap mapboxMap3 = getMapboxMap();
            Intrinsics.i(cameraOptions2, "cameraOptions");
            CameraAnimationsUtils.flyTo(mapboxMap3, cameraOptions2, builderAnimatorListener.build());
            GroupFloatingView groupFloatingView2 = this.mGroupFloatingView;
            if (groupFloatingView2 != null) {
                groupFloatingView2.setFollow(false);
            }
        } catch (Exception unused2) {
            MapboxMap mapboxMap4 = getMapboxMap();
            Intrinsics.i(cameraOptions2, "cameraOptions");
            mapboxMap4.setCamera(cameraOptions2);
            this.trackingMode = value;
        }
        FloatingView<?> floatingView2 = this.mFloatingView;
        if (floatingView2 == null) {
            return;
        }
        floatingView2.setRotation(0.0d);
    }

    public final boolean setZoomLevel(@FloatRange(from = 1.0d, fromInclusive = false, to = 23.0d, toInclusive = false) double zoom) {
        if (zoom <= 1.0d || zoom >= 23.0d) {
            return false;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new C04981(zoom, null), 2, null);
        return true;
    }

    public final void setupMapView() {
        Unit unit;
        L.d(TAG, Intrinsics.s("isLandscape: ", Boolean.valueOf(this.land)));
        this.mBinding.setShowCompass(Boolean.valueOf(this.inoperable && !CarbitMapSDK.INSTANCE.getCircularMeter() && this.showCompassIcon));
        ResourceOptionsManager.Companion companion = ResourceOptionsManager.INSTANCE;
        Context context = getContext();
        Intrinsics.i(context, "context");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        companion.getDefault(context, carbitMapSDK.getMapboxAccessToken());
        this.mBinding.vgSetting.setLand(this.land);
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        LocationComponentPlugin locationComponent = LocationComponentUtils.getLocationComponent(mapView);
        LocationProvider locationProvider = carbitMapSDK.getLocationProvider();
        if (locationProvider != null) {
            locationComponent.setLocationProvider(locationProvider);
        }
        MapView mapView2 = this.mBinding.mapView;
        Intrinsics.i(mapView2, "mBinding.mapView");
        MapSettingUtilKt.initSettings(mapView2, this.inoperable);
        setMapboxMap(this.mBinding.mapView.getMapboxMap());
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        Point location = mapSettingUtil.getLocation();
        if (location == null) {
            unit = null;
        } else {
            MapboxMap mapboxMap = getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(16.0d)).center(location).bearing(Double.valueOf(0.0d)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().zoom(16.0).cen…    .bearing(0.0).build()");
            mapboxMap.setCamera(cameraOptionsBuild);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            L.w(TAG, "no location info");
            MapboxMap mapboxMap2 = getMapboxMap();
            CameraOptions cameraOptionsBuild2 = new CameraOptions.Builder().zoom(Double.valueOf(16.0d)).bearing(Double.valueOf(0.0d)).build();
            Intrinsics.i(cameraOptionsBuild2, "Builder().zoom(16.0).bea…                 .build()");
            mapboxMap2.setCamera(cameraOptionsBuild2);
        }
        MapView mapView3 = this.mBinding.mapView;
        Intrinsics.i(mapView3, "mBinding.mapView");
        ScaleBarPlugin scaleBar = ScaleBarUtils.getScaleBar(mapView3);
        scaleBar.setEnabled(!this.inoperable);
        scaleBar.setRatio(getLand() ? 0.3f : 0.4f);
        scaleBar.setTextSize(getResources().getDimension(R.dimen.sp_8));
        scaleBar.setTextBorderWidth(0.0f);
        scaleBar.setPosition(BadgeDrawable.BOTTOM_START);
        scaleBar.setMarginLeft(getResources().getDimension(R.dimen.dp_16));
        scaleBar.setMarginBottom(0.0f);
        scaleBar.setMetricUnits(mapSettingUtil.isMetricUnits());
        getMapboxMap().addOnMapLoadErrorListener(new OnMapLoadErrorListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.setupMapView.5
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener
            public void onMapLoadError(@NotNull MapLoadingErrorEventData eventData) {
                Intrinsics.j(eventData, "eventData");
                L.e(CarbitMapView.TAG, kotlin.text.f.f("\n                    type:" + eventData.getType() + "\n                    source-id:" + ((Object) eventData.getSourceId()) + "\n                    tile-id:" + eventData.getTileId() + "\n                    begin:" + eventData.getBegin() + "\n                    end:" + eventData.getEnd() + "\n                    message:" + eventData.getMessage() + "\n                "));
                if (!StringsKt__StringsKt.N(eventData.getMessage(), "Failed to connect to localhost", false, 2, null) || ServiceUtils.isServiceRunning((Class<?>) MapDataService.class)) {
                    return;
                }
                L.e(CarbitMapView.TAG, "MapDataService 已停止");
                CarbitMapView.this.getContext().startService(new Intent(CarbitMapView.this.getContext(), (Class<?>) MapDataService.class));
            }
        });
        getMapboxMap().addOnCameraChangeListener(new OnCameraChangeListener() { // from class: com.carbit.map.sdk.ui.view.k
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                CarbitMapView.m1404setupMapView$lambda9(this.f2075a, cameraChangedEventData);
            }
        });
        GesturesUtils.addOnMapClickListener(getMapboxMap(), new OnMapClickListener() { // from class: com.carbit.map.sdk.ui.view.l
            @Override // com.mapbox.maps.plugin.gestures.OnMapClickListener
            public final boolean onMapClick(Point point) {
                return CarbitMapView.m1400setupMapView$lambda10(this.f2077b, point);
            }
        });
        MapView mapView4 = this.mBinding.mapView;
        Intrinsics.i(mapView4, "mBinding.mapView");
        CameraAnimationsUtils.getCamera(mapView4).addCameraBearingChangeListener(new CameraAnimatorChangeListener() { // from class: com.carbit.map.sdk.ui.view.m
            @Override // com.mapbox.maps.plugin.animation.CameraAnimatorChangeListener
            public final void onChanged(Object obj) {
                CarbitMapView.m1401setupMapView$lambda11(((Double) obj).doubleValue());
            }
        });
        MapView mapView5 = this.mBinding.mapView;
        Intrinsics.i(mapView5, "mBinding.mapView");
        MapExtensionsKt.setDefaultLocationType(mapView5);
        MapView mapView6 = this.mBinding.mapView;
        Intrinsics.i(mapView6, "mBinding.mapView");
        LocationComponentUtils.getLocationComponent(mapView6).setEnabled(true);
        MapView mapView7 = this.mBinding.mapView;
        Intrinsics.i(mapView7, "mBinding.mapView");
        GesturesUtils.getGestures(mapView7).addOnMapLongClickListener(new OnMapLongClickListener() { // from class: com.carbit.map.sdk.ui.view.n
            @Override // com.mapbox.maps.plugin.gestures.OnMapLongClickListener
            public final boolean onMapLongClick(Point point) {
                return CarbitMapView.m1402setupMapView$lambda12(this.f2079b, point);
            }
        });
        MapView mapView8 = this.mBinding.mapView;
        Intrinsics.i(mapView8, "mBinding.mapView");
        GesturesUtils.getGestures(mapView8).addOnScaleListener(new OnScaleListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.setupMapView.10
            @Override // com.mapbox.maps.plugin.gestures.OnScaleListener
            public void onScale(@NotNull StandardScaleGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                GroupFloatingView mGroupFloatingView = CarbitMapView.this.getMGroupFloatingView();
                if (mGroupFloatingView == null) {
                    return;
                }
                mGroupFloatingView.setFollow(false);
            }

            @Override // com.mapbox.maps.plugin.gestures.OnScaleListener
            public void onScaleBegin(@NotNull StandardScaleGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }

            @Override // com.mapbox.maps.plugin.gestures.OnScaleListener
            public void onScaleEnd(@NotNull StandardScaleGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }
        });
        MapView mapView9 = this.mBinding.mapView;
        Intrinsics.i(mapView9, "mBinding.mapView");
        GesturesUtils.getGestures(mapView9).addOnMoveListener(new OnMoveListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.setupMapView.11
            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public boolean onMove(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                TrackingMode trackingMode = CarbitMapView.this.getTrackingMode();
                TrackingMode trackingMode2 = TrackingMode.NO_TRACKING;
                if (trackingMode != trackingMode2) {
                    CarbitMapView carbitMapView = CarbitMapView.this;
                    carbitMapView.setLastTrackingMode(carbitMapView.getTrackingMode());
                }
                CarbitMapView.this.setLastTime(new Date().getTime());
                CarbitMapView.this.setTrackingMode(trackingMode2);
                GroupFloatingView mGroupFloatingView = CarbitMapView.this.getMGroupFloatingView();
                if (mGroupFloatingView != null) {
                    mGroupFloatingView.setFollow(false);
                }
                return false;
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveBegin(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveEnd(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
            }
        });
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = new ViewGroup.OnHierarchyChangeListener() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$onHierarchyChangeListener$1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(@Nullable View p6, @Nullable View p7) {
                this.this$0.checkShowStatusBarOrNot();
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(@Nullable View p6, @Nullable View p7) {
                this.this$0.checkShowStatusBarOrNot();
            }
        };
        this.mBinding.vgNext.setOnHierarchyChangeListener(onHierarchyChangeListener);
        this.mBinding.vgGroup.setOnHierarchyChangeListener(onHierarchyChangeListener);
        this.mBinding.vgSetting.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.carbit.map.sdk.ui.view.o
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i7) {
                CarbitMapView.m1403setupMapView$lambda13(this.f2082a, i7);
            }
        });
    }

    public final void showGroupFloatingView(long groupId) {
        GroupFloatingView groupFloatingView;
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapView mapView = this.mBinding.mapView;
        Intrinsics.i(mapView, "mBinding.mapView");
        setMGroupFloatingView(new GroupFloatingView(context, mapView, groupId, this.land, this.inoperable, this.isOffline, new Function1<Boolean, Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.showGroupFloatingView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.f48771a;
            }

            public final void invoke(boolean z6) {
                if (CarbitMapView.this.getMFloatingView() instanceof OnlineFloatingView) {
                    FloatingView<?> mFloatingView = CarbitMapView.this.getMFloatingView();
                    if (mFloatingView == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.ui.view.OnlineFloatingView");
                    }
                    ((OnlineFloatingView) mFloatingView).showGroupInfo(z6);
                }
                CarbitMapView.this.checkShowStatusBarOrNot();
            }
        }));
        int i7 = this.mStartType;
        if (i7 == 1 || i7 == 2) {
            GroupFloatingView groupFloatingView2 = this.mGroupFloatingView;
            if (groupFloatingView2 != null) {
                groupFloatingView2.showGroupInfo(false);
            }
        } else {
            GroupFloatingView groupFloatingView3 = this.mGroupFloatingView;
            if (groupFloatingView3 != null) {
                groupFloatingView3.showGroupInfo(true);
            }
        }
        if (!CarbitMapSDK.INSTANCE.isNavigation() || (groupFloatingView = this.mGroupFloatingView) == null) {
            return;
        }
        groupFloatingView.setVisibility(8);
    }

    public final void showTrackDetail(@NotNull String id) {
        Intrinsics.j(id, "id");
        Context context = getContext();
        Intrinsics.i(context, "context");
        setPreviewMapView(new PreviewMapView(context, null, PreviewMapType.TRACK, id, null, null, this.isOffline, this.land, 50, null));
    }

    public final void showTrackMenu(@Nullable String msg) {
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getShowTrackMode() == ShowTrackMode.NONE) {
            return;
        }
        if (!carbitMapSDK.isNavigation()) {
            CarbitMapSDKKt.verifyTrackPermission(2, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.showTrackMenu.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1423invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1423invoke() {
                    CarbitMapView.this.getMBinding().vgNext.removeAllViews();
                    CarbitMapView.this.getMBinding().vgSetting.setVisibility(8);
                    TrackFloatingView mTrackFloatingView = CarbitMapView.this.getMTrackFloatingView();
                    if (mTrackFloatingView != null) {
                        mTrackFloatingView.showMenu(true);
                    }
                    GroupFloatingView mGroupFloatingView = CarbitMapView.this.getMGroupFloatingView();
                    if (mGroupFloatingView == null) {
                        return;
                    }
                    mGroupFloatingView.showGroupInfo(false);
                }
            });
        } else {
            if (msg == null) {
                return;
            }
            XPopupUtil.showToast$default(XPopupUtil.INSTANCE, msg, 0L, 2, null);
        }
    }

    public final void showTrackingRoute() {
        final String json = Feature.fromGeometry(LineString.fromLngLats(TrackUtil.INSTANCE.getTrackingRoute())).toJson();
        getMapboxMap().getStyle(new Style.OnStyleLoaded() { // from class: com.carbit.map.sdk.ui.view.u
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                CarbitMapView.m1406showTrackingRoute$lambda56(json, style);
            }
        });
    }

    public final void showTrailDetail(@NotNull Feature feature) {
        Intrinsics.j(feature, "feature");
        Context context = getContext();
        Intrinsics.i(context, "context");
        setPreviewMapView(new PreviewMapView(context, null, PreviewMapType.TRAIL, null, null, feature, this.isOffline, this.land, 26, null));
    }

    public final void showTrailOnline() {
        Style style = getMapboxMap().getStyle();
        if (style == null) {
            return;
        }
        MapExtensionsKt.showTrailOnline(style);
    }

    public final void showWayPointDetail(@NotNull String id) {
        Intrinsics.j(id, "id");
        Context context = getContext();
        Intrinsics.i(context, "context");
        setPreviewMapView(new PreviewMapView(context, null, PreviewMapType.POINT, id, null, null, this.isOffline, this.land, 50, null));
    }

    public final void showWayPointEdit() {
        Context context = getContext();
        Intrinsics.i(context, "context");
        setPreviewMapView(new PreviewMapView(context, null, PreviewMapType.POINT_EDIT, null, getMapboxMap().getCameraState().getCenter(), null, this.isOffline, this.land, 42, null));
    }

    public final void startTimer() {
        if (this.autoFly && this.mTimer == null && this.mTimerTask == null) {
            this.mTimer = new Timer();
            this.mTimerTask = new TimerTask() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$startTimer$$inlined$timerTask$1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (new Date().getTime() - this.this$0.getLastTime() <= 7000 || this.this$0.getMGroupFloatingView() != null) {
                        return;
                    }
                    kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new CarbitMapView$startTimer$1$1(this.this$0, null), 2, null);
                }
            };
            Timer timer = this.mTimer;
            Intrinsics.g(timer);
            timer.schedule(this.mTimerTask, 1000L, 1000L);
        }
    }

    public final void startView(@NotNull CustomView<?> view, @Nullable Integer index) {
        Intrinsics.j(view, "view");
        FrameLayout frameLayout = this.mBinding.vgNext;
        Intrinsics.i(frameLayout, "mBinding.vgNext");
        for (View view2 : ViewGroupKt.getChildren(frameLayout)) {
            if (Intrinsics.e(view2.getClass().getName(), view.getClass().getName())) {
                getMBinding().vgNext.removeView(view2);
                L.d(TAG, "remove same view");
            }
        }
        if (index == null) {
            this.mBinding.vgNext.addView(view);
        } else {
            this.mBinding.vgNext.addView(view, index.intValue());
        }
    }

    public final void stopTimer() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.mTimer = null;
        this.mTimerTask = null;
    }

    public final void switchMap() throws Throwable {
        if (this.isOffline) {
            CarbitMapSDKKt.verifyOnlineRights(new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView.switchMap.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                    m1424invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1424invoke() throws Throwable {
                    CarbitMapView.setOnlineMode$default(CarbitMapView.this, null, 1, null);
                }
            });
        } else {
            setOfflineMode$default(this, null, null, 3, null);
        }
    }

    public final void switchTrackingMode() {
        TrackingMode trackingMode;
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.trackingMode.ordinal()];
        if (i7 == 1) {
            trackingMode = TrackingMode.TRACKING_NORTH;
        } else if (i7 != 2) {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            trackingMode = TrackingMode.TRACKING_NORTH;
        } else {
            trackingMode = TrackingMode.TRACKING;
        }
        setTrackingMode(trackingMode);
    }

    public final void unpdateMarginSetting() {
    }

    public final boolean zoom(boolean zoomUp) {
        this.lastTime = new Date().getTime();
        startTimer();
        Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        double zoom = getMapboxMap().getCameraState().getZoom();
        doubleRef.f49115b = zoom;
        double d7 = zoomUp ? zoom + 1.0d : zoom - 1.0d;
        doubleRef.f49115b = d7;
        if (d7 <= 1.0d || d7 >= 23.0d) {
            return false;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.s1.f53158b, kotlinx.coroutines.d1.c(), null, new C05021(doubleRef, null), 2, null);
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, false, false, null, false, 60, null);
        Intrinsics.j(context, "context");
    }

    public final void snapshot(@NotNull final Function1<? super Bitmap, Unit> doNext) {
        Intrinsics.j(doNext, "doNext");
        this.mBinding.mapView.snapshot(new MapView.OnSnapshotReady() { // from class: com.carbit.map.sdk.ui.view.s
            @Override // com.mapbox.maps.MapView.OnSnapshotReady
            public final void onSnapshotReady(Bitmap bitmap) {
                CarbitMapView.m1409snapshot$lambda69(doNext, bitmap);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6) {
        this(context, attributeSet, z6, false, null, false, 56, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, boolean z7) {
        this(context, attributeSet, z6, z7, null, false, 48, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, boolean z7, @NotNull Double[] offsets) {
        this(context, attributeSet, z6, z7, offsets, false, 32, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(offsets, "offsets");
    }

    public /* synthetic */ CarbitMapView(Context context, AttributeSet attributeSet, boolean z6, boolean z7, Double[] dArr, boolean z8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? true : z7, (i7 & 16) != 0 ? new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)} : dArr, (i7 & 32) != 0 ? true : z8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.carbit.map.sdk.ui.view.CarbitMapView$locationConsumer$1] */
    @JvmOverloads
    public CarbitMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z6, boolean z7, @NotNull Double[] offsets, boolean z8) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        Intrinsics.j(offsets, "offsets");
        this.inoperable = z6;
        this.land = z7;
        this.offsets = offsets;
        this.showCompassIcon = z8;
        this.identity = hashCode();
        this.is3DMode = MapSettingUtil.INSTANCE.get3DSwitch();
        this.showZoomWidget = !z6;
        this.autoFly = true;
        this.lastTime = new Date().getTime();
        TrackingMode trackingMode = TrackingMode.TRACKING_NORTH;
        this.lastTrackingMode = trackingMode;
        this.trackingMode = trackingMode;
        this.locationConsumer = new LocationConsumer() { // from class: com.carbit.map.sdk.ui.view.CarbitMapView$locationConsumer$1
            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(bearing, "bearing");
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onLocationUpdated(@NotNull Point[] location, @Nullable Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(location, "location");
                L.d("CarbitMapView", Intrinsics.s("locationPoint:", this.this$0.getLocationPoint()));
                CarbitMapSDK.INSTANCE.setLocationPoint((Point) ArraysKt___ArraysKt.c0(location));
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onPuckBearingAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(options, "options");
            }

            @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
            public void onPuckLocationAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
                Intrinsics.j(options, "options");
            }
        };
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_carbit_map, this, true);
        Intrinsics.i(viewDataBindingInflate, "inflate(LayoutInflater.f…w_carbit_map, this, true)");
        this.mBinding = (ViewCarbitMapBinding) viewDataBindingInflate;
        this.onIndicatorPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.carbit.map.sdk.ui.view.q
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
            public final void onIndicatorPositionChanged(Point point) {
                CarbitMapView.m1392onIndicatorPositionChangedListener$lambda2(this.f2087a, point);
            }
        };
        this.onIndicatorBearingChangedListener = new OnIndicatorBearingChangedListener() { // from class: com.carbit.map.sdk.ui.view.r
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener
            public final void onIndicatorBearingChanged(double d7) {
                CarbitMapView.m1391onIndicatorBearingChangedListener$lambda3(this.f2090a, d7);
            }
        };
        this.snapShotSource = "";
        this.snapShotId = "";
        CarbitMapModeManager.getInstance().addCarbitModeChangeListen(this);
        EventBus.getDefault().register(this);
        setupMapView();
        setupSnapshotMap();
        if (CarbitMapSDK.INSTANCE.getGroupEnable()) {
            GroupUtil.INSTANCE.init();
        }
        this.debugOptions = kotlin.collections.f.q(MapDebugOptions.TILE_BORDERS, MapDebugOptions.PARSE_STATUS, MapDebugOptions.TIMESTAMPS, MapDebugOptions.COLLISION, MapDebugOptions.STENCIL_CLIP, MapDebugOptions.DEPTH_BUFFER);
    }
}
