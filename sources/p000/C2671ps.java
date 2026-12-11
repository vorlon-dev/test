package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import p008j$.p010io.DesugarInputStream;
import p008j$.p010io.InputStreamRetargetInterface;

/* JADX INFO: renamed from: ps */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2671ps extends InputStream implements InputStreamRetargetInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13605b;

    public C2671ps(zz5 zz5Var, y85 y85Var) {
        this.f13604a = 2;
        this.f13605b = y85Var;
    }

    /* JADX INFO: renamed from: i */
    private /* synthetic */ long m8938i(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    /* JADX INFO: renamed from: o */
    private /* synthetic */ long m8939o(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    /* JADX INFO: renamed from: p */
    private /* synthetic */ long m8940p(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int available() {
        switch (this.f13604a) {
            case 0:
                return (int) Math.min(((C2714qs) this.f13605b).f14365b, 2147483647L);
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f13604a) {
            case 0:
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f13604a;
        Object obj = this.f13605b;
        switch (i3) {
            case 0:
                bArr.getClass();
                return ((C2714qs) obj).read(bArr, i, i2);
            case 1:
                zz5 zz5Var = (zz5) obj;
                try {
                    int iInflate = zz5Var.f20870a.inflate(bArr, i, i2);
                    if (iInflate > 0) {
                        return iInflate;
                    }
                    if (i2 == 0) {
                        return 0;
                    }
                    if (zz5Var.f20870a.getRemaining() == 0) {
                        return -1;
                    }
                    int remaining = zz5Var.f20870a.getRemaining();
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 70 + String.valueOf(remaining).length());
                    sb.append("Read no bytes (requested up to ");
                    sb.append(i2);
                    sb.append(") but did not reach end of stream, had ");
                    sb.append(remaining);
                    throw new IOException(sb.toString());
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            default:
                return ((y85) obj).mo10876f(bArr, i, i2);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        switch (this.f13604a) {
            case 2:
                if (j <= 0) {
                    return 0L;
                }
                int i = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
                ((y85) this.f13605b).mo10878g(i);
                return i;
            default:
                return super.skip(j);
        }
    }

    public String toString() {
        switch (this.f13604a) {
            case 0:
                return ((C2714qs) this.f13605b) + ".inputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.InputStream, p008j$.p010io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        switch (this.f13604a) {
            case 0:
                return m8938i(outputStream);
            case 1:
                return m8939o(outputStream);
            default:
                return m8940p(outputStream);
        }
    }

    public /* synthetic */ C2671ps(Closeable closeable, int i) {
        this.f13604a = i;
        this.f13605b = closeable;
    }

    /* JADX INFO: renamed from: b */
    private final void m8937b() {
    }

    @Override // java.io.InputStream
    public final int read() {
        int i = this.f13604a;
        Object obj = this.f13605b;
        switch (i) {
            case 0:
                C2714qs c2714qs = (C2714qs) obj;
                if (c2714qs.f14365b > 0) {
                    return c2714qs.readByte() & 255;
                }
                return -1;
            case 1:
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) == -1) {
                    return -1;
                }
                return bArr[0];
            default:
                byte[] bArr2 = new byte[1];
                if (((y85) obj).mo10876f(bArr2, 0, 1) == -1) {
                    return -1;
                }
                return bArr2[0];
        }
    }
}
