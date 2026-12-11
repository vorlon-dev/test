package p000;

import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: at */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0444at extends h44, ReadableByteChannel {
    /* JADX INFO: renamed from: A */
    C1545hu mo1218A(long j);

    /* JADX INFO: renamed from: E */
    void mo1219E(long j, C2714qs c2714qs);

    /* JADX INFO: renamed from: I */
    String mo1220I(Charset charset);

    /* JADX INFO: renamed from: P */
    int mo1221P(x63 x63Var);

    /* JADX INFO: renamed from: R */
    long mo1222R();

    /* JADX INFO: renamed from: d */
    void mo1223d(long j);

    /* JADX INFO: renamed from: e */
    boolean mo1224e();

    /* JADX INFO: renamed from: j */
    String mo1225j(long j);

    /* JADX INFO: renamed from: n */
    long mo1226n(C1545hu c1545hu);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    /* JADX INFO: renamed from: t */
    String mo1227t();
}
