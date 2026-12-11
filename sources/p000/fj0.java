package p000;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements c72 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5079a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f5080b;

    /* JADX INFO: renamed from: c */
    public final Object f5081c;

    public fj0(e72 e72Var) {
        this.f5080b = e72Var;
        C2394jz c2394jz = C2394jz.f8804c;
        Class<?> cls = e72Var.getClass();
        C1550hz c1550hz = (C1550hz) c2394jz.f8805a.get(cls);
        this.f5081c = c1550hz == null ? c2394jz.m6646a(cls, null) : c1550hz;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        int i = this.f5079a;
        Object obj = this.f5080b;
        Object obj2 = this.f5081c;
        switch (i) {
            case 0:
                dj0 dj0Var = (dj0) obj;
                switch (ej0.f4434a[u62Var.ordinal()]) {
                    case 1:
                        dj0Var.mo3117Q(f72Var);
                        break;
                    case 2:
                        dj0Var.mo3118b(f72Var);
                        break;
                    case 3:
                        dj0Var.mo3120o(f72Var);
                        break;
                    case 4:
                        dj0Var.mo3116L(f72Var);
                        break;
                    case 5:
                        dj0Var.mo3121p(f72Var);
                        break;
                    case 6:
                        dj0Var.mo3119i(f72Var);
                        break;
                    case 7:
                        C0522cg.m1952l("ON_ANY must not been send by anybody");
                        break;
                    default:
                        C0522cg.m1945e();
                        break;
                }
                c72 c72Var = (c72) obj2;
                if (c72Var != null) {
                    c72Var.mo128z(f72Var, u62Var);
                }
                break;
            case 1:
                if (u62Var == u62.ON_START) {
                    ((w62) obj).mo4829b(this);
                    ((kt3) obj2).m6924d();
                }
                break;
            default:
                HashMap map = ((C1550hz) obj2).f6862a;
                C1550hz.m4748a((List) map.get(u62Var), f72Var, u62Var, obj);
                C1550hz.m4748a((List) map.get(u62.ON_ANY), f72Var, u62Var, obj);
                break;
        }
    }

    public fj0(dj0 dj0Var, c72 c72Var) {
        dj0Var.getClass();
        this.f5080b = dj0Var;
        this.f5081c = c72Var;
    }

    public fj0(w62 w62Var, kt3 kt3Var) {
        this.f5080b = w62Var;
        this.f5081c = kt3Var;
    }
}
