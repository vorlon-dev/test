package p000;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sg3 {

    /* JADX INFO: renamed from: a */
    public final int f15437a;

    /* JADX INFO: renamed from: b */
    public final int f15438b;

    /* JADX INFO: renamed from: c */
    public final long f15439c;

    /* JADX INFO: renamed from: d */
    public final long f15440d;

    public sg3(long j, int i, int i2, long j2) {
        this.f15437a = i;
        this.f15438b = i2;
        this.f15439c = j;
        this.f15440d = j2;
    }

    /* JADX INFO: renamed from: a */
    public static sg3 m9840a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            sg3 sg3Var = new sg3(dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
            dataInputStream.close();
            return sg3Var;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9841b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f15437a);
            dataOutputStream.writeInt(this.f15438b);
            dataOutputStream.writeLong(this.f15439c);
            dataOutputStream.writeLong(this.f15440d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof sg3)) {
            sg3 sg3Var = (sg3) obj;
            if (this.f15438b == sg3Var.f15438b && this.f15439c == sg3Var.f15439c && this.f15437a == sg3Var.f15437a && this.f15440d == sg3Var.f15440d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f15438b), Long.valueOf(this.f15439c), Integer.valueOf(this.f15437a), Long.valueOf(this.f15440d));
    }
}
