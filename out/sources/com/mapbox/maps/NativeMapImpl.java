package com.mapbox.maps;

import com.blankj.utilcode.util.ToastUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005J.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016JZ\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J&\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010(\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0016J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0013H\u0016J$\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u0016\u001a\u000200H\u0016J1\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0002\u0010:J&\u0010;\u001a\u0002022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020AH\u0016J7\u0010;\u001a\u0002022\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0002\u0010BJ1\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020E2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0002\u0010FJ\u0010\u0010G\u001a\u0002042\u0006\u0010H\u001a\u000202H\u0016J\u0010\u0010I\u001a\u0002042\u0006\u0010H\u001a\u000202H\u0016J\u0010\u0010J\u001a\u00020K2\u0006\u0010?\u001a\u000202H\u0016J\u0010\u0010L\u001a\u00020K2\u0006\u0010H\u001a\u000202H\u0016J\u0010\u0010M\u001a\u00020>2\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020OH\u0016J\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020>0\"2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020O0\"H\u0016J\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0=2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020O0=H\u0016J\b\u0010V\u001a\u00020WH\u0016J\b\u0010X\u001a\u00020WH\u0016J\b\u0010Y\u001a\u00020WH\u0016J\u0010\u0010Z\u001a\u00020W2\u0006\u0010[\u001a\u00020OH\u0016J\b\u0010\\\u001a\u00020]H\u0016J\b\u0010^\u001a\u00020_H\u0016J\u000e\u0010`\u001a\b\u0012\u0004\u0012\u00020a0=H\u0016J\u0018\u0010b\u001a\u0002022\u0006\u0010c\u001a\u00020O2\u0006\u0010d\u001a\u00020OH\u0016J\u0017\u0010e\u001a\u0004\u0018\u0001082\u0006\u0010[\u001a\u00020>H\u0016¢\u0006\u0002\u0010fJ*\u0010g\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010h\u001a\u0004\u0018\u00010\n2\u0006\u0010i\u001a\u00020\n2\u0006\u0010j\u001a\u00020kH\u0016J\b\u0010l\u001a\u00020mH\u0016J\b\u0010n\u001a\u00020oH\u0016J\b\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u00020sH\u0016J\b\u0010t\u001a\u00020 H\u0016J\b\u0010u\u001a\u00020vH\u0016J\b\u0010w\u001a\u00020xH\u0016J\u0010\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\nH\u0016J\b\u0010|\u001a\u000202H\u0016J\u0012\u0010}\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010~\u001a\u00020\nH\u0016J\u001c\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0019\u0010\u0080\u0001\u001a\u00020z2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010{\u001a\u00020\nH\u0016J\u0010\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010=H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020z2\u0006\u0010{\u001a\u00020\nH\u0016J\u001a\u0010\u0083\u0001\u001a\u00020z2\u0007\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010{\u001a\u00020\nH\u0016J\u0010\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\"H\u0016J\u0011\u0010\u0086\u0001\u001a\u00020z2\u0006\u0010{\u001a\u00020\nH\u0016J\u001d\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0019\u0010\u0088\u0001\u001a\u00020z2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010{\u001a\u00020\nH\u0016J\u0010\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010=H\u0016J\u0011\u0010\u008a\u0001\u001a\u00020z2\u0006\u0010{\u001a\u00020\nH\u0016J\n\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0016J\t\u0010\u008d\u0001\u001a\u00020\nH\u0016J\u001d\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002000\t2\u0006\u0010/\u001a\u00020\nH\u0016J\u0011\u0010\u008f\u0001\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\nH\u0016J\u0011\u0010\u0090\u0001\u001a\u00020 2\u0006\u0010*\u001a\u00020\nH\u0016J%\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u00103\u001a\u000204H\u0016J'\u0010\u0092\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020 H\u0016J\t\u0010\u0096\u0001\u001a\u00020 H\u0016J\u001d\u0010\u0097\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 0\t2\u0006\u0010\f\u001a\u00020\nH\u0016J\t\u0010\u0098\u0001\u001a\u00020 H\u0016J\t\u0010\u0099\u0001\u001a\u00020 H\u0016J'\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0011\u0010\u009b\u0001\u001a\u00020O2\u0006\u0010R\u001a\u00020>H\u0016J\u001e\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020O0\"2\r\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020>0\"H\u0016Jb\u0010\u009e\u0001\u001a\u00020W2\u0007\u0010\u009f\u0001\u001a\u00020\n2\b\u0010 \u0001\u001a\u00030¡\u00012\u0007\u0010¢\u0001\u001a\u00020\n2\u0007\u0010£\u0001\u001a\u00020\n2)\u0010¤\u0001\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010¥\u0001j\u0011\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`¦\u00012\u0007\u0010j\u001a\u00030§\u0001H\u0016J%\u0010¨\u0001\u001a\u00030©\u00012\u0007\u0010D\u001a\u00030ª\u00012\u0007\u0010\u0016\u001a\u00030«\u00012\u0007\u0010j\u001a\u00030¬\u0001H\u0016J$\u0010¨\u0001\u001a\u00020W2\u0007\u0010\u00ad\u0001\u001a\u00020A2\u0007\u0010\u0016\u001a\u00030«\u00012\u0007\u0010j\u001a\u00030¬\u0001H\u0016J#\u0010¨\u0001\u001a\u00020W2\u0006\u0010R\u001a\u00020O2\u0007\u0010\u0016\u001a\u00030«\u00012\u0007\u0010j\u001a\u00030¬\u0001H\u0016J*\u0010¨\u0001\u001a\u00020W2\r\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020O0\"2\u0007\u0010\u0016\u001a\u00030«\u00012\u0007\u0010j\u001a\u00030¬\u0001H\u0016J#\u0010¯\u0001\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020\n2\u0007\u0010\u0016\u001a\u00030°\u00012\u0007\u0010j\u001a\u00030¬\u0001H\u0016J\t\u0010±\u0001\u001a\u00020WH\u0016J.\u0010²\u0001\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010h\u001a\u0004\u0018\u00010\n2\u0006\u0010i\u001a\u00020\n2\t\u0010³\u0001\u001a\u0004\u0018\u00010\nH\u0016J\u001d\u0010´\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\nH\u0016J\u001d\u0010µ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0016J\u001d\u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010*\u001a\u00020\nH\u0016J\u001d\u0010·\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u001d\u0010¸\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010/\u001a\u00020\nH\u0016J\t\u0010¹\u0001\u001a\u00020WH\u0016J\u001f\u0010º\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010»\u0001\u001a\u00030¼\u0001H\u0016J\u0011\u0010½\u0001\u001a\u00020W2\u0006\u0010H\u001a\u000202H\u0016J\u0011\u0010½\u0001\u001a\u00020W2\u0006\u0010\u0016\u001a\u00020mH\u0016J\u0013\u0010¾\u0001\u001a\u00020W2\b\u0010¿\u0001\u001a\u00030À\u0001H\u0016J!\u0010Á\u0001\u001a\u00020W2\r\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u00020a0=2\u0007\u0010Ã\u0001\u001a\u00020 H\u0016J,\u0010Ä\u0001\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010h\u001a\u0004\u0018\u00010\n2\u0006\u0010i\u001a\u00020\n2\u0007\u0010Å\u0001\u001a\u00020\u0013H\u0016J\u0012\u0010Æ\u0001\u001a\u00020W2\u0007\u0010Ç\u0001\u001a\u00020 H\u0016J\u0015\u0010È\u0001\u001a\u00020W2\n\u0010É\u0001\u001a\u0005\u0018\u00010Ê\u0001H\u0016J\u0013\u0010Ë\u0001\u001a\u00020W2\b\u0010Ì\u0001\u001a\u00030Í\u0001H\u0016J\u0012\u0010Î\u0001\u001a\u00020W2\u0007\u0010Ï\u0001\u001a\u00020qH\u0016J\u0011\u0010Ð\u0001\u001a\u00020W2\u0006\u0010\u0016\u001a\u00020sH\u0016J\u0012\u0010Ñ\u0001\u001a\u00020W2\u0007\u0010Ò\u0001\u001a\u00020 H\u0016J\u0012\u0010Ó\u0001\u001a\u00020W2\u0007\u0010Ô\u0001\u001a\u00020xH\u0016J\u001d\u0010Õ\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010Ö\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J7\u0010Ø\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u000e\u0010Ù\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010\"H\u0016J'\u0010Ú\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010Û\u0001\u001a\u00030Ü\u0001H\u0017J0\u0010Ú\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0007\u0010Ý\u0001\u001a\u00020\n2\b\u0010Û\u0001\u001a\u00030Ü\u0001H\u0016J\u0012\u0010Þ\u0001\u001a\u00020W2\u0007\u0010ß\u0001\u001a\u00020\nH\u0016J%\u0010à\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J.\u0010á\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J\u001e\u0010â\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010ã\u0001\u001a\u00020\u0013H\u0016J&\u0010ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J/\u0010ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J\u001e\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0007\u0010æ\u0001\u001a\u00020\u0013H\u0016J\u001d\u0010ç\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010è\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J%\u0010é\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J.\u0010ê\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J\u001d\u0010ë\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010{\u001a\u00020\n2\u0007\u0010×\u0001\u001a\u00020\u0013H\u0016J\u0013\u0010í\u0001\u001a\u00020W2\b\u0010î\u0001\u001a\u00030\u008c\u0001H\u0016J\u0012\u0010ï\u0001\u001a\u00020W2\u0007\u0010ð\u0001\u001a\u00020\nH\u0016J\u0012\u0010ñ\u0001\u001a\u00020W2\u0007\u0010ò\u0001\u001a\u00020 H\u0016J\u0015\u0010ó\u0001\u001a\u00020W2\n\u0010ô\u0001\u001a\u0005\u0018\u00010õ\u0001H\u0016J\u0013\u0010ö\u0001\u001a\u00020W2\b\u0010÷\u0001\u001a\u00030ø\u0001H\u0016J\u0011\u0010ù\u0001\u001a\u00020 2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0011\u0010ú\u0001\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\"\u0010û\u0001\u001a\u00020W2\b\u0010ü\u0001\u001a\u00030ý\u00012\r\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0016J$\u0010ÿ\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\"2\b\u0010\u0080\u0002\u001a\u00030\u0081\u00022\b\u0010H\u001a\u0004\u0018\u000102H\u0016J\t\u0010\u0082\u0002\u001a\u00020WH\u0016J\u0013\u0010\u0083\u0002\u001a\u00020W2\b\u0010ü\u0001\u001a\u00030ý\u0001H\u0016J\"\u0010\u0083\u0002\u001a\u00020W2\b\u0010ü\u0001\u001a\u00030ý\u00012\r\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0016J%\u0010\u0084\u0002\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J%\u0010\u0085\u0002\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u0016\u001a\u000200H\u0016R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0086\u0002"}, d2 = {"Lcom/mapbox/maps/NativeMapImpl;", "Lcom/mapbox/maps/MapInterface;", "Lcom/mapbox/maps/StyleManagerInterface;", "Lcom/mapbox/maps/ObservableInterface;", "map", "(Lcom/mapbox/maps/MapInterface;)V", "getMap", "()Lcom/mapbox/maps/MapInterface;", "addPersistentStyleCustomLayer", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "layerId", "layerHost", "Lcom/mapbox/maps/CustomLayerHost;", "layerPosition", "Lcom/mapbox/maps/LayerPosition;", "addPersistentStyleLayer", "properties", "Lcom/mapbox/bindgen/Value;", "addStyleCustomGeometrySource", "sourceId", "options", "Lcom/mapbox/maps/CustomGeometrySourceOptions;", "addStyleCustomLayer", "addStyleImage", "imageId", "scale", "", "image", "Lcom/mapbox/maps/Image;", "sdf", "", "stretchX", "", "Lcom/mapbox/maps/ImageStretches;", "stretchY", "content", "Lcom/mapbox/maps/ImageContent;", "addStyleLayer", "parameters", "addStyleModel", "modelId", "modelUri", "addStyleSource", "source", "addViewAnnotation", "identifier", "Lcom/mapbox/maps/ViewAnnotationOptions;", "cameraForCoordinateBounds", "Lcom/mapbox/maps/CameraOptions;", "coordinateBounds", "Lcom/mapbox/maps/CoordinateBounds;", "edgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "zoom", "", "pitch", "(Lcom/mapbox/maps/CoordinateBounds;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForCoordinates", "points", "", "Lcom/mapbox/geojson/Point;", "camera", "box", "Lcom/mapbox/maps/ScreenBox;", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForGeometry", "geometry", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/geojson/Geometry;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "coordinateBoundsForCamera", "cameraOptions", "coordinateBoundsForCameraUnwrapped", "coordinateBoundsZoomForCamera", "Lcom/mapbox/maps/CoordinateBoundsZoom;", "coordinateBoundsZoomForCameraUnwrapped", "coordinateForPixel", "screenCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "coordinateInfoForPixel", "Lcom/mapbox/maps/CoordinateInfo;", "pixel", "coordinatesForPixels", "pixels", "coordinatesInfoForPixels", "createRenderer", "", "destroyRenderer", "dragEnd", "dragStart", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "getBounds", "Lcom/mapbox/maps/CameraBounds;", "getCameraState", "Lcom/mapbox/maps/CameraState;", "getDebug", "Lcom/mapbox/maps/MapDebugOptions;", "getDragCameraOptions", "fromPoint", "toPoint", "getElevation", "(Lcom/mapbox/geojson/Point;)Ljava/lang/Double;", "getFeatureState", "sourceLayerId", "featureId", "callback", "Lcom/mapbox/maps/QueryFeatureStateCallback;", "getFreeCameraOptions", "Lcom/mapbox/maps/FreeCameraOptions;", "getMapOptions", "Lcom/mapbox/maps/MapOptions;", "getPrefetchZoomDelta", "", "getRenderCacheOptions", "Lcom/mapbox/maps/RenderCacheOptions;", "getRenderWorldCopies", "getResourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "getSize", "Lcom/mapbox/maps/Size;", "getStyleAtmosphereProperty", "Lcom/mapbox/maps/StylePropertyValue;", "property", "getStyleDefaultCamera", "getStyleImage", "getStyleJSON", "getStyleLayerProperties", "getStyleLayerProperty", "getStyleLayers", "Lcom/mapbox/maps/StyleObjectInfo;", "getStyleLightProperty", "id", "getStyleLights", "getStyleProjectionProperty", "getStyleSourceProperties", "getStyleSourceProperty", "getStyleSources", "getStyleTerrainProperty", "getStyleTransition", "Lcom/mapbox/maps/TransitionOptions;", "getStyleURI", "getViewAnnotationOptions", "hasStyleImage", "hasStyleModel", "invalidateStyleCustomGeometrySourceRegion", "invalidateStyleCustomGeometrySourceTile", "tileId", "Lcom/mapbox/maps/CanonicalTileID;", "isGestureInProgress", "isMapLoaded", "isStyleLayerPersistent", "isStyleLoaded", "isUserAnimationInProgress", "moveStyleLayer", "pixelForCoordinate", "pixelsForCoordinates", "coordinates", "queryFeatureExtensions", "sourceIdentifier", "feature", "Lcom/mapbox/geojson/Feature;", "extension", "extensionField", "args", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lcom/mapbox/maps/QueryFeatureExtensionCallback;", "queryRenderedFeatures", "Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/RenderedQueryGeometry;", "Lcom/mapbox/maps/RenderedQueryOptions;", "Lcom/mapbox/maps/QueryFeaturesCallback;", "screenBox", "shape", "querySourceFeatures", "Lcom/mapbox/maps/SourceQueryOptions;", "reduceMemoryUse", "removeFeatureState", "stateKey", "removeStyleImage", "removeStyleLayer", "removeStyleModel", "removeStyleSource", "removeViewAnnotation", "render", "setBounds", "boundOptions", "Lcom/mapbox/maps/CameraBoundsOptions;", "setCamera", "setConstrainMode", "constrainMode", "Lcom/mapbox/maps/ConstrainMode;", "setDebug", "list", "debugActive", "setFeatureState", "state", "setGestureInProgress", "gestureInProgress", "setMemoryBudget", "memoryBudget", "Lcom/mapbox/maps/MapMemoryBudget;", "setNorthOrientation", "northOrientation", "Lcom/mapbox/maps/NorthOrientation;", "setPrefetchZoomDelta", "zoomDelta", "setRenderCacheOptions", "setRenderWorldCopies", "renderWorldCopies", "setSize", "size", "setStyleAtmosphere", "setStyleAtmosphereProperty", EasyDriveProp.VALUE, "setStyleCustomGeometrySourceTileData", "featureCollection", "setStyleGeoJSONSourceData", "data", "Lcom/mapbox/maps/GeoJSONSourceData;", "dataId", "setStyleJSON", "json", "setStyleLayerProperties", "setStyleLayerProperty", "setStyleLight", ToastUtils.MODE.LIGHT, "setStyleLightProperty", "setStyleLights", "lights", "setStyleProjection", "setStyleProjectionProperty", "setStyleSourceProperties", "setStyleSourceProperty", "setStyleTerrain", "setStyleTerrainProperty", "setStyleTransition", "transitionOptions", "setStyleURI", ModelSourceWrapper.URL, "setUserAnimationInProgress", "inProgress", "setViewAnnotationPositionsUpdateListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/ViewAnnotationPositionsUpdateListener;", "setViewportMode", "viewportMode", "Lcom/mapbox/maps/ViewportMode;", "styleLayerExists", "styleSourceExists", "subscribe", "observer", "Lcom/mapbox/maps/Observer;", com.umeng.analytics.pro.f.ax, "tileCover", "tileCoverOptions", "Lcom/mapbox/maps/TileCoverOptions;", "triggerRepaint", "unsubscribe", "updateStyleImageSourceImage", "updateViewAnnotation", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NativeMapImpl implements MapInterface, StyleManagerInterface, ObservableInterface {

    @NotNull
    private final MapInterface map;

    public NativeMapImpl(@NotNull MapInterface map) {
        Intrinsics.j(map, "map");
        this.map = map;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addPersistentStyleCustomLayer(@NotNull String layerId, @NotNull CustomLayerHost layerHost, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(layerHost, "layerHost");
        Expected<String, None> expectedAddPersistentStyleCustomLayer = this.map.addPersistentStyleCustomLayer(layerId, layerHost, layerPosition);
        Intrinsics.i(expectedAddPersistentStyleCustomLayer, "map.addPersistentStyleCu…layerHost, layerPosition)");
        return expectedAddPersistentStyleCustomLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addPersistentStyleLayer(@NotNull Value properties, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(properties, "properties");
        Expected<String, None> expectedAddPersistentStyleLayer = this.map.addPersistentStyleLayer(properties, layerPosition);
        Intrinsics.i(expectedAddPersistentStyleLayer, "map.addPersistentStyleLa…roperties, layerPosition)");
        return expectedAddPersistentStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleCustomGeometrySource(@NotNull String sourceId, @NotNull CustomGeometrySourceOptions options) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(options, "options");
        Expected<String, None> expectedAddStyleCustomGeometrySource = this.map.addStyleCustomGeometrySource(sourceId, options);
        Intrinsics.i(expectedAddStyleCustomGeometrySource, "map.addStyleCustomGeomet…Source(sourceId, options)");
        return expectedAddStyleCustomGeometrySource;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleCustomLayer(@NotNull String layerId, @NotNull CustomLayerHost layerHost, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(layerHost, "layerHost");
        Expected<String, None> expectedAddStyleCustomLayer = this.map.addStyleCustomLayer(layerId, layerHost, layerPosition);
        Intrinsics.i(expectedAddStyleCustomLayer, "map.addStyleCustomLayer(…layerHost, layerPosition)");
        return expectedAddStyleCustomLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleImage(@NotNull String imageId, float scale, @NotNull Image image, boolean sdf, @NotNull List<ImageStretches> stretchX, @NotNull List<ImageStretches> stretchY, @Nullable ImageContent content) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(image, "image");
        Intrinsics.j(stretchX, "stretchX");
        Intrinsics.j(stretchY, "stretchY");
        Expected<String, None> expectedAddStyleImage = this.map.addStyleImage(imageId, scale, image, sdf, stretchX, stretchY, content);
        Intrinsics.i(expectedAddStyleImage, "map.addStyleImage(imageI…etchX, stretchY, content)");
        return expectedAddStyleImage;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleLayer(@NotNull Value parameters, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(parameters, "parameters");
        Expected<String, None> expectedAddStyleLayer = this.map.addStyleLayer(parameters, layerPosition);
        Intrinsics.i(expectedAddStyleLayer, "map.addStyleLayer(parameters, layerPosition)");
        return expectedAddStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleModel(@NotNull String modelId, @NotNull String modelUri) {
        Intrinsics.j(modelId, "modelId");
        Intrinsics.j(modelUri, "modelUri");
        Expected<String, None> expectedAddStyleModel = this.map.addStyleModel(modelId, modelUri);
        Intrinsics.i(expectedAddStyleModel, "map.addStyleModel(modelId, modelUri)");
        return expectedAddStyleModel;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleSource(@NotNull String sourceId, @NotNull Value source) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(source, "source");
        Expected<String, None> expectedAddStyleSource = this.map.addStyleSource(sourceId, source);
        Intrinsics.i(expectedAddStyleSource, "map.addStyleSource(sourceId, source)");
        return expectedAddStyleSource;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Expected<String, None> addViewAnnotation(@NotNull String identifier, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(identifier, "identifier");
        Intrinsics.j(options, "options");
        Expected<String, None> expectedAddViewAnnotation = this.map.addViewAnnotation(identifier, options);
        Intrinsics.i(expectedAddViewAnnotation, "map.addViewAnnotation(identifier, options)");
        return expectedAddViewAnnotation;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraOptions cameraForCoordinateBounds(@NotNull CoordinateBounds coordinateBounds, @NotNull EdgeInsets edgeInsets, @Nullable Double zoom, @Nullable Double pitch) {
        Intrinsics.j(coordinateBounds, "coordinateBounds");
        Intrinsics.j(edgeInsets, "edgeInsets");
        CameraOptions cameraOptionsCameraForCoordinateBounds = this.map.cameraForCoordinateBounds(coordinateBounds, edgeInsets, zoom, pitch);
        Intrinsics.i(cameraOptionsCameraForCoordinateBounds, "map.cameraForCoordinateB… edgeInsets, zoom, pitch)");
        return cameraOptionsCameraForCoordinateBounds;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraOptions cameraForCoordinates(@NotNull List<Point> points, @NotNull EdgeInsets edgeInsets, @Nullable Double zoom, @Nullable Double pitch) {
        Intrinsics.j(points, "points");
        Intrinsics.j(edgeInsets, "edgeInsets");
        CameraOptions cameraOptionsCameraForCoordinates = this.map.cameraForCoordinates(points, edgeInsets, zoom, pitch);
        Intrinsics.i(cameraOptionsCameraForCoordinates, "map.cameraForCoordinates… edgeInsets, zoom, pitch)");
        return cameraOptionsCameraForCoordinates;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraOptions cameraForGeometry(@NotNull Geometry geometry, @NotNull EdgeInsets edgeInsets, @Nullable Double zoom, @Nullable Double pitch) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(edgeInsets, "edgeInsets");
        CameraOptions cameraOptionsCameraForGeometry = this.map.cameraForGeometry(geometry, edgeInsets, zoom, pitch);
        Intrinsics.i(cameraOptionsCameraForGeometry, "map.cameraForGeometry(ge… edgeInsets, zoom, pitch)");
        return cameraOptionsCameraForGeometry;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CoordinateBounds coordinateBoundsForCamera(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = this.map.coordinateBoundsForCamera(cameraOptions);
        Intrinsics.i(coordinateBoundsCoordinateBoundsForCamera, "map.coordinateBoundsForCamera(cameraOptions)");
        return coordinateBoundsCoordinateBoundsForCamera;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CoordinateBounds coordinateBoundsForCameraUnwrapped(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = this.map.coordinateBoundsForCamera(cameraOptions);
        Intrinsics.i(coordinateBoundsCoordinateBoundsForCamera, "map.coordinateBoundsForCamera(cameraOptions)");
        return coordinateBoundsCoordinateBoundsForCamera;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CoordinateBoundsZoom coordinateBoundsZoomForCamera(@NotNull CameraOptions camera) {
        Intrinsics.j(camera, "camera");
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCamera = this.map.coordinateBoundsZoomForCamera(camera);
        Intrinsics.i(coordinateBoundsZoomCoordinateBoundsZoomForCamera, "map.coordinateBoundsZoomForCamera(camera)");
        return coordinateBoundsZoomCoordinateBoundsZoomForCamera;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        CoordinateBoundsZoom coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped = this.map.coordinateBoundsZoomForCameraUnwrapped(cameraOptions);
        Intrinsics.i(coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped, "map.coordinateBoundsZoom…aUnwrapped(cameraOptions)");
        return coordinateBoundsZoomCoordinateBoundsZoomForCameraUnwrapped;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public Point coordinateForPixel(@NotNull ScreenCoordinate screenCoordinate) {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        Point pointCoordinateForPixel = this.map.coordinateForPixel(screenCoordinate);
        Intrinsics.i(pointCoordinateForPixel, "map.coordinateForPixel(screenCoordinate)");
        return pointCoordinateForPixel;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CoordinateInfo coordinateInfoForPixel(@NotNull ScreenCoordinate pixel) {
        Intrinsics.j(pixel, "pixel");
        CoordinateInfo coordinateInfoCoordinateInfoForPixel = this.map.coordinateInfoForPixel(pixel);
        Intrinsics.i(coordinateInfoCoordinateInfoForPixel, "map.coordinateInfoForPixel(pixel)");
        return coordinateInfoCoordinateInfoForPixel;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public List<Point> coordinatesForPixels(@NotNull List<ScreenCoordinate> pixels) {
        Intrinsics.j(pixels, "pixels");
        List<Point> listCoordinatesForPixels = this.map.coordinatesForPixels(pixels);
        Intrinsics.i(listCoordinatesForPixels, "map.coordinatesForPixels(pixels)");
        return listCoordinatesForPixels;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public List<CoordinateInfo> coordinatesInfoForPixels(@NotNull List<ScreenCoordinate> pixels) {
        Intrinsics.j(pixels, "pixels");
        List<CoordinateInfo> listCoordinatesInfoForPixels = this.map.coordinatesInfoForPixels(pixels);
        Intrinsics.i(listCoordinatesInfoForPixels, "map.coordinatesInfoForPixels(pixels)");
        return listCoordinatesInfoForPixels;
    }

    @Override // com.mapbox.maps.MapInterface
    public void createRenderer() {
        this.map.createRenderer();
    }

    @Override // com.mapbox.maps.MapInterface
    public void destroyRenderer() {
        this.map.destroyRenderer();
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public void dragEnd() {
        this.map.dragEnd();
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public void dragStart(@NotNull ScreenCoordinate point) {
        Intrinsics.j(point, "point");
        this.map.dragStart(point);
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraBounds getBounds() {
        CameraBounds bounds = this.map.getBounds();
        Intrinsics.i(bounds, "map.bounds");
        return bounds;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraState getCameraState() {
        CameraState cameraState = this.map.getCameraState();
        Intrinsics.i(cameraState, "map.cameraState");
        return cameraState;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public List<MapDebugOptions> getDebug() {
        List<MapDebugOptions> debug = this.map.getDebug();
        Intrinsics.i(debug, "map.debug");
        return debug;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraOptions getDragCameraOptions(@NotNull ScreenCoordinate fromPoint, @NotNull ScreenCoordinate toPoint) {
        Intrinsics.j(fromPoint, "fromPoint");
        Intrinsics.j(toPoint, "toPoint");
        CameraOptions dragCameraOptions = this.map.getDragCameraOptions(fromPoint, toPoint);
        Intrinsics.i(dragCameraOptions, "map.getDragCameraOptions(fromPoint, toPoint)");
        return dragCameraOptions;
    }

    @Override // com.mapbox.maps.MapInterface
    @Nullable
    public Double getElevation(@NotNull Point point) {
        Intrinsics.j(point, "point");
        return this.map.getElevation(point);
    }

    @Override // com.mapbox.maps.MapInterface
    public void getFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @NotNull QueryFeatureStateCallback callback) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(callback, "callback");
        this.map.getFeatureState(sourceId, sourceLayerId, featureId, callback);
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public FreeCameraOptions getFreeCameraOptions() {
        FreeCameraOptions freeCameraOptions = this.map.getFreeCameraOptions();
        Intrinsics.i(freeCameraOptions, "map.freeCameraOptions");
        return freeCameraOptions;
    }

    @NotNull
    public final MapInterface getMap() {
        return this.map;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public MapOptions getMapOptions() {
        MapOptions mapOptions = this.map.getMapOptions();
        Intrinsics.i(mapOptions, "map.mapOptions");
        return mapOptions;
    }

    @Override // com.mapbox.maps.MapInterface
    public byte getPrefetchZoomDelta() {
        return this.map.getPrefetchZoomDelta();
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public RenderCacheOptions getRenderCacheOptions() {
        RenderCacheOptions renderCacheOptions = this.map.getRenderCacheOptions();
        Intrinsics.i(renderCacheOptions, "map.renderCacheOptions");
        return renderCacheOptions;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public boolean getRenderWorldCopies() {
        return this.map.getRenderWorldCopies();
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public ResourceOptions getResourceOptions() {
        ResourceOptions resourceOptions = this.map.getResourceOptions();
        Intrinsics.i(resourceOptions, "map.resourceOptions");
        return resourceOptions;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Size getSize() {
        Size size = this.map.getSize();
        Intrinsics.i(size, "map.size");
        return size;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleAtmosphereProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        StylePropertyValue styleAtmosphereProperty = this.map.getStyleAtmosphereProperty(property);
        Intrinsics.i(styleAtmosphereProperty, "map.getStyleAtmosphereProperty(property)");
        return styleAtmosphereProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public CameraOptions getStyleDefaultCamera() {
        CameraOptions styleDefaultCamera = this.map.getStyleDefaultCamera();
        Intrinsics.i(styleDefaultCamera, "map.styleDefaultCamera");
        return styleDefaultCamera;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @Nullable
    public Image getStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        return this.map.getStyleImage(imageId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public String getStyleJSON() {
        String styleJSON = this.map.getStyleJSON();
        Intrinsics.i(styleJSON, "map.styleJSON");
        return styleJSON;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Value> getStyleLayerProperties(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        Expected<String, Value> styleLayerProperties = this.map.getStyleLayerProperties(layerId);
        Intrinsics.i(styleLayerProperties, "map.getStyleLayerProperties(layerId)");
        return styleLayerProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleLayerProperty(@NotNull String layerId, @NotNull String property) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(property, "property");
        StylePropertyValue styleLayerProperty = this.map.getStyleLayerProperty(layerId, property);
        Intrinsics.i(styleLayerProperty, "map.getStyleLayerProperty(layerId, property)");
        return styleLayerProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public List<StyleObjectInfo> getStyleLayers() {
        List<StyleObjectInfo> styleLayers = this.map.getStyleLayers();
        Intrinsics.i(styleLayers, "map.styleLayers");
        return styleLayers;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleLightProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        StylePropertyValue styleLightProperty = this.map.getStyleLightProperty(property);
        Intrinsics.i(styleLightProperty, "map.getStyleLightProperty(property)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public List<StyleObjectInfo> getStyleLights() {
        List<StyleObjectInfo> styleLights = this.map.getStyleLights();
        Intrinsics.i(styleLights, "map.styleLights");
        return styleLights;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleProjectionProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        StylePropertyValue styleProjectionProperty = this.map.getStyleProjectionProperty(property);
        Intrinsics.i(styleProjectionProperty, "map.getStyleProjectionProperty(property)");
        return styleProjectionProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Value> getStyleSourceProperties(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        Expected<String, Value> styleSourceProperties = this.map.getStyleSourceProperties(sourceId);
        Intrinsics.i(styleSourceProperties, "map.getStyleSourceProperties(sourceId)");
        return styleSourceProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleSourceProperty(@NotNull String sourceId, @NotNull String property) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(property, "property");
        StylePropertyValue styleSourceProperty = this.map.getStyleSourceProperty(sourceId, property);
        Intrinsics.i(styleSourceProperty, "map.getStyleSourceProperty(sourceId, property)");
        return styleSourceProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public List<StyleObjectInfo> getStyleSources() {
        List<StyleObjectInfo> styleSources = this.map.getStyleSources();
        Intrinsics.i(styleSources, "map.styleSources");
        return styleSources;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleTerrainProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        StylePropertyValue styleTerrainProperty = this.map.getStyleTerrainProperty(property);
        Intrinsics.i(styleTerrainProperty, "map.getStyleTerrainProperty(property)");
        return styleTerrainProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public TransitionOptions getStyleTransition() {
        TransitionOptions styleTransition = this.map.getStyleTransition();
        Intrinsics.i(styleTransition, "map.styleTransition");
        return styleTransition;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public String getStyleURI() {
        String styleURI = this.map.getStyleURI();
        Intrinsics.i(styleURI, "map.styleURI");
        return styleURI;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Expected<String, ViewAnnotationOptions> getViewAnnotationOptions(@NotNull String identifier) {
        Intrinsics.j(identifier, "identifier");
        Expected<String, ViewAnnotationOptions> viewAnnotationOptions = this.map.getViewAnnotationOptions(identifier);
        Intrinsics.i(viewAnnotationOptions, "map.getViewAnnotationOptions(identifier)");
        return viewAnnotationOptions;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean hasStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        return this.map.hasStyleImage(imageId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean hasStyleModel(@NotNull String modelId) {
        Intrinsics.j(modelId, "modelId");
        return this.map.hasStyleModel(modelId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> invalidateStyleCustomGeometrySourceRegion(@NotNull String sourceId, @NotNull CoordinateBounds coordinateBounds) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(coordinateBounds, "coordinateBounds");
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceRegion = this.map.invalidateStyleCustomGeometrySourceRegion(sourceId, coordinateBounds);
        Intrinsics.i(expectedInvalidateStyleCustomGeometrySourceRegion, "map.invalidateStyleCusto…urceId, coordinateBounds)");
        return expectedInvalidateStyleCustomGeometrySourceRegion;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> invalidateStyleCustomGeometrySourceTile(@NotNull String sourceId, @NotNull CanonicalTileID tileId) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(tileId, "tileId");
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceTile = this.map.invalidateStyleCustomGeometrySourceTile(sourceId, tileId);
        Intrinsics.i(expectedInvalidateStyleCustomGeometrySourceTile, "map.invalidateStyleCusto…rceTile(sourceId, tileId)");
        return expectedInvalidateStyleCustomGeometrySourceTile;
    }

    @Override // com.mapbox.maps.MapInterface
    public boolean isGestureInProgress() {
        return this.map.isGestureInProgress();
    }

    @Override // com.mapbox.maps.MapInterface
    public boolean isMapLoaded() {
        return this.map.isMapLoaded();
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Boolean> isStyleLayerPersistent(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        Expected<String, Boolean> expectedIsStyleLayerPersistent = this.map.isStyleLayerPersistent(layerId);
        Intrinsics.i(expectedIsStyleLayerPersistent, "map.isStyleLayerPersistent(layerId)");
        return expectedIsStyleLayerPersistent;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean isStyleLoaded() {
        return this.map.isStyleLoaded();
    }

    @Override // com.mapbox.maps.MapInterface
    public boolean isUserAnimationInProgress() {
        return this.map.isUserAnimationInProgress();
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> moveStyleLayer(@NotNull String layerId, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        Expected<String, None> expectedMoveStyleLayer = this.map.moveStyleLayer(layerId, layerPosition);
        Intrinsics.i(expectedMoveStyleLayer, "map.moveStyleLayer(layerId, layerPosition)");
        return expectedMoveStyleLayer;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public ScreenCoordinate pixelForCoordinate(@NotNull Point pixel) {
        Intrinsics.j(pixel, "pixel");
        ScreenCoordinate screenCoordinatePixelForCoordinate = this.map.pixelForCoordinate(pixel);
        Intrinsics.i(screenCoordinatePixelForCoordinate, "map.pixelForCoordinate((pixel))");
        return screenCoordinatePixelForCoordinate;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public List<ScreenCoordinate> pixelsForCoordinates(@NotNull List<Point> coordinates) {
        Intrinsics.j(coordinates, "coordinates");
        List<ScreenCoordinate> listPixelsForCoordinates = this.map.pixelsForCoordinates(coordinates);
        Intrinsics.i(listPixelsForCoordinates, "map.pixelsForCoordinates(coordinates)");
        return listPixelsForCoordinates;
    }

    @Override // com.mapbox.maps.MapInterface
    public void queryFeatureExtensions(@NotNull String sourceIdentifier, @NotNull Feature feature, @NotNull String extension, @NotNull String extensionField, @Nullable HashMap<String, Value> args, @NotNull QueryFeatureExtensionCallback callback) {
        Intrinsics.j(sourceIdentifier, "sourceIdentifier");
        Intrinsics.j(feature, "feature");
        Intrinsics.j(extension, "extension");
        Intrinsics.j(extensionField, "extensionField");
        Intrinsics.j(callback, "callback");
        this.map.queryFeatureExtensions(sourceIdentifier, feature, extension, extensionField, args, callback);
    }

    @Override // com.mapbox.maps.MapInterface
    public void queryRenderedFeatures(@NotNull List<ScreenCoordinate> shape, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(shape, "shape");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        this.map.queryRenderedFeatures(shape, options, callback);
    }

    @Override // com.mapbox.maps.MapInterface
    public void querySourceFeatures(@NotNull String sourceId, @NotNull SourceQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        this.map.querySourceFeatures(sourceId, options, callback);
    }

    @Override // com.mapbox.maps.MapInterface
    public void reduceMemoryUse() {
        this.map.reduceMemoryUse();
    }

    @Override // com.mapbox.maps.MapInterface
    public void removeFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @Nullable String stateKey) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        this.map.removeFeatureState(sourceId, sourceLayerId, featureId, stateKey);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        Expected<String, None> expectedRemoveStyleImage = this.map.removeStyleImage(imageId);
        Intrinsics.i(expectedRemoveStyleImage, "map.removeStyleImage(imageId)");
        return expectedRemoveStyleImage;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleLayer(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        Expected<String, None> expectedRemoveStyleLayer = this.map.removeStyleLayer(layerId);
        Intrinsics.i(expectedRemoveStyleLayer, "map.removeStyleLayer(layerId)");
        return expectedRemoveStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleModel(@NotNull String modelId) {
        Intrinsics.j(modelId, "modelId");
        Expected<String, None> expectedRemoveStyleModel = this.map.removeStyleModel(modelId);
        Intrinsics.i(expectedRemoveStyleModel, "map.removeStyleModel(modelId)");
        return expectedRemoveStyleModel;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleSource(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        Expected<String, None> expectedRemoveStyleSource = this.map.removeStyleSource(sourceId);
        Intrinsics.i(expectedRemoveStyleSource, "map.removeStyleSource(sourceId)");
        return expectedRemoveStyleSource;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Expected<String, None> removeViewAnnotation(@NotNull String identifier) {
        Intrinsics.j(identifier, "identifier");
        Expected<String, None> expectedRemoveViewAnnotation = this.map.removeViewAnnotation(identifier);
        Intrinsics.i(expectedRemoveViewAnnotation, "map.removeViewAnnotation(identifier)");
        return expectedRemoveViewAnnotation;
    }

    @Override // com.mapbox.maps.MapInterface
    public void render() {
        this.map.render();
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public Expected<String, None> setBounds(@NotNull CameraBoundsOptions boundOptions) {
        Intrinsics.j(boundOptions, "boundOptions");
        Expected<String, None> bounds = this.map.setBounds(boundOptions);
        Intrinsics.i(bounds, "map.setBounds(boundOptions)");
        return bounds;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public void setCamera(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        this.map.setCamera(cameraOptions);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setConstrainMode(@NotNull ConstrainMode constrainMode) {
        Intrinsics.j(constrainMode, "constrainMode");
        this.map.setConstrainMode(constrainMode);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setDebug(@NotNull List<? extends MapDebugOptions> list, boolean debugActive) {
        Intrinsics.j(list, "list");
        this.map.setDebug(list, debugActive);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setFeatureState(@NotNull String sourceId, @Nullable String sourceLayerId, @NotNull String featureId, @NotNull Value state) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(featureId, "featureId");
        Intrinsics.j(state, "state");
        this.map.setFeatureState(sourceId, sourceLayerId, featureId, state);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setGestureInProgress(boolean gestureInProgress) {
        this.map.setGestureInProgress(gestureInProgress);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setMemoryBudget(@Nullable MapMemoryBudget memoryBudget) {
        this.map.setMemoryBudget(memoryBudget);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setNorthOrientation(@NotNull NorthOrientation northOrientation) {
        Intrinsics.j(northOrientation, "northOrientation");
        this.map.setNorthOrientation(northOrientation);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setPrefetchZoomDelta(byte zoomDelta) {
        this.map.setPrefetchZoomDelta(zoomDelta);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setRenderCacheOptions(@NotNull RenderCacheOptions options) {
        Intrinsics.j(options, "options");
        this.map.setRenderCacheOptions(options);
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public void setRenderWorldCopies(boolean renderWorldCopies) {
        this.map.setRenderWorldCopies(renderWorldCopies);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setSize(@NotNull Size size) {
        Intrinsics.j(size, "size");
        this.map.setSize(size);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleAtmosphere(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        Expected<String, None> styleAtmosphere = this.map.setStyleAtmosphere(properties);
        Intrinsics.i(styleAtmosphere, "map.setStyleAtmosphere(properties)");
        return styleAtmosphere;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleAtmosphereProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleAtmosphereProperty = this.map.setStyleAtmosphereProperty(property, value);
        Intrinsics.i(styleAtmosphereProperty, "map.setStyleAtmosphereProperty(property, value)");
        return styleAtmosphereProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleCustomGeometrySourceTileData(@NotNull String sourceId, @NotNull CanonicalTileID tileId, @NotNull List<Feature> featureCollection) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(tileId, "tileId");
        Intrinsics.j(featureCollection, "featureCollection");
        Expected<String, None> styleCustomGeometrySourceTileData = this.map.setStyleCustomGeometrySourceTileData(sourceId, tileId, featureCollection);
        Intrinsics.i(styleCustomGeometrySourceTileData, "map.setStyleCustomGeomet…ileId, featureCollection)");
        return styleCustomGeometrySourceTileData;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @Deprecated(message = "This method will be removed in the next major release.", replaceWith = @ReplaceWith(expression = "setStyleGeoJSONSourceData(sourceId, dataId, data)", imports = {}))
    @NotNull
    public Expected<String, None> setStyleGeoJSONSourceData(@NotNull String sourceId, @NotNull GeoJSONSourceData data) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(data, "data");
        Expected<String, None> styleGeoJSONSourceData = this.map.setStyleGeoJSONSourceData(sourceId, data);
        Intrinsics.i(styleGeoJSONSourceData, "map.setStyleGeoJSONSourceData(sourceId, data)");
        return styleGeoJSONSourceData;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleJSON(@NotNull String json) {
        Intrinsics.j(json, "json");
        this.map.setStyleJSON(json);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLayerProperties(@NotNull String layerId, @NotNull Value properties) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(properties, "properties");
        Expected<String, None> styleLayerProperties = this.map.setStyleLayerProperties(layerId, properties);
        Intrinsics.i(styleLayerProperties, "map.setStyleLayerProperties(layerId, properties)");
        return styleLayerProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLayerProperty(@NotNull String layerId, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleLayerProperty = this.map.setStyleLayerProperty(layerId, property, value);
        Intrinsics.i(styleLayerProperty, "map.setStyleLayerPropert…layerId, property, value)");
        return styleLayerProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLight(@NotNull Value light) {
        Intrinsics.j(light, "light");
        Expected<String, None> styleLight = this.map.setStyleLight(light);
        Intrinsics.i(styleLight, "map.setStyleLight(light)");
        return styleLight;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLightProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleLightProperty = this.map.setStyleLightProperty(property, value);
        Intrinsics.i(styleLightProperty, "map.setStyleLightProperty(property, value)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLights(@NotNull Value lights) {
        Intrinsics.j(lights, "lights");
        Expected<String, None> styleLights = this.map.setStyleLights(lights);
        Intrinsics.i(styleLights, "map.setStyleLights(lights)");
        return styleLights;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleProjection(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        Expected<String, None> styleProjection = this.map.setStyleProjection(properties);
        Intrinsics.i(styleProjection, "map.setStyleProjection(properties)");
        return styleProjection;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleProjectionProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleProjectionProperty = this.map.setStyleProjectionProperty(property, value);
        Intrinsics.i(styleProjectionProperty, "map.setStyleProjectionProperty(property, value)");
        return styleProjectionProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleSourceProperties(@NotNull String sourceId, @NotNull Value properties) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(properties, "properties");
        Expected<String, None> styleSourceProperties = this.map.setStyleSourceProperties(sourceId, properties);
        Intrinsics.i(styleSourceProperties, "map.setStyleSourceProperties(sourceId, properties)");
        return styleSourceProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleSourceProperty(@NotNull String sourceId, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleSourceProperty = this.map.setStyleSourceProperty(sourceId, property, value);
        Intrinsics.i(styleSourceProperty, "map.setStyleSourceProper…ourceId, property, value)");
        return styleSourceProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleTerrain(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        Expected<String, None> styleTerrain = this.map.setStyleTerrain(properties);
        Intrinsics.i(styleTerrain, "map.setStyleTerrain(properties)");
        return styleTerrain;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleTerrainProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleTerrainProperty = this.map.setStyleTerrainProperty(property, value);
        Intrinsics.i(styleTerrainProperty, "map.setStyleTerrainProperty(property, value)");
        return styleTerrainProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleTransition(@NotNull TransitionOptions transitionOptions) {
        Intrinsics.j(transitionOptions, "transitionOptions");
        this.map.setStyleTransition(transitionOptions);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleURI(@NotNull String uri) {
        Intrinsics.j(uri, "uri");
        this.map.setStyleURI(uri);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setUserAnimationInProgress(boolean inProgress) {
        this.map.setUserAnimationInProgress(inProgress);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setViewAnnotationPositionsUpdateListener(@Nullable ViewAnnotationPositionsUpdateListener listener) {
        this.map.setViewAnnotationPositionsUpdateListener(listener);
    }

    @Override // com.mapbox.maps.MapInterface
    public void setViewportMode(@NotNull ViewportMode viewportMode) {
        Intrinsics.j(viewportMode, "viewportMode");
        this.map.setViewportMode(viewportMode);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean styleLayerExists(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        return this.map.styleLayerExists(layerId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean styleSourceExists(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        return this.map.styleSourceExists(sourceId);
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void subscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        this.map.subscribe(observer, events);
    }

    @Override // com.mapbox.maps.MapInterface, com.mapbox.maps.CameraManagerInterface
    @NotNull
    public List<CanonicalTileID> tileCover(@NotNull TileCoverOptions tileCoverOptions, @Nullable CameraOptions cameraOptions) {
        Intrinsics.j(tileCoverOptions, "tileCoverOptions");
        List<CanonicalTileID> listTileCover = this.map.tileCover(tileCoverOptions, cameraOptions);
        Intrinsics.i(listTileCover, "map.tileCover(tileCoverOptions, cameraOptions)");
        return listTileCover;
    }

    @Override // com.mapbox.maps.MapInterface
    public void triggerRepaint() {
        this.map.triggerRepaint();
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        this.map.unsubscribe(observer, events);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> updateStyleImageSourceImage(@NotNull String sourceId, @NotNull Image image) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(image, "image");
        Expected<String, None> expectedUpdateStyleImageSourceImage = this.map.updateStyleImageSourceImage(sourceId, image);
        Intrinsics.i(expectedUpdateStyleImageSourceImage, "map.updateStyleImageSourceImage(sourceId, image)");
        return expectedUpdateStyleImageSourceImage;
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Expected<String, None> updateViewAnnotation(@NotNull String identifier, @NotNull ViewAnnotationOptions options) {
        Intrinsics.j(identifier, "identifier");
        Intrinsics.j(options, "options");
        Expected<String, None> expectedUpdateViewAnnotation = this.map.updateViewAnnotation(identifier, options);
        Intrinsics.i(expectedUpdateViewAnnotation, "map.updateViewAnnotation(identifier, options)");
        return expectedUpdateViewAnnotation;
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NotNull
    public CameraOptions cameraForCoordinates(@NotNull List<Point> points, @NotNull CameraOptions camera, @NotNull ScreenBox box) {
        Intrinsics.j(points, "points");
        Intrinsics.j(camera, "camera");
        Intrinsics.j(box, "box");
        CameraOptions cameraOptionsCameraForCoordinates = this.map.cameraForCoordinates(points, camera, box);
        Intrinsics.i(cameraOptionsCameraForCoordinates, "map.cameraForCoordinates(points, camera, box)");
        return cameraOptionsCameraForCoordinates;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleLightProperty(@NotNull String id, @NotNull String property) {
        Intrinsics.j(id, "id");
        Intrinsics.j(property, "property");
        StylePropertyValue styleLightProperty = this.map.getStyleLightProperty(id, property);
        Intrinsics.i(styleLightProperty, "map.getStyleLightProperty(id, property)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.MapInterface
    public void queryRenderedFeatures(@NotNull ScreenBox screenBox, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(screenBox, "screenBox");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        this.map.queryRenderedFeatures(screenBox, options, callback);
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    public void setCamera(@NotNull FreeCameraOptions options) {
        Intrinsics.j(options, "options");
        this.map.setCamera(options);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleGeoJSONSourceData(@NotNull String sourceId, @NotNull String dataId, @NotNull GeoJSONSourceData data) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(dataId, "dataId");
        Intrinsics.j(data, "data");
        Expected<String, None> styleGeoJSONSourceData = this.map.setStyleGeoJSONSourceData(sourceId, dataId, data);
        Intrinsics.i(styleGeoJSONSourceData, "map.setStyleGeoJSONSourc…a(sourceId, dataId, data)");
        return styleGeoJSONSourceData;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLightProperty(@NotNull String id, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(id, "id");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleLightProperty = this.map.setStyleLightProperty(id, property, value);
        Intrinsics.i(styleLightProperty, "map.setStyleLightProperty(id, property, value)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer) {
        Intrinsics.j(observer, "observer");
        this.map.unsubscribe(observer);
    }

    @Override // com.mapbox.maps.MapInterface
    public void queryRenderedFeatures(@NotNull ScreenCoordinate pixel, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(pixel, "pixel");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        this.map.queryRenderedFeatures(pixel, options, callback);
    }

    @Override // com.mapbox.maps.MapInterface
    @NotNull
    public Cancelable queryRenderedFeatures(@NotNull RenderedQueryGeometry geometry, @NotNull RenderedQueryOptions options, @NotNull QueryFeaturesCallback callback) {
        Intrinsics.j(geometry, "geometry");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        Cancelable cancelableQueryRenderedFeatures = this.map.queryRenderedFeatures(geometry, options, callback);
        Intrinsics.i(cancelableQueryRenderedFeatures, "map.queryRenderedFeature…metry, options, callback)");
        return cancelableQueryRenderedFeatures;
    }
}
