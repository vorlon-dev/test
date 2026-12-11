package io.ktor.util;

import p000.c93;
import p000.l91;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TextKt {
    public static final CaseInsensitiveString caseInsensitive(String str) {
        str.getClass();
        return new CaseInsensitiveString(str);
    }

    public static final c93 chomp(String str, String str2, l91 l91Var) {
        str.getClass();
        str2.getClass();
        l91Var.getClass();
        int iM7984e1 = o74.m7984e1(str, str2, 0, false, 6);
        return iM7984e1 == -1 ? (c93) l91Var.invoke() : new c93(str.substring(0, iM7984e1), str.substring(str2.length() + iM7984e1));
    }

    public static final String escapeHTML(String str) {
        str.getClass();
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("&quot;");
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt != '\'') {
                sb.append(cCharAt);
            } else {
                sb.append("&#x27;");
            }
        }
        return sb.toString();
    }

    private static final char toLowerCasePreservingASCII(char c) {
        if ('A' > c || c >= '[') {
            return (c < 0 || c >= 128) ? Character.toLowerCase(c) : c;
        }
        return (char) (c + ' ');
    }

    public static final String toLowerCasePreservingASCIIRules(String str) {
        str.getClass();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (toLowerCasePreservingASCII(cCharAt) != cCharAt) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append((CharSequence) str, 0, i);
        int length2 = str.length() - 1;
        if (i <= length2) {
            while (true) {
                sb.append(toLowerCasePreservingASCII(str.charAt(i)));
                if (i == length2) {
                    break;
                }
                i++;
            }
        }
        return sb.toString();
    }

    private static final char toUpperCasePreservingASCII(char c) {
        if ('a' > c || c >= '{') {
            return (c < 0 || c >= 128) ? Character.toLowerCase(c) : c;
        }
        return (char) (c - ' ');
    }

    public static final String toUpperCasePreservingASCIIRules(String str) {
        str.getClass();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (toUpperCasePreservingASCII(cCharAt) != cCharAt) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append((CharSequence) str, 0, i);
        int length2 = str.length() - 1;
        if (i <= length2) {
            while (true) {
                sb.append(toUpperCasePreservingASCII(str.charAt(i)));
                if (i == length2) {
                    break;
                }
                i++;
            }
        }
        return sb.toString();
    }
}
