package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i32 {

    /* JADX INFO: renamed from: a */
    public static final Logger f6942a = Logger.getLogger(i32.class.getName());

    /* JADX INFO: renamed from: a */
    public static Object m4803a(l32 l32Var) throws IOException {
        String strM7062T;
        String str;
        double d;
        boolean zM7071z = l32Var.m7071z();
        char[] cArr = l32Var.f9636b;
        jd1.m6401A(zM7071z, "unexpected end of JSON");
        int iM1357C = ba0.m1357C(l32Var.m7064V());
        boolean z = false;
        if (iM1357C == 0) {
            int iM7068i = l32Var.f9641v;
            if (iM7068i == 0) {
                iM7068i = l32Var.m7068i();
            }
            if (iM7068i != 3) {
                qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected BEGIN_ARRAY but was ");
                return null;
            }
            l32Var.m7065W(1);
            l32Var.f9634C[l32Var.f9632A - 1] = 0;
            l32Var.f9641v = 0;
            ArrayList arrayList = new ArrayList();
            while (l32Var.m7071z()) {
                arrayList.add(m4803a(l32Var));
            }
            jd1.m6401A(l32Var.m7064V() == 2, "Bad token: ".concat(l32Var.m7070p()));
            int iM7068i2 = l32Var.f9641v;
            if (iM7068i2 == 0) {
                iM7068i2 = l32Var.m7068i();
            }
            if (iM7068i2 != 4) {
                qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected END_ARRAY but was ");
                return null;
            }
            int i = l32Var.f9632A;
            l32Var.f9632A = i - 1;
            int[] iArr = l32Var.f9634C;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            l32Var.f9641v = 0;
            return Collections.unmodifiableList(arrayList);
        }
        if (iM1357C == 2) {
            int iM7068i3 = l32Var.f9641v;
            if (iM7068i3 == 0) {
                iM7068i3 = l32Var.m7068i();
            }
            if (iM7068i3 != 1) {
                qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected BEGIN_OBJECT but was ");
                return null;
            }
            l32Var.m7065W(3);
            l32Var.f9641v = 0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (l32Var.m7071z()) {
                int iM7068i4 = l32Var.f9641v;
                if (iM7068i4 == 0) {
                    iM7068i4 = l32Var.m7068i();
                }
                if (iM7068i4 == 14) {
                    strM7062T = l32Var.m7063U();
                } else if (iM7068i4 == 12) {
                    strM7062T = l32Var.m7062T('\'');
                } else {
                    if (iM7068i4 != 13) {
                        qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected a name but was ");
                        return null;
                    }
                    strM7062T = l32Var.m7062T('\"');
                }
                l32Var.f9641v = 0;
                l32Var.f9633B[l32Var.f9632A - 1] = strM7062T;
                linkedHashMap.put(strM7062T, m4803a(l32Var));
            }
            jd1.m6401A(l32Var.m7064V() == 4, "Bad token: ".concat(l32Var.m7070p()));
            int iM7068i5 = l32Var.f9641v;
            if (iM7068i5 == 0) {
                iM7068i5 = l32Var.m7068i();
            }
            if (iM7068i5 != 2) {
                qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected END_OBJECT but was ");
                return null;
            }
            int i3 = l32Var.f9632A;
            int i4 = i3 - 1;
            l32Var.f9632A = i4;
            l32Var.f9633B[i4] = null;
            int[] iArr2 = l32Var.f9634C;
            int i5 = i3 - 2;
            iArr2[i5] = iArr2[i5] + 1;
            l32Var.f9641v = 0;
            return Collections.unmodifiableMap(linkedHashMap);
        }
        if (iM1357C == 5) {
            int iM7068i6 = l32Var.f9641v;
            if (iM7068i6 == 0) {
                iM7068i6 = l32Var.m7068i();
            }
            if (iM7068i6 == 10) {
                str = l32Var.m7063U();
            } else if (iM7068i6 == 8) {
                str = l32Var.m7062T('\'');
            } else if (iM7068i6 == 9) {
                str = l32Var.m7062T('\"');
            } else if (iM7068i6 == 11) {
                str = l32Var.f9644y;
                l32Var.f9644y = null;
            } else if (iM7068i6 == 15) {
                str = Long.toString(l32Var.f9642w);
            } else {
                if (iM7068i6 != 16) {
                    qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected a string but was ");
                    return null;
                }
                str = new String(cArr, l32Var.f9637c, l32Var.f9643x);
                l32Var.f9637c += l32Var.f9643x;
            }
            l32Var.f9641v = 0;
            int[] iArr3 = l32Var.f9634C;
            int i6 = l32Var.f9632A - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return str;
        }
        if (iM1357C != 6) {
            if (iM1357C != 7) {
                if (iM1357C != 8) {
                    C0522cg.m1953m("Bad token: ".concat(l32Var.m7070p()));
                    return null;
                }
                int iM7068i7 = l32Var.f9641v;
                if (iM7068i7 == 0) {
                    iM7068i7 = l32Var.m7068i();
                }
                if (iM7068i7 != 7) {
                    qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected null but was ");
                    return null;
                }
                l32Var.f9641v = 0;
                int[] iArr4 = l32Var.f9634C;
                int i7 = l32Var.f9632A - 1;
                iArr4[i7] = iArr4[i7] + 1;
                return null;
            }
            int iM7068i8 = l32Var.f9641v;
            if (iM7068i8 == 0) {
                iM7068i8 = l32Var.m7068i();
            }
            if (iM7068i8 == 5) {
                l32Var.f9641v = 0;
                int[] iArr5 = l32Var.f9634C;
                int i8 = l32Var.f9632A - 1;
                iArr5[i8] = iArr5[i8] + 1;
                z = true;
            } else {
                if (iM7068i8 != 6) {
                    qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected a boolean but was ");
                    return null;
                }
                l32Var.f9641v = 0;
                int[] iArr6 = l32Var.f9634C;
                int i9 = l32Var.f9632A - 1;
                iArr6[i9] = iArr6[i9] + 1;
            }
            return Boolean.valueOf(z);
        }
        int iM7068i9 = l32Var.f9641v;
        if (iM7068i9 == 0) {
            iM7068i9 = l32Var.m7068i();
        }
        if (iM7068i9 == 15) {
            l32Var.f9641v = 0;
            int[] iArr7 = l32Var.f9634C;
            int i10 = l32Var.f9632A - 1;
            iArr7[i10] = iArr7[i10] + 1;
            d = l32Var.f9642w;
        } else {
            if (iM7068i9 == 16) {
                l32Var.f9644y = new String(cArr, l32Var.f9637c, l32Var.f9643x);
                l32Var.f9637c += l32Var.f9643x;
            } else if (iM7068i9 == 8 || iM7068i9 == 9) {
                l32Var.f9644y = l32Var.m7062T(iM7068i9 == 8 ? '\'' : '\"');
            } else if (iM7068i9 == 10) {
                l32Var.f9644y = l32Var.m7063U();
            } else if (iM7068i9 != 11) {
                qg1.m9199g(n32.m7643s(l32Var.m7064V()), l32Var.m7060Q(), "Expected a double but was ");
                return null;
            }
            l32Var.f9641v = 11;
            double d2 = Double.parseDouble(l32Var.f9644y);
            if (Double.isNaN(d2) || Double.isInfinite(d2)) {
                throw new b10("JSON forbids NaN and infinities: " + d2 + l32Var.m7060Q());
            }
            l32Var.f9644y = null;
            l32Var.f9641v = 0;
            int[] iArr8 = l32Var.f9634C;
            int i11 = l32Var.f9632A - 1;
            iArr8[i11] = iArr8[i11] + 1;
            d = d2;
        }
        return Double.valueOf(d);
    }
}
