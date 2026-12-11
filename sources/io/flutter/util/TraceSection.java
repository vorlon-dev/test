package io.flutter.util;

import android.os.Build;
import android.os.Trace;
import p000.gk5;
import p000.tj4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(String str) {
        Trace.beginSection(gk5.m4194H(cropSectionName(str)));
    }

    public static void beginAsyncSection(String str, int i) {
        String strCropSectionName = cropSectionName(str);
        if (Build.VERSION.SDK_INT >= 29) {
            tj4.m10059a(gk5.m4194H(strCropSectionName), i);
            return;
        }
        String strM4194H = gk5.m4194H(strCropSectionName);
        try {
            if (gk5.f5985k == null) {
                gk5.f5985k = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            gk5.f5985k.invoke(null, Long.valueOf(gk5.f5983i), strM4194H, Integer.valueOf(i));
        } catch (Exception e) {
            gk5.m4216s("asyncTraceBegin", e);
        }
    }

    private static String cropSectionName(String str) {
        return str.length() < 124 ? str : str.substring(0, 124).concat("...");
    }

    public static void end() throws RuntimeException {
        Trace.endSection();
    }

    public static void endAsyncSection(String str, int i) {
        String strCropSectionName = cropSectionName(str);
        if (Build.VERSION.SDK_INT >= 29) {
            tj4.m10060b(gk5.m4194H(strCropSectionName), i);
            return;
        }
        String strM4194H = gk5.m4194H(strCropSectionName);
        try {
            if (gk5.f5986l == null) {
                gk5.f5986l = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            gk5.f5986l.invoke(null, Long.valueOf(gk5.f5983i), strM4194H, Integer.valueOf(i));
        } catch (Exception e) {
            gk5.m4216s("asyncTraceEnd", e);
        }
    }

    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end();
    }
}
