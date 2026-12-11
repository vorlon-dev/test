package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x13 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t13 f18668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s13 f18669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ic2 f18670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x13(t13 t13Var, s13 s13Var, ic2 ic2Var) {
        super(0);
        this.f18668a = t13Var;
        this.f18669b = s13Var;
        this.f18670c = ic2Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        t13 t13Var = this.f18668a;
        im1 im1Var = t13Var.f15799g;
        ArrayList arrayList = t13Var.f15800h;
        int i = t13Var.f15801i;
        int i2 = t13Var.f15796d;
        s13 s13Var = this.f18669b;
        if (i >= i2) {
            return "dropped " + s13Var.m9713c() + ", per-process cap of " + i2 + " reached";
        }
        ic2 ic2Var = this.f18670c;
        if (im1Var != null) {
            t13Var.f15801i = i + 1;
            ym4.m11704s(t13Var.f15797e, null, new w13(jd1.m6413S(ic2Var), im1Var, t13Var, null), 3);
            return null;
        }
        if (arrayList.size() >= t13Var.f15795c) {
            return "dropped " + s13Var.m9713c() + ", pre-attach queue is full";
        }
        t13Var.f15801i++;
        arrayList.add(ic2Var);
        return "queued " + s13Var.m9713c() + " until remote telemetry is attached";
    }
}
