package p000;

import android.os.Build;

/* JADX INFO: renamed from: lo */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2479lo extends f70 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f10097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2479lo(g70 g70Var, int i) {
        super(g70Var);
        this.f10097f = i;
    }

    @Override // p000.f70
    /* JADX INFO: renamed from: a */
    public final boolean mo3563a(tx4 tx4Var) {
        int i = this.f10097f;
        tx4Var.getClass();
        switch (i) {
            case 0:
                return tx4Var.f16568j.f9706b;
            case 1:
                return tx4Var.f16568j.f9708d;
            case 2:
                return tx4Var.f16568j.f9705a == 2;
            case 3:
                int i2 = tx4Var.f16568j.f9705a;
                if (i2 != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i2 == 6;
                }
                return true;
            default:
                return tx4Var.f16568j.f9709e;
        }
    }

    @Override // p000.f70
    /* JADX INFO: renamed from: b */
    public final boolean mo3564b(Object obj) {
        boolean zBooleanValue;
        switch (this.f10097f) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                ps2 ps2Var = (ps2) obj;
                ps2Var.getClass();
                int i = Build.VERSION.SDK_INT;
                boolean z = ps2Var.f13606a;
                if (i >= 26) {
                    if (z && ps2Var.f13607b) {
                        return false;
                    }
                } else if (z) {
                    return false;
                }
                return true;
            case 3:
                ps2 ps2Var2 = (ps2) obj;
                ps2Var2.getClass();
                return !ps2Var2.f13606a || ps2Var2.f13608c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }
}
