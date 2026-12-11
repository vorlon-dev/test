package p000;

import kotlin.AbstractC2425a;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pn0 extends t12 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13546e;

    /* JADX INFO: renamed from: f */
    public final Object f13547f;

    public pn0(c22 c22Var) {
        this.f13546e = 2;
        this.f13547f = c22Var;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        switch (this.f13546e) {
        }
        return false;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) {
        int i = this.f13546e;
        Object obj = this.f13547f;
        switch (i) {
            case 0:
                ((on0) obj).dispose();
                return;
            case 1:
                ((n91) obj).invoke(th);
                return;
            case 2:
                c22 c22Var = (c22) obj;
                c22Var.getClass();
                c22.f1977a.get(c22Var);
                throw null;
            default:
                Object obj2 = c22.f1977a.get(m9923h());
                u12 u12Var = (u12) obj;
                if (obj2 instanceof i40) {
                    u12Var.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(((i40) obj2).f6952a)));
                    return;
                } else {
                    u12Var.resumeWith(Result.m12273constructorimpl(AbstractC3062yw.m11767A(obj2)));
                    return;
                }
        }
    }

    public /* synthetic */ pn0(Object obj, int i) {
        this.f13546e = i;
        this.f13547f = obj;
    }
}
