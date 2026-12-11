package p008j$.time.format;

import java.text.ParsePosition;

/* JADX INFO: renamed from: j$.time.format.k */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public class C2279k {

    /* JADX INFO: renamed from: a */
    public String f7923a;

    /* JADX INFO: renamed from: b */
    public String f7924b;

    /* JADX INFO: renamed from: c */
    public final char f7925c;

    /* JADX INFO: renamed from: d */
    public C2279k f7926d;

    /* JADX INFO: renamed from: e */
    public C2279k f7927e;

    public C2279k(String str, String str2, C2279k c2279k) {
        this.f7923a = str;
        this.f7924b = str2;
        this.f7926d = c2279k;
        if (str.isEmpty()) {
            this.f7925c = (char) 65535;
        } else {
            this.f7925c = this.f7923a.charAt(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6088a(String str, String str2) {
        int i = 0;
        while (i < str.length() && i < this.f7923a.length() && mo6085b(str.charAt(i), this.f7923a.charAt(i))) {
            i++;
        }
        if (i != this.f7923a.length()) {
            C2279k c2279kMo6086d = mo6086d(this.f7923a.substring(i), this.f7924b, this.f7926d);
            this.f7923a = str.substring(0, i);
            this.f7926d = c2279kMo6086d;
            if (i >= str.length()) {
                this.f7924b = str2;
                return true;
            }
            this.f7926d.f7927e = mo6086d(str.substring(i), str2, null);
            this.f7924b = null;
            return true;
        }
        if (i >= str.length()) {
            this.f7924b = str2;
            return true;
        }
        String strSubstring = str.substring(i);
        for (C2279k c2279k = this.f7926d; c2279k != null; c2279k = c2279k.f7927e) {
            if (mo6085b(c2279k.f7925c, strSubstring.charAt(0))) {
                return c2279k.m6088a(strSubstring, str2);
            }
        }
        C2279k c2279kMo6086d2 = mo6086d(strSubstring, str2, null);
        c2279kMo6086d2.f7927e = this.f7926d;
        this.f7926d = c2279kMo6086d2;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo6085b(char c, char c2) {
        return c == c2;
    }

    /* JADX INFO: renamed from: c */
    public final String m6089c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!mo6087e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f7923a.length() + index;
        C2279k c2279k = this.f7926d;
        if (c2279k != null && length2 != length) {
            while (!mo6085b(c2279k.f7925c, charSequence.charAt(length2))) {
                c2279k = c2279k.f7927e;
                if (c2279k == null) {
                }
            }
            parsePosition.setIndex(length2);
            String strM6089c = c2279k.m6089c(charSequence, parsePosition);
            if (strM6089c != null) {
                return strM6089c;
            }
        }
        parsePosition.setIndex(length2);
        return this.f7924b;
    }

    /* JADX INFO: renamed from: d */
    public C2279k mo6086d(String str, String str2, C2279k c2279k) {
        return new C2279k(str, str2, c2279k);
    }

    /* JADX INFO: renamed from: e */
    public boolean mo6087e(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof String;
        String str = this.f7923a;
        if (z) {
            return ((String) charSequence).startsWith(str, i);
        }
        int length = str.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i5 = i3 + 1;
            int i6 = i + 1;
            if (!mo6085b(this.f7923a.charAt(i3), charSequence.charAt(i))) {
                return false;
            }
            i = i6;
            length = i4;
            i3 = i5;
        }
    }
}
