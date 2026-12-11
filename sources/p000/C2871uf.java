package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: uf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2871uf implements Map.Entry, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final String[] f16945d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: e */
    public static final Pattern f16946e = Pattern.compile("[^-a-zA-Z0-9_:.]+");

    /* JADX INFO: renamed from: f */
    public static final Pattern f16947f = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    /* JADX INFO: renamed from: a */
    public final String f16948a;

    /* JADX INFO: renamed from: b */
    public String f16949b;

    /* JADX INFO: renamed from: c */
    public C2998xf f16950c;

    public C2871uf(String str, String str2, C2998xf c2998xf) {
        oq4.m8563C(str);
        String strTrim = str.trim();
        oq4.m8561A(strTrim);
        this.f16948a = strTrim;
        this.f16949b = str2;
        this.f16950c = c2998xf;
    }

    /* JADX INFO: renamed from: a */
    public static String m10378a(int i, String str) {
        if (i == 2 && !m10381e(str)) {
            String strReplaceAll = f16946e.matcher(str).replaceAll("_");
            if (m10381e(strReplaceAll)) {
                return strReplaceAll;
            }
            return null;
        }
        if (i != 1 || m10380d(str)) {
            return str;
        }
        String strReplaceAll2 = f16947f.matcher(str).replaceAll("_");
        if (m10380d(strReplaceAll2)) {
            return strReplaceAll2;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m10379c(String str, String str2, i15 i15Var, tn0 tn0Var) {
        i15Var.mo4796b(str);
        if (tn0Var.f16297f == 1) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(f16945d, nz1.m7919y(str)) >= 0) {
                return;
            }
        }
        i15Var.mo4796b("=\"");
        ds0.m3184c(i15Var, C2998xf.m11274d(str2), tn0Var, 2);
        i15Var.mo4795a('\"');
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10380d(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || ((cCharAt >= 127 && cCharAt <= 159) || cCharAt == ' ' || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '/' || cCharAt == '=')) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10381e(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == ':')) {
            return false;
        }
        for (int i = 1; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == ':' || cCharAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    public final Object clone() {
        try {
            return (C2871uf) super.clone();
        } catch (CloneNotSupportedException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2871uf.class == obj.getClass()) {
            C2871uf c2871uf = (C2871uf) obj;
            if (Objects.equals(this.f16948a, c2871uf.f16948a) && Objects.equals(this.f16949b, c2871uf.f16949b)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f16948a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return C2998xf.m11274d(this.f16949b);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return Objects.hash(this.f16948a, this.f16949b);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        int iM11283j;
        String str2 = (String) obj;
        String strM11279f = this.f16949b;
        C2998xf c2998xf = this.f16950c;
        if (c2998xf != null && (iM11283j = c2998xf.m11283j((str = this.f16948a))) != -1) {
            strM11279f = this.f16950c.m11279f(str);
            this.f16950c.f18926c[iM11283j] = str2;
        }
        this.f16949b = str2;
        return C2998xf.m11274d(strM11279f);
    }

    public final String toString() {
        StringBuilder sbM6343b = j74.m6343b();
        i15 i15VarM4792x = i15.m4792x(sbM6343b);
        tn0 tn0Var = new tn0();
        String str = this.f16949b;
        String strM10378a = m10378a(tn0Var.f16297f, this.f16948a);
        if (strM10378a != null) {
            m10379c(strM10378a, str, i15VarM4792x, tn0Var);
        }
        return j74.m6352k(sbM6343b);
    }
}
