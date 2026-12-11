package p000;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f51 {

    /* JADX INFO: renamed from: a */
    public final String f4825a;

    /* JADX INFO: renamed from: b */
    public final String f4826b;

    /* JADX INFO: renamed from: c */
    public final String f4827c;

    /* JADX INFO: renamed from: d */
    public final List f4828d;

    /* JADX INFO: renamed from: e */
    public final String f4829e;

    /* JADX INFO: renamed from: f */
    public final String f4830f;

    /* JADX INFO: renamed from: g */
    public final String f4831g;

    public f51(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f4825a = str;
        str2.getClass();
        this.f4826b = str2;
        this.f4827c = str3;
        list.getClass();
        this.f4828d = list;
        this.f4829e = str4;
        this.f4830f = str5;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
        this.f4831g = ba0.m1380s(sb, "-", str4, "-", str5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f4825a + ", mProviderPackage: " + this.f4826b + ", mQuery: " + this.f4827c + ", mSystemFont: " + this.f4829e + ", mVariationSettings: " + this.f4830f + ", mCertificates:");
        int i = 0;
        while (true) {
            List list = this.f4828d;
            if (i >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i++;
        }
    }
}
