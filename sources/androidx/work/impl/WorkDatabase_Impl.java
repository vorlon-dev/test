package androidx.work.impl;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.ah0;
import p000.am0;
import p000.bm0;
import p000.dr3;
import p000.e02;
import p000.ka4;
import p000.kd1;
import p000.kx4;
import p000.lb4;
import p000.lx4;
import p000.ma4;
import p000.se3;
import p000.ux4;
import p000.wx4;
import p000.yk3;
import p000.zl2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: k */
    public volatile ux4 f997k;

    /* JADX INFO: renamed from: l */
    public volatile bm0 f998l;

    /* JADX INFO: renamed from: m */
    public volatile wx4 f999m;

    /* JADX INFO: renamed from: n */
    public volatile lb4 f1000n;

    /* JADX INFO: renamed from: o */
    public volatile kx4 f1001o;

    /* JADX INFO: renamed from: p */
    public volatile lx4 f1002p;

    /* JADX INFO: renamed from: q */
    public volatile se3 f1003q;

    @Override // p000.br3
    /* JADX INFO: renamed from: d */
    public final e02 mo1179d() {
        return new e02(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // p000.br3
    /* JADX INFO: renamed from: e */
    public final ma4 mo1180e(ah0 ah0Var) {
        dr3 dr3Var = new dr3(ah0Var, new kd1(this, 24));
        Context context = ah0Var.f307a;
        ka4.Companion.getClass();
        return ah0Var.f309c.mo7118d(new ka4(context, ah0Var.f308b, dr3Var, false, false));
    }

    @Override // p000.br3
    /* JADX INFO: renamed from: f */
    public final List mo1181f(Map map) {
        return Arrays.asList(new zl2(13, 14, 9), new zl2());
    }

    @Override // p000.br3
    /* JADX INFO: renamed from: h */
    public final Set mo1182h() {
        return new HashSet();
    }

    @Override // p000.br3
    /* JADX INFO: renamed from: i */
    public final Map mo1183i() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(ux4.class, list);
        map.put(bm0.class, list);
        map.put(wx4.class, list);
        map.put(lb4.class, list);
        map.put(kx4.class, list);
        map.put(lx4.class, list);
        map.put(se3.class, list);
        map.put(yk3.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: o */
    public final bm0 mo1172o() {
        bm0 bm0Var;
        if (this.f998l != null) {
            return this.f998l;
        }
        synchronized (this) {
            try {
                if (this.f998l == null) {
                    this.f998l = new bm0(this);
                }
                bm0Var = this.f998l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bm0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: p */
    public final se3 mo1173p() {
        se3 se3Var;
        if (this.f1003q != null) {
            return this.f1003q;
        }
        synchronized (this) {
            try {
                if (this.f1003q == null) {
                    this.f1003q = new se3((WorkDatabase) this);
                }
                se3Var = this.f1003q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return se3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: q */
    public final lb4 mo1174q() {
        lb4 lb4Var;
        if (this.f1000n != null) {
            return this.f1000n;
        }
        synchronized (this) {
            try {
                if (this.f1000n == null) {
                    this.f1000n = new lb4(this);
                }
                lb4Var = this.f1000n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lb4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: r */
    public final kx4 mo1175r() {
        kx4 kx4Var;
        if (this.f1001o != null) {
            return this.f1001o;
        }
        synchronized (this) {
            try {
                if (this.f1001o == null) {
                    kx4 kx4Var2 = new kx4();
                    kx4Var2.f9527a = this;
                    kx4Var2.f9528b = new am0(this, 3);
                    this.f1001o = kx4Var2;
                }
                kx4Var = this.f1001o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kx4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: s */
    public final lx4 mo1176s() {
        lx4 lx4Var;
        if (this.f1002p != null) {
            return this.f1002p;
        }
        synchronized (this) {
            try {
                if (this.f1002p == null) {
                    this.f1002p = new lx4(this);
                }
                lx4Var = this.f1002p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lx4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: t */
    public final ux4 mo1177t() {
        ux4 ux4Var;
        if (this.f997k != null) {
            return this.f997k;
        }
        synchronized (this) {
            try {
                if (this.f997k == null) {
                    this.f997k = new ux4(this);
                }
                ux4Var = this.f997k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ux4Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: u */
    public final wx4 mo1178u() {
        wx4 wx4Var;
        if (this.f999m != null) {
            return this.f999m;
        }
        synchronized (this) {
            try {
                if (this.f999m == null) {
                    this.f999m = new wx4(this);
                }
                wx4Var = this.f999m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wx4Var;
    }
}
