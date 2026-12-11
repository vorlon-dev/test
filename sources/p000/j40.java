package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class j40 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8149a;

    /* JADX WARN: Illegal instructions before constructor call */
    public j40(String str, String[] strArr, String[] strArr2) {
        this.f8149a = 4;
        StringBuilder sbM7642r = n32.m7642r("Could not find '", str, "'. Looked for: ");
        sbM7642r.append(Arrays.toString(strArr));
        sbM7642r.append(", but only found: ");
        super(vc4.m10665r(sbM7642r, Arrays.toString(strArr2), "."));
    }

    /* JADX INFO: renamed from: a */
    public static j40 m6242a(int i, int i2, String str, String str2) {
        return new j40(m6244c(i, i2, str, str2), 11);
    }

    /* JADX INFO: renamed from: b */
    public static j40 m6243b(int i, String str, String str2) {
        return new j40(m6244c(i, i + 1, str, str2), 11);
    }

    /* JADX INFO: renamed from: c */
    public static String m6244c(int i, int i2, String str, String str2) {
        if (i2 < 0) {
            i2 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i - 5, i);
        } else {
            sb.append((CharSequence) str2, 0, i);
        }
        sb.append('[');
        sb.append(str2.substring(i, i2));
        sb.append(']');
        if (str2.length() - i2 > 8) {
            sb.append((CharSequence) str2, i2, i2 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i2, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.f8149a) {
            case 11:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j40(String str, int i) {
        super(str);
        this.f8149a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j40(String str, Throwable th, int i) {
        super(str, th);
        this.f8149a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j40(Throwable th, int i) {
        super(th);
        this.f8149a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j40(String str, String str2) {
        super(vc4.m10664q("error parsing regexp: ", str, ": `", str2, "`"));
        this.f8149a = 6;
    }

    public /* synthetic */ j40(int i) {
        this.f8149a = i;
    }
}
