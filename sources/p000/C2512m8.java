package p000;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: renamed from: m8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2512m8 {

    /* JADX INFO: renamed from: a */
    public final String f10402a;

    /* JADX INFO: renamed from: b */
    public final String f10403b;

    /* JADX INFO: renamed from: c */
    public final String f10404c;

    /* JADX INFO: renamed from: d */
    public final cg3 f10405d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f10406e;

    public C2512m8(String str, String str2, String str3, cg3 cg3Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f10402a = str;
        this.f10403b = str2;
        this.f10404c = str3;
        this.f10405d = cg3Var;
        this.f10406e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2512m8)) {
            return false;
        }
        C2512m8 c2512m8 = (C2512m8) obj;
        if (!this.f10402a.equals(c2512m8.f10402a) || !nz1.m7903b(this.f10403b, c2512m8.f10403b) || !nz1.m7903b(this.f10404c, c2512m8.f10404c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return nz1.m7903b(str, str) && this.f10405d.equals(c2512m8.f10405d) && this.f10406e.equals(c2512m8.f10406e);
    }

    public final int hashCode() {
        return this.f10406e.hashCode() + ((this.f10405d.hashCode() + ba0.m1367f(ba0.m1367f(ba0.m1367f(this.f10402a.hashCode() * 31, 31, this.f10403b), 31, this.f10404c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f10402a + ", versionName=" + this.f10403b + ", appBuildVersion=" + this.f10404c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f10405d + ", appProcessDetails=" + this.f10406e + ')';
    }
}
