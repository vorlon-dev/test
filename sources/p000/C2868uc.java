package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: renamed from: uc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2868uc {

    /* JADX INFO: renamed from: a */
    public final String f16882a;

    /* JADX INFO: renamed from: b */
    public final String f16883b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f16884c;

    /* JADX INFO: renamed from: d */
    public final String f16885d;

    /* JADX INFO: renamed from: e */
    public final String f16886e;

    /* JADX INFO: renamed from: f */
    public final String f16887f;

    /* JADX INFO: renamed from: g */
    public final String f16888g;

    /* JADX INFO: renamed from: h */
    public final bm0 f16889h;

    public C2868uc(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, bm0 bm0Var) {
        this.f16882a = str;
        this.f16883b = str2;
        this.f16884c = arrayList;
        this.f16885d = str3;
        this.f16886e = str4;
        this.f16887f = str5;
        this.f16888g = str6;
        this.f16889h = bm0Var;
    }

    /* JADX INFO: renamed from: a */
    public static C2868uc m10359a(Context context, fq1 fq1Var, String str, String str2, ArrayList arrayList, bm0 bm0Var) {
        String packageName = context.getPackageName();
        String strM3840d = fq1Var.m3840d();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C2868uc(str, str2, arrayList, strM3840d, packageName, string, str3, bm0Var);
    }
}
