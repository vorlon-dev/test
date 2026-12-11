package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ky3 {

    /* JADX INFO: renamed from: a */
    public static final ky3 f9539a = new ky3();

    /* JADX INFO: renamed from: b */
    public static final kl5 f9540b;

    static {
        o22 o22Var = new o22();
        o22Var.m7944a(jy3.class, C1317dj.f3729a);
        o22Var.m7944a(sy3.class, C1390ej.f4426a);
        o22Var.m7944a(mf0.class, C0481bj.f1563a);
        o22Var.m7944a(C3086zc.class, C0036aj.f373a);
        o22Var.m7944a(C2512m8.class, C3092zi.f20541a);
        o22Var.m7944a(cg3.class, C0525cj.f2292a);
        o22Var.f11554d = true;
        f9540b = new kl5(o22Var, 16);
    }

    /* JADX INFO: renamed from: a */
    public static C3086zc m7003a(C0618a c0618a) throws PackageManager.NameNotFoundException {
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        c0618a.m2200a();
        String str = c0618a.f2643c.f18661b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        Build.MANUFACTURER.getClass();
        c0618a.m2200a();
        cg3 cg3VarM11158e = AbstractC2985x2.m11158e(context);
        c0618a.m2200a();
        return new C3086zc(str, new C2512m8(packageName, str2, strValueOf, cg3VarM11158e, AbstractC2985x2.m11156c(context)));
    }
}
