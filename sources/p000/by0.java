package p000;

import android.content.Context;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class by0 extends be1 {

    /* JADX INFO: renamed from: l */
    public static final C2826t9 f1852l = new C2826t9("Fido.FIDO2_API", new p25(11), new C2647p9());

    /* JADX INFO: renamed from: m */
    public static final C2826t9 f1853m = new C2826t9("ClientNotification.API", new p25(2), new C2647p9());

    /* JADX INFO: renamed from: n */
    public static final C2826t9 f1854n = new C2826t9("ClientTelemetry.API", new p25(3), new C2647p9());

    /* JADX INFO: renamed from: o */
    public static final C2826t9 f1855o = new C2826t9("SmsRetriever.API", new p25(8), new C2647p9());

    /* JADX INFO: renamed from: p */
    public static final C2826t9 f1856p = new C2826t9("CloudMessaging.API", new p25(9), new C2647p9());

    /* JADX INFO: renamed from: q */
    public static int f1857q = 1;

    /* JADX INFO: renamed from: c */
    public Task m1678c(tc4 tc4Var) {
        nc4 nc4VarM7717b = nc4.m7717b();
        nc4VarM7717b.f11097a = new sw0[]{yk3.f19810d};
        nc4VarM7717b.f11098b = false;
        nc4VarM7717b.f11100d = new v45(tc4Var, 0);
        return m1432b(2, nc4VarM7717b.m7718a());
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m1679d() {
        int i;
        try {
            i = f1857q;
            if (i == 1) {
                Context context = this.f1473a;
                ce1 ce1Var = ce1.f2196e;
                int iM3058c = ce1Var.m3058c(context, 12451000);
                if (iM3058c == 0) {
                    i = 4;
                    f1857q = 4;
                } else if (ce1Var.m3057a(iM3058c, context, null) != null || tp0.m10091a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    f1857q = 2;
                } else {
                    i = 3;
                    f1857q = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
