package com.mapbox.search.analytics.events;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0003\b\u008e\u0001\b\u0080\b\u0018\u0000 ·\u00012\u00020\u0001:\u0002·\u0001Bå\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010.J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u0012\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0091\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0003J\u0011\u0010\u0092\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00104J\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010]J\u0012\u0010\u0094\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010hJ\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010XJ\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010]J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010XJ\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00104J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010©\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00104J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010«\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010®\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0003J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00104J\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00104Jð\u0003\u0010±\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010²\u0001J\u0015\u0010³\u0001\u001a\u00020\r2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010µ\u0001\u001a\u00020\u0016HÖ\u0001J\n\u0010¶\u0001\u001a\u00020\u0003HÖ\u0001R \u0010)\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b3\u00104\"\u0004\b5\u00106R&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010,\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b<\u00104\"\u0004\b=\u00106R&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010A\"\u0004\bE\u0010CR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010A\"\u0004\bG\u0010CR \u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR \u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010A\"\u0004\bK\u0010CR \u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010A\"\u0004\bM\u0010CR\"\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\bN\u00104\"\u0004\bO\u00106R\"\u0010%\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b%\u00104\"\u0004\bP\u00106R\u0011\u0010Q\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR \u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010A\"\u0004\bT\u0010CR&\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00109\"\u0004\bV\u0010;R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010`\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\ba\u0010X\"\u0004\bb\u0010ZR\"\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\bc\u0010X\"\u0004\bd\u0010ZR\"\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\be\u0010X\"\u0004\bf\u0010ZR\"\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010k\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010A\"\u0004\bm\u0010CR&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00109\"\u0004\bo\u0010;R \u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010A\"\u0004\bq\u0010CR \u0010(\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010A\"\u0004\bs\u0010CR \u0010#\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010A\"\u0004\bu\u0010CR&\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u00109\"\u0004\bw\u0010;R \u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010A\"\u0004\by\u0010CR\"\u0010 \u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010`\u001a\u0004\bz\u0010]\"\u0004\b{\u0010_R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00107\u001a\u0004\b|\u00104\"\u0004\b}\u00106R \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010A\"\u0004\b\u007f\u0010CR\"\u0010&\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010A\"\u0005\b\u0081\u0001\u0010CR\"\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010A\"\u0005\b\u0083\u0001\u0010CR\"\u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010A\"\u0005\b\u0085\u0001\u0010CR\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010A\"\u0005\b\u0087\u0001\u0010CR(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u00109\"\u0005\b\u0089\u0001\u0010;R\"\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010A\"\u0005\b\u008b\u0001\u0010C¨\u0006¸\u0001"}, d2 = {"Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "", NotificationCompat.CATEGORY_EVENT, "", "created", EasyDriveProp.LAT, "", EasyDriveProp.LIT, "sessionIdentifier", "userAgent", "boundingBox", "", "autocomplete", "", "routing", "country", "types", "endpoint", ModelSourceWrapper.ORIENTATION, "proximity", "fuzzyMatch", MapboxMap.QFE_LIMIT, "", bc.N, "keyboardLocale", "mapZoom", "", "mapCenterLatitude", "mapCenterLongitude", "schema", "feedbackReason", "feedbackText", "resultIndex", "selectedItemName", "resultId", "responseUuid", "feedbackId", "isTest", "screenshot", "resultCoordinates", "requestParamsJson", "appMetadata", "Lcom/mapbox/search/analytics/events/AppMetadata;", "searchResultsJson", "cached", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/search/analytics/events/AppMetadata;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAppMetadata", "()Lcom/mapbox/search/analytics/events/AppMetadata;", "setAppMetadata", "(Lcom/mapbox/search/analytics/events/AppMetadata;)V", "getAutocomplete", "()Ljava/lang/Boolean;", "setAutocomplete", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBoundingBox", "()Ljava/util/List;", "setBoundingBox", "(Ljava/util/List;)V", "getCached", "setCached", "getCountry", "setCountry", "getCreated", "()Ljava/lang/String;", "setCreated", "(Ljava/lang/String;)V", "getEndpoint", "setEndpoint", "getEvent", "setEvent", "getFeedbackId", "setFeedbackId", "getFeedbackReason", "setFeedbackReason", "getFeedbackText", "setFeedbackText", "getFuzzyMatch", "setFuzzyMatch", "setTest", SDKConfigParams.KEY_IS_VALID, "()Z", "getKeyboardLocale", "setKeyboardLocale", "getLanguage", "setLanguage", "getLatitude", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLimit", "()Ljava/lang/Integer;", "setLimit", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLongitude", "setLongitude", "getMapCenterLatitude", "setMapCenterLatitude", "getMapCenterLongitude", "setMapCenterLongitude", "getMapZoom", "()Ljava/lang/Float;", "setMapZoom", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getOrientation", "setOrientation", "getProximity", "setProximity", "getQueryString", "setQueryString", "getRequestParamsJson", "setRequestParamsJson", "getResponseUuid", "setResponseUuid", "getResultCoordinates", "setResultCoordinates", "getResultId", "setResultId", "getResultIndex", "setResultIndex", "getRouting", "setRouting", "getSchema", "setSchema", "getScreenshot", "setScreenshot", "getSearchResultsJson", "setSearchResultsJson", "getSelectedItemName", "setSelectedItemName", "getSessionIdentifier", "setSessionIdentifier", "getTypes", "setTypes", "getUserAgent", "setUserAgent", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/search/analytics/events/AppMetadata;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/mapbox/search/analytics/events/SearchFeedbackEvent;", "equals", "other", "hashCode", "toString", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchFeedbackEvent {

    @NotNull
    public static final String EVENT_NAME = "search.feedback";

    @SerializedName("appMetadata")
    @Nullable
    private AppMetadata appMetadata;

    @SerializedName("autocomplete")
    @Nullable
    private Boolean autocomplete;

    @SerializedName("bbox")
    @Nullable
    private List<Double> boundingBox;

    @SerializedName("cached")
    @Nullable
    private Boolean cached;

    @SerializedName("country")
    @Nullable
    private List<String> country;

    @SerializedName("created")
    @Nullable
    private String created;

    @SerializedName("endpoint")
    @Nullable
    private String endpoint;

    @SerializedName(NotificationCompat.CATEGORY_EVENT)
    @Nullable
    private String event;

    @SerializedName("feedbackId")
    @Nullable
    private String feedbackId;

    @SerializedName("feedbackReason")
    @Nullable
    private String feedbackReason;

    @SerializedName("feedbackText")
    @Nullable
    private String feedbackText;

    @SerializedName("fuzzyMatch")
    @Nullable
    private Boolean fuzzyMatch;

    @SerializedName("isTest")
    @Nullable
    private Boolean isTest;

    @SerializedName("keyboardLocale")
    @Nullable
    private String keyboardLocale;

    @SerializedName(bc.N)
    @Nullable
    private List<String> language;

    @SerializedName(f.C)
    @Nullable
    private Double latitude;

    @SerializedName(MapboxMap.QFE_LIMIT)
    @Nullable
    private Integer limit;

    @SerializedName(f.D)
    @Nullable
    private Double longitude;

    @SerializedName("mapCenterLat")
    @Nullable
    private Double mapCenterLatitude;

    @SerializedName("mapCenterLng")
    @Nullable
    private Double mapCenterLongitude;

    @SerializedName("mapZoom")
    @Nullable
    private Float mapZoom;

    @SerializedName(ModelSourceWrapper.ORIENTATION)
    @Nullable
    private String orientation;

    @SerializedName("proximity")
    @Nullable
    private List<Double> proximity;

    @SerializedName("queryString")
    @Nullable
    private String queryString;

    @SerializedName("requestParamsJSON")
    @Nullable
    private String requestParamsJson;

    @SerializedName("responseUuid")
    @Nullable
    private String responseUuid;

    @SerializedName("resultCoordinates")
    @Nullable
    private List<Double> resultCoordinates;

    @SerializedName("resultId")
    @Nullable
    private String resultId;

    @SerializedName("resultIndex")
    @Nullable
    private Integer resultIndex;

    @SerializedName("routing")
    @Nullable
    private Boolean routing;

    @SerializedName("schema")
    @Nullable
    private String schema;

    @SerializedName("screenshot")
    @Nullable
    private String screenshot;

    @SerializedName("searchResultsJSON")
    @Nullable
    private String searchResultsJson;

    @SerializedName("selectedItemName")
    @Nullable
    private String selectedItemName;

    @SerializedName("sessionIdentifier")
    @Nullable
    private String sessionIdentifier;

    @SerializedName("types")
    @Nullable
    private List<String> types;

    @SerializedName("userAgent")
    @Nullable
    private String userAgent;

    public SearchFeedbackEvent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    @Nullable
    public final List<String> component10() {
        return this.country;
    }

    @Nullable
    public final List<String> component11() {
        return this.types;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    @Nullable
    public final List<Double> component14() {
        return this.proximity;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getFuzzyMatch() {
        return this.fuzzyMatch;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final List<String> component17() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getKeyboardLocale() {
        return this.keyboardLocale;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Float getMapZoom() {
        return this.mapZoom;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getMapCenterLatitude() {
        return this.mapCenterLatitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Double getMapCenterLongitude() {
        return this.mapCenterLongitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSchema() {
        return this.schema;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getFeedbackReason() {
        return this.feedbackReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getResultIndex() {
        return this.resultIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSelectedItemName() {
        return this.selectedItemName;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getResponseUuid() {
        return this.responseUuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Boolean getIsTest() {
        return this.isTest;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getScreenshot() {
        return this.screenshot;
    }

    @Nullable
    public final List<Double> component32() {
        return this.resultCoordinates;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getRequestParamsJson() {
        return this.requestParamsJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final AppMetadata getAppMetadata() {
        return this.appMetadata;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getSearchResultsJson() {
        return this.searchResultsJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Boolean getCached() {
        return this.cached;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getQueryString() {
        return this.queryString;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionIdentifier() {
        return this.sessionIdentifier;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    @Nullable
    public final List<Double> component7() {
        return this.boundingBox;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getAutocomplete() {
        return this.autocomplete;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getRouting() {
        return this.routing;
    }

    @NotNull
    public final SearchFeedbackEvent copy(@Nullable String event, @Nullable String created, @Nullable Double latitude, @Nullable Double longitude, @Nullable String sessionIdentifier, @Nullable String userAgent, @Nullable List<Double> boundingBox, @Nullable Boolean autocomplete, @Nullable Boolean routing, @Nullable List<String> country, @Nullable List<String> types, @Nullable String endpoint, @Nullable String orientation, @Nullable List<Double> proximity, @Nullable Boolean fuzzyMatch, @Nullable Integer limit, @Nullable List<String> language, @Nullable String keyboardLocale, @Nullable Float mapZoom, @Nullable Double mapCenterLatitude, @Nullable Double mapCenterLongitude, @Nullable String schema, @Nullable String feedbackReason, @Nullable String feedbackText, @Nullable Integer resultIndex, @Nullable String selectedItemName, @Nullable String resultId, @Nullable String responseUuid, @Nullable String feedbackId, @Nullable Boolean isTest, @Nullable String screenshot, @Nullable List<Double> resultCoordinates, @Nullable String requestParamsJson, @Nullable AppMetadata appMetadata, @Nullable String searchResultsJson, @Nullable Boolean cached, @Nullable String queryString) {
        return new SearchFeedbackEvent(event, created, latitude, longitude, sessionIdentifier, userAgent, boundingBox, autocomplete, routing, country, types, endpoint, orientation, proximity, fuzzyMatch, limit, language, keyboardLocale, mapZoom, mapCenterLatitude, mapCenterLongitude, schema, feedbackReason, feedbackText, resultIndex, selectedItemName, resultId, responseUuid, feedbackId, isTest, screenshot, resultCoordinates, requestParamsJson, appMetadata, searchResultsJson, cached, queryString);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFeedbackEvent)) {
            return false;
        }
        SearchFeedbackEvent searchFeedbackEvent = (SearchFeedbackEvent) other;
        return Intrinsics.e(this.event, searchFeedbackEvent.event) && Intrinsics.e(this.created, searchFeedbackEvent.created) && Intrinsics.e(this.latitude, searchFeedbackEvent.latitude) && Intrinsics.e(this.longitude, searchFeedbackEvent.longitude) && Intrinsics.e(this.sessionIdentifier, searchFeedbackEvent.sessionIdentifier) && Intrinsics.e(this.userAgent, searchFeedbackEvent.userAgent) && Intrinsics.e(this.boundingBox, searchFeedbackEvent.boundingBox) && Intrinsics.e(this.autocomplete, searchFeedbackEvent.autocomplete) && Intrinsics.e(this.routing, searchFeedbackEvent.routing) && Intrinsics.e(this.country, searchFeedbackEvent.country) && Intrinsics.e(this.types, searchFeedbackEvent.types) && Intrinsics.e(this.endpoint, searchFeedbackEvent.endpoint) && Intrinsics.e(this.orientation, searchFeedbackEvent.orientation) && Intrinsics.e(this.proximity, searchFeedbackEvent.proximity) && Intrinsics.e(this.fuzzyMatch, searchFeedbackEvent.fuzzyMatch) && Intrinsics.e(this.limit, searchFeedbackEvent.limit) && Intrinsics.e(this.language, searchFeedbackEvent.language) && Intrinsics.e(this.keyboardLocale, searchFeedbackEvent.keyboardLocale) && Intrinsics.e(this.mapZoom, searchFeedbackEvent.mapZoom) && Intrinsics.e(this.mapCenterLatitude, searchFeedbackEvent.mapCenterLatitude) && Intrinsics.e(this.mapCenterLongitude, searchFeedbackEvent.mapCenterLongitude) && Intrinsics.e(this.schema, searchFeedbackEvent.schema) && Intrinsics.e(this.feedbackReason, searchFeedbackEvent.feedbackReason) && Intrinsics.e(this.feedbackText, searchFeedbackEvent.feedbackText) && Intrinsics.e(this.resultIndex, searchFeedbackEvent.resultIndex) && Intrinsics.e(this.selectedItemName, searchFeedbackEvent.selectedItemName) && Intrinsics.e(this.resultId, searchFeedbackEvent.resultId) && Intrinsics.e(this.responseUuid, searchFeedbackEvent.responseUuid) && Intrinsics.e(this.feedbackId, searchFeedbackEvent.feedbackId) && Intrinsics.e(this.isTest, searchFeedbackEvent.isTest) && Intrinsics.e(this.screenshot, searchFeedbackEvent.screenshot) && Intrinsics.e(this.resultCoordinates, searchFeedbackEvent.resultCoordinates) && Intrinsics.e(this.requestParamsJson, searchFeedbackEvent.requestParamsJson) && Intrinsics.e(this.appMetadata, searchFeedbackEvent.appMetadata) && Intrinsics.e(this.searchResultsJson, searchFeedbackEvent.searchResultsJson) && Intrinsics.e(this.cached, searchFeedbackEvent.cached) && Intrinsics.e(this.queryString, searchFeedbackEvent.queryString);
    }

    @Nullable
    public final AppMetadata getAppMetadata() {
        return this.appMetadata;
    }

    @Nullable
    public final Boolean getAutocomplete() {
        return this.autocomplete;
    }

    @Nullable
    public final List<Double> getBoundingBox() {
        return this.boundingBox;
    }

    @Nullable
    public final Boolean getCached() {
        return this.cached;
    }

    @Nullable
    public final List<String> getCountry() {
        return this.country;
    }

    @Nullable
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    public final String getEvent() {
        return this.event;
    }

    @Nullable
    public final String getFeedbackId() {
        return this.feedbackId;
    }

    @Nullable
    public final String getFeedbackReason() {
        return this.feedbackReason;
    }

    @Nullable
    public final String getFeedbackText() {
        return this.feedbackText;
    }

    @Nullable
    public final Boolean getFuzzyMatch() {
        return this.fuzzyMatch;
    }

    @Nullable
    public final String getKeyboardLocale() {
        return this.keyboardLocale;
    }

    @Nullable
    public final List<String> getLanguage() {
        return this.language;
    }

    @Nullable
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final Double getMapCenterLatitude() {
        return this.mapCenterLatitude;
    }

    @Nullable
    public final Double getMapCenterLongitude() {
        return this.mapCenterLongitude;
    }

    @Nullable
    public final Float getMapZoom() {
        return this.mapZoom;
    }

    @Nullable
    public final String getOrientation() {
        return this.orientation;
    }

    @Nullable
    public final List<Double> getProximity() {
        return this.proximity;
    }

    @Nullable
    public final String getQueryString() {
        return this.queryString;
    }

    @Nullable
    public final String getRequestParamsJson() {
        return this.requestParamsJson;
    }

    @Nullable
    public final String getResponseUuid() {
        return this.responseUuid;
    }

    @Nullable
    public final List<Double> getResultCoordinates() {
        return this.resultCoordinates;
    }

    @Nullable
    public final String getResultId() {
        return this.resultId;
    }

    @Nullable
    public final Integer getResultIndex() {
        return this.resultIndex;
    }

    @Nullable
    public final Boolean getRouting() {
        return this.routing;
    }

    @Nullable
    public final String getSchema() {
        return this.schema;
    }

    @Nullable
    public final String getScreenshot() {
        return this.screenshot;
    }

    @Nullable
    public final String getSearchResultsJson() {
        return this.searchResultsJson;
    }

    @Nullable
    public final String getSelectedItemName() {
        return this.selectedItemName;
    }

    @Nullable
    public final String getSessionIdentifier() {
        return this.sessionIdentifier;
    }

    @Nullable
    public final List<String> getTypes() {
        return this.types;
    }

    @Nullable
    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        String str = this.event;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.created;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d7 = this.latitude;
        int iHashCode3 = (iHashCode2 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.longitude;
        int iHashCode4 = (iHashCode3 + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str3 = this.sessionIdentifier;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userAgent;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Double> list = this.boundingBox;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.autocomplete;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.routing;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list2 = this.country;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.types;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.endpoint;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.orientation;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<Double> list4 = this.proximity;
        int iHashCode14 = (iHashCode13 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool3 = this.fuzzyMatch;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.limit;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list5 = this.language;
        int iHashCode17 = (iHashCode16 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str7 = this.keyboardLocale;
        int iHashCode18 = (iHashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f7 = this.mapZoom;
        int iHashCode19 = (iHashCode18 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Double d9 = this.mapCenterLatitude;
        int iHashCode20 = (iHashCode19 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.mapCenterLongitude;
        int iHashCode21 = (iHashCode20 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str8 = this.schema;
        int iHashCode22 = (iHashCode21 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.feedbackReason;
        int iHashCode23 = (iHashCode22 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.feedbackText;
        int iHashCode24 = (iHashCode23 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.resultIndex;
        int iHashCode25 = (iHashCode24 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.selectedItemName;
        int iHashCode26 = (iHashCode25 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.resultId;
        int iHashCode27 = (iHashCode26 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.responseUuid;
        int iHashCode28 = (iHashCode27 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.feedbackId;
        int iHashCode29 = (iHashCode28 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool4 = this.isTest;
        int iHashCode30 = (iHashCode29 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str15 = this.screenshot;
        int iHashCode31 = (iHashCode30 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<Double> list6 = this.resultCoordinates;
        int iHashCode32 = (iHashCode31 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str16 = this.requestParamsJson;
        int iHashCode33 = (iHashCode32 + (str16 == null ? 0 : str16.hashCode())) * 31;
        AppMetadata appMetadata = this.appMetadata;
        int iHashCode34 = (iHashCode33 + (appMetadata == null ? 0 : appMetadata.hashCode())) * 31;
        String str17 = this.searchResultsJson;
        int iHashCode35 = (iHashCode34 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool5 = this.cached;
        int iHashCode36 = (iHashCode35 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str18 = this.queryString;
        return iHashCode36 + (str18 != null ? str18.hashCode() : 0);
    }

    @Nullable
    public final Boolean isTest() {
        return this.isTest;
    }

    public final boolean isValid() {
        String str;
        AppMetadata appMetadata;
        return (this.created == null || this.sessionIdentifier == null || (str = this.feedbackReason) == null || str.length() <= 0 || this.resultIndex == null || this.selectedItemName == null || !Intrinsics.e(this.event, EVENT_NAME) || ((appMetadata = this.appMetadata) != null && !appMetadata.isValid()) || this.queryString == null) ? false : true;
    }

    public final void setAppMetadata(@Nullable AppMetadata appMetadata) {
        this.appMetadata = appMetadata;
    }

    public final void setAutocomplete(@Nullable Boolean bool) {
        this.autocomplete = bool;
    }

    public final void setBoundingBox(@Nullable List<Double> list) {
        this.boundingBox = list;
    }

    public final void setCached(@Nullable Boolean bool) {
        this.cached = bool;
    }

    public final void setCountry(@Nullable List<String> list) {
        this.country = list;
    }

    public final void setCreated(@Nullable String str) {
        this.created = str;
    }

    public final void setEndpoint(@Nullable String str) {
        this.endpoint = str;
    }

    public final void setEvent(@Nullable String str) {
        this.event = str;
    }

    public final void setFeedbackId(@Nullable String str) {
        this.feedbackId = str;
    }

    public final void setFeedbackReason(@Nullable String str) {
        this.feedbackReason = str;
    }

    public final void setFeedbackText(@Nullable String str) {
        this.feedbackText = str;
    }

    public final void setFuzzyMatch(@Nullable Boolean bool) {
        this.fuzzyMatch = bool;
    }

    public final void setKeyboardLocale(@Nullable String str) {
        this.keyboardLocale = str;
    }

    public final void setLanguage(@Nullable List<String> list) {
        this.language = list;
    }

    public final void setLatitude(@Nullable Double d7) {
        this.latitude = d7;
    }

    public final void setLimit(@Nullable Integer num) {
        this.limit = num;
    }

    public final void setLongitude(@Nullable Double d7) {
        this.longitude = d7;
    }

    public final void setMapCenterLatitude(@Nullable Double d7) {
        this.mapCenterLatitude = d7;
    }

    public final void setMapCenterLongitude(@Nullable Double d7) {
        this.mapCenterLongitude = d7;
    }

    public final void setMapZoom(@Nullable Float f7) {
        this.mapZoom = f7;
    }

    public final void setOrientation(@Nullable String str) {
        this.orientation = str;
    }

    public final void setProximity(@Nullable List<Double> list) {
        this.proximity = list;
    }

    public final void setQueryString(@Nullable String str) {
        this.queryString = str;
    }

    public final void setRequestParamsJson(@Nullable String str) {
        this.requestParamsJson = str;
    }

    public final void setResponseUuid(@Nullable String str) {
        this.responseUuid = str;
    }

    public final void setResultCoordinates(@Nullable List<Double> list) {
        this.resultCoordinates = list;
    }

    public final void setResultId(@Nullable String str) {
        this.resultId = str;
    }

    public final void setResultIndex(@Nullable Integer num) {
        this.resultIndex = num;
    }

    public final void setRouting(@Nullable Boolean bool) {
        this.routing = bool;
    }

    public final void setSchema(@Nullable String str) {
        this.schema = str;
    }

    public final void setScreenshot(@Nullable String str) {
        this.screenshot = str;
    }

    public final void setSearchResultsJson(@Nullable String str) {
        this.searchResultsJson = str;
    }

    public final void setSelectedItemName(@Nullable String str) {
        this.selectedItemName = str;
    }

    public final void setSessionIdentifier(@Nullable String str) {
        this.sessionIdentifier = str;
    }

    public final void setTest(@Nullable Boolean bool) {
        this.isTest = bool;
    }

    public final void setTypes(@Nullable List<String> list) {
        this.types = list;
    }

    public final void setUserAgent(@Nullable String str) {
        this.userAgent = str;
    }

    @NotNull
    public String toString() {
        return "SearchFeedbackEvent(event=" + ((Object) this.event) + ", created=" + ((Object) this.created) + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", sessionIdentifier=" + ((Object) this.sessionIdentifier) + ", userAgent=" + ((Object) this.userAgent) + ", boundingBox=" + this.boundingBox + ", autocomplete=" + this.autocomplete + ", routing=" + this.routing + ", country=" + this.country + ", types=" + this.types + ", endpoint=" + ((Object) this.endpoint) + ", orientation=" + ((Object) this.orientation) + ", proximity=" + this.proximity + ", fuzzyMatch=" + this.fuzzyMatch + ", limit=" + this.limit + ", language=" + this.language + ", keyboardLocale=" + ((Object) this.keyboardLocale) + ", mapZoom=" + this.mapZoom + ", mapCenterLatitude=" + this.mapCenterLatitude + ", mapCenterLongitude=" + this.mapCenterLongitude + ", schema=" + ((Object) this.schema) + ", feedbackReason=" + ((Object) this.feedbackReason) + ", feedbackText=" + ((Object) this.feedbackText) + ", resultIndex=" + this.resultIndex + ", selectedItemName=" + ((Object) this.selectedItemName) + ", resultId=" + ((Object) this.resultId) + ", responseUuid=" + ((Object) this.responseUuid) + ", feedbackId=" + ((Object) this.feedbackId) + ", isTest=" + this.isTest + ", screenshot=" + ((Object) this.screenshot) + ", resultCoordinates=" + this.resultCoordinates + ", requestParamsJson=" + ((Object) this.requestParamsJson) + ", appMetadata=" + this.appMetadata + ", searchResultsJson=" + ((Object) this.searchResultsJson) + ", cached=" + this.cached + ", queryString=" + ((Object) this.queryString) + ')';
    }

    public SearchFeedbackEvent(@Nullable String str, @Nullable String str2, @Nullable Double d7, @Nullable Double d8, @Nullable String str3, @Nullable String str4, @Nullable List<Double> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable String str5, @Nullable String str6, @Nullable List<Double> list4, @Nullable Boolean bool3, @Nullable Integer num, @Nullable List<String> list5, @Nullable String str7, @Nullable Float f7, @Nullable Double d9, @Nullable Double d10, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable Integer num2, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable Boolean bool4, @Nullable String str15, @Nullable List<Double> list6, @Nullable String str16, @Nullable AppMetadata appMetadata, @Nullable String str17, @Nullable Boolean bool5, @Nullable String str18) {
        this.event = str;
        this.created = str2;
        this.latitude = d7;
        this.longitude = d8;
        this.sessionIdentifier = str3;
        this.userAgent = str4;
        this.boundingBox = list;
        this.autocomplete = bool;
        this.routing = bool2;
        this.country = list2;
        this.types = list3;
        this.endpoint = str5;
        this.orientation = str6;
        this.proximity = list4;
        this.fuzzyMatch = bool3;
        this.limit = num;
        this.language = list5;
        this.keyboardLocale = str7;
        this.mapZoom = f7;
        this.mapCenterLatitude = d9;
        this.mapCenterLongitude = d10;
        this.schema = str8;
        this.feedbackReason = str9;
        this.feedbackText = str10;
        this.resultIndex = num2;
        this.selectedItemName = str11;
        this.resultId = str12;
        this.responseUuid = str13;
        this.feedbackId = str14;
        this.isTest = bool4;
        this.screenshot = str15;
        this.resultCoordinates = list6;
        this.requestParamsJson = str16;
        this.appMetadata = appMetadata;
        this.searchResultsJson = str17;
        this.cached = bool5;
        this.queryString = str18;
    }

    public /* synthetic */ SearchFeedbackEvent(String str, String str2, Double d7, Double d8, String str3, String str4, List list, Boolean bool, Boolean bool2, List list2, List list3, String str5, String str6, List list4, Boolean bool3, Integer num, List list5, String str7, Float f7, Double d9, Double d10, String str8, String str9, String str10, Integer num2, String str11, String str12, String str13, String str14, Boolean bool4, String str15, List list6, String str16, AppMetadata appMetadata, String str17, Boolean bool5, String str18, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : d7, (i7 & 8) != 0 ? null : d8, (i7 & 16) != 0 ? null : str3, (i7 & 32) != 0 ? null : str4, (i7 & 64) != 0 ? null : list, (i7 & 128) != 0 ? null : bool, (i7 & 256) != 0 ? null : bool2, (i7 & 512) != 0 ? null : list2, (i7 & 1024) != 0 ? null : list3, (i7 & 2048) != 0 ? null : str5, (i7 & 4096) != 0 ? null : str6, (i7 & 8192) != 0 ? null : list4, (i7 & 16384) != 0 ? null : bool3, (i7 & 32768) != 0 ? null : num, (i7 & 65536) != 0 ? null : list5, (i7 & 131072) != 0 ? null : str7, (i7 & 262144) != 0 ? null : f7, (i7 & 524288) != 0 ? null : d9, (i7 & 1048576) != 0 ? null : d10, (i7 & 2097152) != 0 ? null : str8, (i7 & 4194304) != 0 ? null : str9, (i7 & 8388608) != 0 ? null : str10, (i7 & 16777216) != 0 ? null : num2, (i7 & NTLMConstants.FLAG_UNIDENTIFIED_8) != 0 ? null : str11, (i7 & 67108864) != 0 ? null : str12, (i7 & 134217728) != 0 ? null : str13, (i7 & 268435456) != 0 ? null : str14, (i7 & 536870912) != 0 ? null : bool4, (i7 & 1073741824) != 0 ? null : str15, (i7 & Integer.MIN_VALUE) != 0 ? null : list6, (i8 & 1) != 0 ? null : str16, (i8 & 2) != 0 ? null : appMetadata, (i8 & 4) != 0 ? null : str17, (i8 & 8) != 0 ? null : bool5, (i8 & 16) != 0 ? null : str18);
    }
}
