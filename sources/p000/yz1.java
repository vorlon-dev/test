package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class yz1 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f20157a;

    /* JADX INFO: renamed from: a */
    public static yz1 m11815a() {
        return new yz1("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static xz1 m11816b() {
        return new xz1("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static yz1 m11817c() {
        return new yz1("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static yz1 m11818d() {
        return new yz1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static yz1 m11819e() {
        return new yz1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
