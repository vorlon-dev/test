package p000;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: zs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3105zs extends x34, WritableByteChannel {
    /* JADX INFO: renamed from: K */
    InterfaceC3105zs mo6857K(long j);

    /* JADX INFO: renamed from: a */
    C2714qs mo6858a();

    /* JADX INFO: renamed from: f */
    InterfaceC3105zs mo6860f();

    @Override // p000.x34, java.io.Flushable
    void flush();

    /* JADX INFO: renamed from: h */
    long mo6861h(h44 h44Var);

    /* JADX INFO: renamed from: m */
    InterfaceC3105zs mo6862m(String str);

    /* JADX INFO: renamed from: w */
    InterfaceC3105zs mo6863w(C1545hu c1545hu);

    InterfaceC3105zs write(byte[] bArr);

    InterfaceC3105zs writeByte(int i);

    InterfaceC3105zs writeInt(int i);

    InterfaceC3105zs writeShort(int i);

    /* JADX INFO: renamed from: y */
    InterfaceC3105zs mo6864y(long j);
}
