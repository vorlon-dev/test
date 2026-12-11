package p000;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class b10 extends IOException {
    public b10(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        super(sb.toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b10(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbM7640p = n32.m7640p(j, "Pos: ", ", limit: ");
        sbM7640p.append(j2);
        sbM7640p.append(", len: ");
        sbM7640p.append(i);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM7640p.toString()), indexOutOfBoundsException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b10(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbM7640p = n32.m7640p(i, "Pos: ", ", limit: ");
        sbM7640p.append(i2);
        sbM7640p.append(", len: ");
        sbM7640p.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM7640p.toString()), indexOutOfBoundsException);
    }

    public /* synthetic */ b10(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
