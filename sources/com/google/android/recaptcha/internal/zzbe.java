package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000.c93;
import p000.jh2;
import p000.pr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbe {
    public zzbe() {
        new ConcurrentHashMap();
        zzb();
    }

    public static final Set zza(Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzqi.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzqi.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzqi.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzqi.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzqi.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return pr0.f13592a;
        }
    }

    private static final Map zzb() {
        LinkedHashMap linkedHashMapM6507M = jh2.m6507M(new c93(0, zzqi.NET_CAPABILITY_MMS), new c93(1, zzqi.NET_CAPABILITY_SUPL), new c93(2, zzqi.NET_CAPABILITY_DUN), new c93(3, zzqi.NET_CAPABILITY_FOTA), new c93(4, zzqi.NET_CAPABILITY_IMS), new c93(5, zzqi.NET_CAPABILITY_CBS), new c93(6, zzqi.NET_CAPABILITY_WIFI_P2P), new c93(7, zzqi.NET_CAPABILITY_IA), new c93(8, zzqi.NET_CAPABILITY_RCS), new c93(9, zzqi.NET_CAPABILITY_XCAP), new c93(10, zzqi.NET_CAPABILITY_EIMS), new c93(11, zzqi.NET_CAPABILITY_NOT_METERED), new c93(12, zzqi.NET_CAPABILITY_INTERNET), new c93(13, zzqi.NET_CAPABILITY_NOT_RESTRICTED), new c93(14, zzqi.NET_CAPABILITY_TRUSTED), new c93(15, zzqi.NET_CAPABILITY_NOT_VPN));
        linkedHashMapM6507M.put(17, zzqi.NET_CAPABILITY_CAPTIVE_PORTAL);
        linkedHashMapM6507M.put(16, zzqi.NET_CAPABILITY_VALIDATED);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            linkedHashMapM6507M.put(18, zzqi.NET_CAPABILITY_NOT_ROAMING);
            linkedHashMapM6507M.put(19, zzqi.NET_CAPABILITY_FOREGROUND);
            linkedHashMapM6507M.put(20, zzqi.NET_CAPABILITY_NOT_CONGESTED);
            linkedHashMapM6507M.put(21, zzqi.NET_CAPABILITY_NOT_SUSPENDED);
        }
        if (i >= 29) {
            linkedHashMapM6507M.put(23, zzqi.NET_CAPABILITY_MCX);
        }
        if (i >= 30) {
            linkedHashMapM6507M.put(25, zzqi.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i >= 31) {
            linkedHashMapM6507M.put(32, zzqi.NET_CAPABILITY_HEAD_UNIT);
            linkedHashMapM6507M.put(29, zzqi.NET_CAPABILITY_ENTERPRISE);
        }
        if (i >= 33) {
            linkedHashMapM6507M.put(35, zzqi.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            linkedHashMapM6507M.put(34, zzqi.NET_CAPABILITY_PRIORITIZE_LATENCY);
            linkedHashMapM6507M.put(33, zzqi.NET_CAPABILITY_MMTEL);
        }
        return linkedHashMapM6507M;
    }
}
