package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ht1 extends nt1 {

    /* JADX INFO: renamed from: b */
    public final cm1 f6784b;

    public ht1(cm1 cm1Var) {
        cm1Var.getClass();
        this.f6784b = cm1Var;
    }

    @Override // p000.nt1
    /* JADX INFO: renamed from: a */
    public final String mo4559a() {
        return "location";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.nt1
    /* JADX INFO: renamed from: b */
    public final Object mo4560b(z80 z80Var) {
        gt1 gt1Var;
        if (z80Var instanceof gt1) {
            gt1Var = (gt1) z80Var;
            int i = gt1Var.f6125c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt1Var.f6125c = i - Integer.MIN_VALUE;
            } else {
                gt1Var = new gt1(this, z80Var);
            }
        } else {
            gt1Var = new gt1(this, z80Var);
        }
        Object objMo1573a = gt1Var.f6123a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = gt1Var.f6125c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objMo1573a);
            gt1Var.f6125c = 1;
            objMo1573a = this.f6784b.mo1573a(gt1Var);
            if (objMo1573a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objMo1573a);
        }
        boolean zBooleanValue = ((Boolean) objMo1573a).booleanValue();
        if (zBooleanValue) {
            return nt1.EnumC2577a.PERMISSION_GRANTED;
        }
        if (!zBooleanValue) {
            return nt1.EnumC2577a.PERMISSION_DENIED;
        }
        C0522cg.m1945e();
        return null;
    }
}
