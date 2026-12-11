package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qt1 extends nt1 {

    /* JADX INFO: renamed from: b */
    public final xn1 f14379b;

    public qt1(xn1 xn1Var) {
        xn1Var.getClass();
        this.f14379b = xn1Var;
    }

    @Override // p000.nt1
    /* JADX INFO: renamed from: a */
    public final String mo4559a() {
        return "push";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.nt1
    /* JADX INFO: renamed from: b */
    public final Object mo4560b(z80 z80Var) {
        pt1 pt1Var;
        if (z80Var instanceof pt1) {
            pt1Var = (pt1) z80Var;
            int i = pt1Var.f13666c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pt1Var.f13666c = i - Integer.MIN_VALUE;
            } else {
                pt1Var = new pt1(this, z80Var);
            }
        } else {
            pt1Var = new pt1(this, z80Var);
        }
        Object objMo2003b = pt1Var.f13664a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pt1Var.f13666c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objMo2003b);
            pt1Var.f13666c = 1;
            objMo2003b = this.f14379b.mo2003b(true, pt1Var);
            if (objMo2003b == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objMo2003b);
        }
        return ((Boolean) objMo2003b).booleanValue() ? nt1.EnumC2577a.PERMISSION_GRANTED : nt1.EnumC2577a.PERMISSION_DENIED;
    }
}
