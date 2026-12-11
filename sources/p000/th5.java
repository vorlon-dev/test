package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class th5 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f16119a;

    /* JADX INFO: renamed from: a */
    public static vh5 m10040a() {
        return new vh5("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: b */
    public static th5 m10041b() {
        return new th5("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: c */
    public static th5 m10042c() {
        return new th5("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    public static th5 m10043d() {
        return new th5("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static th5 m10044e() {
        return new th5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static th5 m10045f() {
        return new th5("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: g */
    public static th5 m10046g() {
        return new th5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
