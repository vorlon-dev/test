package p000;

import androidx.media3.common.C0104C;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: xu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3016xu extends y51 {

    /* JADX INFO: renamed from: a */
    public final l60 f19178a;

    /* JADX INFO: renamed from: c */
    public volatile j64 f19180c;

    /* JADX INFO: renamed from: d */
    public j64 f19181d;

    /* JADX INFO: renamed from: e */
    public j64 f19182e;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C3060yu f19184g;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f19179b = new AtomicInteger(C0104C.RATE_UNSET_INT);

    /* JADX INFO: renamed from: f */
    public final gr3 f19183f = new gr3(this, 7);

    public C3016xu(C3060yu c3060yu, l60 l60Var, String str) {
        this.f19184g = c3060yu;
        jd1.m6448t(l60Var, "delegate");
        this.f19178a = l60Var;
    }

    /* JADX INFO: renamed from: g */
    public static void m11393g(C3016xu c3016xu) {
        synchronized (c3016xu) {
            try {
                if (c3016xu.f19179b.get() != 0) {
                    return;
                }
                j64 j64Var = c3016xu.f19181d;
                j64 j64Var2 = c3016xu.f19182e;
                c3016xu.f19181d = null;
                c3016xu.f19182e = null;
                if (j64Var != null) {
                    super.mo1995b(j64Var);
                }
                if (j64Var2 != null) {
                    super.mo1997d(j64Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.n00
    /* JADX INFO: renamed from: a */
    public final j00 mo1994a(sl2 sl2Var, fl2 fl2Var, C0447av c0447av, nz1[] nz1VarArr) {
        j00 j00Var;
        AbstractC2932vu abstractC2932vu = c0447av.f1114c;
        if (abstractC2932vu == null) {
            abstractC2932vu = null;
        }
        if (abstractC2932vu == null) {
            return this.f19179b.get() >= 0 ? new kw0(this.f19180c, nz1VarArr) : this.f19178a.mo1994a(sl2Var, fl2Var, c0447av, nz1VarArr);
        }
        gl2 gl2Var = new gl2(this.f19178a, sl2Var, fl2Var, c0447av, this.f19183f, nz1VarArr);
        if (this.f19179b.incrementAndGet() > 0) {
            C3016xu c3016xu = (C3016xu) this.f19183f.f6099b;
            if (c3016xu.f19179b.decrementAndGet() == 0) {
                m11393g(c3016xu);
            }
            return new kw0(this.f19180c, nz1VarArr);
        }
        try {
            abstractC2932vu.applyRequestMetadata(new C2974wu(), this.f19184g.f20012b, gl2Var);
        } catch (Throwable th) {
            gl2Var.mo4231b(j64.f8222j.m6334h("Credentials should use fail() instead of throwing exceptions").m6333g(th));
        }
        synchronized (gl2Var.f6006h) {
            try {
                j00 j00Var2 = gl2Var.f6007i;
                j00Var = j00Var2;
                if (j00Var2 == null) {
                    gl0 gl0Var = new gl0();
                    gl2Var.f6009k = gl0Var;
                    gl2Var.f6007i = gl0Var;
                    j00Var = gl0Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j00Var;
    }

    @Override // p000.y51, p000.ng2
    /* JADX INFO: renamed from: b */
    public final void mo1995b(j64 j64Var) {
        jd1.m6448t(j64Var, "status");
        synchronized (this) {
            try {
                if (this.f19179b.get() < 0) {
                    this.f19180c = j64Var;
                    this.f19179b.addAndGet(Integer.MAX_VALUE);
                    if (this.f19179b.get() != 0) {
                        this.f19181d = j64Var;
                    } else {
                        super.mo1995b(j64Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.y51, p000.ng2
    /* JADX INFO: renamed from: d */
    public final void mo1997d(j64 j64Var) {
        jd1.m6448t(j64Var, "status");
        synchronized (this) {
            try {
                if (this.f19179b.get() < 0) {
                    this.f19180c = j64Var;
                    this.f19179b.addAndGet(Integer.MAX_VALUE);
                } else if (this.f19182e != null) {
                    return;
                }
                if (this.f19179b.get() != 0) {
                    this.f19182e = j64Var;
                } else {
                    super.mo1997d(j64Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.y51
    /* JADX INFO: renamed from: f */
    public final l60 mo3485f() {
        return this.f19178a;
    }
}
