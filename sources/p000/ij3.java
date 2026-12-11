package p000;

import com.onesignal.common.AndroidUtils;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ij3 implements ro1 {

    /* JADX INFO: renamed from: a */
    public final no1 f7245a;

    /* JADX INFO: renamed from: b */
    public o94 f7246b;

    /* JADX INFO: renamed from: c */
    public String f7247c;

    public ij3(no1 no1Var, xk1 xk1Var) {
        no1Var.getClass();
        xk1Var.getClass();
        this.f7245a = no1Var;
        this.f7246b = o94.NO_PERMISSION;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m4948a(z80 z80Var) {
        hj3 hj3Var;
        o94 o94Var;
        if (z80Var instanceof hj3) {
            hj3Var = (hj3) z80Var;
            int i = hj3Var.f6645d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hj3Var.f6645d = i - Integer.MIN_VALUE;
            } else {
                hj3Var = new hj3(this, z80Var);
            }
        } else {
            hj3Var = new hj3(this, z80Var);
        }
        Object objMo7246b = hj3Var.f6643b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = hj3Var.f6645d;
        boolean zM8013c = true;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objMo7246b);
            AndroidUtils.f3031a.getClass();
            int i3 = gj3.f5949a[wk1.OK.ordinal()];
            if (i3 == 1) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.INFO, "Could not find the Jetpack/AndroidX. Please make sure it has been correctly added to your project.", null);
                this.f7246b = o94.MISSING_JETPACK_LIBRARY;
            } else if (i3 != 2) {
                hj3Var.f6642a = this;
                hj3Var.f6645d = 1;
                objMo7246b = this.f7245a.mo7246b(hj3Var);
                if (objMo7246b == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.INFO, "The included Jetpack/AndroidX Library is too old or incomplete.", null);
                this.f7246b = o94.OUTDATED_JETPACK_LIBRARY;
            }
            return new jj3(this.f7247c, this.f7246b);
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = hj3Var.f6642a;
        AbstractC2425a.m6890b(objMo7246b);
        mo1 mo1Var = (mo1) objMo7246b;
        o94 o94Var2 = mo1Var.f10714b;
        int iM8012b = o94Var2.m8012b();
        o94 o94Var3 = o94.SUBSCRIBED;
        if (iM8012b != o94Var3.m8012b()) {
            if (o94Var2.m8012b() < o94Var3.m8012b()) {
                this.getClass();
                if (!mo1Var.f10715c && (this.f7247c != null || (o94Var2.m8013c() && (o94Var = this.f7246b) != o94.NO_PERMISSION && !o94Var.m8013c()))) {
                    zM8013c = false;
                }
            } else {
                zM8013c = this.f7246b.m8013c();
            }
        }
        if (zM8013c) {
            this.f7246b = o94Var2;
            this.f7247c = mo1Var.f10713a;
        }
        return new jj3(this.f7247c, this.f7246b);
    }
}
