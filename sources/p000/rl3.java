package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rl3 implements to1 {

    /* JADX INFO: renamed from: a */
    public final xk1 f14866a;

    /* JADX INFO: renamed from: b */
    public final vm1 f14867b;

    public rl3(xk1 xk1Var, vm1 vm1Var) {
        xk1Var.getClass();
        vm1Var.getClass();
        this.f14866a = xk1Var;
        this.f14867b = vm1Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m9564a(String str, String str2, String str3, z80 z80Var) {
        ql3 ql3Var;
        if (z80Var instanceof ql3) {
            ql3Var = (ql3) z80Var;
            int i = ql3Var.f14237c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ql3Var.f14237c = i - Integer.MIN_VALUE;
            } else {
                ql3Var = new ql3(this, z80Var);
            }
        } else {
            ql3Var = new ql3(this, z80Var);
        }
        ql3 ql3Var2 = ql3Var;
        Object obj = ql3Var2.f14235a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ql3Var2.f14237c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                vk1 vk1VarM6544a = ((jm0) this.f14866a).m6544a();
                vm1 vm1Var = this.f14867b;
                ql3Var2.f14237c = 1;
                if (((ru2) vm1Var).m9659b(str, str3, str2, vk1VarM6544a, ql3Var2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
        } catch (C2924vm e) {
            String str4 = "Receive receipt failed with statusCode: " + e.f17760a + " response: " + e.f17761b;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, str4, null);
        }
        return Unit.INSTANCE;
    }
}
