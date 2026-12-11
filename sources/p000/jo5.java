package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jo5 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final String f8598a;

    public jo5(String str) {
        this.f8598a = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jo5 jo5Var = (jo5) obj;
        jo5Var.getClass();
        String str = this.f8598a;
        int length = str.length();
        String str2 = jo5Var.f8598a;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jo5.class == obj.getClass()) {
            return this.f8598a.equals(((jo5) obj).f8598a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.f8598a});
    }

    public final String toString() {
        return n32.m7633i("\"", this.f8598a, "\"");
    }
}
