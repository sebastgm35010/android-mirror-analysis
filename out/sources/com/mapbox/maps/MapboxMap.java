package com.mapbox.maps;

import android.os.Handler;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate;
import com.mapbox.maps.plugin.delegates.MapListenerDelegate;
import com.mapbox.maps.plugin.delegates.MapPluginExtensionsDelegate;
import com.mapbox.maps.plugin.delegates.MapProjectionDelegate;
import com.mapbox.maps.plugin.delegates.MapStyleStateDelegate;
import com.mapbox.maps.plugin.delegates.MapTransformDelegate;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.maps.plugin.delegates.listeners.OnMapIdleListener;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnRenderFrameFinishedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnRenderFrameStartedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceAddedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceDataLoadedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnSourceRemovedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleDataLoadedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleImageMissingListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleImageUnusedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener;
import com.mapbox.maps.plugin.gestures.GesturesPlugin;
import com.mapbox.maps.plugin.gestures.GesturesPluginImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Æ\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ¿\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002¿\u0002B\u001f\b\u0011\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fB\u001f\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020=2\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020KH\u0016J\u0010\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020NH\u0016J\u0010\u0010O\u001a\u00020=2\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020=2\u0006\u0010S\u001a\u00020TH\u0016J\u0010\u0010U\u001a\u00020=2\u0006\u0010V\u001a\u00020WH\u0016J\u0010\u0010X\u001a\u00020=2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0010\u0010[\u001a\u00020=2\u0006\u0010\\\u001a\u00020]H\u0016J\u0010\u0010^\u001a\u00020=2\u0006\u0010_\u001a\u00020`H\u0016J\u0010\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u00020cH\u0016J)\u0010d\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020g0e2\u0006\u0010h\u001a\u00020f2\u0006\u0010i\u001a\u00020jH\u0000¢\u0006\u0002\bkJ%\u0010\u0013\u001a\u0004\u0018\u00010l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010l0n¢\u0006\u0002\boH\u0016J1\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010w2\b\u0010x\u001a\u0004\u0018\u00010wH\u0016¢\u0006\u0002\u0010yJ'\u0010z\u001a\u00020q2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010~\u001a\u00020q2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J8\u0010z\u001a\u00020q2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020}0|2\u0006\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010w2\b\u0010x\u001a\u0004\u0018\u00010wH\u0016¢\u0006\u0003\u0010\u0081\u0001J5\u0010\u0082\u0001\u001a\u00020q2\b\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0006\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010w2\b\u0010x\u001a\u0004\u0018\u00010wH\u0016¢\u0006\u0003\u0010\u0085\u0001J\u001d\u0010\u0086\u0001\u001a\u00020=2\u0007\u0010\u0087\u0001\u001a\u00020f2\t\b\u0002\u0010\u0088\u0001\u001a\u00020'H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020=2\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020s2\u0006\u0010~\u001a\u00020qH\u0016J\u0011\u0010\u008d\u0001\u001a\u00020s2\u0006\u0010~\u001a\u00020qH\u0016J\u0012\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0006\u0010~\u001a\u00020qH\u0016J\u0012\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0006\u0010~\u001a\u00020qH\u0016J\u0013\u0010\u0091\u0001\u001a\u00020}2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J\u0013\u0010\u0094\u0001\u001a\u00020}2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016J\u0014\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J\u001f\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020}0|2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010|H\u0016J \u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010|2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010|H\u0016J\t\u0010\u009c\u0001\u001a\u00020=H\u0016J\u0013\u0010\u009d\u0001\u001a\u00020=2\b\u0010\u009e\u0001\u001a\u00030\u0093\u0001H\u0016J\u0013\u0010\u009f\u0001\u001a\u00020=2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0016J%\u0010\u001f\u001a\u0004\u0018\u00010l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010l0n¢\u0006\u0002\boH\u0016J\n\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\u000e\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010|J\u001d\u0010¦\u0001\u001a\u00020q2\b\u0010§\u0001\u001a\u00030\u0093\u00012\b\u0010¨\u0001\u001a\u00030\u0093\u0001H\u0016J\u0018\u0010©\u0001\u001a\u0004\u0018\u00010w2\u0007\u0010ª\u0001\u001a\u00020}¢\u0006\u0003\u0010«\u0001J2\u0010¬\u0001\u001a\u00020=2\u0007\u0010\u00ad\u0001\u001a\u00020f2\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010¯\u0001\u001a\u00020f2\b\u0010\u008a\u0001\u001a\u00030°\u0001H\u0007J\n\u0010±\u0001\u001a\u00030²\u0001H\u0016J$\u0010³\u0001\u001a\u00020=2\u0007\u0010´\u0001\u001a\u00020f2\b\u0010µ\u0001\u001a\u00030¶\u00012\b\u0010\u008a\u0001\u001a\u00030·\u0001J$\u0010¸\u0001\u001a\u00020=2\u0007\u0010´\u0001\u001a\u00020f2\b\u0010µ\u0001\u001a\u00030¶\u00012\b\u0010\u008a\u0001\u001a\u00030·\u0001J>\u0010¹\u0001\u001a\u00020=2\u0007\u0010´\u0001\u001a\u00020f2\b\u0010µ\u0001\u001a\u00030¶\u00012\n\b\u0002\u0010º\u0001\u001a\u00030»\u00012\n\b\u0002\u0010¼\u0001\u001a\u00030»\u00012\b\u0010\u008a\u0001\u001a\u00030·\u0001H\u0007J\n\u0010½\u0001\u001a\u00030¾\u0001H\u0016J\u0012\u0010¿\u0001\u001a\u00020w2\u0007\u0010À\u0001\u001a\u00020wH\u0016J\u001b\u0010¿\u0001\u001a\u00020w2\u0007\u0010À\u0001\u001a\u00020w2\u0007\u0010Á\u0001\u001a\u00020wH\u0016J\b\u0010Â\u0001\u001a\u00030Ã\u0001J\n\u0010Ä\u0001\u001a\u00030Å\u0001H\u0007J\u0007\u0010Æ\u0001\u001a\u00020'J\b\u0010Ç\u0001\u001a\u00030È\u0001J\n\u0010É\u0001\u001a\u00030Ê\u0001H\u0016J\t\u0010Ë\u0001\u001a\u0004\u0018\u000107J\u0011\u0010Ë\u0001\u001a\u00020=2\b\u0010Ì\u0001\u001a\u00030Í\u0001J$\u0010Î\u0001\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020j0e2\u0007\u0010Ï\u0001\u001a\u00020fH\u0000¢\u0006\u0003\bÐ\u0001JI\u0010Ñ\u0001\u001a\u00020=2\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\b\u0010Ò\u0001\u001a\u00030Í\u00012\f\b\u0002\u0010Ó\u0001\u001a\u0005\u0018\u00010Í\u00012\f\b\u0002\u0010Ô\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EH\u0002J\t\u0010Õ\u0001\u001a\u00020'H\u0017J\t\u0010Ö\u0001\u001a\u00020'H\u0016J\t\u0010×\u0001\u001a\u00020'H\u0016J\u0007\u0010Ø\u0001\u001a\u00020'J\u0011\u0010Ù\u0001\u001a\u00020=2\b\u0010Ú\u0001\u001a\u00030Û\u0001J\u001b\u0010Ù\u0001\u001a\u00020=2\b\u0010Ú\u0001\u001a\u00030Û\u00012\b\u0010Ì\u0001\u001a\u00030Í\u0001J+\u0010Ù\u0001\u001a\u00020=2\b\u0010Ú\u0001\u001a\u00030Û\u00012\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ9\u0010Ù\u0001\u001a\u00020=2\b\u0010Ú\u0001\u001a\u00030Û\u00012\f\b\u0002\u0010Ü\u0001\u001a\u0005\u0018\u00010Ý\u00012\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ\u0010\u0010Þ\u0001\u001a\u00020=2\u0007\u0010ß\u0001\u001a\u00020fJ\u001a\u0010Þ\u0001\u001a\u00020=2\u0007\u0010ß\u0001\u001a\u00020f2\b\u0010Ì\u0001\u001a\u00030Í\u0001J*\u0010Þ\u0001\u001a\u00020=2\u0007\u0010ß\u0001\u001a\u00020f2\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ8\u0010Þ\u0001\u001a\u00020=2\u0007\u0010ß\u0001\u001a\u00020f2\f\b\u0002\u0010à\u0001\u001a\u0005\u0018\u00010Ý\u00012\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ\u0010\u0010á\u0001\u001a\u00020=2\u0007\u0010â\u0001\u001a\u00020fJ\u001a\u0010á\u0001\u001a\u00020=2\u0007\u0010â\u0001\u001a\u00020f2\b\u0010Ì\u0001\u001a\u00030Í\u0001J*\u0010á\u0001\u001a\u00020=2\u0007\u0010â\u0001\u001a\u00020f2\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ8\u0010á\u0001\u001a\u00020=2\u0007\u0010â\u0001\u001a\u00020f2\f\b\u0002\u0010à\u0001\u001a\u0005\u0018\u00010Ý\u00012\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Í\u00012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010EJ\u000f\u0010ã\u0001\u001a\u00020=H\u0000¢\u0006\u0003\bä\u0001J\u0013\u0010å\u0001\u001a\u00030\u0093\u00012\u0007\u0010ª\u0001\u001a\u00020}H\u0016J\u001e\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010|2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020}0|H\u0016J\u001c\u0010ç\u0001\u001a\u00030è\u00012\u0007\u0010\u009e\u0001\u001a\u00020}2\u0007\u0010é\u0001\u001a\u00020wH\u0016J\u0013\u0010ê\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009e\u0001\u001a\u00020}H\u0016JQ\u0010ë\u0001\u001a\u00020=2\u0007\u0010´\u0001\u001a\u00020f2\b\u0010ì\u0001\u001a\u00030¶\u00012\u0007\u0010í\u0001\u001a\u00020f2\u0007\u0010î\u0001\u001a\u00020f2\u0017\u0010ï\u0001\u001a\u0012\u0012\u0004\u0012\u00020f\u0012\u0005\u0012\u00030ñ\u0001\u0018\u00010ð\u00012\b\u0010\u008a\u0001\u001a\u00030·\u0001H\u0007J'\u0010ò\u0001\u001a\u00030ó\u00012\b\u0010\u0083\u0001\u001a\u00030ô\u00012\u0007\u0010i\u001a\u00030õ\u00012\b\u0010\u008a\u0001\u001a\u00030ö\u0001H\u0016J%\u0010ò\u0001\u001a\u00020=2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010i\u001a\u00030õ\u00012\b\u0010\u008a\u0001\u001a\u00030ö\u0001H\u0017J&\u0010ò\u0001\u001a\u00020=2\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0007\u0010i\u001a\u00030õ\u00012\b\u0010\u008a\u0001\u001a\u00030ö\u0001H\u0017J.\u0010ò\u0001\u001a\u00020=2\u0010\u0010÷\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0093\u00010|2\u0007\u0010i\u001a\u00030õ\u00012\b\u0010\u008a\u0001\u001a\u00030ö\u0001H\u0017J%\u0010ø\u0001\u001a\u00020=2\u0007\u0010\u00ad\u0001\u001a\u00020f2\u0007\u0010i\u001a\u00030ù\u00012\b\u0010\u008a\u0001\u001a\u00030ö\u0001H\u0016J\u0007\u0010ú\u0001\u001a\u00020=J5\u0010û\u0001\u001a\u00020=2\u0007\u0010\u00ad\u0001\u001a\u00020f2\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010¯\u0001\u001a\u00020f2\u000b\b\u0002\u0010ü\u0001\u001a\u0004\u0018\u00010fH\u0007J\u0011\u0010ý\u0001\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0016J\u0011\u0010þ\u0001\u001a\u00020=2\u0006\u0010A\u001a\u00020BH\u0016J\u0011\u0010ÿ\u0001\u001a\u00020=2\u0006\u0010D\u001a\u00020EH\u0016J\u0011\u0010\u0080\u0002\u001a\u00020=2\u0006\u0010G\u001a\u00020HH\u0016J\u0011\u0010\u0081\u0002\u001a\u00020=2\u0006\u0010J\u001a\u00020KH\u0016J\u0011\u0010\u0082\u0002\u001a\u00020=2\u0006\u0010M\u001a\u00020NH\u0016J\u0011\u0010\u0083\u0002\u001a\u00020=2\u0006\u0010P\u001a\u00020QH\u0016J\u0011\u0010\u0084\u0002\u001a\u00020=2\u0006\u0010S\u001a\u00020TH\u0016J\u0011\u0010\u0085\u0002\u001a\u00020=2\u0006\u0010V\u001a\u00020WH\u0016J\u0011\u0010\u0086\u0002\u001a\u00020=2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0011\u0010\u0087\u0002\u001a\u00020=2\u0006\u0010\\\u001a\u00020]H\u0016J\u0011\u0010\u0088\u0002\u001a\u00020=2\u0006\u0010_\u001a\u00020`H\u0016J\u0011\u0010\u0089\u0002\u001a\u00020=2\u0006\u0010b\u001a\u00020cH\u0016J#\u0010\u008a\u0002\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020g0e2\u0006\u0010h\u001a\u00020fH\u0000¢\u0006\u0003\b\u008b\u0002J\u001e\u0010\u008c\u0002\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020g0e2\u0007\u0010i\u001a\u00030\u008d\u0002H\u0016J\u0012\u0010\u008e\u0002\u001a\u00020=2\u0007\u0010\u008f\u0002\u001a\u00020qH\u0016J\u0013\u0010\u008e\u0002\u001a\u00020=2\b\u0010\u0090\u0002\u001a\u00030²\u0001H\u0016J\u0017\u0010\u0091\u0002\u001a\u00020=2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0003\b\u0092\u0002J\u0013\u0010\u0093\u0002\u001a\u00020=2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0016J \u0010\u0096\u0002\u001a\u00020=2\u000e\u0010\u0097\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00010|2\u0007\u0010\u0098\u0002\u001a\u00020'J2\u0010\u0099\u0002\u001a\u00020=2\u0007\u0010\u00ad\u0001\u001a\u00020f2\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010¯\u0001\u001a\u00020f2\b\u0010\u009a\u0002\u001a\u00030ñ\u0001H\u0007J\u0012\u0010\u009b\u0002\u001a\u00020=2\u0007\u0010\u009c\u0002\u001a\u00020'H\u0016J\u0017\u0010\u009d\u0002\u001a\u00020=2\u0006\u0010\u001f\u001a\u00020 H\u0000¢\u0006\u0003\b\u009e\u0002J\u0015\u0010\u009f\u0002\u001a\u00020=2\n\u0010 \u0002\u001a\u0005\u0018\u00010¡\u0002H\u0007J\u0013\u0010¢\u0002\u001a\u00020=2\b\u0010£\u0002\u001a\u00030¤\u0002H\u0016J\u0011\u0010¥\u0002\u001a\u00020=2\b\u0010¦\u0002\u001a\u00030Ã\u0001J\u0012\u0010§\u0002\u001a\u00020=2\u0007\u0010i\u001a\u00030Å\u0001H\u0007J\u0010\u0010¨\u0002\u001a\u00020=2\u0007\u0010©\u0002\u001a\u00020'J\u0012\u0010ª\u0002\u001a\u00020=2\u0007\u0010\u009c\u0002\u001a\u00020'H\u0016J\u001b\u0010«\u0002\u001a\u00020=2\n\u0010¬\u0002\u001a\u0005\u0018\u00010\u00ad\u0002H\u0000¢\u0006\u0003\b®\u0002J\u0013\u0010¯\u0002\u001a\u00020=2\b\u0010°\u0002\u001a\u00030±\u0002H\u0016J!\u0010²\u0002\u001a\u00020=2\u0007\u0010³\u0002\u001a\u00020/2\r\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020f0|H\u0016J%\u0010µ\u0002\u001a\t\u0012\u0005\u0012\u00030¶\u00020|2\b\u0010·\u0002\u001a\u00030¸\u00022\t\u0010\u008f\u0002\u001a\u0004\u0018\u00010qH\u0007J\u0007\u0010¹\u0002\u001a\u00020=J\u001c\u0010º\u0002\u001a\u00020}2\b\u0010ª\u0001\u001a\u00030è\u00012\u0007\u0010é\u0001\u001a\u00020wH\u0016J\u0012\u0010»\u0002\u001a\u00020=2\u0007\u0010³\u0002\u001a\u00020/H\u0016J!\u0010»\u0002\u001a\u00020=2\u0007\u0010³\u0002\u001a\u00020/2\r\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020f0|H\u0016J+\u0010¼\u0002\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020g0e2\u0006\u0010h\u001a\u00020f2\u0006\u0010i\u001a\u00020jH\u0000¢\u0006\u0003\b½\u0002J\u000f\u0010¾\u0002\u001a\u00030\u0093\u0001*\u00030\u0093\u0001H\u0002R&\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR&\u0010\u001f\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00100\u001a\u0004\u0018\u000101X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006À\u0002"}, d2 = {"Lcom/mapbox/maps/MapboxMap;", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "Lcom/mapbox/maps/plugin/delegates/MapFeatureQueryDelegate;", "Lcom/mapbox/maps/ObservableInterface;", "Lcom/mapbox/maps/plugin/delegates/MapListenerDelegate;", "Lcom/mapbox/maps/plugin/delegates/MapPluginExtensionsDelegate;", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "Lcom/mapbox/maps/plugin/delegates/MapStyleStateDelegate;", "nativeMap", "Lcom/mapbox/maps/MapInterface;", "nativeObserver", "Lcom/mapbox/maps/NativeObserver;", "styleObserver", "Lcom/mapbox/maps/StyleObserver;", "(Lcom/mapbox/maps/MapInterface;Lcom/mapbox/maps/NativeObserver;Lcom/mapbox/maps/StyleObserver;)V", "pixelRatio", "", "(Lcom/mapbox/maps/MapInterface;Lcom/mapbox/maps/NativeObserver;F)V", "cameraAnimationsPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "getCameraAnimationsPlugin$sdk_publicRelease$annotations", "()V", "getCameraAnimationsPlugin$sdk_publicRelease", "()Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "setCameraAnimationsPlugin$sdk_publicRelease", "(Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;)V", "cameraState", "Lcom/mapbox/maps/CameraState;", "getCameraState", "()Lcom/mapbox/maps/CameraState;", "gesturesPlugin", "Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "getGesturesPlugin$sdk_publicRelease$annotations", "getGesturesPlugin$sdk_publicRelease", "()Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "setGesturesPlugin$sdk_publicRelease", "(Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;)V", "isMapValid", "", "isStyleLoadInitiated", "isStyleLoadInitiated$sdk_publicRelease", "()Z", "setStyleLoadInitiated$sdk_publicRelease", "(Z)V", "observers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/Observer;", "renderHandler", "Landroid/os/Handler;", "getRenderHandler$sdk_publicRelease", "()Landroid/os/Handler;", "setRenderHandler$sdk_publicRelease", "(Landroid/os/Handler;)V", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "getStyle$sdk_publicRelease", "()Lcom/mapbox/maps/Style;", "setStyle$sdk_publicRelease", "(Lcom/mapbox/maps/Style;)V", "addOnCameraChangeListener", "", "onCameraChangeListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnCameraChangeListener;", "addOnMapIdleListener", "onMapIdleListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnMapIdleListener;", "addOnMapLoadErrorListener", "onMapLoadErrorListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnMapLoadErrorListener;", "addOnMapLoadedListener", "onMapLoadedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnMapLoadedListener;", "addOnRenderFrameFinishedListener", "onRenderFrameFinishedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnRenderFrameFinishedListener;", "addOnRenderFrameStartedListener", "onRenderFrameStartedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnRenderFrameStartedListener;", "addOnSourceAddedListener", "onSourceAddedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceAddedListener;", "addOnSourceDataLoadedListener", "onSourceDataLoadedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceDataLoadedListener;", "addOnSourceRemovedListener", "onSourceRemovedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnSourceRemovedListener;", "addOnStyleDataLoadedListener", "onStyleDataLoadedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleDataLoadedListener;", "addOnStyleImageMissingListener", "onStyleImageMissingListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleImageMissingListener;", "addOnStyleImageUnusedListener", "onStyleImageUnusedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleImageUnusedListener;", "addOnStyleLoadedListener", "onStyleLoadedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleLoadedListener;", "addViewAnnotation", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "viewId", "options", "Lcom/mapbox/maps/ViewAnnotationOptions;", "addViewAnnotation$sdk_publicRelease", "", "function", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "cameraForCoordinateBounds", "Lcom/mapbox/maps/CameraOptions;", "bounds", "Lcom/mapbox/maps/CoordinateBounds;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "(Lcom/mapbox/maps/CoordinateBounds;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForCoordinates", "coordinates", "", "Lcom/mapbox/geojson/Point;", "camera", "box", "Lcom/mapbox/maps/ScreenBox;", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForGeometry", "geometry", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/geojson/Geometry;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "checkNativeMap", "methodName", "checkMainThread", "clearData", "callback", "Lcom/mapbox/maps/AsyncOperationResultCallback;", "coordinateBoundsForCamera", "coordinateBoundsForCameraUnwrapped", "coordinateBoundsZoomForCamera", "Lcom/mapbox/maps/CoordinateBoundsZoom;", "coordinateBoundsZoomForCameraUnwrapped", "coordinateForPixel", "pixel", "Lcom/mapbox/maps/ScreenCoordinate;", "coordinateForProjectedMeters", "projectedMeters", "Lcom/mapbox/maps/ProjectedMeters;", "coordinateInfoForPixel", "Lcom/mapbox/maps/CoordinateInfo;", "coordinatesForPixels", "pixels", "coordinatesInfoForPixels", "dragEnd", "dragStart", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "executeOnRenderThread", "runnable", "Ljava/lang/Runnable;", "getBounds", "Lcom/mapbox/maps/CameraBounds;", "getDebug", "Lcom/mapbox/maps/MapDebugOptions;", "getDragCameraOptions", "fromPoint", "toPoint", "getElevation", "coordinate", "(Lcom/mapbox/geojson/Point;)Ljava/lang/Double;", "getFeatureState", "sourceId", "sourceLayerId", "featureId", "Lcom/mapbox/maps/QueryFeatureStateCallback;", "getFreeCameraOptions", "Lcom/mapbox/maps/FreeCameraOptions;", "getGeoJsonClusterChildren", "sourceIdentifier", "cluster", "Lcom/mapbox/geojson/Feature;", "Lcom/mapbox/maps/QueryFeatureExtensionCallback;", "getGeoJsonClusterExpansionZoom", "getGeoJsonClusterLeaves", MapboxMap.QFE_LIMIT, "", "offset", "getMapOptions", "Lcom/mapbox/maps/MapOptions;", "getMetersPerPixelAtLatitude", EasyDriveProp.LAT, "zoom", "getPrefetchZoomDelta", "", "getRenderCacheOptions", "Lcom/mapbox/maps/RenderCacheOptions;", "getRenderWorldCopies", "getResourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "getSize", "Lcom/mapbox/maps/Size;", "getStyle", "onStyleLoaded", "Lcom/mapbox/maps/Style$OnStyleLoaded;", "getViewAnnotationOptions", "identifier", "getViewAnnotationOptions$sdk_publicRelease", "initializeStyleLoad", "styleDataStyleLoadedListener", "styleDataSpritesLoadedListener", "styleDataSourcesLoadedListener", "isFullyLoaded", "isGestureInProgress", "isUserAnimationInProgress", SDKConfigParams.KEY_IS_VALID, "loadStyle", "styleExtension", "Lcom/mapbox/maps/extension/style/StyleContract$StyleExtension;", "transitionOptions", "Lcom/mapbox/maps/TransitionOptions;", "loadStyleJson", "styleJson", "styleTransitionOptions", "loadStyleUri", "styleUri", "onDestroy", "onDestroy$sdk_publicRelease", "pixelForCoordinate", "pixelsForCoordinates", "project", "Lcom/mapbox/maps/MercatorCoordinate;", "zoomScale", "projectedMetersForCoordinate", "queryFeatureExtensions", "feature", "extension", "extensionField", "args", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "queryRenderedFeatures", "Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/RenderedQueryGeometry;", "Lcom/mapbox/maps/RenderedQueryOptions;", "Lcom/mapbox/maps/QueryFeaturesCallback;", "shape", "querySourceFeatures", "Lcom/mapbox/maps/SourceQueryOptions;", "reduceMemoryUse", "removeFeatureState", "stateKey", "removeOnCameraChangeListener", "removeOnMapIdleListener", "removeOnMapLoadErrorListener", "removeOnMapLoadedListener", "removeOnRenderFrameFinishedListener", "removeOnRenderFrameStartedListener", "removeOnSourceAddedListener", "removeOnSourceDataLoadedListener", "removeOnSourceRemovedListener", "removeOnStyleDataLoadedListener", "removeOnStyleImageMissingListener", "removeOnStyleImageUnusedListener", "removeOnStyleLoadedListener", "removeViewAnnotation", "removeViewAnnotation$sdk_publicRelease", "setBounds", "Lcom/mapbox/maps/CameraBoundsOptions;", "setCamera", "cameraOptions", "freeCameraOptions", "setCameraAnimationPlugin", "setCameraAnimationPlugin$sdk_publicRelease", "setConstrainMode", "constrainMode", "Lcom/mapbox/maps/ConstrainMode;", "setDebug", "debugOptions", "enabled", "setFeatureState", "state", "setGestureInProgress", "inProgress", "setGesturesAnimationPlugin", "setGesturesAnimationPlugin$sdk_publicRelease", "setMemoryBudget", "memoryBudget", "Lcom/mapbox/maps/MapMemoryBudget;", "setNorthOrientation", "northOrientation", "Lcom/mapbox/maps/NorthOrientation;", "setPrefetchZoomDelta", "delta", "setRenderCacheOptions", "setRenderWorldCopies", "renderWorldCopies", "setUserAnimationInProgress", "setViewAnnotationPositionsUpdateListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/ViewAnnotationPositionsUpdateListener;", "setViewAnnotationPositionsUpdateListener$sdk_publicRelease", "setViewportMode", "viewportMode", "Lcom/mapbox/maps/ViewportMode;", "subscribe", "observer", com.umeng.analytics.pro.f.ax, "tileCover", "Lcom/mapbox/maps/CanonicalTileID;", "tileCoverOptions", "Lcom/mapbox/maps/TileCoverOptions;", "triggerRepaint", "unproject", "unsubscribe", "updateViewAnnotation", "updateViewAnnotation$sdk_publicRelease", "clampScreenCoordinate", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxMap implements MapTransformDelegate, MapProjectionDelegate, MapFeatureQueryDelegate, ObservableInterface, MapListenerDelegate, MapPluginExtensionsDelegate, MapCameraManagerDelegate, MapStyleStateDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EMPTY_STYLE_JSON = "{}";

    @NotNull
    public static final String QFE_CHILDREN = "children";
    public static final long QFE_DEFAULT_LIMIT = 10;
    public static final long QFE_DEFAULT_OFFSET = 0;

    @NotNull
    public static final String QFE_EXPANSION_ZOOM = "expansion-zoom";

    @NotNull
    public static final String QFE_LEAVES = "leaves";

    @NotNull
    public static final String QFE_LIMIT = "limit";

    @NotNull
    public static final String QFE_OFFSET = "offset";

    @NotNull
    public static final String QFE_SUPER_CLUSTER = "supercluster";

    @NotNull
    private static final String TAG = "Mbgl-MapboxMap";

    @Nullable
    private CameraAnimationsPlugin cameraAnimationsPlugin;

    @Nullable
    private GesturesPlugin gesturesPlugin;
    private boolean isMapValid;
    private boolean isStyleLoadInitiated;

    @NotNull
    private final MapInterface nativeMap;

    @NotNull
    private final NativeObserver nativeObserver;

    @NotNull
    private final CopyOnWriteArraySet<Observer> observers;

    @Nullable
    private Handler renderHandler;

    @Nullable
    private Style style;

    @NotNull
    private final StyleObserver styleObserver;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/MapboxMap$Companion;", "", "()V", "EMPTY_STYLE_JSON", "", "QFE_CHILDREN", "QFE_DEFAULT_LIMIT", "", "QFE_DEFAULT_OFFSET", "QFE_EXPANSION_ZOOM", "QFE_LEAVES", "QFE_LIMIT", "QFE_OFFSET", "QFE_SUPER_CLUSTER", "TAG", "clearData", "", "resourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "callback", "Lcom/mapbox/maps/AsyncOperationResultCallback;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void clearData(@NotNull ResourceOptions resourceOptions, @NotNull AsyncOperationResultCallback callback) {
            Intrinsics.j(resourceOptions, "resourceOptions");
            Intrinsics.j(callback, "callback");
            Map.clearData(resourceOptions, callback);
        }

        private Companion() {
        }
    }

    @VisibleForTesting(otherwise = 2)
    public MapboxMap(@NotNull MapInterface nativeMap, @NotNull NativeObserver nativeObserver, @NotNull StyleObserver styleObserver) {
        Intrinsics.j(nativeMap, "nativeMap");
        Intrinsics.j(nativeObserver, "nativeObserver");
        Intrinsics.j(styleObserver, "styleObserver");
        this.isMapValid = true;
        this.observers = new CopyOnWriteArraySet<>();
        this.nativeMap = nativeMap;
        this.nativeObserver = nativeObserver;
        this.styleObserver = styleObserver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1828_init_$lambda0(MapboxMap this$0, Style style) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "style");
        this$0.setStyle$sdk_publicRelease(style);
    }

    private final void checkNativeMap(String methodName, boolean checkMainThread) {
        if (checkMainThread) {
            ThreadChecker.INSTANCE.throwIfNotMainThread();
        }
        if (this.isMapValid) {
            return;
        }
        MapboxLogger.logW(TAG, "MapboxMap object (accessing " + methodName + ") should not be stored and used after MapView is destroyed.");
    }

    static /* synthetic */ void checkNativeMap$default(MapboxMap mapboxMap, String str, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = true;
        }
        mapboxMap.checkNativeMap(str, z6);
    }

    private final ScreenCoordinate clampScreenCoordinate(ScreenCoordinate screenCoordinate) {
        Size size = this.nativeMap.getSize();
        Intrinsics.i(size, "nativeMap.getSize()");
        double x6 = screenCoordinate.getX();
        double y6 = screenCoordinate.getY();
        if (screenCoordinate.getX() < 0.0d || screenCoordinate.getX() > size.getWidth()) {
            x6 = kotlin.math.c.b(screenCoordinate.getX());
        }
        if (screenCoordinate.getY() < 0.0d || screenCoordinate.getY() > size.getHeight()) {
            y6 = kotlin.math.c.b(screenCoordinate.getY());
        }
        return (0.0d > x6 || x6 > ((double) size.getWidth()) || 0.0d > y6 || y6 > ((double) size.getHeight())) ? new ScreenCoordinate(-1.0d, -1.0d) : new ScreenCoordinate(x6, y6);
    }

    @JvmStatic
    public static final void clearData(@NotNull ResourceOptions resourceOptions, @NotNull AsyncOperationResultCallback asyncOperationResultCallback) {
        INSTANCE.clearData(resourceOptions, asyncOperationResultCallback);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getCameraAnimationsPlugin$sdk_publicRelease$annotations() {
    }

    public static /* synthetic */ void getFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, QueryFeatureStateCallback queryFeatureStateCallback, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        mapboxMap.getFeatureState(str, str2, str3, queryFeatureStateCallback);
    }

    public static /* synthetic */ void getGeoJsonClusterLeaves$default(MapboxMap mapboxMap, String str, Feature feature, long j7, long j8, QueryFeatureExtensionCallback queryFeatureExtensionCallback, int i7, Object obj) {
        mapboxMap.getGeoJsonClusterLeaves(str, feature, (i7 & 4) != 0 ? 10L : j7, (i7 & 8) != 0 ? 0L : j8, queryFeatureExtensionCallback);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getGesturesPlugin$sdk_publicRelease$annotations() {
    }

    private final void initializeStyleLoad(Style.OnStyleLoaded onStyleLoaded, Style.OnStyleLoaded styleDataStyleLoadedListener, Style.OnStyleLoaded styleDataSpritesLoadedListener, Style.OnStyleLoaded styleDataSourcesLoadedListener, OnMapLoadErrorListener onMapLoadErrorListener) {
        this.style = null;
        this.styleObserver.setLoadStyleListener(onStyleLoaded, styleDataStyleLoadedListener, styleDataSpritesLoadedListener, styleDataSourcesLoadedListener, onMapLoadErrorListener);
        this.isStyleLoadInitiated = true;
    }

    static /* synthetic */ void initializeStyleLoad$default(MapboxMap mapboxMap, Style.OnStyleLoaded onStyleLoaded, Style.OnStyleLoaded onStyleLoaded2, Style.OnStyleLoaded onStyleLoaded3, Style.OnStyleLoaded onStyleLoaded4, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        mapboxMap.initializeStyleLoad((i7 & 1) != 0 ? null : onStyleLoaded, onStyleLoaded2, (i7 & 4) != 0 ? null : onStyleLoaded3, (i7 & 8) != 0 ? null : onStyleLoaded4, (i7 & 16) != 0 ? null : onMapLoadErrorListener);
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap mapboxMap, StyleContract.StyleExtension styleExtension, TransitionOptions transitionOptions, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            transitionOptions = null;
        }
        if ((i7 & 4) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 8) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyle(styleExtension, transitionOptions, onStyleLoaded, onMapLoadErrorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadStyle$lambda-11, reason: not valid java name */
    public static final void m1829loadStyle$lambda11(StyleContract.StyleExtension styleExtension, Style style) {
        Intrinsics.j(styleExtension, "$styleExtension");
        Intrinsics.j(style, "style");
        Iterator<T> it = styleExtension.getImages().iterator();
        while (it.hasNext()) {
            ((StyleContract.StyleImageExtension) it.next()).bindTo(style);
        }
        Iterator<T> it2 = styleExtension.getModels().iterator();
        while (it2.hasNext()) {
            ((StyleContract.StyleModelExtension) it2.next()).bindTo(style);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadStyle$lambda-5, reason: not valid java name */
    public static final void m1830loadStyle$lambda5(StyleContract.StyleExtension styleExtension, TransitionOptions transitionOptions, Style style) {
        Intrinsics.j(styleExtension, "$styleExtension");
        Intrinsics.j(style, "style");
        StyleContract.StyleLightExtension light = styleExtension.getLight();
        if (light != null) {
            light.bindTo(style);
        }
        StyleContract.StyleTerrainExtension terrain = styleExtension.getTerrain();
        if (terrain != null) {
            terrain.bindTo(style);
        }
        StyleContract.StyleAtmosphereExtension atmosphere = styleExtension.getAtmosphere();
        if (atmosphere != null) {
            atmosphere.bindTo(style);
        }
        StyleContract.StyleProjectionExtension projection = styleExtension.getProjection();
        if (projection != null) {
            projection.bindTo(style);
        }
        if (transitionOptions == null) {
            return;
        }
        style.setStyleTransition(transitionOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadStyle$lambda-8, reason: not valid java name */
    public static final void m1831loadStyle$lambda8(StyleContract.StyleExtension styleExtension, Style style) {
        Intrinsics.j(styleExtension, "$styleExtension");
        Intrinsics.j(style, "style");
        Iterator<T> it = styleExtension.getSources().iterator();
        while (it.hasNext()) {
            ((StyleContract.StyleSourceExtension) it.next()).bindTo(style);
        }
        Iterator<T> it2 = styleExtension.getLayers().iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            ((StyleContract.StyleLayerExtension) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).bindTo(style, (LayerPosition) pair.getSecond());
        }
    }

    public static /* synthetic */ void loadStyleJson$default(MapboxMap mapboxMap, String str, TransitionOptions transitionOptions, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            transitionOptions = null;
        }
        if ((i7 & 4) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 8) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyleJson(str, transitionOptions, onStyleLoaded, onMapLoadErrorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadStyleJson$lambda-3, reason: not valid java name */
    public static final void m1832loadStyleJson$lambda3(TransitionOptions transitionOptions, Style it) {
        Intrinsics.j(it, "it");
        if (transitionOptions == null) {
            return;
        }
        it.setStyleTransition(transitionOptions);
    }

    public static /* synthetic */ void loadStyleUri$default(MapboxMap mapboxMap, String str, TransitionOptions transitionOptions, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            transitionOptions = null;
        }
        if ((i7 & 4) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 8) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyleUri(str, transitionOptions, onStyleLoaded, onMapLoadErrorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadStyleUri$lambda-1, reason: not valid java name */
    public static final void m1833loadStyleUri$lambda1(TransitionOptions transitionOptions, Style it) {
        Intrinsics.j(it, "it");
        if (transitionOptions == null) {
            return;
        }
        it.setStyleTransition(transitionOptions);
    }

    public static /* synthetic */ void removeFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, String str4, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        if ((i7 & 8) != 0) {
            str4 = null;
        }
        mapboxMap.removeFeatureState(str, str2, str3, str4);
    }

    public static /* synthetic */ void setFeatureState$default(MapboxMap mapboxMap, String str, String str2, String str3, Value value, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        mapboxMap.setFeatureState(str, str2, str3, value);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnCameraChangeListener(@NotNull OnCameraChangeListener onCameraChangeListener) {
        Intrinsics.j(onCameraChangeListener, "onCameraChangeListener");
        checkNativeMap$default(this, "addOnCameraChangeListener", false, 2, null);
        this.nativeObserver.addOnCameraChangeListener(onCameraChangeListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnMapIdleListener(@NotNull OnMapIdleListener onMapIdleListener) {
        Intrinsics.j(onMapIdleListener, "onMapIdleListener");
        checkNativeMap$default(this, "addOnMapIdleListener", false, 2, null);
        this.nativeObserver.addOnMapIdleListener(onMapIdleListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnMapLoadErrorListener(@NotNull OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(onMapLoadErrorListener, "onMapLoadErrorListener");
        checkNativeMap$default(this, "addOnMapLoadErrorListener", false, 2, null);
        this.nativeObserver.addOnMapLoadErrorListener(onMapLoadErrorListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnMapLoadedListener(@NotNull OnMapLoadedListener onMapLoadedListener) {
        Intrinsics.j(onMapLoadedListener, "onMapLoadedListener");
        checkNativeMap$default(this, "addOnMapLoadedListener", false, 2, null);
        this.nativeObserver.addOnMapLoadedListener(onMapLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnRenderFrameFinishedListener(@NotNull OnRenderFrameFinishedListener onRenderFrameFinishedListener) {
        Intrinsics.j(onRenderFrameFinishedListener, "onRenderFrameFinishedListener");
        checkNativeMap$default(this, "addOnRenderFrameFinishedListener", false, 2, null);
        this.nativeObserver.addOnRenderFrameFinishedListener(onRenderFrameFinishedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnRenderFrameStartedListener(@NotNull OnRenderFrameStartedListener onRenderFrameStartedListener) {
        Intrinsics.j(onRenderFrameStartedListener, "onRenderFrameStartedListener");
        checkNativeMap$default(this, "addOnRenderFrameStartedListener", false, 2, null);
        this.nativeObserver.addOnRenderFrameStartedListener(onRenderFrameStartedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnSourceAddedListener(@NotNull OnSourceAddedListener onSourceAddedListener) {
        Intrinsics.j(onSourceAddedListener, "onSourceAddedListener");
        checkNativeMap$default(this, "addOnSourceAddedListener", false, 2, null);
        this.nativeObserver.addOnSourceAddedListener(onSourceAddedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnSourceDataLoadedListener(@NotNull OnSourceDataLoadedListener onSourceDataLoadedListener) {
        Intrinsics.j(onSourceDataLoadedListener, "onSourceDataLoadedListener");
        checkNativeMap$default(this, "addOnSourceDataLoadedListener", false, 2, null);
        this.nativeObserver.addOnSourceDataLoadedListener(onSourceDataLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnSourceRemovedListener(@NotNull OnSourceRemovedListener onSourceRemovedListener) {
        Intrinsics.j(onSourceRemovedListener, "onSourceRemovedListener");
        checkNativeMap$default(this, "addOnSourceRemovedListener", false, 2, null);
        this.nativeObserver.addOnSourceRemovedListener(onSourceRemovedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnStyleDataLoadedListener(@NotNull OnStyleDataLoadedListener onStyleDataLoadedListener) {
        Intrinsics.j(onStyleDataLoadedListener, "onStyleDataLoadedListener");
        checkNativeMap$default(this, "addOnStyleDataLoadedListener", false, 2, null);
        this.nativeObserver.addOnStyleDataLoadedListener(onStyleDataLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnStyleImageMissingListener(@NotNull OnStyleImageMissingListener onStyleImageMissingListener) {
        Intrinsics.j(onStyleImageMissingListener, "onStyleImageMissingListener");
        checkNativeMap$default(this, "addOnStyleImageMissingListener", false, 2, null);
        this.nativeObserver.addOnStyleImageMissingListener(onStyleImageMissingListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnStyleImageUnusedListener(@NotNull OnStyleImageUnusedListener onStyleImageUnusedListener) {
        Intrinsics.j(onStyleImageUnusedListener, "onStyleImageUnusedListener");
        checkNativeMap$default(this, "addOnStyleImageUnusedListener", false, 2, null);
        this.nativeObserver.addOnStyleImageUnusedListener(onStyleImageUnusedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void addOnStyleLoadedListener(@NotNull OnStyleLoadedListener onStyleLoadedListener) {
        Intrinsics.j(onStyleLoadedListener, "onStyleLoadedListener");
        checkNativeMap$default(this, "addOnStyleLoadedListener", false, 2, null);
        this.nativeObserver.addOnStyleLoadedListener(onStyleLoadedListener);
    }

    @NotNull
    public final Expected<String, None> addViewAnnotation$sdk_publicRelease(@NotNull String viewId, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(viewId, "viewId");
        Intrinsics.j(options, "options");
        checkNativeMap$default(this, "addViewAnnotation", false, 2, null);
        Expected<String, None> expectedAddViewAnnotation = this.nativeMap.addViewAnnotation(viewId, options);
        Intrinsics.i(expectedAddViewAnnotation, "nativeMap.addViewAnnotation(viewId, options)");
        return expectedAddViewAnnotation;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapPluginExtensionsDelegate
    @Nullable
    public Object cameraAnimationsPlugin(@NotNull Function1<? super CameraAnimationsPlugin, ? extends Object> function) {
        Intrinsics.j(function, "function");
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraAnimationsPlugin;
        if (cameraAnimationsPlugin != null) {
            return function.invoke(cameraAnimationsPlugin);
        }
        MapboxLogger.logW(TAG, "Either camera plugin is not added to the MapView or MapView has already been destroyed; MapboxMap camera extension functions are no-op.");
        return null;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraOptions cameraForCoordinateBounds(@NotNull CoordinateBounds bounds, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch) {
        Intrinsics.j(bounds, "bounds");
        Intrinsics.j(padding, "padding");
        checkNativeMap$default(this, "cameraForCoordinateBounds", false, 2, null);
        CameraOptions cameraOptionsCameraForCoordinateBounds = this.nativeMap.cameraForCoordinateBounds(bounds, padding, bearing, pitch);
        Intrinsics.i(cameraOptionsCameraForCoordinateBounds, "nativeMap.cameraForCoord…earing,\n      pitch\n    )");
        return cameraOptionsCameraForCoordinateBounds;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraOptions cameraForCoordinates(@NotNull List<Point> coordinates, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch) {
        Intrinsics.j(coordinates, "coordinates");
        Intrinsics.j(padding, "padding");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        CameraOptions cameraOptionsCameraForCoordinates = this.nativeMap.cameraForCoordinates(coordinates, padding, bearing, pitch);
        Intrinsics.i(cameraOptionsCameraForCoordinates, "nativeMap.cameraForCoord… padding, bearing, pitch)");
        return cameraOptionsCameraForCoordinates;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraOptions cameraForGeometry(@NotNull Geometry geometry, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(padding, "padding");
        checkNativeMap$default(this, "cameraForGeometry", false, 2, null);
        CameraOptions cameraOptionsCameraForGeometry = this.nativeMap.cameraForGeometry(geometry, padding, bearing, pitch);
        Intrinsics.i(cameraOptionsCameraForGeometry, "nativeMap.cameraForGeome… padding, bearing, pitch)");
        return cameraOptionsCameraForGeometry;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CoordinateBounds coordinateBoundsForCamera(@NotNull CameraOptions camera) {
        Intrinsics.j(camera, "camera");
        checkNativeMap$default(this, "coordinateBoundsForCamera", false, 2, null);
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = this.nativeMap.coordinateBoundsForCamera(camera);
        Intrinsics.i(coordinateBoundsCoordinateBoundsForCamera, "nativeMap.coordinateBoundsForCamera(camera)");
        return coordinateBoundsCoordinateBoundsForCamera;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CoordinateBounds coordinateBoundsForCameraUnwrapped(@NotNull CameraOptions camera) {
        Intrinsics.j(camera, "camera");
        checkNativeMap$default(this, "coordinateBoundsForCameraUnwrapped", false, 2, null);
        CoordinateBounds coordinateBoundsCoordinateBoundsForCameraUnwrapped = this.nativeMap.coordinateBoundsForCameraUnwrapped(camera);
        Intrinsics.i(coordinateBoundsCoordinateBoundsForCameraUnwrapped, "nativeMap.coordinateBoun…orCameraUnwrapped(camera)");
        return coordinateBoundsCoordinateBoundsForCameraUnwrapped;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CoordinateBoundsZoom coordinateBoundsZoomForCamera(@NotNull CameraOptions camera) {
        Intrinsics.j(camera, "camera");
        checkNativeMap$default(this, "coordinateBoundsZoomForCamera", false, 2, null);
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCamera = this.nativeMap.coordinateBoundsZoomForCamera(camera);
        Intrinsics.i(coordinateBoundsZoomCoordinateBoundsZoomForCamera, "nativeMap.coordinateBoundsZoomForCamera(camera)");
        return coordinateBoundsZoomCoordinateBoundsZoomForCamera;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(@NotNull CameraOptions camera) {
        Intrinsics.j(camera, "camera");
        checkNativeMap$default(this, "coordinateBoundsZoomForCameraUnwrapped", false, 2, null);
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped = this.nativeMap.coordinateBoundsZoomForCameraUnwrapped(camera);
        Intrinsics.i(coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped, "nativeMap.coordinateBoun…orCameraUnwrapped(camera)");
        return coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public Point coordinateForPixel(@NotNull ScreenCoordinate pixel) {
        Intrinsics.j(pixel, "pixel");
        checkNativeMap$default(this, "coordinateForPixel", false, 2, null);
        Point pointCoordinateForPixel = this.nativeMap.coordinateForPixel(pixel);
        Intrinsics.i(pointCoordinateForPixel, "nativeMap.coordinateForPixel(pixel)");
        return pointCoordinateForPixel;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    @NotNull
    public Point coordinateForProjectedMeters(@NotNull ProjectedMeters projectedMeters) {
        Intrinsics.j(projectedMeters, "projectedMeters");
        Point pointCoordinateForProjectedMeters = Projection.coordinateForProjectedMeters(projectedMeters);
        Intrinsics.i(pointCoordinateForProjectedMeters, "coordinateForProjectedMeters(projectedMeters)");
        return pointCoordinateForProjectedMeters;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CoordinateInfo coordinateInfoForPixel(@NotNull ScreenCoordinate pixel) {
        Intrinsics.j(pixel, "pixel");
        checkNativeMap$default(this, "coordinateInfoForPixel", false, 2, null);
        CoordinateInfo coordinateInfoCoordinateInfoForPixel = this.nativeMap.coordinateInfoForPixel(pixel);
        Intrinsics.i(coordinateInfoCoordinateInfoForPixel, "nativeMap.coordinateInfoForPixel(pixel)");
        return coordinateInfoCoordinateInfoForPixel;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public List<Point> coordinatesForPixels(@NotNull List<ScreenCoordinate> pixels) {
        Intrinsics.j(pixels, "pixels");
        checkNativeMap$default(this, "coordinatesForPixels", false, 2, null);
        List<Point> listCoordinatesForPixels = this.nativeMap.coordinatesForPixels(pixels);
        Intrinsics.i(listCoordinatesForPixels, "nativeMap.coordinatesForPixels(pixels)");
        return listCoordinatesForPixels;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public List<CoordinateInfo> coordinatesInfoForPixels(@NotNull List<ScreenCoordinate> pixels) {
        Intrinsics.j(pixels, "pixels");
        checkNativeMap$default(this, "coordinatesInfoForPixels", false, 2, null);
        List<CoordinateInfo> listCoordinatesInfoForPixels = this.nativeMap.coordinatesInfoForPixels(pixels);
        Intrinsics.i(listCoordinatesInfoForPixels, "nativeMap.coordinatesInfoForPixels(pixels)");
        return listCoordinatesInfoForPixels;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    public void dragEnd() {
        checkNativeMap$default(this, "dragEnd", false, 2, null);
        this.nativeMap.dragEnd();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    public void dragStart(@NotNull ScreenCoordinate point) {
        Intrinsics.j(point, "point");
        checkNativeMap$default(this, "dragStart", false, 2, null);
        this.nativeMap.dragStart(point);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    public void executeOnRenderThread(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        checkNativeMap$default(this, "executeOnRenderThread", false, 2, null);
        Handler handler = this.renderHandler;
        if (handler == null) {
            return;
        }
        handler.post(runnable);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapPluginExtensionsDelegate
    @Nullable
    public Object gesturesPlugin(@NotNull Function1<? super GesturesPlugin, ? extends Object> function) {
        Intrinsics.j(function, "function");
        GesturesPlugin gesturesPlugin = this.gesturesPlugin;
        if (gesturesPlugin != null) {
            return function.invoke(gesturesPlugin);
        }
        MapboxLogger.logW(TAG, "Either gestures plugin is not added to the MapView or MapView has already been destroyed; MapboxMap gestures extension functions are no-op.");
        return null;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraBounds getBounds() {
        checkNativeMap$default(this, "getBounds", false, 2, null);
        CameraBounds bounds = this.nativeMap.getBounds();
        Intrinsics.i(bounds, "nativeMap.bounds");
        return bounds;
    }

    @Nullable
    /* JADX INFO: renamed from: getCameraAnimationsPlugin$sdk_publicRelease, reason: from getter */
    public final CameraAnimationsPlugin getCameraAnimationsPlugin() {
        return this.cameraAnimationsPlugin;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraState getCameraState() {
        checkNativeMap$default(this, "cameraState", false, 2, null);
        CameraState cameraState = this.nativeMap.getCameraState();
        Intrinsics.i(cameraState, "nativeMap.cameraState");
        return cameraState;
    }

    @NotNull
    public final List<MapDebugOptions> getDebug() {
        checkNativeMap$default(this, "getDebug", false, 2, null);
        List<MapDebugOptions> debug = this.nativeMap.getDebug();
        Intrinsics.i(debug, "nativeMap.debug");
        return debug;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraOptions getDragCameraOptions(@NotNull ScreenCoordinate fromPoint, @NotNull ScreenCoordinate toPoint) {
        Intrinsics.j(fromPoint, "fromPoint");
        Intrinsics.j(toPoint, "toPoint");
        checkNativeMap$default(this, "getDragCameraOptions", false, 2, null);
        CameraOptions dragCameraOptions = this.nativeMap.getDragCameraOptions(fromPoint, toPoint);
        Intrinsics.i(dragCameraOptions, "nativeMap.getDragCameraOptions(fromPoint, toPoint)");
        return dragCameraOptions;
    }

    @Nullable
    public final Double getElevation(@NotNull Point coordinate) {
        Intrinsics.j(coordinate, "coordinate");
        checkNativeMap$default(this, "getElevation", false, 2, null);
        return this.nativeMap.getElevation(coordinate);
    }

    @JvmOverloads
    public final void getFeatureState(@NotNull String sourceId, @NotNull String featureId, @NotNull QueryFeatureStateCallback callback) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(callback, "callback");
        getFeatureState$default(this, sourceId, null, featureId, callback, 2, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public FreeCameraOptions getFreeCameraOptions() {
        checkNativeMap$default(this, "getFreeCameraOptions", false, 2, null);
        FreeCameraOptions freeCameraOptions = this.nativeMap.getFreeCameraOptions();
        Intrinsics.i(freeCameraOptions, "nativeMap.freeCameraOptions");
        return freeCameraOptions;
    }

    public final void getGeoJsonClusterChildren(@NotNull String sourceIdentifier, @NotNull Feature cluster, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(cluster, "cluster");
        Intrinsics.j(callback, "callback");
        queryFeatureExtensions(sourceIdentifier, cluster, QFE_SUPER_CLUSTER, QFE_CHILDREN, null, callback);
    }

    public final void getGeoJsonClusterExpansionZoom(@NotNull String sourceIdentifier, @NotNull Feature cluster, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(cluster, "cluster");
        Intrinsics.j(callback, "callback");
        queryFeatureExtensions(sourceIdentifier, cluster, QFE_SUPER_CLUSTER, QFE_EXPANSION_ZOOM, null, callback);
    }

    @JvmOverloads
    public final void getGeoJsonClusterLeaves(@NotNull String sourceIdentifier, @NotNull Feature cluster, long j7, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(cluster, "cluster");
        Intrinsics.j(callback, "callback");
        getGeoJsonClusterLeaves$default(this, sourceIdentifier, cluster, j7, 0L, callback, 8, null);
    }

    @Nullable
    /* JADX INFO: renamed from: getGesturesPlugin$sdk_publicRelease, reason: from getter */
    public final GesturesPlugin getGesturesPlugin() {
        return this.gesturesPlugin;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    @NotNull
    public MapOptions getMapOptions() {
        checkNativeMap$default(this, "getMapOptions", false, 2, null);
        MapOptions mapOptions = this.nativeMap.getMapOptions();
        Intrinsics.i(mapOptions, "nativeMap.mapOptions");
        return mapOptions;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    public double getMetersPerPixelAtLatitude(double latitude, double zoom) {
        return Projection.getMetersPerPixelAtLatitude(latitude, zoom);
    }

    public final byte getPrefetchZoomDelta() {
        checkNativeMap$default(this, "getPrefetchZoomDelta", false, 2, null);
        return this.nativeMap.getPrefetchZoomDelta();
    }

    @MapboxExperimental
    @NotNull
    public final RenderCacheOptions getRenderCacheOptions() {
        checkNativeMap$default(this, "getRenderCacheOptions", false, 2, null);
        RenderCacheOptions renderCacheOptions = this.nativeMap.getRenderCacheOptions();
        Intrinsics.i(renderCacheOptions, "nativeMap.renderCacheOptions");
        return renderCacheOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: getRenderHandler$sdk_publicRelease, reason: from getter */
    public final Handler getRenderHandler() {
        return this.renderHandler;
    }

    public final boolean getRenderWorldCopies() {
        checkNativeMap$default(this, "getRenderWorldCopies", false, 2, null);
        return this.nativeMap.getRenderWorldCopies();
    }

    @NotNull
    public final ResourceOptions getResourceOptions() {
        checkNativeMap$default(this, "getResourceOptions", false, 2, null);
        ResourceOptions resourceOptions = this.nativeMap.getResourceOptions();
        Intrinsics.i(resourceOptions, "nativeMap.resourceOptions");
        return resourceOptions;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    @NotNull
    public Size getSize() {
        checkNativeMap$default(this, "getSize", false, 2, null);
        Size size = this.nativeMap.getSize();
        Intrinsics.i(size, "nativeMap.size");
        return size;
    }

    public final void getStyle(@NotNull Style.OnStyleLoaded onStyleLoaded) {
        Intrinsics.j(onStyleLoaded, "onStyleLoaded");
        Unit unit = null;
        checkNativeMap$default(this, "getStyle", false, 2, null);
        Style style = this.style;
        if (style != null) {
            onStyleLoaded.onStyleLoaded(style);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            this.styleObserver.addGetStyleListener(onStyleLoaded);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getStyle$sdk_publicRelease, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final Expected<String, ViewAnnotationOptions> getViewAnnotationOptions$sdk_publicRelease(@NotNull String identifier) {
        Intrinsics.j(identifier, "identifier");
        checkNativeMap$default(this, "getViewAnnotationOptions", false, 2, null);
        Expected<String, ViewAnnotationOptions> viewAnnotationOptions = this.nativeMap.getViewAnnotationOptions(identifier);
        Intrinsics.i(viewAnnotationOptions, "nativeMap.getViewAnnotationOptions(identifier)");
        return viewAnnotationOptions;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapStyleStateDelegate
    @Deprecated(message = "Use getStyle()?.isStyleLoaded instead.", replaceWith = @ReplaceWith(expression = "getStyle()?.isStyleLoaded", imports = {}))
    public boolean isFullyLoaded() {
        checkNativeMap$default(this, "isFullyLoaded", false, 2, null);
        Style style = this.style;
        if (style == null) {
            return false;
        }
        return style.isStyleLoaded();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public boolean isGestureInProgress() {
        checkNativeMap$default(this, "isGestureInProgress", false, 2, null);
        return this.nativeMap.isGestureInProgress();
    }

    /* JADX INFO: renamed from: isStyleLoadInitiated$sdk_publicRelease, reason: from getter */
    public final boolean getIsStyleLoadInitiated() {
        return this.isStyleLoadInitiated;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public boolean isUserAnimationInProgress() {
        checkNativeMap$default(this, "isUserAnimationInProgress", false, 2, null);
        return this.nativeMap.isUserAnimationInProgress();
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getIsMapValid() {
        return this.isMapValid;
    }

    public final void loadStyle(@NotNull final StyleContract.StyleExtension styleExtension, @Nullable final TransitionOptions transitionOptions, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleExtension, "styleExtension");
        checkNativeMap$default(this, "loadStyle", false, 2, null);
        initializeStyleLoad(onStyleLoaded, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.j
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1830loadStyle$lambda5(styleExtension, transitionOptions, style);
            }
        }, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.l
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1829loadStyle$lambda11(styleExtension, style);
            }
        }, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.k
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1831loadStyle$lambda8(styleExtension, style);
            }
        }, onMapLoadErrorListener);
        if (styleExtension.getStyleUri().length() == 0) {
            this.nativeMap.setStyleJSON(EMPTY_STYLE_JSON);
        } else {
            this.nativeMap.setStyleURI(styleExtension.getStyleUri());
        }
    }

    public final void loadStyleJson(@NotNull String styleJson, @Nullable final TransitionOptions styleTransitionOptions, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleJson, "styleJson");
        checkNativeMap$default(this, "loadStyleJson", false, 2, null);
        initializeStyleLoad$default(this, onStyleLoaded, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.i
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1832loadStyleJson$lambda3(styleTransitionOptions, style);
            }
        }, null, null, onMapLoadErrorListener, 12, null);
        this.nativeMap.setStyleJSON(styleJson);
    }

    public final void loadStyleUri(@NotNull String styleUri, @Nullable final TransitionOptions styleTransitionOptions, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleUri, "styleUri");
        checkNativeMap$default(this, "loadStyleUri", false, 2, null);
        initializeStyleLoad$default(this, onStyleLoaded, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.m
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1833loadStyleUri$lambda1(styleTransitionOptions, style);
            }
        }, null, null, onMapLoadErrorListener, 12, null);
        if (styleUri.length() == 0) {
            this.nativeMap.setStyleJSON(EMPTY_STYLE_JSON);
        } else {
            this.nativeMap.setStyleURI(styleUri);
        }
    }

    public final void onDestroy$sdk_publicRelease() {
        this.cameraAnimationsPlugin = null;
        this.gesturesPlugin = null;
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            this.nativeMap.unsubscribe((Observer) it.next());
        }
        this.observers.clear();
        this.styleObserver.onDestroy();
        this.isMapValid = false;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public ScreenCoordinate pixelForCoordinate(@NotNull Point coordinate) {
        Intrinsics.j(coordinate, "coordinate");
        checkNativeMap$default(this, "pixelForCoordinate", false, 2, null);
        ScreenCoordinate screenCoordinatePixelForCoordinate = this.nativeMap.pixelForCoordinate(coordinate);
        Intrinsics.i(screenCoordinatePixelForCoordinate, "nativeMap.pixelForCoordinate(coordinate)");
        return clampScreenCoordinate(screenCoordinatePixelForCoordinate);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public List<ScreenCoordinate> pixelsForCoordinates(@NotNull List<Point> coordinates) {
        Intrinsics.j(coordinates, "coordinates");
        checkNativeMap$default(this, "pixelsForCoordinates", false, 2, null);
        List<ScreenCoordinate> listPixelsForCoordinates = this.nativeMap.pixelsForCoordinates(CollectionsKt___CollectionsKt.U0(coordinates));
        Intrinsics.i(listPixelsForCoordinates, "nativeMap.pixelsForCoord…rdinates.toMutableList())");
        List<ScreenCoordinate> list = listPixelsForCoordinates;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (ScreenCoordinate it : list) {
            Intrinsics.i(it, "it");
            arrayList.add(clampScreenCoordinate(it));
        }
        return arrayList;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    @NotNull
    public MercatorCoordinate project(@NotNull Point point, double zoomScale) {
        Intrinsics.j(point, "point");
        MercatorCoordinate mercatorCoordinateProject = Projection.project(point, zoomScale);
        Intrinsics.i(mercatorCoordinateProject, "project(point, zoomScale)");
        return mercatorCoordinateProject;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    @NotNull
    public ProjectedMeters projectedMetersForCoordinate(@NotNull Point point) {
        Intrinsics.j(point, "point");
        ProjectedMeters projectedMetersProjectedMetersForCoordinate = Projection.projectedMetersForCoordinate(point);
        Intrinsics.i(projectedMetersProjectedMetersForCoordinate, "projectedMetersForCoordinate(point)");
        return projectedMetersProjectedMetersForCoordinate;
    }

    @Deprecated(message = "The function of queryFeatureExtensions is covered by others.", replaceWith = @ReplaceWith(expression = "getGeoJsonClusterLeaves/getGeoJsonClusterChildren/getGeoJsonClusterExpansionZoom", imports = {}))
    public final void queryFeatureExtensions(@NotNull String sourceIdentifier, @NotNull Feature feature, @NotNull String extension, @NotNull String extensionField, @Nullable HashMap<String, Value> args, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(feature, "feature");
        Intrinsics.j(extension, "extension");
        Intrinsics.j(extensionField, "extensionField");
        Intrinsics.j(callback, "callback");
        checkNativeMap$default(this, "queryFeatureExtensions", false, 2, null);
        this.nativeMap.queryFeatureExtensions(sourceIdentifier, feature, extension, extensionField, args, callback);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(shape), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    public void queryRenderedFeatures(@NotNull List<ScreenCoordinate> shape, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(shape, "shape");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        checkNativeMap("queryRenderedFeatures", false);
        this.nativeMap.queryRenderedFeatures(shape, options, callback);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    public void querySourceFeatures(@NotNull String sourceId, @NotNull SourceQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        checkNativeMap("querySourceFeatures", false);
        this.nativeMap.querySourceFeatures(sourceId, options, callback);
    }

    public final void reduceMemoryUse() {
        checkNativeMap$default(this, "reduceMemoryUse", false, 2, null);
        this.nativeMap.reduceMemoryUse();
    }

    @JvmOverloads
    public final void removeFeatureState(@NotNull String sourceId, @NotNull String featureId) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        removeFeatureState$default(this, sourceId, null, featureId, null, 10, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnCameraChangeListener(@NotNull OnCameraChangeListener onCameraChangeListener) {
        Intrinsics.j(onCameraChangeListener, "onCameraChangeListener");
        checkNativeMap$default(this, "removeOnCameraChangeListener", false, 2, null);
        this.nativeObserver.removeOnCameraChangeListener(onCameraChangeListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnMapIdleListener(@NotNull OnMapIdleListener onMapIdleListener) {
        Intrinsics.j(onMapIdleListener, "onMapIdleListener");
        checkNativeMap$default(this, "removeOnMapIdleListener", false, 2, null);
        this.nativeObserver.removeOnMapIdleListener(onMapIdleListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnMapLoadErrorListener(@NotNull OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(onMapLoadErrorListener, "onMapLoadErrorListener");
        checkNativeMap$default(this, "removeOnMapLoadErrorListener", false, 2, null);
        this.nativeObserver.removeOnMapLoadErrorListener(onMapLoadErrorListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnMapLoadedListener(@NotNull OnMapLoadedListener onMapLoadedListener) {
        Intrinsics.j(onMapLoadedListener, "onMapLoadedListener");
        checkNativeMap$default(this, "removeOnMapLoadedListener", false, 2, null);
        this.nativeObserver.removeOnMapLoadedListener(onMapLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnRenderFrameFinishedListener(@NotNull OnRenderFrameFinishedListener onRenderFrameFinishedListener) {
        Intrinsics.j(onRenderFrameFinishedListener, "onRenderFrameFinishedListener");
        checkNativeMap$default(this, "removeOnRenderFrameFinishedListener", false, 2, null);
        this.nativeObserver.removeOnRenderFrameFinishedListener(onRenderFrameFinishedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnRenderFrameStartedListener(@NotNull OnRenderFrameStartedListener onRenderFrameStartedListener) {
        Intrinsics.j(onRenderFrameStartedListener, "onRenderFrameStartedListener");
        checkNativeMap$default(this, "removeOnRenderFrameStartedListener", false, 2, null);
        this.nativeObserver.removeOnRenderFrameStartedListener(onRenderFrameStartedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnSourceAddedListener(@NotNull OnSourceAddedListener onSourceAddedListener) {
        Intrinsics.j(onSourceAddedListener, "onSourceAddedListener");
        checkNativeMap$default(this, "removeOnSourceAddedListener", false, 2, null);
        this.nativeObserver.removeOnSourceAddedListener(onSourceAddedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnSourceDataLoadedListener(@NotNull OnSourceDataLoadedListener onSourceDataLoadedListener) {
        Intrinsics.j(onSourceDataLoadedListener, "onSourceDataLoadedListener");
        checkNativeMap$default(this, "removeOnSourceDataLoadedListener", false, 2, null);
        this.nativeObserver.removeOnSourceDataLoadedListener(onSourceDataLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnSourceRemovedListener(@NotNull OnSourceRemovedListener onSourceRemovedListener) {
        Intrinsics.j(onSourceRemovedListener, "onSourceRemovedListener");
        checkNativeMap$default(this, "removeOnSourceRemovedListener", false, 2, null);
        this.nativeObserver.removeOnSourceRemovedListener(onSourceRemovedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnStyleDataLoadedListener(@NotNull OnStyleDataLoadedListener onStyleDataLoadedListener) {
        Intrinsics.j(onStyleDataLoadedListener, "onStyleDataLoadedListener");
        checkNativeMap$default(this, "removeOnStyleDataLoadedListener", false, 2, null);
        this.nativeObserver.removeOnStyleDataLoadedListener(onStyleDataLoadedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnStyleImageMissingListener(@NotNull OnStyleImageMissingListener onStyleImageMissingListener) {
        Intrinsics.j(onStyleImageMissingListener, "onStyleImageMissingListener");
        checkNativeMap$default(this, "removeOnStyleImageMissingListener", false, 2, null);
        this.nativeObserver.removeOnStyleImageMissingListener(onStyleImageMissingListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnStyleImageUnusedListener(@NotNull OnStyleImageUnusedListener onStyleImageUnusedListener) {
        Intrinsics.j(onStyleImageUnusedListener, "onStyleImageUnusedListener");
        checkNativeMap$default(this, "removeOnStyleImageUnusedListener", false, 2, null);
        this.nativeObserver.removeOnStyleImageUnusedListener(onStyleImageUnusedListener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapListenerDelegate
    public void removeOnStyleLoadedListener(@NotNull OnStyleLoadedListener onStyleLoadedListener) {
        Intrinsics.j(onStyleLoadedListener, "onStyleLoadedListener");
        checkNativeMap$default(this, "removeOnStyleLoadedListener", false, 2, null);
        this.nativeObserver.removeOnStyleLoadedListener(onStyleLoadedListener);
    }

    @NotNull
    public final Expected<String, None> removeViewAnnotation$sdk_publicRelease(@NotNull String viewId) {
        Intrinsics.j(viewId, "viewId");
        checkNativeMap$default(this, "removeViewAnnotation", false, 2, null);
        Expected<String, None> expectedRemoveViewAnnotation = this.nativeMap.removeViewAnnotation(viewId);
        Intrinsics.i(expectedRemoveViewAnnotation, "nativeMap.removeViewAnnotation(viewId)");
        return expectedRemoveViewAnnotation;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public Expected<String, None> setBounds(@NotNull CameraBoundsOptions options) {
        Intrinsics.j(options, "options");
        checkNativeMap$default(this, "setBounds", false, 2, null);
        Expected<String, None> bounds = this.nativeMap.setBounds(options);
        Intrinsics.i(bounds, "nativeMap.setBounds(options)");
        return bounds;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    public void setCamera(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        checkNativeMap$default(this, "setCamera", false, 2, null);
        this.nativeMap.setCamera(cameraOptions);
    }

    public final void setCameraAnimationPlugin$sdk_publicRelease(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
        Intrinsics.j(cameraAnimationsPlugin, "cameraAnimationsPlugin");
        if (cameraAnimationsPlugin instanceof CameraAnimationsPluginImpl) {
            this.cameraAnimationsPlugin = cameraAnimationsPlugin;
        } else {
            MapboxLogger.logW(TAG, "MapboxMap camera extension functions could work only with Mapbox developed plugin!");
        }
    }

    public final void setCameraAnimationsPlugin$sdk_publicRelease(@Nullable CameraAnimationsPlugin cameraAnimationsPlugin) {
        this.cameraAnimationsPlugin = cameraAnimationsPlugin;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public void setConstrainMode(@NotNull ConstrainMode constrainMode) {
        Intrinsics.j(constrainMode, "constrainMode");
        checkNativeMap$default(this, "setConstrainMode", false, 2, null);
        this.nativeMap.setConstrainMode(constrainMode);
    }

    public final void setDebug(@NotNull List<? extends MapDebugOptions> debugOptions, boolean enabled) {
        Intrinsics.j(debugOptions, "debugOptions");
        checkNativeMap$default(this, "setDebug", false, 2, null);
        this.nativeMap.setDebug(debugOptions, enabled);
    }

    @JvmOverloads
    public final void setFeatureState(@NotNull String sourceId, @NotNull String featureId, @NotNull Value state) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(state, "state");
        setFeatureState$default(this, sourceId, null, featureId, state, 2, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public void setGestureInProgress(boolean inProgress) {
        checkNativeMap$default(this, "setGestureInProgress", false, 2, null);
        this.nativeMap.setGestureInProgress(inProgress);
    }

    public final void setGesturesAnimationPlugin$sdk_publicRelease(@NotNull GesturesPlugin gesturesPlugin) {
        Intrinsics.j(gesturesPlugin, "gesturesPlugin");
        if (gesturesPlugin instanceof GesturesPluginImpl) {
            this.gesturesPlugin = gesturesPlugin;
        } else {
            MapboxLogger.logW(TAG, "MapboxMap gestures extension functions could work only with Mapbox developed plugin!");
        }
    }

    public final void setGesturesPlugin$sdk_publicRelease(@Nullable GesturesPlugin gesturesPlugin) {
        this.gesturesPlugin = gesturesPlugin;
    }

    @MapboxExperimental
    public final void setMemoryBudget(@Nullable MapMemoryBudget memoryBudget) {
        checkNativeMap$default(this, "setMemoryBudget", false, 2, null);
        this.nativeMap.setMemoryBudget(memoryBudget);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public void setNorthOrientation(@NotNull NorthOrientation northOrientation) {
        Intrinsics.j(northOrientation, "northOrientation");
        checkNativeMap$default(this, "setNorthOrientation", false, 2, null);
        this.nativeMap.setNorthOrientation(northOrientation);
    }

    public final void setPrefetchZoomDelta(byte delta) {
        checkNativeMap$default(this, "setPrefetchZoomDelta", false, 2, null);
        this.nativeMap.setPrefetchZoomDelta(delta);
    }

    @MapboxExperimental
    public final void setRenderCacheOptions(@NotNull RenderCacheOptions options) {
        Intrinsics.j(options, "options");
        Unit unit = null;
        checkNativeMap$default(this, "setRenderCacheOptions", false, 2, null);
        Integer size = options.getSize();
        if (size != null) {
            MapInterface mapInterface = this.nativeMap;
            if (size.intValue() < 0) {
                throw new IllegalArgumentException("Render cache size must be >= 0!");
            }
            mapInterface.setRenderCacheOptions(options);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            this.nativeMap.setRenderCacheOptions(RenderCacheOptionsExtKt.setDisabled(new RenderCacheOptions.Builder()).build());
        }
    }

    public final void setRenderHandler$sdk_publicRelease(@Nullable Handler handler) {
        this.renderHandler = handler;
    }

    public final void setRenderWorldCopies(boolean renderWorldCopies) {
        checkNativeMap$default(this, "setRenderWorldCopies", false, 2, null);
        this.nativeMap.setRenderWorldCopies(renderWorldCopies);
    }

    public final void setStyle$sdk_publicRelease(@Nullable Style style) {
        this.style = style;
    }

    public final void setStyleLoadInitiated$sdk_publicRelease(boolean z6) {
        this.isStyleLoadInitiated = z6;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public void setUserAnimationInProgress(boolean inProgress) {
        checkNativeMap$default(this, "setUserAnimationInProgress", false, 2, null);
        this.nativeMap.setUserAnimationInProgress(inProgress);
    }

    public final void setViewAnnotationPositionsUpdateListener$sdk_publicRelease(@Nullable ViewAnnotationPositionsUpdateListener listener) {
        checkNativeMap$default(this, "setViewAnnotationPositionsUpdateListener", false, 2, null);
        this.nativeMap.setViewAnnotationPositionsUpdateListener(listener);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapTransformDelegate
    public void setViewportMode(@NotNull ViewportMode viewportMode) {
        Intrinsics.j(viewportMode, "viewportMode");
        checkNativeMap$default(this, "setViewportMode", false, 2, null);
        this.nativeMap.setViewportMode(viewportMode);
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void subscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        checkNativeMap$default(this, "subscribe", false, 2, null);
        if (this.observers.add(observer)) {
            this.nativeMap.subscribe(observer, events);
        }
    }

    @MapboxExperimental
    @NotNull
    public final List<CanonicalTileID> tileCover(@NotNull TileCoverOptions tileCoverOptions, @Nullable CameraOptions cameraOptions) {
        Intrinsics.j(tileCoverOptions, "tileCoverOptions");
        List<CanonicalTileID> listTileCover = this.nativeMap.tileCover(tileCoverOptions, cameraOptions);
        Intrinsics.i(listTileCover, "nativeMap.tileCover(tile…erOptions, cameraOptions)");
        return listTileCover;
    }

    public final void triggerRepaint() {
        checkNativeMap$default(this, "triggerRepaint", false, 2, null);
        this.nativeMap.triggerRepaint();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    @NotNull
    public Point unproject(@NotNull MercatorCoordinate coordinate, double zoomScale) {
        Intrinsics.j(coordinate, "coordinate");
        Point pointUnproject = Projection.unproject(coordinate, zoomScale);
        Intrinsics.i(pointUnproject, "unproject(coordinate, zoomScale)");
        return pointUnproject;
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        checkNativeMap$default(this, "unsubscribe", false, 2, null);
        if (this.observers.remove(observer)) {
            this.nativeMap.unsubscribe(observer, events);
        }
    }

    @NotNull
    public final Expected<String, None> updateViewAnnotation$sdk_publicRelease(@NotNull String viewId, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(viewId, "viewId");
        Intrinsics.j(options, "options");
        checkNativeMap$default(this, "updateViewAnnotation", false, 2, null);
        Expected<String, None> expectedUpdateViewAnnotation = this.nativeMap.updateViewAnnotation(viewId, options);
        Intrinsics.i(expectedUpdateViewAnnotation, "nativeMap.updateViewAnnotation(viewId, options)");
        return expectedUpdateViewAnnotation;
    }

    public static /* synthetic */ void loadStyle$default(MapboxMap mapboxMap, StyleContract.StyleExtension styleExtension, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 4) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyle(styleExtension, onStyleLoaded, onMapLoadErrorListener);
    }

    public static /* synthetic */ void loadStyleJson$default(MapboxMap mapboxMap, String str, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 4) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyleJson(str, onStyleLoaded, onMapLoadErrorListener);
    }

    public static /* synthetic */ void loadStyleUri$default(MapboxMap mapboxMap, String str, Style.OnStyleLoaded onStyleLoaded, OnMapLoadErrorListener onMapLoadErrorListener, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            onStyleLoaded = null;
        }
        if ((i7 & 4) != 0) {
            onMapLoadErrorListener = null;
        }
        mapboxMap.loadStyleUri(str, onStyleLoaded, onMapLoadErrorListener);
    }

    public final void clearData(@NotNull AsyncOperationResultCallback callback) {
        Intrinsics.j(callback, "callback");
        checkNativeMap$default(this, "clearData", false, 2, null);
        Map.clearData(this.nativeMap.getResourceOptions(), callback);
    }

    @JvmOverloads
    public final void getFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @NotNull QueryFeatureStateCallback callback) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(callback, "callback");
        checkNativeMap$default(this, "getFeatureState", false, 2, null);
        this.nativeMap.getFeatureState(sourceId, sourceLayerId, featureId, callback);
    }

    @JvmOverloads
    public final void getGeoJsonClusterLeaves(@NotNull String sourceIdentifier, @NotNull Feature cluster, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(cluster, "cluster");
        Intrinsics.j(callback, "callback");
        getGeoJsonClusterLeaves$default(this, sourceIdentifier, cluster, 0L, 0L, callback, 12, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapProjectionDelegate
    public double getMetersPerPixelAtLatitude(double latitude) {
        return Projection.getMetersPerPixelAtLatitude(latitude, getCameraState().getZoom());
    }

    @JvmOverloads
    public final void removeFeatureState(@NotNull String sourceId, @Nullable String str, @NotNull String featureId) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        removeFeatureState$default(this, sourceId, str, featureId, null, 8, null);
    }

    @JvmOverloads
    public final void setFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @NotNull Value state) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(state, "state");
        checkNativeMap$default(this, "setFeatureState", false, 2, null);
        this.nativeMap.setFeatureState(sourceId, sourceLayerId, featureId, state);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    @NotNull
    public CameraOptions cameraForCoordinates(@NotNull List<Point> coordinates, @NotNull CameraOptions camera, @NotNull ScreenBox box) {
        Intrinsics.j(coordinates, "coordinates");
        Intrinsics.j(camera, "camera");
        Intrinsics.j(box, "box");
        checkNativeMap$default(this, "cameraForCoordinates", false, 2, null);
        CameraOptions cameraOptionsCameraForCoordinates = this.nativeMap.cameraForCoordinates(coordinates, camera, box);
        Intrinsics.i(cameraOptionsCameraForCoordinates, "nativeMap.cameraForCoord…coordinates, camera, box)");
        return cameraOptionsCameraForCoordinates;
    }

    @JvmOverloads
    public final void getGeoJsonClusterLeaves(@NotNull String sourceIdentifier, @NotNull Feature cluster, long limit, long offset, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(cluster, "cluster");
        Intrinsics.j(callback, "callback");
        queryFeatureExtensions(sourceIdentifier, cluster, QFE_SUPER_CLUSTER, QFE_LEAVES, kotlin.collections.t.k(TuplesKt.a(QFE_LIMIT, new Value(limit)), TuplesKt.a("offset", new Value(offset))), callback);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(box), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    public void queryRenderedFeatures(@NotNull ScreenBox box, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(box, "box");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        checkNativeMap("queryRenderedFeatures", false);
        this.nativeMap.queryRenderedFeatures(box, options, callback);
    }

    @JvmOverloads
    public final void removeFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @Nullable String stateKey) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        checkNativeMap$default(this, "removeFeatureState", false, 2, null);
        this.nativeMap.removeFeatureState(sourceId, sourceLayerId, featureId, stateKey);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate
    public void setCamera(@NotNull FreeCameraOptions freeCameraOptions) {
        Intrinsics.j(freeCameraOptions, "freeCameraOptions");
        checkNativeMap$default(this, "setCamera", false, 2, null);
        this.nativeMap.setCamera(freeCameraOptions);
    }

    @Nullable
    public final Style getStyle() {
        checkNativeMap$default(this, "getStyle", false, 2, null);
        return this.style;
    }

    public final void loadStyleJson(@NotNull String styleJson, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleJson, "styleJson");
        loadStyleJson(styleJson, null, onStyleLoaded, onMapLoadErrorListener);
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer) {
        Intrinsics.j(observer, "observer");
        checkNativeMap$default(this, "unsubscribe", false, 2, null);
        if (this.observers.remove(observer)) {
            this.nativeMap.unsubscribe(observer);
        }
    }

    public final void loadStyleJson(@NotNull String styleJson, @NotNull Style.OnStyleLoaded onStyleLoaded) {
        Intrinsics.j(styleJson, "styleJson");
        Intrinsics.j(onStyleLoaded, "onStyleLoaded");
        loadStyleJson(styleJson, null, onStyleLoaded, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    @Deprecated(message = "Should be replaced overloaded function taking RenderedQueryGeometry and returning cancelable", replaceWith = @ReplaceWith(expression = "queryRenderedFeatures(RenderedQueryGeometry(pixel), options, callback)", imports = {"com.mapbox.maps.RenderedQueryGeometry"}))
    public void queryRenderedFeatures(@NotNull ScreenCoordinate pixel, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(pixel, "pixel");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        checkNativeMap("queryRenderedFeatures", false);
        this.nativeMap.queryRenderedFeatures(pixel, options, callback);
    }

    public final void loadStyleJson(@NotNull String styleJson) {
        Intrinsics.j(styleJson, "styleJson");
        checkNativeMap$default(this, "loadStyleJson", false, 2, null);
        loadStyleJson(styleJson, null, null, null);
    }

    public final void loadStyleUri(@NotNull String styleUri, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleUri, "styleUri");
        loadStyleUri(styleUri, null, onStyleLoaded, onMapLoadErrorListener);
    }

    public MapboxMap(@NotNull MapInterface nativeMap, @NotNull NativeObserver nativeObserver, float f7) {
        Intrinsics.j(nativeMap, "nativeMap");
        Intrinsics.j(nativeObserver, "nativeObserver");
        this.isMapValid = true;
        this.observers = new CopyOnWriteArraySet<>();
        this.nativeMap = nativeMap;
        this.nativeObserver = nativeObserver;
        this.styleObserver = new StyleObserver(nativeMap, new Style.OnStyleLoaded() { // from class: com.mapbox.maps.n
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapboxMap.m1828_init_$lambda0(this.f45070a, style);
            }
        }, nativeObserver, f7);
    }

    public final void loadStyleUri(@NotNull String styleUri, @NotNull Style.OnStyleLoaded onStyleLoaded) {
        Intrinsics.j(styleUri, "styleUri");
        Intrinsics.j(onStyleLoaded, "onStyleLoaded");
        loadStyleUri(styleUri, null, onStyleLoaded, null);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate
    @NotNull
    public Cancelable queryRenderedFeatures(@NotNull RenderedQueryGeometry geometry, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        checkNativeMap("queryRenderedFeatures", false);
        Cancelable cancelableQueryRenderedFeatures = this.nativeMap.queryRenderedFeatures(geometry, options, callback);
        Intrinsics.i(cancelableQueryRenderedFeatures, "nativeMap.queryRenderedF…metry, options, callback)");
        return cancelableQueryRenderedFeatures;
    }

    public final void loadStyleUri(@NotNull String styleUri) {
        Intrinsics.j(styleUri, "styleUri");
        loadStyleUri(styleUri, null, null, null);
    }

    public final void loadStyle(@NotNull StyleContract.StyleExtension styleExtension, @Nullable Style.OnStyleLoaded onStyleLoaded, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleExtension, "styleExtension");
        loadStyle(styleExtension, null, onStyleLoaded, onMapLoadErrorListener);
    }

    public final void loadStyle(@NotNull StyleContract.StyleExtension styleExtension, @NotNull Style.OnStyleLoaded onStyleLoaded) {
        Intrinsics.j(styleExtension, "styleExtension");
        Intrinsics.j(onStyleLoaded, "onStyleLoaded");
        loadStyle(styleExtension, null, onStyleLoaded, null);
    }

    public final void loadStyle(@NotNull StyleContract.StyleExtension styleExtension) {
        Intrinsics.j(styleExtension, "styleExtension");
        loadStyle(styleExtension, null, null, null);
    }
}
