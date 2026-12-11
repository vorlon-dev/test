package p000;

import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class br0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1679a;

    /* JADX INFO: renamed from: b */
    public int f1680b;

    /* JADX INFO: renamed from: c */
    public int f1681c;

    /* JADX INFO: renamed from: d */
    public int f1682d;

    /* JADX INFO: renamed from: e */
    public final Object f1683e;

    /* JADX INFO: renamed from: f */
    public Object f1684f;

    /* JADX INFO: renamed from: g */
    public Object f1685g;

    public br0(p65 p65Var, Object[] objArr, StringBuilder sb) {
        this.f1679a = 2;
        this.f1680b = 0;
        this.f1681c = -1;
        w95.m10912G(p65Var, "context");
        this.f1683e = p65Var;
        this.f1682d = 0;
        this.f1684f = objArr;
        this.f1685g = sb;
    }

    /* JADX INFO: renamed from: h */
    public static void m1604h(StringBuilder sb, String str, Object obj) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(og6.m8131a(obj));
        sb.append("]");
    }

    /* JADX INFO: renamed from: a */
    public void m1605a() {
        this.f1680b = 1;
        this.f1684f = (kl2) this.f1683e;
        this.f1682d = 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m1606b() {
        il2 il2VarM10400b = ((kl2) this.f1684f).f9331b.m10400b();
        int iM9836a = il2VarM10400b.m9836a(6);
        return !(iM9836a == 0 || ((ByteBuffer) il2VarM10400b.f15436d).get(iM9836a + il2VarM10400b.f15433a) == 0) || this.f1681c == 65039;
    }

    /* JADX INFO: renamed from: c */
    public void m1607c() {
        if (this.f1681c == 0) {
            return;
        }
        HashMap map = ((ic6) this.f1685g).f7136d;
        int[] iArr = (int[]) this.f1683e;
        ic6 ic6Var = (ic6) map.get(Integer.valueOf(iArr[this.f1680b]));
        while (true) {
            int i = (ic6Var.f7134b - ic6Var.f7133a) + 1;
            int i2 = this.f1681c;
            if (i > i2) {
                return;
            }
            int i3 = this.f1680b + i;
            this.f1680b = i3;
            this.f1685g = ic6Var;
            int i4 = i2 - i;
            this.f1681c = i4;
            if (i4 > 0) {
                ic6Var = (ic6) ic6Var.f7136d.get(Integer.valueOf(iArr[i3]));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m1608d() {
        ic6 ic6Var = ((ic6) this.f1685g).f7135c;
        if (ic6Var != null) {
            this.f1685g = ic6Var;
        } else {
            this.f1685g = (ic6) this.f1684f;
            int i = this.f1681c;
            if (i > 0) {
                this.f1681c = i - 1;
            }
            if (this.f1682d > 0) {
                this.f1680b++;
            }
        }
        m1607c();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0130  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:64:0x0092  */
    /* JADX INFO: renamed from: e */
    public void m1609e(Object obj, eg6 eg6Var, kg6 kg6Var) {
        String simpleName;
        kg6 kg6Var2;
        boolean zIsValidCodePoint;
        StringBuilder sb = (StringBuilder) this.f1685g;
        int i = eg6Var.f4386b;
        String string = eg6Var.f4388d;
        int iM1357C = ba0.m1357C(i);
        if (iM1357C != 0) {
            if (iM1357C == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iM1357C != 2) {
                if (iM1357C != 3) {
                    if (iM1357C != 4) {
                        throw null;
                    }
                    if ((obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal)) {
                        zIsValidCodePoint = true;
                    } else {
                        zIsValidCodePoint = false;
                    }
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                    zIsValidCodePoint = true;
                } else {
                    zIsValidCodePoint = false;
                }
            } else if (obj instanceof Character) {
                zIsValidCodePoint = true;
            } else if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
            } else {
                zIsValidCodePoint = false;
            }
            if (!zIsValidCodePoint) {
                m1604h(sb, string, obj);
                return;
            }
        }
        int iOrdinal = eg6Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (kg6Var.m6765a()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 5) {
                        if (kg6Var.m6765a()) {
                            kg6Var2 = kg6Var;
                        } else {
                            int i2 = kg6Var.f9198a;
                            int i3 = i2 & 128;
                            if (i3 == 0) {
                                kg6Var2 = kg6.f9197e;
                            } else if (i3 == i2 && kg6Var.f9199b == -1 && kg6Var.f9200c == -1) {
                                kg6Var2 = kg6Var;
                            } else {
                                kg6Var2 = new kg6(i3, -1, -1);
                            }
                        }
                        if (kg6Var2.equals(kg6Var)) {
                            Number number = (Number) obj;
                            Locale locale = og6.f11815a;
                            boolean zM6767c = kg6Var.m6767c();
                            long jLongValue = number.longValue();
                            if (number instanceof Long) {
                                og6.m8132b(sb, jLongValue, zM6767c);
                                return;
                            }
                            if (number instanceof Integer) {
                                og6.m8132b(sb, jLongValue & KeyboardMap.kValueMask, zM6767c);
                                return;
                            }
                            if (number instanceof Byte) {
                                og6.m8132b(sb, jLongValue & 255, zM6767c);
                                return;
                            }
                            if (number instanceof Short) {
                                og6.m8132b(sb, jLongValue & 65535, zM6767c);
                                return;
                            }
                            if (!(number instanceof BigInteger)) {
                                C0522cg.m1953m("unsupported number type: ".concat(String.valueOf(number.getClass())));
                                return;
                            }
                            String string2 = ((BigInteger) number).toString(16);
                            if (zM6767c) {
                                string2 = string2.toUpperCase(og6.f11815a);
                            }
                            sb.append(string2);
                            return;
                        }
                    }
                } else if (kg6Var.m6765a()) {
                    sb.append(obj);
                    return;
                }
            } else if (kg6Var.m6765a()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else {
            if (obj instanceof Formattable) {
                Formattable formattable = (Formattable) obj;
                Locale locale2 = og6.f11815a;
                int i4 = kg6Var.f9198a;
                int i5 = i4 & 162;
                if (i5 != 0) {
                    i5 = ((i4 & 32) == 0 ? 0 : 1) | ((i4 & 128) != 0 ? 2 : 0) | ((i4 & 2) == 0 ? 0 : 4);
                }
                int length = sb.length();
                Formatter formatter = new Formatter(sb, og6.f11815a);
                try {
                    formattable.formatTo(formatter, i5, kg6Var.f9199b, kg6Var.f9200c);
                    return;
                } catch (RuntimeException e) {
                    sb.setLength(length);
                    try {
                        Appendable appendableOut = formatter.out();
                        try {
                            simpleName = e.toString();
                        } catch (RuntimeException e2) {
                            simpleName = e2.getClass().getSimpleName();
                        }
                        appendableOut.append(og6.m8133c(formattable, simpleName));
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
            if (kg6Var.m6765a()) {
                sb.append(og6.m8131a(obj));
                return;
            }
        }
        if (!kg6Var.m6765a()) {
            int i6 = eg6Var.f4385a;
            if (kg6Var.m6767c()) {
                i6 &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            kg6Var.m6768d(sb2);
            sb2.append((char) i6);
            string = sb2.toString();
        }
        sb.append(String.format(og6.f11815a, string, obj));
    }

    /* JADX INFO: renamed from: f */
    public void m1610f(ic6 ic6Var, StringBuilder sb) {
        for (ic6 ic6Var2 : ic6Var.f7136d.values()) {
            sb.append("  ");
            sb.append(ic6Var);
            sb.append(" -> ");
            sb.append(ic6Var2);
            sb.append(" [label=\"");
            int[] iArr = (int[]) this.f1683e;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, ic6Var2.f7133a, Math.min(iArr.length, ic6Var2.f7134b + 1))));
            sb.append("\"]\n");
            m1610f(ic6Var2, sb);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m1611g(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0) {
            return false;
        }
        int[] iArr = (int[]) this.f1683e;
        int length = iArr.length;
        int iMin = Math.min(length, i2);
        if (iMin - i != Math.min(length, i4) - i3) {
            return false;
        }
        for (int i5 = i; i5 <= iMin; i5++) {
            if (iArr[i5] != iArr[(i3 + i5) - i]) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        switch (this.f1679a) {
            case 1:
                StringBuilder sb = new StringBuilder("digraph {\n");
                m1610f((ic6) this.f1684f, sb);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public br0(int[] iArr) {
        this.f1679a = 1;
        this.f1683e = iArr;
        ic6 ic6Var = new ic6(-1, -1);
        this.f1684f = ic6Var;
        this.f1685g = ic6Var;
    }

    public br0(kl2 kl2Var) {
        this.f1679a = 0;
        this.f1680b = 1;
        this.f1683e = kl2Var;
        this.f1684f = kl2Var;
    }
}
