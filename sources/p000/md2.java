package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class md2 {

    /* JADX INFO: renamed from: a */
    public final String f10515a;

    /* JADX INFO: renamed from: b */
    public final String f10516b;

    /* JADX INFO: renamed from: c */
    public final String f10517c;

    /* JADX INFO: renamed from: d */
    public final Context f10518d;

    /* JADX INFO: renamed from: e */
    public final l91 f10519e;

    public md2(String str, String str2, String str3, Context context, l91 l91Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f10515a = str;
        this.f10516b = str2;
        this.f10517c = str3;
        this.f10518d = context;
        this.f10519e = l91Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md2)) {
            return false;
        }
        md2 md2Var = (md2) obj;
        return nz1.m7903b(this.f10515a, md2Var.f10515a) && nz1.m7903b(this.f10516b, md2Var.f10516b) && nz1.m7903b(this.f10517c, md2Var.f10517c) && nz1.m7903b(this.f10518d, md2Var.f10518d) && nz1.m7903b(this.f10519e, md2Var.f10519e);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(ba0.m1367f(this.f10515a.hashCode() * 31, 31, this.f10516b), 31, this.f10517c);
        Context context = this.f10518d;
        int iHashCode = (iM1367f + (context == null ? 0 : context.hashCode())) * 31;
        l91 l91Var = this.f10519e;
        return iHashCode + (l91Var != null ? l91Var.hashCode() : 0);
    }

    public final String toString() {
        return "LoggerPlatformProviderConfig(crashStoragePath=" + this.f10515a + ", appPackageId=" + this.f10516b + ", appVersion=" + this.f10517c + ", context=" + this.f10518d + ", getIsInForeground=" + this.f10519e + ')';
    }

    public /* synthetic */ md2(String str, String str2, String str3, Context context, l91 l91Var, int i, si0 si0Var) {
        this(str, str2, str3, (i & 8) != 0 ? null : context, (i & 16) != 0 ? null : l91Var);
    }
}
