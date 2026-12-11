package p000;

import com.onesignal.core.activities.PermissionsActivity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class js4 implements w52 {

    /* JADX INFO: renamed from: a */
    public final C1337dz f8678a;

    /* JADX INFO: renamed from: b */
    public final PermissionsActivity.C1091b f8679b;

    /* JADX INFO: renamed from: c */
    public final PermissionsActivity.C1090a f8680c;

    /* JADX INFO: renamed from: d */
    public final PermissionsActivity.C1092c f8681d;

    /* JADX INFO: renamed from: e */
    public hs4 f8682e;

    public js4(C1337dz c1337dz, PermissionsActivity.C1091b c1091b, PermissionsActivity.C1090a c1090a, PermissionsActivity.C1092c c1092c) {
        this.f8678a = c1337dz;
        this.f8679b = c1091b;
        this.f8680c = c1090a;
        this.f8681d = c1092c;
    }

    @Override // p000.w52
    public final Object getValue() {
        hs4 hs4Var = this.f8682e;
        if (hs4Var != null) {
            return hs4Var;
        }
        ss4 ss4Var = (ss4) this.f8679b.invoke();
        os4 os4Var = (os4) this.f8680c.invoke();
        qd0 qd0Var = (qd0) this.f8681d.invoke();
        rs4.Companion.getClass();
        lb4 lb4Var = new lb4(ss4Var, os4Var, qd0Var);
        C1337dz c1337dz = this.f8678a;
        String strM3238e = c1337dz.m3238e();
        if (strM3238e == null) {
            C0522cg.m1952l("Local and anonymous classes can not be ViewModels");
            return null;
        }
        hs4 hs4VarM7123h = lb4Var.m7123h(c1337dz, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM3238e));
        this.f8682e = hs4VarM7123h;
        return hs4VarM7123h;
    }

    @Override // p000.w52
    public final boolean isInitialized() {
        return this.f8682e != null;
    }
}
