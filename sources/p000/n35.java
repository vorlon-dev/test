package p000;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n35 implements InterfaceC2967wn {

    /* JADX INFO: renamed from: a */
    public final od1 f10952a;

    /* JADX INFO: renamed from: b */
    public final C2910v9 f10953b;

    /* JADX INFO: renamed from: c */
    public xj1 f10954c;

    /* JADX INFO: renamed from: d */
    public Set f10955d;

    /* JADX INFO: renamed from: e */
    public boolean f10956e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ he1 f10957f;

    public n35(he1 he1Var, od1 od1Var, C2910v9 c2910v9) {
        Objects.requireNonNull(he1Var);
        this.f10957f = he1Var;
        this.f10954c = null;
        this.f10955d = null;
        this.f10956e = false;
        this.f10952a = od1Var;
        this.f10953b = c2910v9;
    }

    @Override // p000.InterfaceC2967wn
    /* JADX INFO: renamed from: a */
    public final void mo7648a(n60 n60Var) {
        this.f10957f.f6556C.post(new eo3(this, n60Var, 13, false));
    }

    /* JADX INFO: renamed from: b */
    public final void m7649b(n60 n60Var) {
        l35 l35Var = (l35) this.f10957f.f6567y.get(this.f10953b);
        if (l35Var != null) {
            l35Var.m7084m(n60Var);
        }
    }
}
