package p000;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z55 extends tl5 {

    /* JADX INFO: renamed from: a */
    public final gu5 f20349a;

    /* JADX INFO: renamed from: b */
    public final zx5 f20350b;

    public z55(gu5 gu5Var) {
        lh0.m7228k(gu5Var);
        this.f20349a = gu5Var;
        zx5 zx5Var = gu5Var.f6146B;
        gu5.m4322l(zx5Var);
        this.f20350b = zx5Var;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: a */
    public final void mo1503a(Bundle bundle) {
        zx5 zx5Var = this.f20350b;
        ((gu5) zx5Var.f19021a).f6175z.getClass();
        zx5Var.m12104b0(bundle, System.currentTimeMillis());
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: b */
    public final void mo1504b(String str) {
        gu5 gu5Var = this.f20349a;
        dn5 dn5Var = gu5Var.f6147C;
        gu5.m4320j(dn5Var);
        gu5Var.f6175z.getClass();
        dn5Var.m3135Q(SystemClock.elapsedRealtime(), str);
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: c */
    public final void mo1505c(String str, String str2, Bundle bundle) {
        this.f20350b.m12095S(str, str2, bundle);
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: d */
    public final void mo1506d(String str) {
        gu5 gu5Var = this.f20349a;
        dn5 dn5Var = gu5Var.f6147C;
        gu5.m4320j(dn5Var);
        gu5Var.f6175z.getClass();
        dn5Var.m3134P(SystemClock.elapsedRealtime(), str);
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: e */
    public final int mo1507e(String str) {
        zx5 zx5Var = this.f20350b;
        zx5Var.getClass();
        lh0.m7225h(str);
        ((gu5) zx5Var.f19021a).getClass();
        return 25;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: f */
    public final Map mo1508f(String str, String str2, boolean z) {
        zx5 zx5Var = this.f20350b;
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        au5 au5Var = gu5Var.f6171v;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(au5Var);
        if (au5Var.m1246U()) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (sl4.m9864e()) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        au5 au5Var2 = gu5Var.f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.m1250Y(atomicReference, 5000L, "get user properties", new yq5(zx5Var, atomicReference, str, str2, z));
        List<f46> list = (List) atomicReference.get();
        if (list == null) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        C1478ge c1478ge = new C1478ge(list.size());
        for (f46 f46Var : list) {
            Object objM3542i = f46Var.m3542i();
            if (objM3542i != null) {
                c1478ge.put(f46Var.f4816b, objM3542i);
            }
        }
        return c1478ge;
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: g */
    public final void mo1509g(String str, String str2, Bundle bundle) {
        zx5 zx5Var = this.f20349a.f6146B;
        gu5.m4322l(zx5Var);
        zx5Var.m12105c0(str, str2, bundle);
    }

    @Override // p000.by5
    /* JADX INFO: renamed from: h */
    public final List mo1510h(String str, String str2) {
        zx5 zx5Var = this.f20350b;
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        au5 au5Var = gu5Var.f6171v;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(au5Var);
        if (au5Var.m1246U()) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (sl4.m9864e()) {
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        au5 au5Var2 = gu5Var.f6171v;
        gu5.m4323m(au5Var2);
        au5Var2.m1250Y(atomicReference, 5000L, "get conditional user properties", new RunnableC2679q(zx5Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return j46.m6247J0(list);
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3248f.m12036b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // p000.by5
    public final String zzh() {
        zy5 zy5Var = ((gu5) this.f20350b.f19021a).f6145A;
        gu5.m4322l(zy5Var);
        oy5 oy5Var = zy5Var.f20851c;
        if (oy5Var != null) {
            return oy5Var.f13026a;
        }
        return null;
    }

    @Override // p000.by5
    public final String zzi() {
        zy5 zy5Var = ((gu5) this.f20350b.f19021a).f6145A;
        gu5.m4322l(zy5Var);
        oy5 oy5Var = zy5Var.f20851c;
        if (oy5Var != null) {
            return oy5Var.f13027b;
        }
        return null;
    }

    @Override // p000.by5
    public final String zzj() {
        return (String) this.f20350b.f20827v.get();
    }

    @Override // p000.by5
    public final String zzk() {
        return this.f20350b.m12106d0();
    }

    @Override // p000.by5
    public final long zzl() {
        j46 j46Var = this.f20349a.f6173x;
        gu5.m4321k(j46Var);
        return j46Var.m6274N0();
    }
}
