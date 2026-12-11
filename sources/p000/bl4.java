package p000;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bl4 {

    /* JADX INFO: renamed from: e */
    public static volatile cf0 f1622e;

    /* JADX INFO: renamed from: a */
    public final dl4 f1623a;

    /* JADX INFO: renamed from: b */
    public final dl4 f1624b;

    /* JADX INFO: renamed from: c */
    public final lj0 f1625c;

    /* JADX INFO: renamed from: d */
    public final C2527ml f1626d;

    public bl4(dl4 dl4Var, dl4 dl4Var2, lj0 lj0Var, C2527ml c2527ml, by3 by3Var) {
        this.f1623a = dl4Var;
        this.f1624b = dl4Var2;
        this.f1625c = lj0Var;
        this.f1626d = c2527ml;
        ((Executor) by3Var.f1863a).execute(new vl2(by3Var, 23));
    }

    /* JADX INFO: renamed from: a */
    public static bl4 m1521a() {
        cf0 cf0Var = f1622e;
        if (cf0Var != null) {
            return (bl4) cf0Var.f2223f.get();
        }
        C0522cg.m1953m("Not initialized!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m1522b(Context context) {
        if (f1622e == null) {
            synchronized (bl4.class) {
                try {
                    if (f1622e == null) {
                        bf0 bf0Var = new bf0();
                        context.getClass();
                        bf0Var.f1496a = context;
                        f1622e = bf0Var.m1443a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final zk4 m1523c(C2383ju c2383ju) {
        byte[] bytes;
        Set setUnmodifiableSet = c2383ju instanceof C2383ju ? Collections.unmodifiableSet(C2383ju.f8699d) : Collections.singleton(new wr0("proto"));
        lx4 lx4VarM3422a = C1393em.m3422a();
        c2383ju.getClass();
        lx4VarM3422a.f10255b = "cct";
        String str = c2383ju.f8702a;
        String str2 = c2383ju.f8703b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = n32.m7634j("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        lx4VarM3422a.f10256c = bytes;
        return new zk4(setUnmodifiableSet, lx4VarM3422a.m7341q(), this);
    }
}
