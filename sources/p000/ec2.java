package p000;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ec2 {

    /* JADX INFO: renamed from: a */
    public final String f4247a;

    /* JADX INFO: renamed from: b */
    public final Map f4248b;

    /* JADX INFO: renamed from: c */
    public final String f4249c;

    /* JADX INFO: renamed from: d */
    public final byte[] f4250d;

    public ec2(String str, Map<String, String> map, String str2, byte[] bArr) {
        str.getClass();
        map.getClass();
        str2.getClass();
        bArr.getClass();
        this.f4247a = str;
        this.f4248b = map;
        this.f4249c = str2;
        this.f4250d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec2)) {
            return false;
        }
        ec2 ec2Var = (ec2) obj;
        return this.f4247a.equals(ec2Var.f4247a) && this.f4248b.equals(ec2Var.f4248b) && this.f4249c.equals(ec2Var.f4249c) && Arrays.equals(this.f4250d, ec2Var.f4250d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4250d) + ba0.m1367f((this.f4248b.hashCode() + (this.f4247a.hashCode() * 31)) * 31, 31, this.f4249c);
    }

    public final String toString() {
        return "LogHttpRequest(url=" + this.f4247a + ", headers=" + this.f4248b + ", contentType=" + this.f4249c + ", body=" + Arrays.toString(this.f4250d) + ')';
    }
}
