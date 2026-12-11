package p000;

import android.os.Build;

/* JADX INFO: renamed from: zc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3086zc {

    /* JADX INFO: renamed from: a */
    public final String f20424a;

    /* JADX INFO: renamed from: b */
    public final C2512m8 f20425b;

    public C3086zc(String str, C2512m8 c2512m8) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f20424a = str;
        this.f20425b = c2512m8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3086zc)) {
            return false;
        }
        C3086zc c3086zc = (C3086zc) obj;
        if (!nz1.m7903b(this.f20424a, c3086zc.f20424a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!nz1.m7903b(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return nz1.m7903b(str2, str2) && this.f20425b.equals(c3086zc.f20425b);
    }

    public final int hashCode() {
        return this.f20425b.hashCode() + ((ub2.LOG_ENVIRONMENT_PROD.hashCode() + ba0.m1367f((((Build.MODEL.hashCode() + (this.f20424a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f20424a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ub2.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.f20425b + ')';
    }
}
