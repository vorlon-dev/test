package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wj3 implements Closeable {

    /* JADX INFO: renamed from: v */
    public static final Logger f18389v = Logger.getLogger(wj3.class.getName());

    /* JADX INFO: renamed from: a */
    public final RandomAccessFile f18390a;

    /* JADX INFO: renamed from: b */
    public int f18391b;

    /* JADX INFO: renamed from: c */
    public int f18392c;

    /* JADX INFO: renamed from: d */
    public tj3 f18393d;

    /* JADX INFO: renamed from: e */
    public tj3 f18394e;

    /* JADX INFO: renamed from: f */
    public final byte[] f18395f;

    public wj3(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f18395f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    m11031X(bArr2, i, iArr[i2]);
                    i += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    gu0.m4318i("Rename failed!");
                    throw null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f18390a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iM11030L = m11030L(0, bArr);
        this.f18391b = iM11030L;
        if (iM11030L <= randomAccessFile2.length()) {
            this.f18392c = m11030L(4, bArr);
            int iM11030L2 = m11030L(8, bArr);
            int iM11030L3 = m11030L(12, bArr);
            this.f18393d = m11042z(iM11030L2);
            this.f18394e = m11042z(iM11030L3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f18391b + ", Actual length: " + randomAccessFile2.length());
    }

    /* JADX INFO: renamed from: L */
    public static int m11030L(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* JADX INFO: renamed from: X */
    public static void m11031X(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized void m11032Q() {
        if (m11041p()) {
            throw new NoSuchElementException();
        }
        if (this.f18392c == 1) {
            synchronized (this) {
                m11037W(4096, 0, 0, 0);
                this.f18392c = 0;
                tj3 tj3Var = tj3.f16145d;
                this.f18393d = tj3Var;
                this.f18394e = tj3Var;
                if (this.f18391b > 4096) {
                    RandomAccessFile randomAccessFile = this.f18390a;
                    randomAccessFile.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                    randomAccessFile.getChannel().force(true);
                }
                this.f18391b = 4096;
            }
        } else {
            tj3 tj3Var2 = this.f18393d;
            int iM11036V = m11036V(tj3Var2.f16147b + 4 + tj3Var2.f16148c);
            m11033S(iM11036V, this.f18395f, 0, 4);
            int iM11030L = m11030L(0, this.f18395f);
            m11037W(this.f18391b, this.f18392c - 1, iM11036V, this.f18394e.f16147b);
            this.f18392c--;
            this.f18393d = new tj3(iM11036V, iM11030L, 0);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m11033S(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iM11036V = m11036V(i);
        int i4 = iM11036V + i3;
        int i5 = this.f18391b;
        RandomAccessFile randomAccessFile = this.f18390a;
        if (i4 <= i5) {
            randomAccessFile.seek(iM11036V);
            randomAccessFile.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iM11036V;
        randomAccessFile.seek(iM11036V);
        randomAccessFile.readFully(bArr, i2, i6);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* JADX INFO: renamed from: T */
    public final void m11034T(byte[] bArr, int i, int i2) throws IOException {
        int iM11036V = m11036V(i);
        int i3 = iM11036V + i2;
        int i4 = this.f18391b;
        RandomAccessFile randomAccessFile = this.f18390a;
        if (i3 <= i4) {
            randomAccessFile.seek(iM11036V);
            randomAccessFile.write(bArr, 0, i2);
            return;
        }
        int i5 = i4 - iM11036V;
        randomAccessFile.seek(iM11036V);
        randomAccessFile.write(bArr, 0, i5);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i5, i2 - i5);
    }

    /* JADX INFO: renamed from: U */
    public final int m11035U() {
        if (this.f18392c == 0) {
            return 16;
        }
        tj3 tj3Var = this.f18394e;
        int i = tj3Var.f16147b;
        int i2 = this.f18393d.f16147b;
        return i >= i2 ? (i - i2) + 4 + tj3Var.f16148c + 16 : (((i + 4) + tj3Var.f16148c) + this.f18391b) - i2;
    }

    /* JADX INFO: renamed from: V */
    public final int m11036V(int i) {
        int i2 = this.f18391b;
        return i < i2 ? i : (i + 16) - i2;
    }

    /* JADX INFO: renamed from: W */
    public final void m11037W(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = {i, i2, i3, i4};
        int i5 = 0;
        int i6 = 0;
        while (true) {
            byte[] bArr = this.f18395f;
            if (i5 >= 4) {
                RandomAccessFile randomAccessFile = this.f18390a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                m11031X(bArr, i6, iArr[i5]);
                i6 += 4;
                i5++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11038b(byte[] bArr) {
        int iM11036V;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    m11039i(length);
                    boolean zM11041p = m11041p();
                    if (zM11041p) {
                        iM11036V = 16;
                    } else {
                        tj3 tj3Var = this.f18394e;
                        iM11036V = m11036V(tj3Var.f16147b + 4 + tj3Var.f16148c);
                    }
                    tj3 tj3Var2 = new tj3(iM11036V, length, 0);
                    m11031X(this.f18395f, 0, length);
                    m11034T(this.f18395f, iM11036V, 4);
                    m11034T(bArr, iM11036V + 4, length);
                    m11037W(this.f18391b, this.f18392c + 1, zM11041p ? iM11036V : this.f18393d.f16147b, iM11036V);
                    this.f18394e = tj3Var2;
                    this.f18392c++;
                    if (zM11041p) {
                        this.f18393d = tj3Var2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f18390a.close();
    }

    /* JADX INFO: renamed from: i */
    public final void m11039i(int i) throws IOException {
        int i2 = i + 4;
        int iM11035U = this.f18391b - m11035U();
        if (iM11035U >= i2) {
            return;
        }
        int i3 = this.f18391b;
        do {
            iM11035U += i3;
            i3 <<= 1;
        } while (iM11035U < i2);
        RandomAccessFile randomAccessFile = this.f18390a;
        randomAccessFile.setLength(i3);
        randomAccessFile.getChannel().force(true);
        tj3 tj3Var = this.f18394e;
        int iM11036V = m11036V(tj3Var.f16147b + 4 + tj3Var.f16148c);
        if (iM11036V < this.f18393d.f16147b) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f18391b);
            long j = iM11036V - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                C0522cg.m1948h("Copied insufficient number of bytes!");
                return;
            }
        }
        int i4 = this.f18394e.f16147b;
        int i5 = this.f18393d.f16147b;
        if (i4 < i5) {
            int i6 = (this.f18391b + i4) - 16;
            m11037W(i3, this.f18392c, i5, i6);
            this.f18394e = new tj3(i6, this.f18394e.f16148c, 0);
        } else {
            m11037W(i3, this.f18392c, i5, i4);
        }
        this.f18391b = i3;
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m11040o(vj3 vj3Var) {
        int iM11036V = this.f18393d.f16147b;
        for (int i = 0; i < this.f18392c; i++) {
            tj3 tj3VarM11042z = m11042z(iM11036V);
            vj3Var.mo6987d(new uj3(this, tj3VarM11042z), tj3VarM11042z.f16148c);
            iM11036V = m11036V(tj3VarM11042z.f16147b + 4 + tj3VarM11042z.f16148c);
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized boolean m11041p() {
        return this.f18392c == 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(wj3.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.f18391b);
        sb.append(", size=");
        sb.append(this.f18392c);
        sb.append(", first=");
        sb.append(this.f18393d);
        sb.append(", last=");
        sb.append(this.f18394e);
        sb.append(", element lengths=[");
        try {
            m11040o(new l50(sb, 2));
        } catch (IOException e) {
            f18389v.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    public final tj3 m11042z(int i) throws IOException {
        if (i == 0) {
            return tj3.f16145d;
        }
        RandomAccessFile randomAccessFile = this.f18390a;
        randomAccessFile.seek(i);
        return new tj3(i, randomAccessFile.readInt(), 0);
    }
}
