package p000;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ms2 extends f70 {
    public static final ls2 Companion = new ls2();

    /* JADX INFO: renamed from: f */
    public static final String f10781f = xc2.m11247j("NetworkMeteredCtrlr");

    @Override // p000.f70
    /* JADX INFO: renamed from: a */
    public final boolean mo3563a(tx4 tx4Var) {
        tx4Var.getClass();
        return tx4Var.f16568j.f9705a == 5;
    }

    @Override // p000.f70
    /* JADX INFO: renamed from: b */
    public final boolean mo3564b(Object obj) {
        ps2 ps2Var = (ps2) obj;
        ps2Var.getClass();
        boolean z = ps2Var.f13606a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && ps2Var.f13608c) ? false : true;
        }
        xc2.m11246h().m11249c(f10781f, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z;
    }
}
