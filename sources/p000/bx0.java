package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bx0 implements dl1 {

    /* JADX INFO: renamed from: a */
    public final il1 f1812a;

    public bx0(il1 il1Var) {
        il1Var.getClass();
        this.f1812a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1670a(String str, z80 z80Var) {
        ax0 ax0Var;
        if (z80Var instanceof ax0) {
            ax0Var = (ax0) z80Var;
            int i = ax0Var.f1176c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ax0Var.f1176c = i - Integer.MIN_VALUE;
            } else {
                ax0Var = new ax0(this, z80Var);
            }
        } else {
            ax0Var = new ax0(this, z80Var);
        }
        Object objM10688d = ax0Var.f1174a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ax0Var.f1176c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            ax0Var.f1176c = 1;
            objM10688d = ((vi1) this.f1812a).m10688d(str, null, ax0Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        return new cx0(kj1Var.f9264a, kj1Var.f9265b);
    }
}
