package p000;

import io.ktor.util.date.GMTDateParser;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sm3 {

    /* JADX INFO: renamed from: j */
    public static final sm3[] f15584j = new sm3[0];

    /* JADX INFO: renamed from: a */
    public int f15585a;

    /* JADX INFO: renamed from: b */
    public int f15586b;

    /* JADX INFO: renamed from: c */
    public sm3[] f15587c;

    /* JADX INFO: renamed from: d */
    public int[] f15588d;

    /* JADX INFO: renamed from: e */
    public int f15589e;

    /* JADX INFO: renamed from: f */
    public int f15590f;

    /* JADX INFO: renamed from: g */
    public int f15591g;

    /* JADX INFO: renamed from: h */
    public String f15592h;

    /* JADX INFO: renamed from: i */
    public Map f15593i;

    public sm3(int i) {
        this.f15585a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9875a(StringBuilder sb) {
        String str;
        int i = 0;
        switch (ba0.m1357C(this.f15585a)) {
            case 0:
                sb.append("[^\\x00-\\x{10FFFF}]");
                break;
            case 1:
                sb.append("(?:)");
                break;
            case 2:
                if ((this.f15586b & 1) != 0) {
                    sb.append("(?i:");
                }
                int[] iArr = this.f15588d;
                int length = iArr.length;
                while (i < length) {
                    dc0.m2976R(iArr[i], sb);
                    i++;
                }
                if ((this.f15586b & 1) != 0) {
                    sb.append(')');
                }
                break;
            case 3:
                if (this.f15588d.length % 2 == 0) {
                    sb.append('[');
                    int[] iArr2 = this.f15588d;
                    if (iArr2.length == 0) {
                        sb.append("^\\x00-\\x{10FFFF}");
                    } else if (iArr2[0] == 0 && iArr2[iArr2.length - 1] == 1114111) {
                        sb.append('^');
                        int i2 = 1;
                        while (true) {
                            int[] iArr3 = this.f15588d;
                            if (i2 < iArr3.length - 1) {
                                int i3 = iArr3[i2] + 1;
                                int i4 = iArr3[i2 + 1] - 1;
                                if (i3 == 45) {
                                    sb.append('\\');
                                }
                                dc0.m2976R(i3, sb);
                                if (i3 != i4) {
                                    sb.append('-');
                                    if (i4 == 45) {
                                        sb.append('\\');
                                    }
                                    dc0.m2976R(i4, sb);
                                }
                                i2 += 2;
                            }
                        }
                    } else {
                        while (true) {
                            int[] iArr4 = this.f15588d;
                            if (i < iArr4.length) {
                                int i5 = iArr4[i];
                                int i6 = iArr4[i + 1];
                                if (i5 == 45) {
                                    sb.append('\\');
                                }
                                dc0.m2976R(i5, sb);
                                if (i5 != i6) {
                                    sb.append('-');
                                    if (i6 == 45) {
                                        sb.append('\\');
                                    }
                                    dc0.m2976R(i6, sb);
                                }
                                i += 2;
                            }
                        }
                    }
                    sb.append(']');
                } else {
                    sb.append("[invalid char class]");
                }
                break;
            case 4:
                sb.append("(?-s:.)");
                break;
            case 5:
                sb.append("(?s:.)");
                break;
            case 6:
                sb.append('^');
                break;
            case 7:
                sb.append('$');
                break;
            case 8:
                sb.append("\\A");
                break;
            case 9:
                if ((this.f15586b & 256) == 0) {
                    sb.append("\\z");
                } else {
                    sb.append("(?-m:$)");
                }
                break;
            case 10:
                sb.append("\\b");
                break;
            case 11:
                sb.append("\\B");
                break;
            case 12:
                String str2 = this.f15592h;
                if (str2 == null || str2.isEmpty()) {
                    sb.append('(');
                } else {
                    sb.append("(?P<");
                    sb.append(this.f15592h);
                    sb.append(">");
                }
                sm3 sm3Var = this.f15587c[0];
                if (sm3Var.f15585a != 2) {
                    sm3Var.m9875a(sb);
                }
                sb.append(')');
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                sm3 sm3Var2 = this.f15587c[0];
                if (ba0.m1357C(sm3Var2.f15585a) > 12 || (sm3Var2.f15585a == 3 && sm3Var2.f15588d.length > 1)) {
                    sb.append("(?:");
                    sm3Var2.m9875a(sb);
                    sb.append(')');
                } else {
                    sm3Var2.m9875a(sb);
                }
                switch (ba0.m1357C(this.f15585a)) {
                    case 13:
                        sb.append(GMTDateParser.ANY);
                        break;
                    case 14:
                        sb.append('+');
                        break;
                    case 15:
                        sb.append('?');
                        break;
                    case 16:
                        sb.append('{');
                        sb.append(this.f15589e);
                        if (this.f15589e != this.f15590f) {
                            sb.append(',');
                            int i7 = this.f15590f;
                            if (i7 >= 0) {
                                sb.append(i7);
                            }
                        }
                        sb.append('}');
                        break;
                }
                if ((this.f15586b & 32) != 0) {
                    sb.append('?');
                }
                break;
            case 17:
                sm3[] sm3VarArr = this.f15587c;
                int length2 = sm3VarArr.length;
                while (i < length2) {
                    sm3 sm3Var3 = sm3VarArr[i];
                    if (sm3Var3.f15585a == 19) {
                        sb.append("(?:");
                        sm3Var3.m9875a(sb);
                        sb.append(')');
                    } else {
                        sm3Var3.m9875a(sb);
                    }
                    i++;
                }
                break;
            case 18:
                sm3[] sm3VarArr2 = this.f15587c;
                int length3 = sm3VarArr2.length;
                String str3 = "";
                while (i < length3) {
                    sm3 sm3Var4 = sm3VarArr2[i];
                    sb.append(str3);
                    sm3Var4.m9875a(sb);
                    i++;
                    str3 = "|";
                }
                break;
            default:
                switch (this.f15585a) {
                    case 1:
                        str = "NO_MATCH";
                        break;
                    case 2:
                        str = "EMPTY_MATCH";
                        break;
                    case 3:
                        str = "LITERAL";
                        break;
                    case 4:
                        str = "CHAR_CLASS";
                        break;
                    case 5:
                        str = "ANY_CHAR_NOT_NL";
                        break;
                    case 6:
                        str = "ANY_CHAR";
                        break;
                    case 7:
                        str = "BEGIN_LINE";
                        break;
                    case 8:
                        str = "END_LINE";
                        break;
                    case 9:
                        str = "BEGIN_TEXT";
                        break;
                    case 10:
                        str = "END_TEXT";
                        break;
                    case 11:
                        str = "WORD_BOUNDARY";
                        break;
                    case 12:
                        str = "NO_WORD_BOUNDARY";
                        break;
                    case 13:
                        str = "CAPTURE";
                        break;
                    case 14:
                        str = "STAR";
                        break;
                    case 15:
                        str = "PLUS";
                        break;
                    case 16:
                        str = "QUEST";
                        break;
                    case 17:
                        str = "REPEAT";
                        break;
                    case 18:
                        str = "CONCAT";
                        break;
                    case 19:
                        str = "ALTERNATE";
                        break;
                    case 20:
                        str = "LEFT_PAREN";
                        break;
                    case 21:
                        str = "VERTICAL_BAR";
                        break;
                    default:
                        str = "null";
                        break;
                }
                sb.append(str);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m9876b() {
        int i = this.f15585a == 13 ? this.f15591g : 0;
        sm3[] sm3VarArr = this.f15587c;
        if (sm3VarArr != null) {
            for (sm3 sm3Var : sm3VarArr) {
                int iM9876b = sm3Var.m9876b();
                if (i < iM9876b) {
                    i = iM9876b;
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sm3) {
            sm3 sm3Var = (sm3) obj;
            int i = this.f15585a;
            if (i == sm3Var.f15585a) {
                int iM1357C = ba0.m1357C(i);
                if (iM1357C == 2 || iM1357C == 3) {
                    if (Arrays.equals(this.f15588d, sm3Var.f15588d)) {
                        return true;
                    }
                } else if (iM1357C != 9) {
                    switch (iM1357C) {
                        case 12:
                            if (this.f15591g == sm3Var.f15591g) {
                                String str = this.f15592h;
                                String str2 = sm3Var.f15592h;
                                if (str != null ? str.equals(str2) : str2 == null) {
                                    if (this.f15587c[0].equals(sm3Var.f15587c[0])) {
                                        return true;
                                    }
                                }
                            }
                            break;
                        case 13:
                        case 14:
                        case 15:
                            if ((this.f15586b & 32) == (sm3Var.f15586b & 32) && this.f15587c[0].equals(sm3Var.f15587c[0])) {
                                return true;
                            }
                            break;
                        case 16:
                            if ((this.f15586b & 32) == (sm3Var.f15586b & 32) && this.f15589e == sm3Var.f15589e && this.f15590f == sm3Var.f15590f && this.f15587c[0].equals(sm3Var.f15587c[0])) {
                                return true;
                            }
                            break;
                        case 17:
                        case 18:
                            if (this.f15587c.length == sm3Var.f15587c.length) {
                                int i2 = 0;
                                while (true) {
                                    sm3[] sm3VarArr = this.f15587c;
                                    if (i2 >= sm3VarArr.length) {
                                        return true;
                                    }
                                    if (sm3VarArr[i2].equals(sm3Var.f15587c[i2])) {
                                        i2++;
                                    }
                                }
                            }
                            break;
                        default:
                            return true;
                    }
                } else if ((this.f15586b & 256) == (sm3Var.f15586b & 256)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iM1357C = ba0.m1357C(this.f15585a);
        int iM1357C2 = ba0.m1357C(this.f15585a);
        if (iM1357C2 == 2 || iM1357C2 == 3) {
            iHashCode = Arrays.hashCode(this.f15588d);
        } else if (iM1357C2 != 9) {
            switch (iM1357C2) {
                case 12:
                    int i = this.f15591g * 31;
                    String str = this.f15592h;
                    iHashCode3 = ((str != null ? str.hashCode() : 0) * 31) + i;
                    iHashCode4 = this.f15587c[0].hashCode();
                    iHashCode2 = (iHashCode4 * 31) + iHashCode3;
                    return iHashCode2 + iM1357C;
                case 13:
                case 14:
                case 15:
                    iHashCode2 = (this.f15587c[0].hashCode() * 31) + ((this.f15586b & 32) * 31);
                    return iHashCode2 + iM1357C;
                case 16:
                    iHashCode3 = (this.f15590f * 31) + (this.f15589e * 31);
                    iHashCode4 = this.f15587c[0].hashCode();
                    iHashCode2 = (iHashCode4 * 31) + iHashCode3;
                    return iHashCode2 + iM1357C;
                case 17:
                case 18:
                    iHashCode = Arrays.deepHashCode(this.f15587c);
                    break;
                default:
                    return iM1357C;
            }
        } else {
            iHashCode = this.f15586b & 256;
        }
        iHashCode2 = iHashCode * 31;
        return iHashCode2 + iM1357C;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        m9875a(sb);
        return sb.toString();
    }
}
