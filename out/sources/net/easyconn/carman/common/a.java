package net.easyconn.carman.common;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f54090a = new SimpleDateFormat(EasyDriveProp.DATEFORMATE, Locale.ENGLISH);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f54091b = 80;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f54092c = Arrays.asList("停车场", "加油站", "充电站", "餐饮", "美食", "火锅", DirectionsCriteria.AMENITY_TYPE_ATM, "银行", "超市", "维修", "酒店", "医院", "厕所", "修车");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f54093d = Arrays.asList("net.easyconn.carman.neutral.moto", "com.example.ecsdkdemo", "net.easyconn.carman", "net.easyconn.carman.wws");
}
