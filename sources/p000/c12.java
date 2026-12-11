package p000;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c12 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ q42[] f1946d;

    /* JADX INFO: renamed from: a */
    public final String f1947a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal f1948b;

    /* JADX INFO: renamed from: c */
    public final vf0 f1949c;

    static {
        ch3 ch3Var = new ch3(AbstractC1287cv.NO_RECEIVER, c12.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        fm3.f5138a.getClass();
        f1946d = new q42[]{ch3Var};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [a12] */
    public c12(Context context, String str) {
        context.getClass();
        this.f1947a = str;
        this.f1948b = new ThreadLocal();
        final int i = 0;
        final int i2 = 1;
        this.f1949c = (vf0) yk3.m11650m(str, new kl5(new n91(this) { // from class: a12

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ c12 f26b;

            {
                this.f26b = this;
            }

            @Override // p000.n91
            public final Object invoke(Object obj) {
                int i3 = i;
                c12 c12Var = this.f26b;
                switch (i3) {
                    case 0:
                        va0 va0Var = (va0) obj;
                        va0Var.getClass();
                        Log.w(fm3.m3701a(c12.class).m3239f(), "CorruptionException in " + c12Var.f1947a + " DataStore running in process " + Process.myPid(), va0Var);
                        return new xq2(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = c12Var.f1947a;
                        LinkedHashSet linkedHashSet = m14.f10307a;
                        linkedHashSet.getClass();
                        return jd1.m6413S(new k14(context2, str2, n14.f10923a, new eg0(linkedHashSet, null, 6), new l14(3, null)));
                }
            }
        }, 22), new n91(this) { // from class: a12

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ c12 f26b;

            {
                this.f26b = this;
            }

            @Override // p000.n91
            public final Object invoke(Object obj) {
                int i3 = i2;
                c12 c12Var = this.f26b;
                switch (i3) {
                    case 0:
                        va0 va0Var = (va0) obj;
                        va0Var.getClass();
                        Log.w(fm3.m3701a(c12.class).m3239f(), "CorruptionException in " + c12Var.f1947a + " DataStore running in process " + Process.myPid(), va0Var);
                        return new xq2(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = c12Var.f1947a;
                        LinkedHashSet linkedHashSet = m14.f10307a;
                        linkedHashSet.getClass();
                        return jd1.m6413S(new k14(context2, str2, n14.f10923a, new eg0(linkedHashSet, null, 6), new l14(3, null)));
                }
            }
        }, 8).getValue(context, f1946d[0]);
    }

    /* JADX INFO: renamed from: a */
    public final void m1767a(n91 n91Var) {
    }

    /* JADX INFO: renamed from: b */
    public final Object m1768b(xe3 xe3Var, Long l) {
        xe3Var.getClass();
        return ym4.m11671D(jr0.f8629a, new C2631ow(this, xe3Var, l, (Continuation) null));
    }
}
