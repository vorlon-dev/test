package p000;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qd2 {

    /* JADX INFO: renamed from: b */
    public static ck1 f14086b;

    /* JADX INFO: renamed from: d */
    public static volatile km1 f14088d;

    /* JADX INFO: renamed from: a */
    public static final qd2 f14085a = new qd2();

    /* JADX INFO: renamed from: c */
    public static final CopyOnWriteArraySet f14087c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e */
    public static volatile n91 f14089e = C2699a.f14093a;

    /* JADX INFO: renamed from: f */
    public static final s80 f14090f = u30.m10266a(rl5.m9600t(lh0.m7221a(), in0.f7320a));

    /* JADX INFO: renamed from: g */
    public static gc2 f14091g = gc2.WARN;

    /* JADX INFO: renamed from: h */
    public static gc2 f14092h = gc2.NONE;

    /* JADX INFO: renamed from: qd2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2699a extends o52 implements n91 {

        /* JADX INFO: renamed from: a */
        public static final C2699a f14093a = new C2699a();

        public C2699a() {
            super(1);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            ((gc2) obj).getClass();
            return Boolean.FALSE;
        }
    }

    private qd2() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m9186a(gc2 gc2Var) {
        gc2Var.getClass();
        return gc2Var.compareTo(f14092h) < 1 || gc2Var.compareTo(f14091g) < 1;
    }

    /* JADX INFO: renamed from: b */
    public static final void m9187b(gc2 gc2Var, String str) {
        gc2Var.getClass();
        m9188c(gc2Var, str, null);
    }

    /* JADX INFO: renamed from: c */
    public static final void m9188c(gc2 gc2Var, String str, Throwable th) {
        String str2;
        gc2Var.getClass();
        str.getClass();
        String str3 = "[" + Thread.currentThread().getName() + "] " + str;
        f14085a.getClass();
        if (gc2Var.compareTo(f14091g) < 1) {
            switch (nd2.f11105a[gc2Var.ordinal()]) {
                case 1:
                    Log.v("OneSignal", str3, th);
                    break;
                case 2:
                    Log.d("OneSignal", str3, th);
                    break;
                case 3:
                    Log.i("OneSignal", str3, th);
                    break;
                case 4:
                    Log.w("OneSignal", str3, th);
                    break;
                case 5:
                case 6:
                    Log.e("OneSignal", str3, th);
                    break;
            }
        }
        if (gc2Var.compareTo(f14092h) < 1) {
            try {
                String strM8760D0 = p74.m8760D0(str3.concat("\n"));
                if (th != null) {
                    String str4 = strM8760D0 + th.getMessage();
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    strM8760D0 = str4 + stringWriter;
                }
                xd4.m11265g(new pd2(gc2Var, strM8760D0, null));
            } catch (Throwable th2) {
                Log.e("OneSignal", "Error showing logging message.", th2);
            }
        }
        f14085a.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = f14087c;
        if (!copyOnWriteArraySet.isEmpty()) {
            if (th != null) {
                str2 = str3 + '\n' + Log.getStackTraceString(th);
            } else {
                str2 = str3;
            }
            Iterator it = copyOnWriteArraySet.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    xh2.m11303i();
                    return;
                } else {
                    new z43(gc2Var, str2);
                    throw null;
                }
            }
        }
        km1 km1Var = f14088d;
        if (km1Var == null || gc2Var == gc2.NONE || !((Boolean) f14089e.invoke(gc2Var)).booleanValue()) {
            return;
        }
        ym4.m11704s(f14090f, null, new od2(km1Var, gc2Var, str3, th, null), 3);
    }

    /* JADX INFO: renamed from: d */
    public static void m9189d(String str) {
        str.getClass();
        m9188c(gc2.WARN, str, null);
    }
}
