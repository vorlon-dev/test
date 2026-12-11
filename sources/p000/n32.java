package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class n32 {
    /* JADX INFO: renamed from: a */
    public static float m7625a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    /* JADX INFO: renamed from: b */
    public static int m7626b(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    /* JADX INFO: renamed from: c */
    public static int m7627c(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: d */
    public static String m7628d(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    /* JADX INFO: renamed from: e */
    public static String m7629e(int i, String str) {
        return str + i;
    }

    /* JADX INFO: renamed from: f */
    public static String m7630f(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public static String m7631g(long j, String str, String str2) {
        return str + j + str2;
    }

    /* JADX INFO: renamed from: h */
    public static String m7632h(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: i */
    public static String m7633i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: j */
    public static String m7634j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* JADX INFO: renamed from: k */
    public static String m7635k(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public static String m7636l(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m7637m(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m7638n(Throwable th, StringBuilder sb) {
        sb.append(th.getMessage());
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public static StringBuilder m7639o(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m7640p(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public static StringBuilder m7641q(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: r */
    public static StringBuilder m7642r(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m7643s(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ String m7644t(int i) {
        if (i == 1) {
            return "NONE";
        }
        if (i != 2) {
            return i != 3 ? "null" : "REMOVING";
        }
        return "ADDING";
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ String m7645u(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ String m7646v(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "PLAINTEXT";
        }
        return "TLS";
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ String m7647w(int i) {
        if (i != 1) {
            return i != 2 ? "null" : "OUTBOUND";
        }
        return "INBOUND";
    }
}
