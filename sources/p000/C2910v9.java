package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: v9 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2910v9 {

    /* JADX INFO: renamed from: a */
    public final int f17536a;

    /* JADX INFO: renamed from: b */
    public final C2826t9 f17537b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2596o9 f17538c;

    /* JADX INFO: renamed from: d */
    public final String f17539d;

    public C2910v9(C2826t9 c2826t9, InterfaceC2596o9 interfaceC2596o9, String str) {
        this.f17537b = c2826t9;
        this.f17538c = interfaceC2596o9;
        this.f17539d = str;
        this.f17536a = Arrays.hashCode(new Object[]{c2826t9, interfaceC2596o9, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2910v9)) {
            return false;
        }
        C2910v9 c2910v9 = (C2910v9) obj;
        return im4.m4992k(this.f17537b, c2910v9.f17537b) && im4.m4992k(this.f17538c, c2910v9.f17538c) && im4.m4992k(this.f17539d, c2910v9.f17539d);
    }

    public final int hashCode() {
        return this.f17536a;
    }
}
