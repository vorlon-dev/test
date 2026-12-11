package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w23 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c33 f18032b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w23(c33 c33Var, int i) {
        super(0);
        this.f18031a = i;
        this.f18032b = c33Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f18031a;
        c33 c33Var = this.f18032b;
        switch (i) {
            case 0:
                c33Var.m1811c();
                break;
            case 1:
                c33Var.m1810b();
                break;
            default:
                c33Var.m1811c();
                break;
        }
        return Unit.INSTANCE;
    }
}
