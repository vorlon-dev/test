package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j35 implements InterfaceC3008xm {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8144b;

    public /* synthetic */ j35(Object obj, int i) {
        this.f8143a = i;
        this.f8144b = obj;
    }

    @Override // p000.InterfaceC3008xm
    /* JADX INFO: renamed from: a */
    public final void mo2838a(boolean z) {
        switch (this.f8143a) {
            case 0:
                Boolean boolValueOf = Boolean.valueOf(z);
                he1 he1Var = (he1) this.f8144b;
                he1Var.f6556C.sendMessage(he1Var.f6556C.obtainMessage(1, boolValueOf));
                break;
            default:
                hm5 hm5Var = (hm5) this.f8144b;
                if (!z) {
                    hm5Var.f6716c = false;
                    hm5 hm5Var2 = (hm5) this.f8144b;
                    if (hm5Var2.f6714a > 0 && !hm5Var2.f6716c) {
                        ((hm5) this.f8144b).f6715b.m3658a();
                        break;
                    }
                } else {
                    hm5Var.f6716c = true;
                    fj5 fj5Var = ((hm5) this.f8144b).f6715b;
                    fj5Var.f5101d.removeCallbacks(fj5Var.f5102e);
                    break;
                }
                break;
        }
    }
}
