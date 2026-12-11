package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g21 implements ew0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5518a;

    /* JADX INFO: renamed from: b */
    public final kl5 f5519b;

    /* JADX INFO: renamed from: c */
    public final sh3 f5520c;

    public /* synthetic */ g21(kl5 kl5Var, sh3 sh3Var, int i) {
        this.f5518a = i;
        this.f5519b = kl5Var;
        this.f5520c = sh3Var;
    }

    @Override // p000.th3
    public final Object get() {
        int i = this.f5518a;
        sh3 sh3Var = this.f5520c;
        kl5 kl5Var = this.f5519b;
        switch (i) {
            case 0:
                Context context = (Context) kl5Var.f9339b;
                fa0 fa0Var = (fa0) sh3Var.get();
                d21 d21Var = e21.Companion;
                d21Var.getClass();
                context.getClass();
                fa0Var.getClass();
                return d21.m2857a(d21Var, jc4.f8335e, new kl5(new C2440ky(24), 22), u30.m10266a(fa0Var), new c21(context, 0));
            default:
                return new bg3((Context) kl5Var.f9339b, (kq4) sh3Var.get());
        }
    }
}
