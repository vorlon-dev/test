package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c46 {

    /* JADX INFO: renamed from: a */
    public static final e75 f2050a = e75.m3328a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public static final e75 m1835a(int i) {
        return e75.m3328a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    /* JADX INFO: renamed from: b */
    public static final e75 m1836b(int i) {
        return e75.m3328a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
