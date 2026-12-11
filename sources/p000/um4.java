package p000;

import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class um4 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f17082d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final int f17083a;

    /* JADX INFO: renamed from: b */
    public final lb4 f17084b;

    /* JADX INFO: renamed from: c */
    public volatile int f17085c = 0;

    public um4(lb4 lb4Var, int i) {
        this.f17084b = lb4Var;
        this.f17083a = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m10399a(int i) {
        il2 il2VarM10400b = m10400b();
        int iM9836a = il2VarM10400b.m9836a(16);
        if (iM9836a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) il2VarM10400b.f15436d;
        int i2 = iM9836a + il2VarM10400b.f15433a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    /* JADX INFO: renamed from: b */
    public final il2 m10400b() {
        ThreadLocal threadLocal = f17082d;
        il2 il2Var = (il2) threadLocal.get();
        if (il2Var == null) {
            il2Var = new il2();
            threadLocal.set(il2Var);
        }
        jl2 jl2Var = (jl2) this.f17084b.f9770b;
        int iM9836a = jl2Var.m9836a(6);
        if (iM9836a != 0) {
            int i = iM9836a + jl2Var.f15433a;
            int i2 = (this.f17083a * 4) + ((ByteBuffer) jl2Var.f15436d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) jl2Var.f15436d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) jl2Var.f15436d;
            il2Var.f15436d = byteBuffer;
            if (byteBuffer != null) {
                il2Var.f15433a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                il2Var.f15434b = i4;
                il2Var.f15435c = ((ByteBuffer) il2Var.f15436d).getShort(i4);
                return il2Var;
            }
            il2Var.f15433a = 0;
            il2Var.f15434b = 0;
            il2Var.f15435c = 0;
        }
        return il2Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        il2 il2VarM10400b = m10400b();
        int iM9836a = il2VarM10400b.m9836a(4);
        sb.append(Integer.toHexString(iM9836a != 0 ? ((ByteBuffer) il2VarM10400b.f15436d).getInt(iM9836a + il2VarM10400b.f15433a) : 0));
        sb.append(", codepoints:");
        il2 il2VarM10400b2 = m10400b();
        int iM9836a2 = il2VarM10400b2.m9836a(16);
        if (iM9836a2 != 0) {
            int i2 = iM9836a2 + il2VarM10400b2.f15433a;
            i = ((ByteBuffer) il2VarM10400b2.f15436d).getInt(((ByteBuffer) il2VarM10400b2.f15436d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(m10399a(i3)));
            sb.append(ServerSentEventKt.SPACE);
        }
        return sb.toString();
    }
}
