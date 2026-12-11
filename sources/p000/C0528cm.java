package p000;

import android.os.Build;

/* JADX INFO: renamed from: cm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0528cm {

    /* JADX INFO: renamed from: a */
    public final boolean f2355a;

    public C0528cm(boolean z) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        if (str == null) {
            C0522cg.m1954n("Null osRelease");
            throw null;
        }
        if (str2 != null) {
            this.f2355a = z;
        } else {
            C0522cg.m1954n("Null osCodeName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0528cm)) {
            return false;
        }
        C0528cm c0528cm = (C0528cm) obj;
        String str = Build.VERSION.RELEASE;
        if (!str.equals(str)) {
            return false;
        }
        String str2 = Build.VERSION.CODENAME;
        return str2.equals(str2) && this.f2355a == c0528cm.f2355a;
    }

    public final int hashCode() {
        return (this.f2355a ? 1231 : 1237) ^ ((((Build.VERSION.RELEASE.hashCode() ^ 1000003) * 1000003) ^ Build.VERSION.CODENAME.hashCode()) * 1000003);
    }

    public final String toString() {
        return "OsData{osRelease=" + Build.VERSION.RELEASE + ", osCodeName=" + Build.VERSION.CODENAME + ", isRooted=" + this.f2355a + "}";
    }
}
