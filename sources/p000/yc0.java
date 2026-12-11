package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yc0 {

    /* JADX INFO: renamed from: f */
    public static final HashMap f19575f;

    /* JADX INFO: renamed from: g */
    public static final String f19576g;

    /* JADX INFO: renamed from: a */
    public final Context f19577a;

    /* JADX INFO: renamed from: b */
    public final fq1 f19578b;

    /* JADX INFO: renamed from: c */
    public final C2868uc f19579c;

    /* JADX INFO: renamed from: d */
    public final kx4 f19580d;

    /* JADX INFO: renamed from: e */
    public final C2527ml f19581e;

    static {
        HashMap map = new HashMap();
        f19575f = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f19576g = "Crashlytics Android SDK/20.1.1";
    }

    public yc0(Context context, fq1 fq1Var, C2868uc c2868uc, kx4 kx4Var, C2527ml c2527ml) {
        this.f19577a = context;
        this.f19578b = fq1Var;
        this.f19579c = c2868uc;
        this.f19580d = kx4Var;
        this.f19581e = c2527ml;
    }

    /* JADX INFO: renamed from: c */
    public static C1573ik m11582c(by3 by3Var, int i) {
        String str = (String) by3Var.f1864b;
        String str2 = (String) by3Var.f1863a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) by3Var.f1865c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        by3 by3Var2 = (by3) by3Var.f1866d;
        if (i >= 8) {
            by3 by3Var3 = by3Var2;
            while (by3Var3 != null) {
                by3Var3 = (by3) by3Var3.f1866d;
                i2++;
            }
        }
        int i3 = i2;
        List listM11583d = m11583d(stackTraceElementArr, 4);
        if (listM11583d == null) {
            C0522cg.m1954n("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        C1573ik c1573ikM11582c = (by3Var2 == null || i3 != 0) ? null : m11582c(by3Var2, i + 1);
        if (b == 1) {
            return new C1573ik(str, str2, listM11583d, c1573ikM11582c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static List m11583d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            C2472lk c2472lk = new C2472lk();
            c2472lk.f10003e = i;
            c2472lk.f10004f = (byte) (c2472lk.f10004f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            c2472lk.f9999a = jMax;
            byte b = (byte) (c2472lk.f10004f | 1);
            c2472lk.f10000b = str;
            c2472lk.f10001c = fileName;
            c2472lk.f10002d = lineNumber;
            c2472lk.f10004f = (byte) (b | 2);
            arrayList.add(c2472lk.m7259a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static C2369jk m11584e() {
        return new C2369jk(0L, SessionDescription.SUPPORTED_SDP_VERSION, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    /* JADX INFO: renamed from: a */
    public final List m11585a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        C2868uc c2868uc = this.f19579c;
        String str = c2868uc.f16886e;
        if (str == null) {
            C0522cg.m1954n("Null name");
            return null;
        }
        String str2 = c2868uc.f16883b;
        if (b == 3) {
            return Collections.singletonList(new C1533hk(0L, 0L, str, str2));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX INFO: renamed from: b */
    public final C2706qk m11586b(int i) {
        boolean z;
        Float fValueOf;
        int i2;
        long j;
        Context context = this.f19577a;
        boolean z2 = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                z = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra2 != -1 && intExtra3 != -1) {
                        fValueOf = Float.valueOf(intExtra2 / intExtra3);
                    }
                } catch (IllegalStateException e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                }
                Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
                if (z || fValueOf == null) {
                    i2 = 1;
                } else {
                    i2 = ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
                }
                if (!u30.m10250H() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long jM10282i = u30.m10282i(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = jM10282i - memoryInfo.availMem;
                if (j <= 0) {
                    j = 0;
                }
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                long blockSize = statFs.getBlockSize();
                long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
                C2663pk c2663pk = new C2663pk();
                c2663pk.f13502a = dValueOf;
                c2663pk.f13503b = i2;
                byte b = (byte) (c2663pk.f13508g | 1);
                c2663pk.f13504c = z2;
                c2663pk.f13505d = i;
                c2663pk.f13506e = j;
                c2663pk.f13507f = blockCount;
                c2663pk.f13508g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return c2663pk.m8910a();
            }
            z = false;
        } catch (IllegalStateException e2) {
            e = e2;
            z = false;
        }
        fValueOf = null;
        if (fValueOf != null) {
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = 1;
        }
        if (!u30.m10250H()) {
            z2 = true;
        }
        long jM10282i2 = u30.m10282i(context);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        j = jM10282i2 - memoryInfo2.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize2 = statFs2.getBlockSize();
        long blockCount2 = (((long) statFs2.getBlockCount()) * blockSize2) - (blockSize2 * ((long) statFs2.getAvailableBlocks()));
        C2663pk c2663pk2 = new C2663pk();
        c2663pk2.f13502a = dValueOf;
        c2663pk2.f13503b = i2;
        byte b2 = (byte) (c2663pk2.f13508g | 1);
        c2663pk2.f13504c = z2;
        c2663pk2.f13505d = i;
        c2663pk2.f13506e = j;
        c2663pk2.f13507f = blockCount2;
        c2663pk2.f13508g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
        return c2663pk2.m8910a();
    }
}
