package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j62 extends yt2 {

    /* JADX INFO: renamed from: d */
    public Object f8214d;

    public j62(String str) {
        oq4.m8563C(str);
        this.f8214d = str;
    }

    /* JADX INFO: renamed from: D */
    public final String m6322D() {
        return mo6325c(mo1588r());
    }

    /* JADX INFO: renamed from: E */
    public final void m6323E() {
        Object obj = this.f8214d;
        if (obj instanceof C2998xf) {
            return;
        }
        C2998xf c2998xf = new C2998xf();
        this.f8214d = c2998xf;
        c2998xf.m11285m(mo1588r(), (String) obj);
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: a */
    public final String mo6324a(String str) {
        m6323E();
        return super.mo6324a(str);
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: c */
    public final String mo6325c(String str) {
        if (this.f8214d instanceof C2998xf) {
            return super.mo6325c(str);
        }
        return mo1588r().equals(str) ? (String) this.f8214d : "";
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: d */
    public final void mo6326d(String str, String str2) {
        m6323E();
        super.mo6326d("pubSysKey", str2);
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: e */
    public final C2998xf mo4254e() {
        m6323E();
        return (C2998xf) this.f8214d;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: f */
    public final String mo4255f() {
        gq0 gq0Var = this.f20004a;
        return gq0Var != null ? gq0Var.mo4255f() : "";
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: h */
    public final int mo4256h() {
        return 0;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: j */
    public final yt2 mo4258j(yt2 yt2Var) {
        j62 j62Var = (j62) super.mo4258j(yt2Var);
        Object obj = this.f8214d;
        if (obj instanceof C2998xf) {
            j62Var.f8214d = ((C2998xf) obj).clone();
        }
        return j62Var;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: k */
    public final List mo4259k() {
        return yt2.f20003c;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: n */
    public final boolean mo4260n() {
        return this.f8214d instanceof C2998xf;
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: s */
    public final String mo4261s() {
        return m6322D();
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: x */
    public final gq0 mo4263x() {
        return this.f20004a;
    }
}
