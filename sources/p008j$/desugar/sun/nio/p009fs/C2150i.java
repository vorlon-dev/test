package p008j$.desugar.sun.nio.p009fs;

import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p008j$.nio.file.AbstractC2203h;
import p008j$.nio.file.C2204h0;
import p008j$.nio.file.C2207k;
import p008j$.nio.file.InterfaceC2222w;
import p008j$.nio.file.Path;
import p008j$.nio.file.attribute.C2164a0;
import p008j$.nio.file.spi.AbstractC2218c;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2150i extends AbstractC2203h {

    /* JADX INFO: renamed from: a */
    public final String f7701a;

    /* JADX INFO: renamed from: b */
    public final String f7702b;

    /* JADX INFO: renamed from: c */
    public final C2154m f7703c;

    public C2150i(C2154m c2154m, String str, String str2) {
        this.f7703c = c2154m;
        this.f7701a = str;
        this.f7702b = str2;
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: a */
    public final Iterable mo5853a() {
        throw new UnsupportedOperationException("");
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: b */
    public final Path mo5854b(String str, String[] strArr) {
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            for (String str2 : strArr) {
                if (!str2.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append('/');
                    }
                    sb.append(str2);
                }
            }
            str = sb.toString();
        }
        return new C2156o(this, str, this.f7701a, this.f7702b);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: c */
    public final InterfaceC2222w mo5855c(String str) {
        boolean z;
        int i;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf <= 0 || iIndexOf == str.length()) {
            throw new IllegalArgumentException(String.format("Requested <syntax>:<pattern> spliterator(':') position(%d) is out of bound in %s", Integer.valueOf(iIndexOf), str));
        }
        String strSubstring = str.substring(0, iIndexOf);
        boolean z2 = true;
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring.equalsIgnoreCase("glob")) {
            StringBuilder sb = new StringBuilder("^");
            int i2 = 0;
            boolean z3 = false;
            while (i2 < strSubstring2.length()) {
                int i3 = i2 + 1;
                char cCharAt = strSubstring2.charAt(i2);
                if (cCharAt != '*') {
                    if (cCharAt != ',') {
                        char c = '/';
                        if (cCharAt == '/') {
                            z = z2;
                            sb.append(cCharAt);
                        } else if (cCharAt == '?') {
                            z = z2;
                            sb.append("[^/]");
                        } else if (cCharAt == '{') {
                            z = z2;
                            if (z3) {
                                throw new PatternSyntaxException("Cannot nest groups", strSubstring2, i2);
                            }
                            sb.append("(?:(?:");
                            z3 = z;
                        } else if (cCharAt == '}') {
                            z = z2;
                            if (z3) {
                                sb.append("))");
                                z3 = false;
                            } else {
                                sb.append('}');
                            }
                        } else if (cCharAt == '[') {
                            sb.append("[[^/]&&[");
                            if (AbstractC2148g.m5851v(strSubstring2, i3) == '^') {
                                sb.append("\\^");
                                i2 += 2;
                            } else {
                                if (AbstractC2148g.m5851v(strSubstring2, i3) == '!') {
                                    sb.append('^');
                                    i3 = i2 + 2;
                                }
                                if (AbstractC2148g.m5851v(strSubstring2, i3) == '-') {
                                    sb.append('-');
                                    i2 = i3 + 1;
                                } else {
                                    i2 = i3;
                                }
                            }
                            boolean z4 = false;
                            char c2 = 0;
                            while (true) {
                                if (i2 >= strSubstring2.length()) {
                                    z = z2;
                                    break;
                                }
                                int i4 = i2 + 1;
                                char cCharAt2 = strSubstring2.charAt(i2);
                                if (cCharAt2 == ']') {
                                    z = z2;
                                    i2 = i4;
                                    cCharAt = cCharAt2;
                                    break;
                                }
                                if (cCharAt2 == c) {
                                    throw new PatternSyntaxException("Explicit 'name separator' in class", strSubstring2, i2);
                                }
                                if (cCharAt2 == '\\' || cCharAt2 == '[') {
                                    z = z2;
                                } else {
                                    z = z2;
                                    if (cCharAt2 == '&' && AbstractC2148g.m5851v(strSubstring2, i4) == '&') {
                                    }
                                    sb.append(cCharAt2);
                                    if (cCharAt2 != '-') {
                                        c = '/';
                                        z2 = z;
                                        z4 = z2;
                                        i2 = i4;
                                        cCharAt = cCharAt2;
                                        c2 = cCharAt;
                                    } else {
                                        if (z4) {
                                            throw new PatternSyntaxException("Invalid range", strSubstring2, i2);
                                        }
                                        i = i2 + 2;
                                        cCharAt = AbstractC2148g.m5851v(strSubstring2, i4);
                                        if (cCharAt != 0 || cCharAt == ']') {
                                            i2 = i;
                                            break;
                                        }
                                        if (cCharAt < c2) {
                                            throw new PatternSyntaxException("Invalid range", strSubstring2, i2 - 1);
                                        }
                                        sb.append(cCharAt);
                                        c = '/';
                                        z2 = z;
                                        i2 = i;
                                        z4 = false;
                                    }
                                }
                                sb.append('\\');
                                sb.append(cCharAt2);
                                if (cCharAt2 != '-') {
                                    if (z4) {
                                        throw new PatternSyntaxException("Invalid range", strSubstring2, i2);
                                    }
                                    i = i2 + 2;
                                    cCharAt = AbstractC2148g.m5851v(strSubstring2, i4);
                                    if (cCharAt != 0) {
                                    }
                                    i2 = i;
                                    break;
                                }
                                c = '/';
                                z2 = z;
                                z4 = z2;
                                i2 = i4;
                                cCharAt = cCharAt2;
                                c2 = cCharAt;
                            }
                            if (cCharAt != ']') {
                                throw new PatternSyntaxException("Missing ']", strSubstring2, i2 - 1);
                            }
                            sb.append("]]");
                        } else if (cCharAt != '\\') {
                            if (".^$+{[]|()".indexOf(cCharAt) != -1) {
                                sb.append('\\');
                            }
                            sb.append(cCharAt);
                            z = z2;
                        } else {
                            if (i3 == strSubstring2.length()) {
                                throw new PatternSyntaxException("No character to escape", strSubstring2, i2);
                            }
                            i2 += 2;
                            char cCharAt3 = strSubstring2.charAt(i3);
                            if ("\\*?[{".indexOf(cCharAt3) != -1 || ".^$+{[]|()".indexOf(cCharAt3) != -1) {
                                sb.append('\\');
                            }
                            sb.append(cCharAt3);
                            z = z2;
                        }
                    } else {
                        z = z2;
                        if (z3) {
                            sb.append(")|(?:");
                        } else {
                            sb.append(',');
                        }
                    }
                    i2 = i3;
                } else {
                    z = z2;
                    if (AbstractC2148g.m5851v(strSubstring2, i3) == '*') {
                        sb.append(".*");
                        i2 += 2;
                    } else {
                        sb.append("[^/]*");
                        i2 = i3;
                    }
                }
                z2 = z;
            }
            if (z3) {
                throw new PatternSyntaxException("Missing '}", strSubstring2, i2 - 1);
            }
            sb.append('$');
            strSubstring2 = sb.toString();
        } else if (!strSubstring.equalsIgnoreCase("regex")) {
            C2207k.m5931e("Syntax '", strSubstring, "' not recognized");
            return null;
        }
        return new C2149h(Pattern.compile(strSubstring2), 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: d */
    public final Iterable mo5856d() {
        return AbstractC2148g.m5842m(new Object[]{new C2156o(this, "/", this.f7701a, this.f7702b)});
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: e */
    public final String mo5857e() {
        return "/";
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: f */
    public final C2164a0 mo5858f() {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: g */
    public final boolean mo5859g() {
        return false;
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: h */
    public final C2204h0 mo5860h() {
        throw new UnsupportedOperationException();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: i */
    public final AbstractC2218c mo5861i() {
        return this.f7703c;
    }

    @Override // p008j$.nio.file.AbstractC2203h
    public final boolean isOpen() {
        return true;
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: j */
    public final Set mo5862j() {
        return AbstractC2148g.m5843n(new Object[]{"basic"});
    }
}
