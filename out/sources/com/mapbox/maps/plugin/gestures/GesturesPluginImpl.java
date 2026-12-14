package com.mapbox.maps.plugin.gestures;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.android.gestures.MultiFingerTapGestureDetector;
import com.mapbox.android.gestures.RotateGestureDetector;
import com.mapbox.android.gestures.ShoveGestureDetector;
import com.mapbox.android.gestures.StandardGestureDetector;
import com.mapbox.android.gestures.StandardScaleGestureDetector;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.InvalidPluginConfigurationException;
import com.mapbox.maps.plugin.MapStyleObserverPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimatorOptions;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.maps.plugin.animation.MapAnimationOwnerRegistry;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.plugin.delegates.MapProjectionDelegate;
import com.mapbox.maps.plugin.delegates.MapTransformDelegate;
import com.mapbox.maps.plugin.gestures.generated.GesturesAttributeParser;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettingsBase;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u001e\u0018\u0000 \u0096\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u000e\u0096\u0002\u0097\u0002\u0098\u0002\u0099\u0002\u009a\u0002\u009b\u0002\u009c\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bB\u001f\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eB/\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0002\u0010\u0012J\u0010\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020IH\u0016J\u0010\u0010k\u001a\u00020i2\u0006\u0010l\u001a\u00020KH\u0016J\u0010\u0010m\u001a\u00020i2\u0006\u0010n\u001a\u00020MH\u0016J\u0010\u0010o\u001a\u00020i2\u0006\u0010p\u001a\u00020OH\u0016J\u0010\u0010q\u001a\u00020i2\u0006\u0010r\u001a\u00020QH\u0016J\u0010\u0010s\u001a\u00020i2\u0006\u0010t\u001a\u00020SH\u0016J\u0010\u0010u\u001a\u00020i2\u0006\u0010v\u001a\u00020UH\u0016J\u0010\u0010w\u001a\u00020i2\u0006\u0010x\u001a\u00020WH\u0016J\u0018\u0010y\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00172\u0006\u0010{\u001a\u00020'H\u0002J\u001d\u0010|\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00172\u0006\u0010{\u001a\u00020'H\u0000¢\u0006\u0002\b}J\b\u0010~\u001a\u00020iH\u0014J#\u0010\u007f\u001a\u00020i2\u0006\u0010\u0004\u001a\u00020\u00052\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J1\u0010\u007f\u001a\u00020i2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0003\b\u0081\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\"2\u0007\u0010\u0083\u0001\u001a\u00020\"2\u0007\u0010\u0084\u0001\u001a\u00020'H\u0002J\u0019\u0010\u0085\u0001\u001a\u00020\"2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0001¢\u0006\u0003\b\u0088\u0001J\t\u0010\u0089\u0001\u001a\u00020iH\u0002J$\u0010\u008a\u0001\u001a\u00020\"2\u0007\u0010\u008b\u0001\u001a\u00020\"2\u0007\u0010\u008c\u0001\u001a\u00020\"2\u0007\u0010\u008d\u0001\u001a\u00020\"H\u0002J$\u0010\u008a\u0001\u001a\u00020\u00072\u0007\u0010\u008b\u0001\u001a\u00020\u00072\u0007\u0010\u008c\u0001\u001a\u00020\u00072\u0007\u0010\u008d\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008e\u0001\u001a\u00020iH\u0016J1\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0007\u0010\u0090\u0001\u001a\u00020\u00072\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0003\u0010\u0094\u0001J:\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0007\u0010\u0096\u0001\u001a\u00020\"2\u0007\u0010\u0097\u0001\u001a\u00020\"2\u0007\u0010\u0093\u0001\u001a\u00020\u00172\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0003\u0010\u0098\u0001J\t\u0010\u0099\u0001\u001a\u00020iH\u0002J'\u0010\u009a\u0001\u001a\u00020i2\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0012\b\u0002\u0010\u009d\u0001\u001a\u000b\u0012\u0004\u0012\u00020i\u0018\u00010\u009e\u0001H\u0002J\t\u0010\u009f\u0001\u001a\u000202H\u0016J\u0013\u0010 \u0001\u001a\u00020\u00172\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010£\u0001\u001a\u00020\u00172\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0002J\u0018\u0010¤\u0001\u001a\u00020i2\u0007\u0010¥\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b¦\u0001J\"\u0010§\u0001\u001a\u00020'2\b\u0010¨\u0001\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b«\u0001J+\u0010¬\u0001\u001a\u00020'2\b\u0010\u00ad\u0001\u001a\u00030©\u00012\u0007\u0010®\u0001\u001a\u00020\u00072\u0007\u0010¯\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b°\u0001J\u0018\u0010±\u0001\u001a\u00020i2\u0007\u0010¥\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b²\u0001J+\u0010³\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020\u00072\u0007\u0010¶\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b·\u0001J\u0019\u0010¸\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030´\u0001H\u0000¢\u0006\u0003\b¹\u0001J\u0019\u0010º\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030´\u0001H\u0000¢\u0006\u0003\b»\u0001J\"\u0010¼\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010½\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b¾\u0001J\u0019\u0010¿\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0000¢\u0006\u0003\bÀ\u0001J4\u0010Á\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010®\u0001\u001a\u00020\u00072\u0007\u0010¯\u0001\u001a\u00020\u00072\u0007\u0010Â\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\bÃ\u0001J\u0019\u0010Ä\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0000¢\u0006\u0003\bÅ\u0001J\u0019\u0010Æ\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0000¢\u0006\u0003\bÇ\u0001J+\u0010È\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030\u0087\u00012\u0007\u0010®\u0001\u001a\u00020\u00072\u0007\u0010¯\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\bÉ\u0001J\"\u0010Ê\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030Ë\u00012\u0007\u0010Ì\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\bÍ\u0001J\u0019\u0010Î\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030Ë\u0001H\u0000¢\u0006\u0003\bÏ\u0001J\u0019\u0010Ð\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030Ë\u0001H\u0000¢\u0006\u0003\bÑ\u0001J\u000f\u0010Ò\u0001\u001a\u00020'H\u0000¢\u0006\u0003\bÓ\u0001J(\u0010Ô\u0001\u001a\u00020i2\u0007\u0010Õ\u0001\u001a\u00020'2\u0006\u0010z\u001a\u00020\u00172\u0006\u0010{\u001a\u00020'H\u0000¢\u0006\u0003\bÖ\u0001J\t\u0010×\u0001\u001a\u00020iH\u0016J\u001a\u0010Ø\u0001\u001a\u00020i2\u0006\u0010\u0004\u001a\u00020\u00052\u0007\u0010Ù\u0001\u001a\u00020'H\u0002J\u001a\u0010Ú\u0001\u001a\u00020i2\u0006\u00101\u001a\u0002022\u0007\u0010Û\u0001\u001a\u00020'H\u0002J\u0018\u0010Ü\u0001\u001a\u00020'2\u0007\u0010Ý\u0001\u001a\u00020\u0017H\u0001¢\u0006\u0003\bÞ\u0001J\t\u0010ß\u0001\u001a\u00020'H\u0002J\t\u0010à\u0001\u001a\u00020iH\u0002J\u0013\u0010á\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030´\u0001H\u0002J\u0013\u0010â\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030´\u0001H\u0002J\u0013\u0010ã\u0001\u001a\u00020'2\b\u0010¡\u0001\u001a\u00030´\u0001H\u0002J\u0013\u0010ä\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010å\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010æ\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010ç\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0002J\u0013\u0010è\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0002J\u0013\u0010é\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0002J\u0013\u0010ê\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030Ë\u0001H\u0002J\u0013\u0010ë\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030Ë\u0001H\u0002J\u0013\u0010ì\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030Ë\u0001H\u0002J\u0013\u0010í\u0001\u001a\u00020i2\b\u0010î\u0001\u001a\u00030ï\u0001H\u0016J\u0013\u0010ð\u0001\u001a\u00020'2\b\u0010ñ\u0001\u001a\u00030©\u0001H\u0016J\u0013\u0010ò\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010ó\u0001\u001a\u00020i2\b\u0010¡\u0001\u001a\u00030\u0087\u0001H\u0002J\u001d\u0010ô\u0001\u001a\u00020i2\b\u0010õ\u0001\u001a\u00030ö\u00012\b\u0010÷\u0001\u001a\u00030ö\u0001H\u0016J\u0012\u0010ø\u0001\u001a\u00020i2\u0007\u0010ù\u0001\u001a\u00020\rH\u0016J\u0015\u0010ú\u0001\u001a\u00020'2\n\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001H\u0016J#\u0010û\u0001\u001a\u00020i2\b\u0010ü\u0001\u001a\u00030ý\u00012\u000e\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020K0ÿ\u0001H\u0002J#\u0010\u0080\u0002\u001a\u00020i2\b\u0010ü\u0001\u001a\u00030ý\u00012\u000e\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020M0ÿ\u0001H\u0002J\u0011\u0010\u0081\u0002\u001a\u00020i2\u0006\u0010j\u001a\u00020IH\u0016J\u0011\u0010\u0082\u0002\u001a\u00020i2\u0006\u0010l\u001a\u00020KH\u0016J\u0011\u0010\u0083\u0002\u001a\u00020i2\u0006\u0010n\u001a\u00020MH\u0016J\u0012\u0010\u0084\u0002\u001a\u00020i2\u0007\u0010\u0085\u0002\u001a\u00020OH\u0016J\u0012\u0010\u0086\u0002\u001a\u00020i2\u0007\u0010\u0085\u0002\u001a\u00020QH\u0016J\u0012\u0010\u0087\u0002\u001a\u00020i2\u0007\u0010\u0085\u0002\u001a\u00020SH\u0016J\u0012\u0010\u0088\u0002\u001a\u00020i2\u0007\u0010\u0085\u0002\u001a\u00020UH\u0016J\u0011\u0010\u0089\u0002\u001a\u00020i2\u0006\u0010x\u001a\u00020WH\u0016J \u0010\u008a\u0002\u001a\u00020i2\u000f\u0010\u008b\u0002\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZH\u0002¢\u0006\u0003\u0010\u008c\u0002J$\u0010\u008d\u0002\u001a\u00020i2\u0007\u0010\u008e\u0002\u001a\u0002022\u0007\u0010Ù\u0001\u001a\u00020'2\u0007\u0010Û\u0001\u001a\u00020'H\u0016J\t\u0010\u008f\u0002\u001a\u00020iH\u0002J\"\u0010\u008f\u0002\u001a\u0004\u0018\u00010i2\u000f\u0010\u008b\u0002\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZH\u0002¢\u0006\u0003\u0010\u0090\u0002J1\u0010\u0091\u0002\u001a\u00020\"*\u00020\"2\u0007\u0010\u0092\u0002\u001a\u00020\"2\u0007\u0010\u0093\u0002\u001a\u00020\"2\u0007\u0010\u0094\u0002\u001a\u00020\"2\u0007\u0010\u0095\u0002\u001a\u00020\"H\u0002R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u00020'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u000205X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020I0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020K0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020M0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020S0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020U0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020W0HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010Y\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\\R\u0010\u0010]\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010_\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\\R\u0010\u0010`\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010b\u001a\u0012\u0012\u0004\u0012\u00020[0cj\b\u0012\u0004\u0012\u00020[`dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009d\u0002"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;", "Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettingsBase;", "Lcom/mapbox/maps/plugin/MapStyleObserverPlugin;", "context", "Landroid/content/Context;", "pixelRatio", "", "(Landroid/content/Context;F)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;F)V", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/mapbox/maps/extension/style/StyleInterface;)V", "mainHandler", "Landroid/os/Handler;", "animationsTimeoutHandler", "(Landroid/content/Context;Landroid/util/AttributeSet;FLandroid/os/Handler;Landroid/os/Handler;)V", "angularVelocityMultiplier", "cameraAnimationsPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "centerScreen", "Lcom/mapbox/maps/ScreenCoordinate;", "getCenterScreen$plugin_gestures_publicRelease$annotations", "()V", "getCenterScreen$plugin_gestures_publicRelease", "()Lcom/mapbox/maps/ScreenCoordinate;", "setCenterScreen$plugin_gestures_publicRelease", "(Lcom/mapbox/maps/ScreenCoordinate;)V", "defaultSpanSinceStartThreshold", "deferredMoveDistanceX", "deferredMoveDistanceY", "deferredRotate", "", "deferredShove", "deferredZoomBy", "doubleTapFocalPoint", "doubleTapRegistered", "", "getDoubleTapRegistered$plugin_gestures_publicRelease", "()Z", "setDoubleTapRegistered$plugin_gestures_publicRelease", "(Z)V", "dragInProgress", "gestureState", "Lcom/mapbox/maps/plugin/gestures/GestureState;", "gesturesInterpolator", "Landroidx/interpolator/view/animation/LinearOutSlowInInterpolator;", "gesturesManager", "Lcom/mapbox/android/gestures/AndroidGesturesManager;", "immediateEaseInProcess", "internalSettings", "Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "getInternalSettings", "()Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "setInternalSettings", "(Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;)V", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapPluginProviderDelegate", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "mapProjectionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "mapTransformDelegate", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "minimumAngledGestureSpeed", "minimumAngularVelocity", "minimumGestureSpeed", "minimumScaleSpanWhenRotating", "minimumVelocity", "onFlingListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/gestures/OnFlingListener;", "onMapClickListeners", "Lcom/mapbox/maps/plugin/gestures/OnMapClickListener;", "onMapLongClickListeners", "Lcom/mapbox/maps/plugin/gestures/OnMapLongClickListener;", "onMoveListeners", "Lcom/mapbox/maps/plugin/gestures/OnMoveListener;", "onRotateListeners", "Lcom/mapbox/maps/plugin/gestures/OnRotateListener;", "onScaleListeners", "Lcom/mapbox/maps/plugin/gestures/OnScaleListener;", "onShoveListeners", "Lcom/mapbox/maps/plugin/gestures/OnShoveListener;", "protectedCameraAnimatorOwners", "", "quickZoom", "rotateAnimators", "", "Landroid/animation/ValueAnimator;", "[Landroid/animation/ValueAnimator;", "rotateCachedAnchor", "rotateVelocityRatioThreshold", "scaleAnimators", "scaleCachedAnchor", "scaleVelocityRatioThreshold", "scheduledAnimators", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", EasyDriveProp.SCRHEIGHT, "spanSinceLast", "startZoom", "addOnFlingListener", "", "onFlingListener", "addOnMapClickListener", "onMapClickListener", "addOnMapLongClickListener", "onMapLongClickListener", "addOnMoveListener", "onMoveListener", "addOnRotateListener", "onRotateListener", "addOnScaleListener", "onScaleListener", "addOnShoveListener", "onShoveListener", "addProtectedAnimationOwner", "owner", "animateZoomIn", "zoomFocalPoint", "runImmediately", "animateZoomOut", "animateZoomOut$plugin_gestures_publicRelease", "applySettings", "bind", "attrs", "bind$plugin_gestures_publicRelease", "calculateScale", "velocityXY", "isScalingOut", "calculateZoomBy", "standardScaleGestureDetector", "Lcom/mapbox/android/gestures/StandardScaleGestureDetector;", "calculateZoomBy$plugin_gestures_publicRelease", "cancelTransitionsIfRequired", "clamp", EasyDriveProp.VALUE, "min", "max", "cleanup", "createRotateAnimators", "angularVelocity", "animationTime", "", "animationFocalPoint", "(FJLcom/mapbox/maps/ScreenCoordinate;)[Landroid/animation/ValueAnimator;", "createScaleAnimators", "currentZoom", "zoomAddition", "(DDLcom/mapbox/maps/ScreenCoordinate;J)[Landroid/animation/ValueAnimator;", "doubleTapFinished", "easeToImmediately", "camera", "Lcom/mapbox/maps/CameraOptions;", "actionAfter", "Lkotlin/Function0;", "getGesturesManager", "getRotateFocalPoint", "detector", "Lcom/mapbox/android/gestures/RotateGestureDetector;", "getScaleFocalPoint", "handleClickEvent", "screenCoordinate", "handleClickEvent$plugin_gestures_publicRelease", "handleDoubleTapEvent", "motionEvent", "Landroid/view/MotionEvent;", "doubleTapMovementThreshold", "handleDoubleTapEvent$plugin_gestures_publicRelease", "handleFlingEvent", "e2", "velocityX", "velocityY", "handleFlingEvent$plugin_gestures_publicRelease", "handleLongPressEvent", "handleLongPressEvent$plugin_gestures_publicRelease", "handleMove", "Lcom/mapbox/android/gestures/MoveGestureDetector;", "distanceX", "distanceY", "handleMove$plugin_gestures_publicRelease", "handleMoveEnd", "handleMoveEnd$plugin_gestures_publicRelease", "handleMoveStartEvent", "handleMoveStartEvent$plugin_gestures_publicRelease", "handleRotate", "rotationDegreesSinceLast", "handleRotate$plugin_gestures_publicRelease", "handleRotateBegin", "handleRotateBegin$plugin_gestures_publicRelease", "handleRotateEnd", "angularVelocityEvent", "handleRotateEnd$plugin_gestures_publicRelease", "handleScale", "handleScale$plugin_gestures_publicRelease", "handleScaleBegin", "handleScaleBegin$plugin_gestures_publicRelease", "handleScaleEnd", "handleScaleEnd$plugin_gestures_publicRelease", "handleShove", "Lcom/mapbox/android/gestures/ShoveGestureDetector;", "deltaPixelsSinceLast", "handleShove$plugin_gestures_publicRelease", "handleShoveBegin", "handleShoveBegin$plugin_gestures_publicRelease", "handleShoveEnd", "handleShoveEnd$plugin_gestures_publicRelease", "handleSingleTapUpEvent", "handleSingleTapUpEvent$plugin_gestures_publicRelease", "handleZoomAnimation", "zoomIn", "handleZoomAnimation$plugin_gestures_publicRelease", "initialize", "initializeGestureListeners", "attachDefaultListeners", "initializeGesturesManager", "setDefaultMutuallyExclusives", "isPointAboveHorizon", "pixel", "isPointAboveHorizon$plugin_gestures_publicRelease", "noGesturesInProgress", "notifyOnFlingListeners", "notifyOnMoveBeginListeners", "notifyOnMoveEndListeners", "notifyOnMoveListeners", "notifyOnRotateBeginListeners", "notifyOnRotateEndListeners", "notifyOnRotateListeners", "notifyOnScaleBeginListeners", "notifyOnScaleEndListeners", "notifyOnScaleListeners", "notifyOnShoveBeginListeners", "notifyOnShoveEndListeners", "notifyOnShoveListeners", "onDelegateProvider", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "onGenericMotionEvent", NotificationCompat.CATEGORY_EVENT, "onRotateAnimationEnd", "onScaleAnimationEnd", "onSizeChanged", "width", "", "height", "onStyleChanged", "styleDelegate", "onTouchEvent", "processNextClickListener", "clickedPoint", "Lcom/mapbox/geojson/Point;", "iterator", "", "processNextLongClickListener", "removeOnFlingListener", "removeOnMapClickListener", "removeOnMapLongClickListener", "removeOnMoveListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeOnRotateListener", "removeOnScaleListener", "removeOnShoveListener", "removeProtectedAnimationOwner", "scheduleAnimators", "animators", "([Landroid/animation/ValueAnimator;)V", "setGesturesManager", "internalGesturesManager", "unregisterScheduledAnimators", "([Landroid/animation/ValueAnimator;)Lkotlin/Unit;", "normalize", "x", "dataLow", "dataHigh", "normalizedHigh", "Companion", "MoveGestureListener", "RotateGestureListener", "ScaleGestureListener", "ShoveGestureListener", "StandardGestureListener", "TapGestureListener", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GesturesPluginImpl extends GesturesSettingsBase implements GesturesPlugin, MapStyleObserverPlugin {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float MAX_SHOVE_ANGLE = 45.0f;

    @Deprecated
    public static final float ROTATION_ANGLE_THRESHOLD = 3.0f;

    @Deprecated
    @NotNull
    private static final String TAG = "Gestures";
    private float angularVelocityMultiplier;

    @NotNull
    private final Handler animationsTimeoutHandler;
    private CameraAnimationsPlugin cameraAnimationsPlugin;

    @NotNull
    private ScreenCoordinate centerScreen;

    @NotNull
    private final Context context;
    private float defaultSpanSinceStartThreshold;
    private float deferredMoveDistanceX;
    private float deferredMoveDistanceY;
    private double deferredRotate;
    private double deferredShove;
    private double deferredZoomBy;

    @NotNull
    private ScreenCoordinate doubleTapFocalPoint;
    private boolean doubleTapRegistered;
    private boolean dragInProgress;
    private GestureState gestureState;

    @NotNull
    private LinearOutSlowInInterpolator gesturesInterpolator;
    private AndroidGesturesManager gesturesManager;
    private boolean immediateEaseInProcess;

    @NotNull
    private GesturesSettings internalSettings;

    @Nullable
    private Handler mainHandler;
    private MapCameraManagerDelegate mapCameraManagerDelegate;
    private MapPluginProviderDelegate mapPluginProviderDelegate;
    private MapProjectionDelegate mapProjectionDelegate;
    private MapTransformDelegate mapTransformDelegate;
    private float minimumAngledGestureSpeed;
    private float minimumAngularVelocity;
    private float minimumGestureSpeed;
    private float minimumScaleSpanWhenRotating;
    private float minimumVelocity;

    @NotNull
    private final CopyOnWriteArraySet<OnFlingListener> onFlingListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnMapClickListener> onMapClickListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnMapLongClickListener> onMapLongClickListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnMoveListener> onMoveListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnRotateListener> onRotateListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnScaleListener> onScaleListeners;

    @NotNull
    private final CopyOnWriteArraySet<OnShoveListener> onShoveListeners;
    private float pixelRatio;

    @NotNull
    private final CopyOnWriteArraySet<String> protectedCameraAnimatorOwners;
    private boolean quickZoom;

    @Nullable
    private ValueAnimator[] rotateAnimators;

    @Nullable
    private ScreenCoordinate rotateCachedAnchor;
    private double rotateVelocityRatioThreshold;

    @Nullable
    private ValueAnimator[] scaleAnimators;

    @Nullable
    private ScreenCoordinate scaleCachedAnchor;
    private double scaleVelocityRatioThreshold;

    @NotNull
    private final ArrayList<ValueAnimator> scheduledAnimators;
    private double screenHeight;
    private float spanSinceLast;
    private double startZoom;

    @Nullable
    private StyleInterface style;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$Companion;", "", "()V", "MAX_SHOVE_ANGLE", "", "ROTATION_ANGLE_THRESHOLD", "TAG", "", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$MoveGestureListener;", "Lcom/mapbox/android/gestures/MoveGestureDetector$SimpleOnMoveGestureListener;", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;)V", "onMove", "", "detector", "Lcom/mapbox/android/gestures/MoveGestureDetector;", "distanceX", "", "distanceY", "onMoveBegin", "onMoveEnd", "", "velocityX", "velocityY", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class MoveGestureListener extends MoveGestureDetector.SimpleOnMoveGestureListener {
        final /* synthetic */ GesturesPluginImpl this$0;

        public MoveGestureListener(GesturesPluginImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.android.gestures.MoveGestureDetector.SimpleOnMoveGestureListener, com.mapbox.android.gestures.MoveGestureDetector.OnMoveGestureListener
        public boolean onMove(@NotNull MoveGestureDetector detector, float distanceX, float distanceY) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleMove$plugin_gestures_publicRelease(detector, distanceX, distanceY);
        }

        @Override // com.mapbox.android.gestures.MoveGestureDetector.SimpleOnMoveGestureListener, com.mapbox.android.gestures.MoveGestureDetector.OnMoveGestureListener
        public boolean onMoveBegin(@NotNull MoveGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleMoveStartEvent$plugin_gestures_publicRelease(detector);
        }

        @Override // com.mapbox.android.gestures.MoveGestureDetector.SimpleOnMoveGestureListener, com.mapbox.android.gestures.MoveGestureDetector.OnMoveGestureListener
        public void onMoveEnd(@NotNull MoveGestureDetector detector, float velocityX, float velocityY) {
            Intrinsics.j(detector, "detector");
            this.this$0.handleMoveEnd$plugin_gestures_publicRelease(detector);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$RotateGestureListener;", "Lcom/mapbox/android/gestures/RotateGestureDetector$SimpleOnRotateGestureListener;", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;)V", "onRotate", "", "detector", "Lcom/mapbox/android/gestures/RotateGestureDetector;", "rotationDegreesSinceLast", "", "rotationDegreesSinceFirst", "onRotateBegin", "onRotateEnd", "", "velocityX", "velocityY", "angularVelocity", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class RotateGestureListener extends RotateGestureDetector.SimpleOnRotateGestureListener {
        final /* synthetic */ GesturesPluginImpl this$0;

        public RotateGestureListener(GesturesPluginImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.android.gestures.RotateGestureDetector.SimpleOnRotateGestureListener, com.mapbox.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public boolean onRotate(@NotNull RotateGestureDetector detector, float rotationDegreesSinceLast, float rotationDegreesSinceFirst) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleRotate$plugin_gestures_publicRelease(detector, rotationDegreesSinceLast);
        }

        @Override // com.mapbox.android.gestures.RotateGestureDetector.SimpleOnRotateGestureListener, com.mapbox.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public boolean onRotateBegin(@NotNull RotateGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleRotateBegin$plugin_gestures_publicRelease(detector);
        }

        @Override // com.mapbox.android.gestures.RotateGestureDetector.SimpleOnRotateGestureListener, com.mapbox.android.gestures.RotateGestureDetector.OnRotateGestureListener
        public void onRotateEnd(@NotNull RotateGestureDetector detector, float velocityX, float velocityY, float angularVelocity) {
            Intrinsics.j(detector, "detector");
            this.this$0.handleRotateEnd$plugin_gestures_publicRelease(detector, velocityX, velocityY, angularVelocity);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$ScaleGestureListener;", "Lcom/mapbox/android/gestures/StandardScaleGestureDetector$SimpleStandardOnScaleGestureListener;", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;)V", "onScale", "", "detector", "Lcom/mapbox/android/gestures/StandardScaleGestureDetector;", "onScaleBegin", "onScaleEnd", "", "velocityX", "", "velocityY", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class ScaleGestureListener extends StandardScaleGestureDetector.SimpleStandardOnScaleGestureListener {
        final /* synthetic */ GesturesPluginImpl this$0;

        public ScaleGestureListener(GesturesPluginImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.android.gestures.StandardScaleGestureDetector.SimpleStandardOnScaleGestureListener, com.mapbox.android.gestures.StandardScaleGestureDetector.StandardOnScaleGestureListener
        public boolean onScale(@NotNull StandardScaleGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleScale$plugin_gestures_publicRelease(detector);
        }

        @Override // com.mapbox.android.gestures.StandardScaleGestureDetector.SimpleStandardOnScaleGestureListener, com.mapbox.android.gestures.StandardScaleGestureDetector.StandardOnScaleGestureListener
        public boolean onScaleBegin(@NotNull StandardScaleGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleScaleBegin$plugin_gestures_publicRelease(detector);
        }

        @Override // com.mapbox.android.gestures.StandardScaleGestureDetector.SimpleStandardOnScaleGestureListener, com.mapbox.android.gestures.StandardScaleGestureDetector.StandardOnScaleGestureListener
        public void onScaleEnd(@NotNull StandardScaleGestureDetector detector, float velocityX, float velocityY) {
            Intrinsics.j(detector, "detector");
            this.this$0.handleScaleEnd$plugin_gestures_publicRelease(detector, velocityX, velocityY);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$ShoveGestureListener;", "Lcom/mapbox/android/gestures/ShoveGestureDetector$SimpleOnShoveGestureListener;", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;)V", "onShove", "", "detector", "Lcom/mapbox/android/gestures/ShoveGestureDetector;", "deltaPixelsSinceLast", "", "deltaPixelsSinceStart", "onShoveBegin", "onShoveEnd", "", "velocityX", "velocityY", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class ShoveGestureListener extends ShoveGestureDetector.SimpleOnShoveGestureListener {
        final /* synthetic */ GesturesPluginImpl this$0;

        public ShoveGestureListener(GesturesPluginImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.android.gestures.ShoveGestureDetector.SimpleOnShoveGestureListener, com.mapbox.android.gestures.ShoveGestureDetector.OnShoveGestureListener
        public boolean onShove(@NotNull ShoveGestureDetector detector, float deltaPixelsSinceLast, float deltaPixelsSinceStart) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleShove$plugin_gestures_publicRelease(detector, deltaPixelsSinceLast);
        }

        @Override // com.mapbox.android.gestures.ShoveGestureDetector.SimpleOnShoveGestureListener, com.mapbox.android.gestures.ShoveGestureDetector.OnShoveGestureListener
        public boolean onShoveBegin(@NotNull ShoveGestureDetector detector) {
            Intrinsics.j(detector, "detector");
            return this.this$0.handleShoveBegin$plugin_gestures_publicRelease(detector);
        }

        @Override // com.mapbox.android.gestures.ShoveGestureDetector.SimpleOnShoveGestureListener, com.mapbox.android.gestures.ShoveGestureDetector.OnShoveGestureListener
        public void onShoveEnd(@NotNull ShoveGestureDetector detector, float velocityX, float velocityY) {
            Intrinsics.j(detector, "detector");
            this.this$0.handleShoveEnd$plugin_gestures_publicRelease(detector);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J,\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$StandardGestureListener;", "Lcom/mapbox/android/gestures/StandardGestureDetector$SimpleStandardOnGestureListener;", "doubleTapMovementThreshold", "", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;F)V", "onDoubleTapEvent", "", "motionEvent", "Landroid/view/MotionEvent;", "onDown", "onFling", "e1", "e2", "velocityX", "velocityY", "onLongPress", "", "onSingleTapConfirmed", "onSingleTapUp", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class StandardGestureListener extends StandardGestureDetector.SimpleStandardOnGestureListener {
        private final float doubleTapMovementThreshold;
        final /* synthetic */ GesturesPluginImpl this$0;

        public StandardGestureListener(GesturesPluginImpl this$0, float f7) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
            this.doubleTapMovementThreshold = f7;
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(@Nullable MotionEvent motionEvent) {
            if (motionEvent == null) {
                return false;
            }
            if (this.this$0.handleDoubleTapEvent$plugin_gestures_publicRelease(motionEvent, this.doubleTapMovementThreshold)) {
                return true;
            }
            return super.onDoubleTapEvent(motionEvent);
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@Nullable MotionEvent motionEvent) {
            return true;
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent e7, @Nullable MotionEvent e8, float velocityX, float velocityY) {
            if (e7 == null || e8 == null) {
                return false;
            }
            return this.this$0.handleFlingEvent$plugin_gestures_publicRelease(e8, velocityX, velocityY);
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@Nullable MotionEvent motionEvent) {
            if (motionEvent == null) {
                return;
            }
            this.this$0.handleLongPressEvent$plugin_gestures_publicRelease(GesturesPluginImplKt.toScreenCoordinate(motionEvent));
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@Nullable MotionEvent motionEvent) {
            if (motionEvent == null) {
                return false;
            }
            this.this$0.handleClickEvent$plugin_gestures_publicRelease(GesturesPluginImplKt.toScreenCoordinate(motionEvent));
            return false;
        }

        @Override // com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@Nullable MotionEvent motionEvent) {
            return this.this$0.handleSingleTapUpEvent$plugin_gestures_publicRelease();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl$TapGestureListener;", "Lcom/mapbox/android/gestures/MultiFingerTapGestureDetector$OnMultiFingerTapGestureListener;", "(Lcom/mapbox/maps/plugin/gestures/GesturesPluginImpl;)V", "onMultiFingerTap", "", "detector", "Lcom/mapbox/android/gestures/MultiFingerTapGestureDetector;", "pointersCount", "", "plugin-gestures_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class TapGestureListener implements MultiFingerTapGestureDetector.OnMultiFingerTapGestureListener {
        final /* synthetic */ GesturesPluginImpl this$0;

        public TapGestureListener(GesturesPluginImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // com.mapbox.android.gestures.MultiFingerTapGestureDetector.OnMultiFingerTapGestureListener
        public boolean onMultiFingerTap(@NotNull MultiFingerTapGestureDetector detector, int pointersCount) {
            Intrinsics.j(detector, "detector");
            if (!this.this$0.getInternalSettings().getDoubleTouchToZoomOutEnabled() || pointersCount != 2) {
                return false;
            }
            CameraAnimationsPlugin cameraAnimationsPlugin = this.this$0.cameraAnimationsPlugin;
            if (cameraAnimationsPlugin == null) {
                Intrinsics.B("cameraAnimationsPlugin");
                cameraAnimationsPlugin = null;
            }
            cameraAnimationsPlugin.cancelAllAnimators(CollectionsKt___CollectionsKt.S0(this.this$0.protectedCameraAnimatorOwners));
            ScreenCoordinate focalPoint = this.this$0.getInternalSettings().getFocalPoint();
            if (focalPoint != null) {
                this.this$0.animateZoomOut$plugin_gestures_publicRelease(focalPoint, false);
                return true;
            }
            PointF focalPoint2 = detector.getFocalPoint();
            this.this$0.animateZoomOut$plugin_gestures_publicRelease(new ScreenCoordinate(focalPoint2.x, focalPoint2.y), false);
            return true;
        }
    }

    public GesturesPluginImpl(@NotNull Context context, float f7) {
        Intrinsics.j(context, "context");
        this.pixelRatio = 1.0f;
        this.protectedCameraAnimatorOwners = new CopyOnWriteArraySet<>();
        this.onMapClickListeners = new CopyOnWriteArraySet<>();
        this.onMapLongClickListeners = new CopyOnWriteArraySet<>();
        this.onFlingListeners = new CopyOnWriteArraySet<>();
        this.onMoveListeners = new CopyOnWriteArraySet<>();
        this.onRotateListeners = new CopyOnWriteArraySet<>();
        this.onScaleListeners = new CopyOnWriteArraySet<>();
        this.onShoveListeners = new CopyOnWriteArraySet<>();
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.doubleTapFocalPoint = screenCoordinate;
        this.centerScreen = screenCoordinate;
        this.scheduledAnimators = new ArrayList<>();
        this.gesturesInterpolator = new LinearOutSlowInInterpolator();
        this.context = context;
        this.pixelRatio = f7;
        setInternalSettings(GesturesAttributeParser.INSTANCE.parseGesturesSettings(context, null, f7));
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.animationsTimeoutHandler = new Handler(Looper.getMainLooper());
    }

    private final void animateZoomIn(ScreenCoordinate zoomFocalPoint, boolean runImmediately) {
        handleZoomAnimation$plugin_gestures_publicRelease(true, zoomFocalPoint, runImmediately);
    }

    private final double calculateScale(double velocityXY, boolean isScalingOut) {
        double dClamp = clamp(velocityXY * 2.5d * 1.0E-4d, 0.0d, 2.5d);
        return isScalingOut ? -dClamp : dClamp;
    }

    private final void cancelTransitionsIfRequired() {
        if (noGesturesInProgress()) {
            CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
            if (cameraAnimationsPlugin == null) {
                Intrinsics.B("cameraAnimationsPlugin");
                cameraAnimationsPlugin = null;
            }
            cameraAnimationsPlugin.cancelAllAnimators(CollectionsKt___CollectionsKt.S0(this.protectedCameraAnimatorOwners));
        }
    }

    private final double clamp(double value, double min, double max) {
        return d.d(min, d.h(max, value));
    }

    private final ValueAnimator[] createRotateAnimators(float angularVelocity, final long animationTime, ScreenCoordinate animationFocalPoint) {
        CameraAnimationsPlugin cameraAnimationsPlugin;
        final LinearOutSlowInInterpolator linearOutSlowInInterpolator = this.gesturesInterpolator;
        long j7 = (animationTime / ((long) 16)) + 1;
        float interpolation = angularVelocity;
        if (1 <= j7) {
            long j8 = 1;
            while (true) {
                long j9 = j8 + 1;
                interpolation += angularVelocity * (1 - linearOutSlowInInterpolator.getInterpolation(j8 / j7));
                if (j8 == j7) {
                    break;
                }
                j8 = j9;
            }
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        CameraAnimationsPlugin cameraAnimationsPlugin2 = null;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        final double bearing = mapCameraManagerDelegate.getCameraState().getBearing();
        double d7 = ((double) interpolation) + bearing;
        CameraAnimationsPlugin cameraAnimationsPlugin3 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin3 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        } else {
            cameraAnimationsPlugin = cameraAnimationsPlugin3;
        }
        CameraAnimatorOptions.Companion companion = CameraAnimatorOptions.INSTANCE;
        ValueAnimator valueAnimatorCreateBearingAnimator$default = CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(cameraAnimationsPlugin, companion.cameraAnimatorOptions(new Double[]{Double.valueOf(d7)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createRotateAnimators$bearingAnimator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                cameraAnimatorOptions.startValue(Double.valueOf(bearing));
            }
        }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createRotateAnimators$bearingAnimator$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator createBearingAnimator) {
                Intrinsics.j(createBearingAnimator, "$this$createBearingAnimator");
                createBearingAnimator.setInterpolator(linearOutSlowInInterpolator);
                createBearingAnimator.setDuration(animationTime);
            }
        }, 2, null);
        final ScreenCoordinate screenCoordinate = new ScreenCoordinate(animationFocalPoint.getX(), animationFocalPoint.getY());
        CameraAnimationsPlugin cameraAnimationsPlugin4 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin4 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
        } else {
            cameraAnimationsPlugin2 = cameraAnimationsPlugin4;
        }
        ValueAnimator valueAnimatorCreateAnchorAnimator = cameraAnimationsPlugin2.createAnchorAnimator(companion.cameraAnimatorOptions(new ScreenCoordinate[]{screenCoordinate}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createRotateAnimators$anchorAnimator$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                cameraAnimatorOptions.startValue(screenCoordinate);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createRotateAnimators$anchorAnimator$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator createAnchorAnimator) {
                Intrinsics.j(createAnchorAnimator, "$this$createAnchorAnimator");
                createAnchorAnimator.setInterpolator(linearOutSlowInInterpolator);
                createAnchorAnimator.setDuration(animationTime);
            }
        });
        valueAnimatorCreateAnchorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.createRotateAnimators.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                CameraAnimationsPlugin cameraAnimationsPlugin5 = GesturesPluginImpl.this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin5 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                    cameraAnimationsPlugin5 = null;
                }
                cameraAnimationsPlugin5.setAnchor(GesturesPluginImpl.this.rotateCachedAnchor);
            }
        });
        return new ValueAnimator[]{valueAnimatorCreateBearingAnimator$default, valueAnimatorCreateAnchorAnimator};
    }

    private final ValueAnimator[] createScaleAnimators(final double currentZoom, double zoomAddition, final ScreenCoordinate animationFocalPoint, final long animationTime) {
        final LinearOutSlowInInterpolator linearOutSlowInInterpolator = this.gesturesInterpolator;
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        CameraAnimationsPlugin cameraAnimationsPlugin2 = null;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        CameraAnimatorOptions.Companion companion = CameraAnimatorOptions.INSTANCE;
        ValueAnimator valueAnimatorCreateZoomAnimator = cameraAnimationsPlugin.createZoomAnimator(companion.cameraAnimatorOptions(new Double[]{Double.valueOf(zoomAddition + currentZoom)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createScaleAnimators$zoomAnimator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                cameraAnimatorOptions.startValue(Double.valueOf(currentZoom));
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createScaleAnimators$zoomAnimator$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator createZoomAnimator) {
                Intrinsics.j(createZoomAnimator, "$this$createZoomAnimator");
                createZoomAnimator.setInterpolator(linearOutSlowInInterpolator);
                createZoomAnimator.setDuration(animationTime);
            }
        });
        valueAnimatorCreateZoomAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.createScaleAnimators.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                GesturesPluginImpl gesturesPluginImpl = GesturesPluginImpl.this;
                AndroidGesturesManager androidGesturesManager = gesturesPluginImpl.gesturesManager;
                if (androidGesturesManager == null) {
                    Intrinsics.B("gesturesManager");
                    androidGesturesManager = null;
                }
                StandardScaleGestureDetector standardScaleGestureDetector = androidGesturesManager.getStandardScaleGestureDetector();
                Intrinsics.i(standardScaleGestureDetector, "gesturesManager.standardScaleGestureDetector");
                gesturesPluginImpl.notifyOnScaleEndListeners(standardScaleGestureDetector);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                super.onAnimationStart(animation);
                GesturesPluginImpl gesturesPluginImpl = GesturesPluginImpl.this;
                AndroidGesturesManager androidGesturesManager = gesturesPluginImpl.gesturesManager;
                if (androidGesturesManager == null) {
                    Intrinsics.B("gesturesManager");
                    androidGesturesManager = null;
                }
                StandardScaleGestureDetector standardScaleGestureDetector = androidGesturesManager.getStandardScaleGestureDetector();
                Intrinsics.i(standardScaleGestureDetector, "gesturesManager.standardScaleGestureDetector");
                gesturesPluginImpl.notifyOnScaleListeners(standardScaleGestureDetector);
            }
        });
        CameraAnimationsPlugin cameraAnimationsPlugin3 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin3 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
        } else {
            cameraAnimationsPlugin2 = cameraAnimationsPlugin3;
        }
        ValueAnimator valueAnimatorCreateAnchorAnimator = cameraAnimationsPlugin2.createAnchorAnimator(companion.cameraAnimatorOptions(new ScreenCoordinate[]{animationFocalPoint}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createScaleAnimators$anchorAnimator$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                cameraAnimatorOptions.startValue(animationFocalPoint);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$createScaleAnimators$anchorAnimator$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator createAnchorAnimator) {
                Intrinsics.j(createAnchorAnimator, "$this$createAnchorAnimator");
                createAnchorAnimator.setInterpolator(linearOutSlowInInterpolator);
                createAnchorAnimator.setDuration(animationTime);
            }
        });
        valueAnimatorCreateAnchorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.createScaleAnimators.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                CameraAnimationsPlugin cameraAnimationsPlugin4 = GesturesPluginImpl.this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin4 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                    cameraAnimationsPlugin4 = null;
                }
                cameraAnimationsPlugin4.setAnchor(GesturesPluginImpl.this.scaleCachedAnchor);
            }
        });
        return new ValueAnimator[]{valueAnimatorCreateZoomAnimator, valueAnimatorCreateAnchorAnimator};
    }

    private final void doubleTapFinished() {
        if (this.doubleTapRegistered) {
            GestureState gestureState = this.gestureState;
            if (gestureState == null) {
                Intrinsics.B("gestureState");
                gestureState = null;
            }
            gestureState.restore(GestureState.Type.DoubleTap);
            this.doubleTapRegistered = false;
        }
    }

    private final void easeToImmediately(CameraOptions camera, final Function0<Unit> actionAfter) {
        if (this.immediateEaseInProcess) {
            return;
        }
        this.immediateEaseInProcess = true;
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        MapAnimationOptions.Companion companion = MapAnimationOptions.INSTANCE;
        MapAnimationOptions.Builder builder = new MapAnimationOptions.Builder();
        builder.duration(0L);
        builder.owner(MapAnimationOwnerRegistry.GESTURES);
        builder.animatorListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$easeToImmediately$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                Function0<Unit> function0 = actionAfter;
                if (function0 != null) {
                    function0.invoke();
                }
                this.immediateEaseInProcess = false;
            }
        });
        Unit unit = Unit.f48771a;
        cameraAnimationsPlugin.easeTo(camera, builder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void easeToImmediately$default(GesturesPluginImpl gesturesPluginImpl, CameraOptions cameraOptions, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function0 = null;
        }
        gesturesPluginImpl.easeToImmediately(cameraOptions, function0);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getCenterScreen$plugin_gestures_publicRelease$annotations() {
    }

    private final ScreenCoordinate getRotateFocalPoint(RotateGestureDetector detector) {
        ScreenCoordinate focalPoint = getInternalSettings().getFocalPoint();
        if (focalPoint != null) {
            return focalPoint;
        }
        PointF focalPoint2 = detector.getFocalPoint();
        return new ScreenCoordinate(focalPoint2.x, focalPoint2.y);
    }

    private final ScreenCoordinate getScaleFocalPoint(StandardScaleGestureDetector detector) {
        ScreenCoordinate focalPoint = getInternalSettings().getFocalPoint();
        if (focalPoint != null) {
            return focalPoint;
        }
        if (this.quickZoom) {
            return this.doubleTapFocalPoint;
        }
        PointF focalPoint2 = detector.getFocalPoint();
        return new ScreenCoordinate(focalPoint2.x, focalPoint2.y);
    }

    private final void initializeGestureListeners(Context context, boolean attachDefaultListeners) {
        if (attachDefaultListeners) {
            StandardGestureListener standardGestureListener = new StandardGestureListener(this, context.getResources().getDimension(com.mapbox.android.gestures.R.dimen.mapbox_defaultScaleSpanSinceStartThreshold));
            MoveGestureListener moveGestureListener = new MoveGestureListener(this);
            this.minimumGestureSpeed = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_speed);
            this.minimumAngledGestureSpeed = context.getResources().getDimension(R.dimen.mapbox_minimum_angled_scale_speed);
            this.minimumVelocity = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_velocity);
            this.scaleVelocityRatioThreshold = ((double) context.getResources().getDimension(R.dimen.mapbox_density_constant)) * 0.004d;
            ScaleGestureListener scaleGestureListener = new ScaleGestureListener(this);
            this.minimumScaleSpanWhenRotating = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_span_when_rotating);
            this.angularVelocityMultiplier = context.getResources().getDimension(R.dimen.mapbox_angular_velocity_multiplier);
            this.minimumAngularVelocity = context.getResources().getDimension(R.dimen.mapbox_minimum_angular_velocity);
            this.rotateVelocityRatioThreshold = ((double) context.getResources().getDimension(R.dimen.mapbox_density_constant)) * 2.2000000000000003E-4d;
            this.defaultSpanSinceStartThreshold = context.getResources().getDimension(com.mapbox.android.gestures.R.dimen.mapbox_defaultScaleSpanSinceStartThreshold);
            RotateGestureListener rotateGestureListener = new RotateGestureListener(this);
            ShoveGestureListener shoveGestureListener = new ShoveGestureListener(this);
            TapGestureListener tapGestureListener = new TapGestureListener(this);
            AndroidGesturesManager androidGesturesManager = this.gesturesManager;
            AndroidGesturesManager androidGesturesManager2 = null;
            if (androidGesturesManager == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager = null;
            }
            androidGesturesManager.setStandardGestureListener(standardGestureListener);
            AndroidGesturesManager androidGesturesManager3 = this.gesturesManager;
            if (androidGesturesManager3 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager3 = null;
            }
            androidGesturesManager3.setMoveGestureListener(moveGestureListener);
            AndroidGesturesManager androidGesturesManager4 = this.gesturesManager;
            if (androidGesturesManager4 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager4 = null;
            }
            androidGesturesManager4.setStandardScaleGestureListener(scaleGestureListener);
            AndroidGesturesManager androidGesturesManager5 = this.gesturesManager;
            if (androidGesturesManager5 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager5 = null;
            }
            androidGesturesManager5.setRotateGestureListener(rotateGestureListener);
            AndroidGesturesManager androidGesturesManager6 = this.gesturesManager;
            if (androidGesturesManager6 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager6 = null;
            }
            androidGesturesManager6.setShoveGestureListener(shoveGestureListener);
            AndroidGesturesManager androidGesturesManager7 = this.gesturesManager;
            if (androidGesturesManager7 == null) {
                Intrinsics.B("gesturesManager");
            } else {
                androidGesturesManager2 = androidGesturesManager7;
            }
            androidGesturesManager2.setMultiFingerTapGestureListener(tapGestureListener);
        }
    }

    private final void initializeGesturesManager(AndroidGesturesManager gesturesManager, boolean setDefaultMutuallyExclusives) {
        if (setDefaultMutuallyExclusives) {
            HashSet hashSet = new HashSet();
            hashSet.add(3);
            hashSet.add(1);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(3);
            hashSet2.add(2);
            HashSet hashSet3 = new HashSet();
            hashSet3.add(1);
            hashSet3.add(6);
            gesturesManager.setMutuallyExclusiveGestures(hashSet, hashSet2, hashSet3);
        }
        gesturesManager.getRotateGestureDetector().setAngleThreshold(3.0f);
        gesturesManager.getShoveGestureDetector().setMaxShoveAngle(45.0f);
        this.gesturesManager = gesturesManager;
        this.gestureState = new GestureState(gesturesManager);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    private final boolean noGesturesInProgress() {
        AndroidGesturesManager androidGesturesManager;
        AndroidGesturesManager androidGesturesManager2;
        AndroidGesturesManager androidGesturesManager3;
        AndroidGesturesManager androidGesturesManager4 = null;
        if (getInternalSettings().getScrollEnabled()) {
            AndroidGesturesManager androidGesturesManager5 = this.gesturesManager;
            if (androidGesturesManager5 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager5 = null;
            }
            if (!androidGesturesManager5.getMoveGestureDetector().isInProgress()) {
                if (getInternalSettings().getPinchToZoomEnabled()) {
                    androidGesturesManager = this.gesturesManager;
                    if (androidGesturesManager == null) {
                        Intrinsics.B("gesturesManager");
                        androidGesturesManager = null;
                    }
                    if (!androidGesturesManager.getStandardScaleGestureDetector().isInProgress()) {
                        if (!getInternalSettings().getRotateEnabled()) {
                            if (getInternalSettings().getPitchEnabled()) {
                                androidGesturesManager2 = this.gesturesManager;
                                if (androidGesturesManager2 == null) {
                                    Intrinsics.B("gesturesManager");
                                } else {
                                    androidGesturesManager4 = androidGesturesManager2;
                                }
                                if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                                }
                            }
                            return true;
                        }
                        androidGesturesManager3 = this.gesturesManager;
                        if (androidGesturesManager3 == null) {
                            Intrinsics.B("gesturesManager");
                            androidGesturesManager3 = null;
                        }
                        if (!androidGesturesManager3.getRotateGestureDetector().isInProgress()) {
                            if (getInternalSettings().getPitchEnabled()) {
                                androidGesturesManager2 = this.gesturesManager;
                                if (androidGesturesManager2 == null) {
                                    Intrinsics.B("gesturesManager");
                                } else {
                                    androidGesturesManager4 = androidGesturesManager2;
                                }
                                if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                                }
                            }
                            return true;
                        }
                    }
                } else {
                    androidGesturesManager = this.gesturesManager;
                    if (androidGesturesManager == null) {
                        Intrinsics.B("gesturesManager");
                        androidGesturesManager = null;
                    }
                    if (!androidGesturesManager.getStandardScaleGestureDetector().isInProgress()) {
                        if (!getInternalSettings().getRotateEnabled()) {
                            if (getInternalSettings().getPitchEnabled()) {
                                androidGesturesManager2 = this.gesturesManager;
                                if (androidGesturesManager2 == null) {
                                    Intrinsics.B("gesturesManager");
                                } else {
                                    androidGesturesManager4 = androidGesturesManager2;
                                }
                                if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                                }
                            }
                            return true;
                        }
                        androidGesturesManager3 = this.gesturesManager;
                        if (androidGesturesManager3 == null) {
                            Intrinsics.B("gesturesManager");
                            androidGesturesManager3 = null;
                        }
                        if (!androidGesturesManager3.getRotateGestureDetector().isInProgress()) {
                            if (getInternalSettings().getPitchEnabled()) {
                                androidGesturesManager2 = this.gesturesManager;
                                if (androidGesturesManager2 == null) {
                                    Intrinsics.B("gesturesManager");
                                } else {
                                    androidGesturesManager4 = androidGesturesManager2;
                                }
                                if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                                }
                            }
                            return true;
                        }
                    }
                }
            }
        } else if (getInternalSettings().getPinchToZoomEnabled() || getInternalSettings().getDoubleTouchToZoomOutEnabled() || getInternalSettings().getDoubleTapToZoomInEnabled()) {
            androidGesturesManager = this.gesturesManager;
            if (androidGesturesManager == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager = null;
            }
            if (!androidGesturesManager.getStandardScaleGestureDetector().isInProgress()) {
                if (!getInternalSettings().getRotateEnabled()) {
                    if (getInternalSettings().getPitchEnabled()) {
                        androidGesturesManager2 = this.gesturesManager;
                        if (androidGesturesManager2 == null) {
                            Intrinsics.B("gesturesManager");
                        } else {
                            androidGesturesManager4 = androidGesturesManager2;
                        }
                        if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                        }
                    }
                    return true;
                }
                androidGesturesManager3 = this.gesturesManager;
                if (androidGesturesManager3 == null) {
                    Intrinsics.B("gesturesManager");
                    androidGesturesManager3 = null;
                }
                if (!androidGesturesManager3.getRotateGestureDetector().isInProgress()) {
                    if (getInternalSettings().getPitchEnabled()) {
                        androidGesturesManager2 = this.gesturesManager;
                        if (androidGesturesManager2 == null) {
                            Intrinsics.B("gesturesManager");
                        } else {
                            androidGesturesManager4 = androidGesturesManager2;
                        }
                        if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                        }
                    }
                    return true;
                }
            }
        } else {
            if (!getInternalSettings().getRotateEnabled()) {
                if (getInternalSettings().getPitchEnabled()) {
                    androidGesturesManager2 = this.gesturesManager;
                    if (androidGesturesManager2 == null) {
                        Intrinsics.B("gesturesManager");
                    } else {
                        androidGesturesManager4 = androidGesturesManager2;
                    }
                    if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                    }
                }
                return true;
            }
            androidGesturesManager3 = this.gesturesManager;
            if (androidGesturesManager3 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager3 = null;
            }
            if (!androidGesturesManager3.getRotateGestureDetector().isInProgress()) {
                if (getInternalSettings().getPitchEnabled()) {
                    androidGesturesManager2 = this.gesturesManager;
                    if (androidGesturesManager2 == null) {
                        Intrinsics.B("gesturesManager");
                    } else {
                        androidGesturesManager4 = androidGesturesManager2;
                    }
                    if (!androidGesturesManager4.getShoveGestureDetector().isInProgress()) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final double normalize(double d7, double d8, double d9, double d10, double d11) {
        return (((d8 - d9) / (d10 - d9)) * (d11 - d7)) + d7;
    }

    private final void notifyOnFlingListeners() {
        Iterator<OnFlingListener> it = this.onFlingListeners.iterator();
        while (it.hasNext()) {
            it.next().onFling();
        }
    }

    private final void notifyOnMoveBeginListeners(MoveGestureDetector detector) {
        Iterator<OnMoveListener> it = this.onMoveListeners.iterator();
        while (it.hasNext()) {
            it.next().onMoveBegin(detector);
        }
    }

    private final void notifyOnMoveEndListeners(MoveGestureDetector detector) {
        Iterator<OnMoveListener> it = this.onMoveListeners.iterator();
        while (it.hasNext()) {
            it.next().onMoveEnd(detector);
        }
    }

    private final boolean notifyOnMoveListeners(MoveGestureDetector detector) {
        Iterator<OnMoveListener> it = this.onMoveListeners.iterator();
        while (it.hasNext()) {
            if (it.next().onMove(detector)) {
                return true;
            }
        }
        return false;
    }

    private final void notifyOnRotateBeginListeners(RotateGestureDetector detector) {
        Iterator<OnRotateListener> it = this.onRotateListeners.iterator();
        while (it.hasNext()) {
            it.next().onRotateBegin(detector);
        }
    }

    private final void notifyOnRotateEndListeners(RotateGestureDetector detector) {
        Iterator<OnRotateListener> it = this.onRotateListeners.iterator();
        while (it.hasNext()) {
            it.next().onRotateEnd(detector);
        }
    }

    private final void notifyOnRotateListeners(RotateGestureDetector detector) {
        Iterator<OnRotateListener> it = this.onRotateListeners.iterator();
        while (it.hasNext()) {
            it.next().onRotate(detector);
        }
    }

    private final void notifyOnScaleBeginListeners(StandardScaleGestureDetector detector) {
        Iterator<OnScaleListener> it = this.onScaleListeners.iterator();
        while (it.hasNext()) {
            it.next().onScaleBegin(detector);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOnScaleEndListeners(StandardScaleGestureDetector detector) {
        Iterator<OnScaleListener> it = this.onScaleListeners.iterator();
        while (it.hasNext()) {
            it.next().onScaleEnd(detector);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOnScaleListeners(StandardScaleGestureDetector detector) {
        Iterator<OnScaleListener> it = this.onScaleListeners.iterator();
        while (it.hasNext()) {
            it.next().onScale(detector);
        }
    }

    private final void notifyOnShoveBeginListeners(ShoveGestureDetector detector) {
        Iterator<OnShoveListener> it = this.onShoveListeners.iterator();
        while (it.hasNext()) {
            it.next().onShoveBegin(detector);
        }
    }

    private final void notifyOnShoveEndListeners(ShoveGestureDetector detector) {
        Iterator<OnShoveListener> it = this.onShoveListeners.iterator();
        while (it.hasNext()) {
            it.next().onShoveEnd(detector);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOnShoveListeners(ShoveGestureDetector detector) {
        Iterator<OnShoveListener> it = this.onShoveListeners.iterator();
        while (it.hasNext()) {
            it.next().onShove(detector);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRotateAnimationEnd(RotateGestureDetector detector) {
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.setAnchor(this.rotateCachedAnchor);
        notifyOnRotateListeners(detector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScaleAnimationEnd(StandardScaleGestureDetector detector) {
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.setAnchor(this.scaleCachedAnchor);
        notifyOnScaleListeners(detector);
        this.spanSinceLast = Math.abs(detector.getCurrentSpan() - detector.getPreviousSpan());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onTouchEvent$lambda-1, reason: not valid java name */
    public static final void m1909onTouchEvent$lambda1(GesturesPluginImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        MapTransformDelegate mapTransformDelegate = this$0.mapTransformDelegate;
        if (mapTransformDelegate == null) {
            Intrinsics.B("mapTransformDelegate");
            mapTransformDelegate = null;
        }
        mapTransformDelegate.setGestureInProgress(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processNextClickListener(final Point clickedPoint, final Iterator<? extends OnMapClickListener> iterator) {
        if (iterator.hasNext()) {
            OnMapClickListener next = iterator.next();
            if (next instanceof TopPriorityAsyncMapClickListener) {
                ((TopPriorityAsyncMapClickListener) next).asyncHandleClick(clickedPoint, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.processNextClickListener.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1917invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1917invoke() {
                        GesturesPluginImpl.this.processNextClickListener(clickedPoint, iterator);
                    }
                });
            } else {
                if (next.onMapClick(clickedPoint)) {
                    return;
                }
                while (iterator.hasNext() && !iterator.next().onMapClick(clickedPoint)) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processNextLongClickListener(final Point clickedPoint, final Iterator<? extends OnMapLongClickListener> iterator) {
        if (iterator.hasNext()) {
            OnMapLongClickListener next = iterator.next();
            if (next instanceof TopPriorityAsyncMapClickListener) {
                ((TopPriorityAsyncMapClickListener) next).asyncHandleClick(clickedPoint, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.processNextLongClickListener.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1918invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1918invoke() {
                        GesturesPluginImpl.this.processNextLongClickListener(clickedPoint, iterator);
                    }
                });
            } else {
                if (next.onMapLongClick(clickedPoint)) {
                    return;
                }
                while (iterator.hasNext() && !iterator.next().onMapLongClick(clickedPoint)) {
                }
            }
        }
    }

    private final void scheduleAnimators(ValueAnimator[] animators) {
        if (animators != null) {
            for (ValueAnimator valueAnimator : animators) {
                this.scheduledAnimators.add(valueAnimator);
            }
        }
        this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
        this.animationsTimeoutHandler.postDelayed(new Runnable() { // from class: com.mapbox.maps.plugin.gestures.a
            @Override // java.lang.Runnable
            public final void run() {
                GesturesPluginImpl.m1910scheduleAnimators$lambda4(this.f45115b);
            }
        }, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: scheduleAnimators$lambda-4, reason: not valid java name */
    public static final void m1910scheduleAnimators$lambda4(GesturesPluginImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.unregisterScheduledAnimators();
    }

    private final void unregisterScheduledAnimators() {
        this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
        this.scheduledAnimators.clear();
        unregisterScheduledAnimators(this.scaleAnimators);
        unregisterScheduledAnimators(this.rotateAnimators);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnFlingListener(@NotNull OnFlingListener onFlingListener) {
        Intrinsics.j(onFlingListener, "onFlingListener");
        this.onFlingListeners.add(onFlingListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnMapClickListener(@NotNull OnMapClickListener onMapClickListener) {
        Intrinsics.j(onMapClickListener, "onMapClickListener");
        if (!(onMapClickListener instanceof TopPriorityAsyncMapClickListener)) {
            this.onMapClickListeners.add(onMapClickListener);
            return;
        }
        CopyOnWriteArraySet<OnMapClickListener> copyOnWriteArraySet = this.onMapClickListeners;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArraySet) {
            if (((OnMapClickListener) obj) instanceof TopPriorityAsyncMapClickListener) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        List list2 = (List) pair.getSecond();
        CopyOnWriteArraySet<OnMapClickListener> copyOnWriteArraySet2 = this.onMapClickListeners;
        copyOnWriteArraySet2.clear();
        copyOnWriteArraySet2.addAll(list);
        copyOnWriteArraySet2.add(onMapClickListener);
        copyOnWriteArraySet2.addAll(list2);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnMapLongClickListener(@NotNull OnMapLongClickListener onMapLongClickListener) {
        Intrinsics.j(onMapLongClickListener, "onMapLongClickListener");
        if (!(onMapLongClickListener instanceof TopPriorityAsyncMapClickListener)) {
            this.onMapLongClickListeners.add(onMapLongClickListener);
            return;
        }
        CopyOnWriteArraySet<OnMapLongClickListener> copyOnWriteArraySet = this.onMapLongClickListeners;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArraySet) {
            if (((OnMapLongClickListener) obj) instanceof TopPriorityAsyncMapClickListener) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        List list2 = (List) pair.getSecond();
        CopyOnWriteArraySet<OnMapLongClickListener> copyOnWriteArraySet2 = this.onMapLongClickListeners;
        copyOnWriteArraySet2.clear();
        copyOnWriteArraySet2.addAll(list);
        copyOnWriteArraySet2.add(onMapLongClickListener);
        copyOnWriteArraySet2.addAll(list2);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnMoveListener(@NotNull OnMoveListener onMoveListener) {
        Intrinsics.j(onMoveListener, "onMoveListener");
        if (!(onMoveListener instanceof TopPriorityOnMoveListener)) {
            this.onMoveListeners.add(onMoveListener);
            return;
        }
        CopyOnWriteArraySet<OnMoveListener> copyOnWriteArraySet = this.onMoveListeners;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArraySet) {
            if (((OnMoveListener) obj) instanceof TopPriorityOnMoveListener) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        List list2 = (List) pair.getSecond();
        CopyOnWriteArraySet<OnMoveListener> copyOnWriteArraySet2 = this.onMoveListeners;
        copyOnWriteArraySet2.clear();
        copyOnWriteArraySet2.addAll(list);
        copyOnWriteArraySet2.add(onMoveListener);
        copyOnWriteArraySet2.addAll(list2);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnRotateListener(@NotNull OnRotateListener onRotateListener) {
        Intrinsics.j(onRotateListener, "onRotateListener");
        this.onRotateListeners.add(onRotateListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnScaleListener(@NotNull OnScaleListener onScaleListener) {
        Intrinsics.j(onScaleListener, "onScaleListener");
        this.onScaleListeners.add(onScaleListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addOnShoveListener(@NotNull OnShoveListener onShoveListener) {
        Intrinsics.j(onShoveListener, "onShoveListener");
        this.onShoveListeners.add(onShoveListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void addProtectedAnimationOwner(@NotNull String owner) {
        Intrinsics.j(owner, "owner");
        this.protectedCameraAnimatorOwners.add(owner);
    }

    public final void animateZoomOut$plugin_gestures_publicRelease(@NotNull ScreenCoordinate zoomFocalPoint, boolean runImmediately) {
        Intrinsics.j(zoomFocalPoint, "zoomFocalPoint");
        handleZoomAnimation$plugin_gestures_publicRelease(false, zoomFocalPoint, runImmediately);
    }

    @Override // com.mapbox.maps.plugin.gestures.generated.GesturesSettingsBase
    protected void applySettings() {
    }

    @Override // com.mapbox.maps.plugin.ContextBinder
    public void bind(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        bind$plugin_gestures_publicRelease(context, new AndroidGesturesManager(context), attrs, pixelRatio);
    }

    @VisibleForTesting(otherwise = 2)
    public final void bind$plugin_gestures_publicRelease(@NotNull Context context, @NotNull AndroidGesturesManager gesturesManager, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        Intrinsics.j(gesturesManager, "gesturesManager");
        this.gesturesManager = gesturesManager;
        this.gestureState = new GestureState(gesturesManager);
        this.pixelRatio = pixelRatio;
        setInternalSettings(GesturesAttributeParser.INSTANCE.parseGesturesSettings(context, attrs, pixelRatio));
    }

    @VisibleForTesting(otherwise = 2)
    public final double calculateZoomBy$plugin_gestures_publicRelease(@NotNull StandardScaleGestureDetector standardScaleGestureDetector) {
        Intrinsics.j(standardScaleGestureDetector, "standardScaleGestureDetector");
        return (Math.log(standardScaleGestureDetector.getScaleFactor()) / Math.log(1.5707963267948966d)) * 0.6499999761581421d * ((double) getInternalSettings().getZoomAnimationAmount());
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        this.style = null;
        this.protectedCameraAnimatorOwners.clear();
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
    }

    @NotNull
    /* JADX INFO: renamed from: getCenterScreen$plugin_gestures_publicRelease, reason: from getter */
    public final ScreenCoordinate getCenterScreen() {
        return this.centerScreen;
    }

    /* JADX INFO: renamed from: getDoubleTapRegistered$plugin_gestures_publicRelease, reason: from getter */
    public final boolean getDoubleTapRegistered() {
        return this.doubleTapRegistered;
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    @NotNull
    public AndroidGesturesManager getGesturesManager() {
        AndroidGesturesManager androidGesturesManager = this.gesturesManager;
        if (androidGesturesManager != null) {
            return androidGesturesManager;
        }
        Intrinsics.B("gesturesManager");
        return null;
    }

    @Override // com.mapbox.maps.plugin.gestures.generated.GesturesSettingsBase
    @NotNull
    protected GesturesSettings getInternalSettings() {
        return this.internalSettings;
    }

    public final void handleClickEvent$plugin_gestures_publicRelease(@NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        if (this.onMapClickListeners.isEmpty()) {
            return;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        Point pointCoordinateForPixel = mapCameraManagerDelegate.coordinateForPixel(screenCoordinate);
        Iterator<OnMapClickListener> it = this.onMapClickListeners.iterator();
        Intrinsics.i(it, "onMapClickListeners.iterator()");
        processNextClickListener(pointCoordinateForPixel, it);
    }

    public final boolean handleDoubleTapEvent$plugin_gestures_publicRelease(@NotNull MotionEvent motionEvent, float doubleTapMovementThreshold) {
        Intrinsics.j(motionEvent, "motionEvent");
        if (motionEvent.getActionMasked() == 0) {
            this.doubleTapFocalPoint = GesturesPluginImplKt.toScreenCoordinate(motionEvent);
            GestureState gestureState = this.gestureState;
            if (gestureState == null) {
                Intrinsics.B("gestureState");
                gestureState = null;
            }
            gestureState.saveAndDisable(GestureState.Type.DoubleTap);
            this.doubleTapRegistered = true;
        }
        if (motionEvent.getActionMasked() == 1) {
            double dAbs = Math.abs(((double) motionEvent.getX()) - this.doubleTapFocalPoint.getX());
            double dAbs2 = Math.abs(((double) motionEvent.getY()) - this.doubleTapFocalPoint.getY());
            double d7 = doubleTapMovementThreshold;
            if (dAbs > d7 || dAbs2 > d7 || !getInternalSettings().getDoubleTapToZoomInEnabled()) {
                return false;
            }
            ScreenCoordinate focalPoint = getInternalSettings().getFocalPoint();
            if (focalPoint != null) {
                this.doubleTapFocalPoint = focalPoint;
            }
            animateZoomIn(this.doubleTapFocalPoint, false);
            return true;
        }
        return false;
    }

    public final boolean handleFlingEvent$plugin_gestures_publicRelease(@NotNull MotionEvent e7, float velocityX, float velocityY) {
        double dExp;
        Intrinsics.j(e7, "e2");
        if (!getInternalSettings().getScrollEnabled() || isPointAboveHorizon$plugin_gestures_publicRelease(GesturesPluginImplKt.toScreenCoordinate(e7))) {
            return false;
        }
        notifyOnFlingListeners();
        if (!getInternalSettings().getScrollDecelerationEnabled()) {
            return false;
        }
        float f7 = this.pixelRatio;
        double dHypot = Math.hypot(velocityX / f7, velocityY / f7);
        if (dHypot < 1000.0d) {
            return false;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        MapCameraManagerDelegate mapCameraManagerDelegate2 = null;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        double pitch = mapCameraManagerDelegate.getCameraState().getPitch();
        if (pitch < 60.0d) {
            dExp = pitch / 10.0d;
        } else if (60.0d > pitch || pitch > 85.0d) {
            dExp = 0.0d;
        } else {
            double dLog = Math.log(6.0d);
            dExp = Math.exp((((Math.log(300.0d) - dLog) * (pitch - 60.0d)) / 25.0d) + dLog);
        }
        double d7 = (dExp / ((double) f7)) + 10.0d;
        double d8 = GesturesUtils.isScrollHorizontallyLimited(getInternalSettings()) ? 0.0d : ((double) velocityX) / d7;
        double d9 = GesturesUtils.isScrollVerticallyLimited(getInternalSettings()) ? 0.0d : ((double) velocityY) / d7;
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.cancelAllAnimators(CollectionsKt___CollectionsKt.S0(this.protectedCameraAnimatorOwners));
        long j7 = (long) (dHypot / d7);
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(this.centerScreen.getX(), this.centerScreen.getY() * 2.0d);
        CameraAnimationsPlugin cameraAnimationsPlugin2 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin2 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin2 = null;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate3 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate3 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
        } else {
            mapCameraManagerDelegate2 = mapCameraManagerDelegate3;
        }
        CameraOptions dragCameraOptions = mapCameraManagerDelegate2.getDragCameraOptions(screenCoordinate, new ScreenCoordinate(screenCoordinate.getX() + d8, screenCoordinate.getY() + d9));
        MapAnimationOptions.Companion companion = MapAnimationOptions.INSTANCE;
        MapAnimationOptions.Builder builder = new MapAnimationOptions.Builder();
        builder.owner(MapAnimationOwnerRegistry.GESTURES);
        builder.duration(j7);
        builder.interpolator(this.gesturesInterpolator);
        builder.animatorListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleFlingEvent$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.j(animation, "animation");
                super.onAnimationEnd(animation);
                AnimationThreadController animationThreadController = AnimationThreadController.INSTANCE;
                final GesturesPluginImpl gesturesPluginImpl = this.this$0;
                animationThreadController.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleFlingEvent$1$1$onAnimationEnd$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1911invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1911invoke() {
                        MapCameraManagerDelegate mapCameraManagerDelegate4 = gesturesPluginImpl.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate4 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                            mapCameraManagerDelegate4 = null;
                        }
                        mapCameraManagerDelegate4.dragEnd();
                    }
                });
            }
        });
        Unit unit = Unit.f48771a;
        cameraAnimationsPlugin2.easeTo(dragCameraOptions, builder.build());
        return true;
    }

    public final void handleLongPressEvent$plugin_gestures_publicRelease(@NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        if (this.onMapLongClickListeners.isEmpty()) {
            return;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        Point pointCoordinateForPixel = mapCameraManagerDelegate.coordinateForPixel(screenCoordinate);
        Iterator<OnMapLongClickListener> it = this.onMapLongClickListeners.iterator();
        Intrinsics.i(it, "onMapLongClickListeners.iterator()");
        processNextLongClickListener(pointCoordinateForPixel, it);
    }

    public final boolean handleMove$plugin_gestures_publicRelease(@NotNull MoveGestureDetector detector, float distanceX, float distanceY) {
        Intrinsics.j(detector, "detector");
        if ((distanceX == 0.0f && distanceY == 0.0f) || notifyOnMoveListeners(detector)) {
            return true;
        }
        if (detector.getPointersCount() > 2) {
            return false;
        }
        if (!getInternalSettings().getPinchScrollEnabled() && detector.getPointersCount() > 1) {
            return false;
        }
        PointF focalPoint = detector.getFocalPoint();
        float f7 = focalPoint.x;
        double d7 = f7;
        double d8 = focalPoint.y;
        if (!Float.isInfinite(f7) && !Float.isNaN(f7)) {
            float f8 = focalPoint.y;
            if (!Float.isInfinite(f8) && !Float.isNaN(f8)) {
                if (Float.isInfinite(distanceX) || Float.isNaN(distanceX) || Float.isInfinite(distanceY) || Float.isNaN(distanceY)) {
                    MapboxLogger.logE(TAG, "Invalid distanceX=" + distanceX + " or distanceY=" + distanceY + " to perform map panning!");
                    return false;
                }
                if (!this.dragInProgress) {
                    if (isPointAboveHorizon$plugin_gestures_publicRelease(new ScreenCoordinate(d7, d8))) {
                        return false;
                    }
                    this.dragInProgress = true;
                    MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
                    if (mapCameraManagerDelegate == null) {
                        Intrinsics.B("mapCameraManagerDelegate");
                        mapCameraManagerDelegate = null;
                    }
                    mapCameraManagerDelegate.dragStart(new ScreenCoordinate(d7, d8));
                }
                if (this.immediateEaseInProcess) {
                    this.deferredMoveDistanceX += distanceX;
                    this.deferredMoveDistanceY += distanceY;
                    return true;
                }
                double d9 = GesturesUtils.isScrollHorizontallyLimited(getInternalSettings()) ? 0.0d : ((double) distanceX) + ((double) this.deferredMoveDistanceX);
                double d10 = GesturesUtils.isScrollVerticallyLimited(getInternalSettings()) ? 0.0d : ((double) distanceY) + ((double) this.deferredMoveDistanceY);
                this.deferredMoveDistanceX = 0.0f;
                this.deferredMoveDistanceY = 0.0f;
                double d11 = d7 - d9;
                double d12 = d8 - d10;
                MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
                if (mapCameraManagerDelegate2 == null) {
                    Intrinsics.B("mapCameraManagerDelegate");
                    mapCameraManagerDelegate2 = null;
                }
                easeToImmediately$default(this, mapCameraManagerDelegate2.getDragCameraOptions(new ScreenCoordinate(d7, d8), new ScreenCoordinate(d11, d12)), null, 2, null);
                return true;
            }
        }
        MapboxLogger.logE(TAG, "Invalid focal point=" + focalPoint + " to perform map panning!");
        return false;
    }

    public final void handleMoveEnd$plugin_gestures_publicRelease(@NotNull MoveGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        this.dragInProgress = false;
        notifyOnMoveEndListeners(detector);
    }

    public final boolean handleMoveStartEvent$plugin_gestures_publicRelease(@NotNull MoveGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        if (!getInternalSettings().getScrollEnabled()) {
            return false;
        }
        this.deferredMoveDistanceX = 0.0f;
        this.deferredMoveDistanceY = 0.0f;
        cancelTransitionsIfRequired();
        notifyOnMoveBeginListeners(detector);
        return true;
    }

    public final boolean handleRotate$plugin_gestures_publicRelease(@NotNull final RotateGestureDetector detector, float rotationDegreesSinceLast) {
        CameraAnimationsPlugin cameraAnimationsPlugin;
        Intrinsics.j(detector, "detector");
        if (!getInternalSettings().getSimultaneousRotateAndPinchToZoomEnabled() && this.immediateEaseInProcess) {
            this.deferredRotate += (double) rotationDegreesSinceLast;
            return true;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        CameraAnimationsPlugin cameraAnimationsPlugin2 = null;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        double bearing = mapCameraManagerDelegate.getCameraState().getBearing();
        CameraAnimationsPlugin cameraAnimationsPlugin3 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin3 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin3 = null;
        }
        this.rotateCachedAnchor = cameraAnimationsPlugin3.getAnchor();
        double d7 = bearing + ((double) rotationDegreesSinceLast) + this.deferredRotate;
        this.deferredRotate = 0.0d;
        ScreenCoordinate rotateFocalPoint = getRotateFocalPoint(detector);
        if (getInternalSettings().getSimultaneousRotateAndPinchToZoomEnabled()) {
            CameraAnimationsPlugin cameraAnimationsPlugin4 = this.cameraAnimationsPlugin;
            if (cameraAnimationsPlugin4 == null) {
                Intrinsics.B("cameraAnimationsPlugin");
                cameraAnimationsPlugin = null;
            } else {
                cameraAnimationsPlugin = cameraAnimationsPlugin4;
            }
            CameraAnimatorOptions.Companion companion = CameraAnimatorOptions.INSTANCE;
            ValueAnimator valueAnimatorCreateBearingAnimator$default = CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(cameraAnimationsPlugin, companion.cameraAnimatorOptions(new Double[]{Double.valueOf(d7)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$bearingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                }
            }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$bearingAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createBearingAnimator) {
                    Intrinsics.j(createBearingAnimator, "$this$createBearingAnimator");
                    createBearingAnimator.setDuration(0L);
                }
            }, 2, null);
            CameraAnimationsPlugin cameraAnimationsPlugin5 = this.cameraAnimationsPlugin;
            if (cameraAnimationsPlugin5 == null) {
                Intrinsics.B("cameraAnimationsPlugin");
                cameraAnimationsPlugin5 = null;
            }
            ValueAnimator valueAnimatorCreateAnchorAnimator = cameraAnimationsPlugin5.createAnchorAnimator(companion.cameraAnimatorOptions(new ScreenCoordinate[]{rotateFocalPoint}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$anchorAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$anchorAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createAnchorAnimator) {
                    Intrinsics.j(createAnchorAnimator, "$this$createAnchorAnimator");
                    createAnchorAnimator.setDuration(0L);
                }
            });
            CameraAnimationsPlugin cameraAnimationsPlugin6 = this.cameraAnimationsPlugin;
            if (cameraAnimationsPlugin6 == null) {
                Intrinsics.B("cameraAnimationsPlugin");
            } else {
                cameraAnimationsPlugin2 = cameraAnimationsPlugin6;
            }
            valueAnimatorCreateBearingAnimator$default.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$lambda-10$$inlined$addListener$default$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animator) {
                    Intrinsics.j(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animator) {
                    Intrinsics.j(animator, "animator");
                    this.this$0.onRotateAnimationEnd(detector);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animator) {
                    Intrinsics.j(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animator) {
                    Intrinsics.j(animator, "animator");
                }
            });
            Unit unit = Unit.f48771a;
            cameraAnimationsPlugin2.playAnimatorsTogether(valueAnimatorCreateAnchorAnimator, valueAnimatorCreateBearingAnimator$default);
        } else {
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(rotateFocalPoint).bearing(Double.valueOf(d7)).build();
            Intrinsics.i(cameraOptionsBuild, "Builder()\n          .anc…aring)\n          .build()");
            easeToImmediately(cameraOptionsBuild, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleRotate$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1912invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1912invoke() {
                    this.this$0.onRotateAnimationEnd(detector);
                }
            });
        }
        return true;
    }

    public final boolean handleRotateBegin$plugin_gestures_publicRelease(@NotNull RotateGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        if (!getInternalSettings().getRotateEnabled()) {
            return false;
        }
        this.deferredRotate = 0.0d;
        float fAbs = Math.abs(detector.getDeltaSinceLast());
        double eventTime = detector.getCurrentEvent().getEventTime();
        double eventTime2 = detector.getPreviousEvent().getEventTime();
        if (eventTime == eventTime2) {
            return false;
        }
        double d7 = ((double) fAbs) / (eventTime - eventTime2);
        float fAbs2 = Math.abs(detector.getDeltaSinceStart());
        if (d7 < 0.04d || ((d7 > 0.07d && fAbs2 < 5.0f) || ((d7 > 0.15d && fAbs2 < 7.0f) || (d7 > 0.5d && fAbs2 < 15.0f)))) {
            return false;
        }
        if (getInternalSettings().getIncreasePinchToZoomThresholdWhenRotating()) {
            AndroidGesturesManager androidGesturesManager = this.gesturesManager;
            AndroidGesturesManager androidGesturesManager2 = null;
            if (androidGesturesManager == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager = null;
            }
            androidGesturesManager.getStandardScaleGestureDetector().setSpanSinceStartThreshold(this.minimumScaleSpanWhenRotating);
            AndroidGesturesManager androidGesturesManager3 = this.gesturesManager;
            if (androidGesturesManager3 == null) {
                Intrinsics.B("gesturesManager");
            } else {
                androidGesturesManager2 = androidGesturesManager3;
            }
            androidGesturesManager2.getStandardScaleGestureDetector().interrupt();
        }
        cancelTransitionsIfRequired();
        notifyOnRotateBeginListeners(detector);
        return true;
    }

    public final void handleRotateEnd$plugin_gestures_publicRelease(@NotNull RotateGestureDetector detector, float velocityX, float velocityY, float angularVelocityEvent) {
        Intrinsics.j(detector, "detector");
        AndroidGesturesManager androidGesturesManager = null;
        if (getInternalSettings().getIncreasePinchToZoomThresholdWhenRotating()) {
            AndroidGesturesManager androidGesturesManager2 = this.gesturesManager;
            if (androidGesturesManager2 == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager2 = null;
            }
            androidGesturesManager2.getStandardScaleGestureDetector().setSpanSinceStartThreshold(this.defaultSpanSinceStartThreshold);
        }
        notifyOnRotateEndListeners(detector);
        float fClamp = clamp(angularVelocityEvent * this.angularVelocityMultiplier, -30.0f, 30.0f);
        double dAbs = Math.abs(detector.getDeltaSinceLast()) / (Math.abs(velocityX) + Math.abs(velocityY));
        if (!getInternalSettings().getRotateDecelerationEnabled() || Math.abs(fClamp) < this.minimumAngularVelocity) {
            return;
        }
        AndroidGesturesManager androidGesturesManager3 = this.gesturesManager;
        if (androidGesturesManager3 == null) {
            Intrinsics.B("gesturesManager");
        } else {
            androidGesturesManager = androidGesturesManager3;
        }
        if (!androidGesturesManager.getStandardScaleGestureDetector().isInProgress() || dAbs >= this.rotateVelocityRatioThreshold) {
            ValueAnimator[] valueAnimatorArrCreateRotateAnimators = createRotateAnimators(fClamp, (long) ((Math.log(((double) Math.abs(fClamp)) + (((double) 1) / Math.pow(2.718281828459045d, 2.0d))) + ((double) 2)) * 150.0d), getRotateFocalPoint(detector));
            this.rotateAnimators = valueAnimatorArrCreateRotateAnimators;
            scheduleAnimators(valueAnimatorArrCreateRotateAnimators);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean handleScale$plugin_gestures_publicRelease(@NotNull final StandardScaleGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        if (!getInternalSettings().getSimultaneousRotateAndPinchToZoomEnabled() && this.immediateEaseInProcess) {
            this.deferredZoomBy += calculateZoomBy$plugin_gestures_publicRelease(detector);
            return true;
        }
        ScreenCoordinate scaleFocalPoint = getScaleFocalPoint(detector);
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        CameraAnimationsPlugin cameraAnimationsPlugin2 = null;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        this.scaleCachedAnchor = cameraAnimationsPlugin.getAnchor();
        if (this.quickZoom) {
            double dAbs = Math.abs(((double) detector.getCurrentEvent().getY()) - this.doubleTapFocalPoint.getY());
            Object[] objArr = ((double) detector.getCurrentEvent().getY()) < this.doubleTapFocalPoint.getY();
            double dNormalize = normalize(0.0d, dAbs, 0.0d, this.screenHeight, 4.0d);
            double d7 = this.startZoom;
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf((objArr != false ? d7 - dNormalize : d7 + dNormalize) * ((double) getInternalSettings().getZoomAnimationAmount()))).anchor(scaleFocalPoint).build();
            Intrinsics.i(cameraOptionsBuild, "Builder()\n          .zoo…Point)\n          .build()");
            easeToImmediately(cameraOptionsBuild, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1913invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1913invoke() {
                    this.this$0.onScaleAnimationEnd(detector);
                }
            });
        } else {
            double dCalculateZoomBy$plugin_gestures_publicRelease = calculateZoomBy$plugin_gestures_publicRelease(detector);
            if (getInternalSettings().getSimultaneousRotateAndPinchToZoomEnabled()) {
                CameraAnimationsPlugin cameraAnimationsPlugin3 = this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin3 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                    cameraAnimationsPlugin3 = null;
                }
                CameraAnimatorOptions.Companion companion = CameraAnimatorOptions.INSTANCE;
                Double[] dArr = new Double[1];
                MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
                if (mapCameraManagerDelegate2 == null) {
                    Intrinsics.B("mapCameraManagerDelegate");
                    mapCameraManagerDelegate2 = null;
                }
                dArr[0] = Double.valueOf(mapCameraManagerDelegate2.getCameraState().getZoom() + dCalculateZoomBy$plugin_gestures_publicRelease);
                ValueAnimator valueAnimatorCreateZoomAnimator = cameraAnimationsPlugin3.createZoomAnimator(companion.cameraAnimatorOptions(dArr, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$zoomAnimator$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((CameraAnimatorOptions.Builder<Double>) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                        Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                        MapCameraManagerDelegate mapCameraManagerDelegate3 = this.this$0.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate3 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                            mapCameraManagerDelegate3 = null;
                        }
                        cameraAnimatorOptions.startValue(Double.valueOf(mapCameraManagerDelegate3.getCameraState().getZoom()));
                        cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                    }
                }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$zoomAnimator$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ValueAnimator) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull ValueAnimator createZoomAnimator) {
                        Intrinsics.j(createZoomAnimator, "$this$createZoomAnimator");
                        createZoomAnimator.setDuration(0L);
                    }
                });
                CameraAnimationsPlugin cameraAnimationsPlugin4 = this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin4 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                    cameraAnimationsPlugin4 = null;
                }
                ValueAnimator valueAnimatorCreateAnchorAnimator = cameraAnimationsPlugin4.createAnchorAnimator(companion.cameraAnimatorOptions(new ScreenCoordinate[]{scaleFocalPoint}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$anchorAnimator$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                        Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                        cameraAnimatorOptions.owner(MapAnimationOwnerRegistry.GESTURES);
                    }
                }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$anchorAnimator$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ValueAnimator) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull ValueAnimator createAnchorAnimator) {
                        Intrinsics.j(createAnchorAnimator, "$this$createAnchorAnimator");
                        createAnchorAnimator.setDuration(0L);
                    }
                });
                CameraAnimationsPlugin cameraAnimationsPlugin5 = this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin5 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                } else {
                    cameraAnimationsPlugin2 = cameraAnimationsPlugin5;
                }
                valueAnimatorCreateZoomAnimator.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$lambda-7$$inlined$addListener$default$1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NotNull Animator animator) {
                        Intrinsics.j(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NotNull Animator animator) {
                        Intrinsics.j(animator, "animator");
                        this.this$0.onScaleAnimationEnd(detector);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NotNull Animator animator) {
                        Intrinsics.j(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NotNull Animator animator) {
                        Intrinsics.j(animator, "animator");
                    }
                });
                Unit unit = Unit.f48771a;
                cameraAnimationsPlugin2.playAnimatorsTogether(valueAnimatorCreateAnchorAnimator, valueAnimatorCreateZoomAnimator);
            } else {
                CameraOptions.Builder builder = new CameraOptions.Builder();
                MapCameraManagerDelegate mapCameraManagerDelegate3 = this.mapCameraManagerDelegate;
                if (mapCameraManagerDelegate3 == null) {
                    Intrinsics.B("mapCameraManagerDelegate");
                } else {
                    mapCameraManagerDelegate = mapCameraManagerDelegate3;
                }
                CameraOptions cameraOptionsBuild2 = builder.zoom(Double.valueOf(mapCameraManagerDelegate.getCameraState().getZoom() + dCalculateZoomBy$plugin_gestures_publicRelease + this.deferredZoomBy)).anchor(scaleFocalPoint).build();
                Intrinsics.i(cameraOptionsBuild2, "Builder()\n            .z…int)\n            .build()");
                easeToImmediately(cameraOptionsBuild2, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleScale$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1914invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1914invoke() {
                        this.this$0.onScaleAnimationEnd(detector);
                    }
                });
                this.deferredZoomBy = 0.0d;
            }
        }
        return true;
    }

    public final boolean handleScaleBegin$plugin_gestures_publicRelease(@NotNull StandardScaleGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        boolean z6 = detector.getPointersCount() == 1;
        this.quickZoom = z6;
        this.deferredZoomBy = 0.0d;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        if (z6) {
            if (!getInternalSettings().getQuickZoomEnabled()) {
                return false;
            }
            GestureState gestureState = this.gestureState;
            if (gestureState == null) {
                Intrinsics.B("gestureState");
                gestureState = null;
            }
            gestureState.saveAndDisable(GestureState.Type.ScaleQuickZoom);
        } else {
            if (!getInternalSettings().getPinchToZoomEnabled() || detector.getPreviousSpan() <= 0.0f) {
                return false;
            }
            float currentSpan = detector.getCurrentSpan();
            float previousSpan = detector.getPreviousSpan();
            double eventTime = detector.getCurrentEvent().getEventTime();
            double eventTime2 = detector.getPreviousEvent().getEventTime();
            if (eventTime == eventTime2) {
                return false;
            }
            double dAbs = ((double) Math.abs(currentSpan - previousSpan)) / (eventTime - eventTime2);
            if (dAbs < this.minimumGestureSpeed) {
                return false;
            }
            AndroidGesturesManager androidGesturesManager = this.gesturesManager;
            if (androidGesturesManager == null) {
                Intrinsics.B("gesturesManager");
                androidGesturesManager = null;
            }
            if (!androidGesturesManager.getRotateGestureDetector().isInProgress()) {
                AndroidGesturesManager androidGesturesManager2 = this.gesturesManager;
                if (androidGesturesManager2 == null) {
                    Intrinsics.B("gesturesManager");
                    androidGesturesManager2 = null;
                }
                if (Math.abs(androidGesturesManager2.getRotateGestureDetector().getDeltaSinceLast()) > 0.4d && dAbs < this.minimumAngledGestureSpeed) {
                    return false;
                }
                GestureState gestureState2 = this.gestureState;
                if (gestureState2 == null) {
                    Intrinsics.B("gestureState");
                    gestureState2 = null;
                }
                gestureState2.saveAndDisable(GestureState.Type.Scale);
            }
        }
        this.screenHeight = Resources.getSystem().getDisplayMetrics().heightPixels;
        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate2 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
        } else {
            mapCameraManagerDelegate = mapCameraManagerDelegate2;
        }
        this.startZoom = mapCameraManagerDelegate.getCameraState().getZoom();
        cancelTransitionsIfRequired();
        notifyOnScaleBeginListeners(detector);
        this.spanSinceLast = Math.abs(detector.getCurrentSpan() - detector.getPreviousSpan());
        return true;
    }

    public final void handleScaleEnd$plugin_gestures_publicRelease(@NotNull StandardScaleGestureDetector detector, float velocityX, float velocityY) {
        Intrinsics.j(detector, "detector");
        GestureState gestureState = this.gestureState;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        if (gestureState == null) {
            Intrinsics.B("gestureState");
            gestureState = null;
        }
        gestureState.restore(this.quickZoom ? GestureState.Type.ScaleQuickZoom : GestureState.Type.Scale);
        notifyOnScaleEndListeners(detector);
        float fAbs = Math.abs(velocityX) + Math.abs(velocityY);
        if (!getInternalSettings().getPinchToZoomDecelerationEnabled() || fAbs < this.minimumVelocity || this.spanSinceLast / fAbs < this.scaleVelocityRatioThreshold) {
            return;
        }
        double dCalculateScale = calculateScale(fAbs, detector.isScalingOut());
        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate2 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
        } else {
            mapCameraManagerDelegate = mapCameraManagerDelegate2;
        }
        ValueAnimator[] valueAnimatorArrCreateScaleAnimators = createScaleAnimators(mapCameraManagerDelegate.getCameraState().getZoom(), dCalculateScale, getScaleFocalPoint(detector), (long) ((Math.log(Math.abs(dCalculateScale) + (((double) 1) / Math.pow(2.718281828459045d, 2.0d))) + ((double) 2)) * 150.0d));
        this.scaleAnimators = valueAnimatorArrCreateScaleAnimators;
        scheduleAnimators(valueAnimatorArrCreateScaleAnimators);
    }

    public final boolean handleShove$plugin_gestures_publicRelease(@NotNull final ShoveGestureDetector detector, float deltaPixelsSinceLast) {
        Intrinsics.j(detector, "detector");
        if (this.immediateEaseInProcess) {
            this.deferredShove += (double) deltaPixelsSinceLast;
            return true;
        }
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        double pitch = mapCameraManagerDelegate.getCameraState().getPitch() - (((double) 0.1f) * (((double) deltaPixelsSinceLast) + this.deferredShove));
        this.deferredShove = 0.0d;
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(this.centerScreen).pitch(Double.valueOf(clamp(pitch, 0.0d, 85.0d))).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().anchor(centerS…een).pitch(pitch).build()");
        easeToImmediately(cameraOptionsBuild, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl$handleShove$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1915invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1915invoke() {
                this.this$0.notifyOnShoveListeners(detector);
            }
        });
        return true;
    }

    public final boolean handleShoveBegin$plugin_gestures_publicRelease(@NotNull ShoveGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        if (!getInternalSettings().getPitchEnabled()) {
            return false;
        }
        this.deferredShove = 0.0d;
        cancelTransitionsIfRequired();
        GestureState gestureState = this.gestureState;
        if (gestureState == null) {
            Intrinsics.B("gestureState");
            gestureState = null;
        }
        gestureState.saveAndDisable(GestureState.Type.Shove);
        notifyOnShoveBeginListeners(detector);
        return true;
    }

    public final void handleShoveEnd$plugin_gestures_publicRelease(@NotNull ShoveGestureDetector detector) {
        Intrinsics.j(detector, "detector");
        GestureState gestureState = this.gestureState;
        if (gestureState == null) {
            Intrinsics.B("gestureState");
            gestureState = null;
        }
        gestureState.restore(GestureState.Type.Shove);
        notifyOnShoveEndListeners(detector);
    }

    public final boolean handleSingleTapUpEvent$plugin_gestures_publicRelease() {
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.cancelAllAnimators(CollectionsKt___CollectionsKt.S0(this.protectedCameraAnimatorOwners));
        return true;
    }

    public final void handleZoomAnimation$plugin_gestures_publicRelease(boolean zoomIn, @NotNull ScreenCoordinate zoomFocalPoint, boolean runImmediately) {
        Intrinsics.j(zoomFocalPoint, "zoomFocalPoint");
        unregisterScheduledAnimators(this.scaleAnimators);
        AndroidGesturesManager androidGesturesManager = this.gesturesManager;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        if (androidGesturesManager == null) {
            Intrinsics.B("gesturesManager");
            androidGesturesManager = null;
        }
        StandardScaleGestureDetector standardScaleGestureDetector = androidGesturesManager.getStandardScaleGestureDetector();
        Intrinsics.i(standardScaleGestureDetector, "gesturesManager.standardScaleGestureDetector");
        notifyOnScaleBeginListeners(standardScaleGestureDetector);
        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate2 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
        } else {
            mapCameraManagerDelegate = mapCameraManagerDelegate2;
        }
        ValueAnimator[] valueAnimatorArrCreateScaleAnimators = createScaleAnimators(mapCameraManagerDelegate.getCameraState().getZoom(), zoomIn ? 1 : -1, zoomFocalPoint, 300L);
        this.scaleAnimators = valueAnimatorArrCreateScaleAnimators;
        if (!runImmediately) {
            scheduleAnimators(valueAnimatorArrCreateScaleAnimators);
            return;
        }
        for (ValueAnimator valueAnimator : valueAnimatorArrCreateScaleAnimators) {
            valueAnimator.start();
        }
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        AndroidGesturesManager androidGesturesManager = this.gesturesManager;
        if (androidGesturesManager == null) {
            Intrinsics.B("gesturesManager");
            androidGesturesManager = null;
        }
        initializeGesturesManager(androidGesturesManager, true);
        initializeGestureListeners(this.context, true);
    }

    @VisibleForTesting(otherwise = 2)
    public final boolean isPointAboveHorizon$plugin_gestures_publicRelease(@NotNull ScreenCoordinate pixel) {
        String upperCase;
        Intrinsics.j(pixel, "pixel");
        StyleInterface styleInterface = this.style;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        StylePropertyValue styleProjectionProperty = styleInterface == null ? null : styleInterface.getStyleProjectionProperty("name");
        if (styleProjectionProperty == null) {
            return false;
        }
        if (styleProjectionProperty.getKind() == StylePropertyValueKind.UNDEFINED) {
            upperCase = "MERCATOR";
        } else {
            Object contents = styleProjectionProperty.getValue().getContents();
            if (contents == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            upperCase = ((String) contents).toUpperCase(Locale.ROOT);
            Intrinsics.i(upperCase, "(this as java.lang.Strin….toUpperCase(Locale.ROOT)");
        }
        if (!Intrinsics.e(upperCase, "MERCATOR")) {
            return false;
        }
        MapTransformDelegate mapTransformDelegate = this.mapTransformDelegate;
        if (mapTransformDelegate == null) {
            Intrinsics.B("mapTransformDelegate");
            mapTransformDelegate = null;
        }
        double height = ((double) mapTransformDelegate.getSize().getHeight()) * 0.04d;
        double dMin = Math.min(10.0d, height / ((double) 2));
        double x6 = pixel.getX();
        double d7 = 0.0d;
        if (Double.isNaN(x6)) {
            MapboxLogger.logE(TAG, "isPointAboveHorizon: screen coordinate x is NaN.");
            x6 = 0.0d;
        }
        double y6 = pixel.getY();
        if (Double.isNaN(y6)) {
            MapboxLogger.logE(TAG, "isPointAboveHorizon: screen coordinate y is NaN.");
        } else {
            d7 = y6;
        }
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(x6, d7 - height);
        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate2 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate2 = null;
        }
        Point pointCoordinateForPixel = mapCameraManagerDelegate2.coordinateForPixel(screenCoordinate);
        MapCameraManagerDelegate mapCameraManagerDelegate3 = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate3 == null) {
            Intrinsics.B("mapCameraManagerDelegate");
        } else {
            mapCameraManagerDelegate = mapCameraManagerDelegate3;
        }
        return mapCameraManagerDelegate.pixelForCoordinate(pointCoordinateForPixel).getY() >= screenCoordinate.getY() + dMin;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) throws InvalidPluginConfigurationException {
        Intrinsics.j(delegateProvider, "delegateProvider");
        delegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.onDelegateProvider.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface it) {
                Intrinsics.j(it, "it");
                GesturesPluginImpl.this.style = it;
            }
        });
        this.mapTransformDelegate = delegateProvider.getMapTransformDelegate();
        this.mapCameraManagerDelegate = delegateProvider.getMapCameraManagerDelegate();
        this.mapProjectionDelegate = delegateProvider.getMapProjectionDelegate();
        this.mapPluginProviderDelegate = delegateProvider.getMapPluginProviderDelegate();
        CameraAnimationsPlugin cameraAnimationsPlugin = (CameraAnimationsPlugin) delegateProvider.getMapPluginProviderDelegate().getPlugin(Plugin.MAPBOX_CAMERA_PLUGIN_ID);
        if (cameraAnimationsPlugin == null) {
            throw new InvalidPluginConfigurationException("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
        }
        this.cameraAnimationsPlugin = cameraAnimationsPlugin;
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public boolean onGenericMotionEvent(@NotNull MotionEvent event) {
        Intrinsics.j(event, "event");
        if ((event.getSource() & 2) != 2 || event.getActionMasked() != 8 || !getInternalSettings().getPinchToZoomEnabled()) {
            return false;
        }
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        CameraAnimationsPlugin cameraAnimationsPlugin2 = null;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.cancelAllAnimators(CollectionsKt___CollectionsKt.S0(this.protectedCameraAnimatorOwners));
        float axisValue = event.getAxisValue(9);
        MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
        if (mapCameraManagerDelegate == null) {
            Intrinsics.B("mapCameraManagerDelegate");
            mapCameraManagerDelegate = null;
        }
        double zoom = mapCameraManagerDelegate.getCameraState().getZoom();
        CameraAnimationsPlugin cameraAnimationsPlugin3 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin3 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin3 = null;
        }
        final ScreenCoordinate anchor = cameraAnimationsPlugin3.getAnchor();
        ScreenCoordinate screenCoordinate = GesturesPluginImplKt.toScreenCoordinate(event);
        CameraAnimationsPlugin cameraAnimationsPlugin4 = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin4 == null) {
            Intrinsics.B("cameraAnimationsPlugin");
        } else {
            cameraAnimationsPlugin2 = cameraAnimationsPlugin4;
        }
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(screenCoordinate).zoom(Double.valueOf(cameraAnimationsPlugin2.calculateScaleBy(axisValue, zoom))).build();
        Intrinsics.i(cameraOptionsBuild, "Builder().anchor(anchor).zoom(zoom).build()");
        easeToImmediately(cameraOptionsBuild, new Function0<Unit>() { // from class: com.mapbox.maps.plugin.gestures.GesturesPluginImpl.onGenericMotionEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1916invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1916invoke() {
                CameraAnimationsPlugin cameraAnimationsPlugin5 = GesturesPluginImpl.this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin5 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                    cameraAnimationsPlugin5 = null;
                }
                cameraAnimationsPlugin5.setAnchor(anchor);
            }
        });
        return true;
    }

    @Override // com.mapbox.maps.plugin.MapSizePlugin
    public void onSizeChanged(int width, int height) {
        this.centerScreen = new ScreenCoordinate(width / 2, height / 2);
    }

    @Override // com.mapbox.maps.plugin.MapStyleObserverPlugin
    public void onStyleChanged(@NotNull StyleInterface styleDelegate) {
        Intrinsics.j(styleDelegate, "styleDelegate");
        this.style = styleDelegate;
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getButtonState() != 0 && motionEvent.getButtonState() != 1) {
            return false;
        }
        CameraAnimationsPlugin cameraAnimationsPlugin = null;
        MapCameraManagerDelegate mapCameraManagerDelegate = null;
        if (motionEvent.getActionMasked() == 0) {
            unregisterScheduledAnimators();
            MapTransformDelegate mapTransformDelegate = this.mapTransformDelegate;
            if (mapTransformDelegate == null) {
                Intrinsics.B("mapTransformDelegate");
                mapTransformDelegate = null;
            }
            mapTransformDelegate.setGestureInProgress(true);
        }
        AndroidGesturesManager androidGesturesManager = this.gesturesManager;
        if (androidGesturesManager == null) {
            Intrinsics.B("gesturesManager");
            androidGesturesManager = null;
        }
        boolean zOnTouchEvent = androidGesturesManager.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            doubleTapFinished();
            Handler handler = this.mainHandler;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.mapbox.maps.plugin.gestures.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        GesturesPluginImpl.m1909onTouchEvent$lambda1(this.f45116b);
                    }
                }, 50L);
            }
            if (!this.scheduledAnimators.isEmpty()) {
                this.animationsTimeoutHandler.removeCallbacksAndMessages(null);
                CameraAnimationsPlugin cameraAnimationsPlugin2 = this.cameraAnimationsPlugin;
                if (cameraAnimationsPlugin2 == null) {
                    Intrinsics.B("cameraAnimationsPlugin");
                } else {
                    cameraAnimationsPlugin = cameraAnimationsPlugin2;
                }
                Object[] array = this.scheduledAnimators.toArray(new ValueAnimator[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) array;
                cameraAnimationsPlugin.registerAnimators((ValueAnimator[]) Arrays.copyOf(valueAnimatorArr, valueAnimatorArr.length));
                Iterator<ValueAnimator> it = this.scheduledAnimators.iterator();
                while (it.hasNext()) {
                    it.next().start();
                }
                this.scheduledAnimators.clear();
            }
        } else if (actionMasked == 3) {
            this.scheduledAnimators.clear();
            MapTransformDelegate mapTransformDelegate2 = this.mapTransformDelegate;
            if (mapTransformDelegate2 == null) {
                Intrinsics.B("mapTransformDelegate");
                mapTransformDelegate2 = null;
            }
            mapTransformDelegate2.setGestureInProgress(false);
            MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
            if (mapCameraManagerDelegate2 == null) {
                Intrinsics.B("mapCameraManagerDelegate");
            } else {
                mapCameraManagerDelegate = mapCameraManagerDelegate2;
            }
            mapCameraManagerDelegate.dragEnd();
            doubleTapFinished();
        } else if (actionMasked == 5) {
            doubleTapFinished();
        }
        return zOnTouchEvent;
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnFlingListener(@NotNull OnFlingListener onFlingListener) {
        Intrinsics.j(onFlingListener, "onFlingListener");
        this.onFlingListeners.remove(onFlingListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnMapClickListener(@NotNull OnMapClickListener onMapClickListener) {
        Intrinsics.j(onMapClickListener, "onMapClickListener");
        this.onMapClickListeners.remove(onMapClickListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnMapLongClickListener(@NotNull OnMapLongClickListener onMapLongClickListener) {
        Intrinsics.j(onMapLongClickListener, "onMapLongClickListener");
        this.onMapLongClickListeners.remove(onMapLongClickListener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnMoveListener(@NotNull OnMoveListener listener) {
        Intrinsics.j(listener, "listener");
        this.onMoveListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnRotateListener(@NotNull OnRotateListener listener) {
        Intrinsics.j(listener, "listener");
        this.onRotateListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnScaleListener(@NotNull OnScaleListener listener) {
        Intrinsics.j(listener, "listener");
        this.onScaleListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeOnShoveListener(@NotNull OnShoveListener listener) {
        Intrinsics.j(listener, "listener");
        this.onShoveListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void removeProtectedAnimationOwner(@NotNull String owner) {
        Intrinsics.j(owner, "owner");
        this.protectedCameraAnimatorOwners.remove(owner);
    }

    public final void setCenterScreen$plugin_gestures_publicRelease(@NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(screenCoordinate, "<set-?>");
        this.centerScreen = screenCoordinate;
    }

    public final void setDoubleTapRegistered$plugin_gestures_publicRelease(boolean z6) {
        this.doubleTapRegistered = z6;
    }

    @Override // com.mapbox.maps.plugin.gestures.GesturesPlugin
    public void setGesturesManager(@NotNull AndroidGesturesManager internalGesturesManager, boolean attachDefaultListeners, boolean setDefaultMutuallyExclusives) {
        Intrinsics.j(internalGesturesManager, "internalGesturesManager");
        initializeGesturesManager(internalGesturesManager, setDefaultMutuallyExclusives);
        initializeGestureListeners(this.context, attachDefaultListeners);
    }

    @Override // com.mapbox.maps.plugin.gestures.generated.GesturesSettingsBase
    protected void setInternalSettings(@NotNull GesturesSettings gesturesSettings) {
        Intrinsics.j(gesturesSettings, "<set-?>");
        this.internalSettings = gesturesSettings;
    }

    private final float clamp(float value, float min, float max) {
        return d.e(min, d.i(max, value));
    }

    private final Unit unregisterScheduledAnimators(ValueAnimator[] animators) {
        if (animators == null) {
            return null;
        }
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraAnimationsPlugin");
            cameraAnimationsPlugin = null;
        }
        CameraAnimationsPlugin.DefaultImpls.unregisterAnimators$default(cameraAnimationsPlugin, (ValueAnimator[]) Arrays.copyOf(animators, animators.length), false, 2, null);
        return Unit.f48771a;
    }

    public GesturesPluginImpl(@NotNull Context context, @NotNull AttributeSet attributeSet, float f7) {
        Intrinsics.j(context, "context");
        Intrinsics.j(attributeSet, "attributeSet");
        this.pixelRatio = 1.0f;
        this.protectedCameraAnimatorOwners = new CopyOnWriteArraySet<>();
        this.onMapClickListeners = new CopyOnWriteArraySet<>();
        this.onMapLongClickListeners = new CopyOnWriteArraySet<>();
        this.onFlingListeners = new CopyOnWriteArraySet<>();
        this.onMoveListeners = new CopyOnWriteArraySet<>();
        this.onRotateListeners = new CopyOnWriteArraySet<>();
        this.onScaleListeners = new CopyOnWriteArraySet<>();
        this.onShoveListeners = new CopyOnWriteArraySet<>();
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.doubleTapFocalPoint = screenCoordinate;
        this.centerScreen = screenCoordinate;
        this.scheduledAnimators = new ArrayList<>();
        this.gesturesInterpolator = new LinearOutSlowInInterpolator();
        this.context = context;
        this.pixelRatio = f7;
        setInternalSettings(GesturesAttributeParser.INSTANCE.parseGesturesSettings(context, attributeSet, f7));
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.animationsTimeoutHandler = new Handler(Looper.getMainLooper());
    }

    @VisibleForTesting
    public GesturesPluginImpl(@NotNull Context context, @NotNull AttributeSet attributeSet, @NotNull StyleInterface style) {
        Intrinsics.j(context, "context");
        Intrinsics.j(attributeSet, "attributeSet");
        Intrinsics.j(style, "style");
        this.pixelRatio = 1.0f;
        this.protectedCameraAnimatorOwners = new CopyOnWriteArraySet<>();
        this.onMapClickListeners = new CopyOnWriteArraySet<>();
        this.onMapLongClickListeners = new CopyOnWriteArraySet<>();
        this.onFlingListeners = new CopyOnWriteArraySet<>();
        this.onMoveListeners = new CopyOnWriteArraySet<>();
        this.onRotateListeners = new CopyOnWriteArraySet<>();
        this.onScaleListeners = new CopyOnWriteArraySet<>();
        this.onShoveListeners = new CopyOnWriteArraySet<>();
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.doubleTapFocalPoint = screenCoordinate;
        this.centerScreen = screenCoordinate;
        this.scheduledAnimators = new ArrayList<>();
        this.gesturesInterpolator = new LinearOutSlowInInterpolator();
        this.context = context;
        this.pixelRatio = 1.0f;
        setInternalSettings(GesturesAttributeParser.INSTANCE.parseGesturesSettings(context, attributeSet, 1.0f));
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.animationsTimeoutHandler = new Handler(Looper.getMainLooper());
        this.style = style;
    }

    @VisibleForTesting
    public GesturesPluginImpl(@NotNull Context context, @NotNull AttributeSet attributeSet, float f7, @NotNull Handler mainHandler, @NotNull Handler animationsTimeoutHandler) {
        Intrinsics.j(context, "context");
        Intrinsics.j(attributeSet, "attributeSet");
        Intrinsics.j(mainHandler, "mainHandler");
        Intrinsics.j(animationsTimeoutHandler, "animationsTimeoutHandler");
        this.pixelRatio = 1.0f;
        this.protectedCameraAnimatorOwners = new CopyOnWriteArraySet<>();
        this.onMapClickListeners = new CopyOnWriteArraySet<>();
        this.onMapLongClickListeners = new CopyOnWriteArraySet<>();
        this.onFlingListeners = new CopyOnWriteArraySet<>();
        this.onMoveListeners = new CopyOnWriteArraySet<>();
        this.onRotateListeners = new CopyOnWriteArraySet<>();
        this.onScaleListeners = new CopyOnWriteArraySet<>();
        this.onShoveListeners = new CopyOnWriteArraySet<>();
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.doubleTapFocalPoint = screenCoordinate;
        this.centerScreen = screenCoordinate;
        this.scheduledAnimators = new ArrayList<>();
        this.gesturesInterpolator = new LinearOutSlowInInterpolator();
        this.context = context;
        this.pixelRatio = f7;
        setInternalSettings(GesturesAttributeParser.INSTANCE.parseGesturesSettings(context, attributeSet, f7));
        this.mainHandler = mainHandler;
        this.animationsTimeoutHandler = animationsTimeoutHandler;
    }
}
