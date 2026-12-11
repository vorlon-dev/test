package p000;

import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c75 extends AbstractC1344e5 {

    /* JADX INFO: renamed from: f */
    public static final Set f2086f;

    /* JADX INFO: renamed from: g */
    public static final by3 f2087g;

    /* JADX INFO: renamed from: h */
    public static final z65 f2088h;

    /* JADX INFO: renamed from: b */
    public final String f2089b;

    /* JADX INFO: renamed from: c */
    public final Level f2090c;

    /* JADX INFO: renamed from: d */
    public final Set f2091d;

    /* JADX INFO: renamed from: e */
    public final by3 f2092e;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(ke6.f9140a, ag6.f303a, cg6.f2246a)));
        f2086f = setUnmodifiableSet;
        lb4 lb4VarM10291m0 = u30.m10291m0(setUnmodifiableSet);
        by3 by3Var = new by3();
        HashMap map = new HashMap();
        by3Var.f1863a = map;
        HashMap map2 = new HashMap();
        by3Var.f1864b = map2;
        map.putAll((HashMap) lb4VarM10291m0.f9770b);
        map2.putAll((HashMap) lb4VarM10291m0.f9771c);
        by3Var.f1865c = (rg6) lb4VarM10291m0.f9772d;
        by3Var.f1866d = (tg6) lb4VarM10291m0.f9773e;
        f2087g = by3Var;
        f2088h = new z65(Level.ALL, setUnmodifiableSet, by3Var);
    }

    public /* synthetic */ c75(String str, Level level, Set set, by3 by3Var) {
        super(str);
        this.f2089b = oq4.m8584X(str);
        this.f2090c = level;
        this.f2091d = set;
        this.f2092e = by3Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x01da  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:138:0x0235  */
    /* JADX WARN: Code duplicated, block: B:141:0x0240  */
    /* JADX WARN: Code duplicated, block: B:146:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x026e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0278  */
    /* JADX WARN: Code duplicated, block: B:157:0x027b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0285  */
    /* JADX WARN: Code duplicated, block: B:168:0x028f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0293  */
    /* JADX WARN: Code duplicated, block: B:172:0x029b  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:198:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:200:0x0307  */
    /* JADX WARN: Code duplicated, block: B:203:0x0314  */
    /* JADX WARN: Code duplicated, block: B:206:0x0333  */
    /* JADX WARN: Code duplicated, block: B:208:0x0337  */
    /* JADX WARN: Code duplicated, block: B:209:0x033b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0341  */
    /* JADX WARN: Code duplicated, block: B:218:0x036a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0375  */
    /* JADX WARN: Code duplicated, block: B:222:0x037d A[LOOP:4: B:139:0x0237->B:222:0x037d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x0395 A[LOOP:2: B:99:0x0196->B:229:0x0395, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:236:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:255:0x041d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0423  */
    /* JADX WARN: Code duplicated, block: B:259:0x0429  */
    /* JADX WARN: Code duplicated, block: B:261:0x0431  */
    /* JADX WARN: Code duplicated, block: B:262:0x0434  */
    /* JADX WARN: Code duplicated, block: B:264:0x0437  */
    /* JADX WARN: Code duplicated, block: B:266:0x043b  */
    /* JADX WARN: Code duplicated, block: B:269:0x0458  */
    /* JADX WARN: Code duplicated, block: B:289:0x049b  */
    /* JADX WARN: Code duplicated, block: B:291:0x049f  */
    /* JADX WARN: Code duplicated, block: B:293:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:295:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x035e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0382 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x01ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x011a A[LOOP:1: B:63:0x00f6->B:69:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:80:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x016e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:97:0x018f  */
    /* JADX INFO: renamed from: e */
    public static void m1861e(yd6 yd6Var, String str, Level level, Set set, by3 by3Var) {
        l65 ch6Var;
        StringBuilder sb;
        we6 we6Var;
        p65 p65Var;
        l65 l65Var;
        Level level2;
        boolean z;
        Object[] objArr;
        mg6 mg6Var;
        br0 br0Var;
        boolean z2;
        String str2;
        Object[] objArr2;
        String str3;
        StringBuilder sb2;
        String str4;
        int iM1867b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Level level3;
        char cCharAt;
        int i9;
        char c;
        String str5;
        int i10;
        int i11;
        char cCharAt2;
        int i12;
        boolean z3;
        int i13;
        l65 l65Var2;
        int i14;
        kg6 kg6Var;
        int i15;
        char cCharAt3;
        String str6;
        int i16;
        kg6 kg6Var2;
        int i17;
        char cCharAt4;
        char c2;
        int i18;
        eg6 eg6Var;
        int i19;
        int i20;
        t75 t75Var;
        AbstractC2439kx u75Var;
        AbstractC2439kx y75Var;
        int i21;
        Object[] objArr3;
        int i22;
        Object obj;
        int i23;
        int i24;
        boolean z4;
        int i25;
        int i26;
        String string;
        g36 g36VarM11593c = yd6Var.m11593c();
        Level level4 = yd6Var.f19618a;
        Boolean bool = (Boolean) g36VarM11593c.mo4042F(cg6.f2246a);
        if (bool == null || !bool.booleanValue()) {
            ((r65) m65.f10380a).getClass();
            g36 g36VarMo2924c = y65.f19452b.mo2924c();
            g36 g36VarM11593c2 = yd6Var.m11593c();
            int iMo4043v = g36VarM11593c2.mo4043v();
            if (iMo4043v == 0) {
                ch6Var = l65.f9698a;
            } else {
                ch6Var = iMo4043v <= 28 ? new ch6(g36VarMo2924c, g36VarM11593c2) : new dh6(g36VarMo2924c, g36VarM11593c2);
            }
            boolean z5 = level4.intValue() < level.intValue();
            if (z5) {
                sb = new StringBuilder();
                we6Var = yd6Var.f19621d;
                if (we6Var != null) {
                    C0522cg.m1953m("cannot request log site information prior to postProcess()");
                    return;
                }
                if (rl5.m9570G(2, we6Var, sb)) {
                    sb.append(ServerSentEventKt.SPACE);
                }
                if (z5) {
                    p65Var = yd6Var.f19623f;
                    if (p65Var != null) {
                        if (p65Var != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z2) {
                            C0522cg.m1953m("cannot get arguments unless a template context exists");
                            return;
                        }
                        objArr2 = yd6Var.f19624g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            C0522cg.m1953m("cannot get arguments before calling log()");
                            return;
                        }
                        br0Var = new br0(p65Var, objArr2, sb);
                        sb2 = (StringBuilder) br0Var.f1685g;
                        p65 p65Var2 = (p65) br0Var.f1683e;
                        z75 z75Var = p65Var2.f13190a;
                        str4 = p65Var2.f13191b;
                        z75Var.getClass();
                        iM1867b = c85.m1867b(0, str4);
                        i = -1;
                        i2 = 0;
                        while (true) {
                            i3 = 3;
                            if (iM1867b < 0) {
                                l65Var = ch6Var;
                                level2 = level4;
                                String str7 = str2;
                                String str8 = str3;
                                i4 = br0Var.f1680b;
                                if (((i4 + 1) & i4) == 0) {
                                }
                                throw new j40(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i4))), 11);
                            }
                            i5 = iM1867b + 1;
                            i6 = i5;
                            i7 = 0;
                            while (true) {
                                if (i6 >= str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                i8 = i6 + 1;
                                level3 = level4;
                                cCharAt = str4.charAt(i6);
                                i9 = i6;
                                c = (char) (cCharAt - '0');
                                str5 = str2;
                                if (c < '\n') {
                                    i26 = (i7 * 10) + c;
                                    if (i26 >= 1000000) {
                                        throw j40.m6242a(iM1867b, i8, "index too large", str4);
                                    }
                                    i7 = i26;
                                    i6 = i8;
                                    level4 = level3;
                                    str2 = str5;
                                }
                            }
                            if (cCharAt != '$') {
                                i10 = -1;
                                if (cCharAt != '<') {
                                    i = i2;
                                    i2++;
                                } else {
                                    if (i == -1) {
                                        throw j40.m6242a(iM1867b, i8, "invalid relative parameter", str4);
                                    }
                                    if (i8 == str4.length()) {
                                        throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                    }
                                    str4.charAt(i8);
                                    i5 = i8;
                                    i8 = i9 + 2;
                                }
                            } else {
                                if (i9 - i5 == 0) {
                                    throw j40.m6242a(iM1867b, i8, "missing index", str4);
                                }
                                if (str4.charAt(i5) == '0') {
                                    throw j40.m6242a(iM1867b, i8, "index has leading zero", str4);
                                }
                                i25 = i7 - 1;
                                if (i8 == str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                str4.charAt(i8);
                                i5 = i8;
                                i = i25;
                                i8 = i9 + 2;
                                i10 = -1;
                            }
                            i11 = i8 + i10;
                            while (true) {
                                if (i11 >= str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                if (((char) ((str4.charAt(i11) & (-33)) - 65)) < 26) {
                                    break;
                                }
                                i11++;
                                str3 = str3;
                                i3 = 3;
                            }
                            cCharAt2 = str4.charAt(i11);
                            i12 = cCharAt2 & ' ';
                            if (i12 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            kg6 kg6Var3 = kg6.f9197e;
                            if (i5 == i11) {
                                if (true != z3) {
                                    i13 = 0;
                                } else {
                                    i13 = 128;
                                }
                                while (true) {
                                    if (i5 != i11) {
                                        l65Var2 = ch6Var;
                                        i14 = i12;
                                        kg6Var = new kg6(i13, -1, -1);
                                        str6 = str3;
                                    } else {
                                        i15 = i5 + 1;
                                        i14 = i12;
                                        cCharAt3 = str4.charAt(i5);
                                        str6 = str3;
                                        if (cCharAt3 >= ' ') {
                                        }
                                        l65Var2 = ch6Var;
                                        if (cCharAt3 > '9') {
                                            throw j40.m6243b(i5, "invalid flag", str4);
                                        }
                                        i16 = cCharAt3 - '0';
                                        while (true) {
                                            if (i15 == i11) {
                                                kg6Var2 = new kg6(i13, i16, -1);
                                                kg6Var = kg6Var2;
                                                break;
                                            }
                                            i17 = i15 + 1;
                                            cCharAt4 = str4.charAt(i15);
                                            if (cCharAt4 == '.') {
                                                kg6Var = new kg6(i13, i16, kg6.m6764e(i17, i11, str4));
                                                break;
                                            }
                                            c2 = (char) (cCharAt4 - '0');
                                            if (c2 >= '\n') {
                                                throw j40.m6243b(i15, "invalid width character", str4);
                                            }
                                            i16 = (i16 * 10) + c2;
                                            if (i16 > 999999) {
                                                throw j40.m6242a(i5, i11, "width too large", str4);
                                            }
                                            i15 = i17;
                                            i3 = 3;
                                        }
                                    }
                                    i13 |= i18;
                                    i5 = i15;
                                    ch6Var = l65Var2;
                                    i12 = i14;
                                    str3 = str6;
                                }
                            } else {
                                if (true != z3) {
                                    i13 = 0;
                                } else {
                                    i13 = 128;
                                }
                                while (true) {
                                    if (i5 != i11) {
                                        l65Var2 = ch6Var;
                                        i14 = i12;
                                        kg6Var = new kg6(i13, -1, -1);
                                        str6 = str3;
                                    } else {
                                        i15 = i5 + 1;
                                        i14 = i12;
                                        cCharAt3 = str4.charAt(i5);
                                        str6 = str3;
                                        if (cCharAt3 >= ' ') {
                                        }
                                        l65Var2 = ch6Var;
                                        if (cCharAt3 > '9') {
                                            throw j40.m6243b(i5, "invalid flag", str4);
                                        }
                                        i16 = cCharAt3 - '0';
                                        while (true) {
                                            if (i15 == i11) {
                                                kg6Var2 = new kg6(i13, i16, -1);
                                                kg6Var = kg6Var2;
                                                break;
                                            }
                                            i17 = i15 + 1;
                                            cCharAt4 = str4.charAt(i15);
                                            if (cCharAt4 == '.') {
                                                kg6Var = new kg6(i13, i16, kg6.m6764e(i17, i11, str4));
                                                break;
                                            }
                                            c2 = (char) (cCharAt4 - '0');
                                            if (c2 >= '\n') {
                                                throw j40.m6243b(i15, "invalid width character", str4);
                                            }
                                            i16 = (i16 * 10) + c2;
                                            if (i16 > 999999) {
                                                throw j40.m6242a(i5, i11, "width too large", str4);
                                            }
                                            i15 = i17;
                                            i3 = 3;
                                        }
                                    }
                                    i13 |= i18;
                                    i5 = i15;
                                    ch6Var = l65Var2;
                                    i12 = i14;
                                    str3 = str6;
                                }
                            }
                            eg6Var = eg6.f4383f[(cCharAt2 | ' ') - 97];
                            if (i14 == 0) {
                                eg6Var = null;
                            }
                            i19 = i11 + 1;
                            if (eg6Var != null) {
                                kg6Var.getClass();
                                i23 = eg6Var.f4387c;
                                i24 = eg6Var.f4386b;
                                if (i24 == 1) {
                                    z4 = true;
                                } else {
                                    if (i24 != 2) {
                                    }
                                    z4 = false;
                                }
                                if (kg6Var.m6766b(i23, z4)) {
                                    throw j40.m6242a(iM1867b, i19, "invalid format specifier", str4);
                                }
                                if (i < 10) {
                                    Map map = w75.f18134e;
                                    if (kg6Var.m6765a()) {
                                        AbstractC2439kx[] abstractC2439kxArr = (w75[]) w75.f18134e.get(eg6Var);
                                        w95.m10912G(abstractC2439kxArr, "default parameter");
                                        u75Var = abstractC2439kxArr[i];
                                    }
                                }
                                y75Var = new w75(i, eg6Var, kg6Var);
                                u75Var = y75Var;
                            } else {
                                if (cCharAt2 != 't') {
                                }
                                if (kg6Var.m6766b(160, false)) {
                                    throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                }
                                i20 = i11 + 2;
                                if (i20 <= str4.length()) {
                                    throw j40.m6243b(iM1867b, "truncated format specifier", str4);
                                }
                                t75Var = (t75) t75.f15930b.get(Character.valueOf(str4.charAt(i19)));
                                if (t75Var != null) {
                                    throw j40.m6243b(i19, "illegal date/time conversion", str4);
                                }
                                u75Var = new u75(kg6Var, i, t75Var);
                                i19 = i20;
                            }
                            i21 = u75Var.f9513b;
                            if (i21 < 32) {
                                br0Var.f1680b |= 1 << i21;
                            }
                            br0Var.f1681c = Math.max(br0Var.f1681c, i21);
                            c85.m1866a(br0Var.f1682d, iM1867b, str4, sb2);
                            objArr3 = (Object[]) br0Var.f1684f;
                            i22 = u75Var.f9513b;
                            if (i22 < objArr3.length) {
                                obj = objArr3[i22];
                                if (obj != null) {
                                    u75Var.mo6946F(br0Var, obj);
                                } else {
                                    sb2.append("null");
                                }
                            } else {
                                sb2.append("[ERROR: MISSING LOG ARGUMENT]");
                            }
                            br0Var.f1682d = i19;
                            iM1867b = c85.m1867b(i19, str4);
                            ch6Var = l65Var2;
                            level4 = level3;
                            str2 = str5;
                            str3 = str6;
                        }
                    } else {
                        l65Var = ch6Var;
                        level2 = level4;
                        if (p65Var == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            C0522cg.m1953m("cannot get literal argument if a template context exists");
                            return;
                        }
                        objArr = yd6Var.f19624g;
                        if (objArr == null) {
                            C0522cg.m1953m("cannot get literal argument before calling log()");
                            return;
                        }
                        sb.append(og6.m8131a(objArr[0]));
                    }
                    int i27 = o65.f11640a;
                    mg6Var = new mg6(sb);
                    l65Var.mo1970a(by3Var, mg6Var);
                    if (mg6Var.f10593b) {
                        sb.append(" ]");
                    }
                } else {
                    p65Var = yd6Var.f19623f;
                    if (p65Var != null) {
                        if (p65Var != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z2) {
                            C0522cg.m1953m("cannot get arguments unless a template context exists");
                            return;
                        }
                        objArr2 = yd6Var.f19624g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            C0522cg.m1953m("cannot get arguments before calling log()");
                            return;
                        }
                        br0Var = new br0(p65Var, objArr2, sb);
                        sb2 = (StringBuilder) br0Var.f1685g;
                        p65 p65Var3 = (p65) br0Var.f1683e;
                        z75 z75Var2 = p65Var3.f13190a;
                        str4 = p65Var3.f13191b;
                        z75Var2.getClass();
                        iM1867b = c85.m1867b(0, str4);
                        i = -1;
                        i2 = 0;
                        while (true) {
                            i3 = 3;
                            if (iM1867b < 0) {
                                l65Var = ch6Var;
                                level2 = level4;
                                String str9 = str2;
                                String str10 = str3;
                                i4 = br0Var.f1680b;
                                if (((i4 + 1) & i4) == 0) {
                                }
                                throw new j40(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i4))), 11);
                            }
                            i5 = iM1867b + 1;
                            i6 = i5;
                            i7 = 0;
                            while (true) {
                                if (i6 >= str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                i8 = i6 + 1;
                                level3 = level4;
                                cCharAt = str4.charAt(i6);
                                i9 = i6;
                                c = (char) (cCharAt - '0');
                                str5 = str2;
                                if (c < '\n') {
                                    i26 = (i7 * 10) + c;
                                    if (i26 >= 1000000) {
                                        throw j40.m6242a(iM1867b, i8, "index too large", str4);
                                    }
                                    i7 = i26;
                                    i6 = i8;
                                    level4 = level3;
                                    str2 = str5;
                                }
                            }
                            if (cCharAt != '$') {
                                i10 = -1;
                                if (cCharAt != '<') {
                                    i = i2;
                                    i2++;
                                } else {
                                    if (i == -1) {
                                        throw j40.m6242a(iM1867b, i8, "invalid relative parameter", str4);
                                    }
                                    if (i8 == str4.length()) {
                                        throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                    }
                                    str4.charAt(i8);
                                    i5 = i8;
                                    i8 = i9 + 2;
                                }
                            } else {
                                if (i9 - i5 == 0) {
                                    throw j40.m6242a(iM1867b, i8, "missing index", str4);
                                }
                                if (str4.charAt(i5) == '0') {
                                    throw j40.m6242a(iM1867b, i8, "index has leading zero", str4);
                                }
                                i25 = i7 - 1;
                                if (i8 == str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                str4.charAt(i8);
                                i5 = i8;
                                i = i25;
                                i8 = i9 + 2;
                                i10 = -1;
                            }
                            i11 = i8 + i10;
                            while (true) {
                                if (i11 >= str4.length()) {
                                    throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                }
                                if (((char) ((str4.charAt(i11) & (-33)) - 65)) < 26) {
                                    break;
                                }
                                i11++;
                                str3 = str3;
                                i3 = 3;
                            }
                            cCharAt2 = str4.charAt(i11);
                            i12 = cCharAt2 & ' ';
                            if (i12 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            kg6 kg6Var4 = kg6.f9197e;
                            if (i5 == i11) {
                                if (true != z3) {
                                    i13 = 0;
                                } else {
                                    i13 = 128;
                                }
                                while (true) {
                                    if (i5 != i11) {
                                        l65Var2 = ch6Var;
                                        i14 = i12;
                                        kg6Var = new kg6(i13, -1, -1);
                                        str6 = str3;
                                    } else {
                                        i15 = i5 + 1;
                                        i14 = i12;
                                        cCharAt3 = str4.charAt(i5);
                                        str6 = str3;
                                        if (cCharAt3 >= ' ') {
                                        }
                                        l65Var2 = ch6Var;
                                        if (cCharAt3 > '9') {
                                            throw j40.m6243b(i5, "invalid flag", str4);
                                        }
                                        i16 = cCharAt3 - '0';
                                        while (true) {
                                            if (i15 == i11) {
                                                kg6Var2 = new kg6(i13, i16, -1);
                                                kg6Var = kg6Var2;
                                                break;
                                            }
                                            i17 = i15 + 1;
                                            cCharAt4 = str4.charAt(i15);
                                            if (cCharAt4 == '.') {
                                                kg6Var = new kg6(i13, i16, kg6.m6764e(i17, i11, str4));
                                                break;
                                            }
                                            c2 = (char) (cCharAt4 - '0');
                                            if (c2 >= '\n') {
                                                throw j40.m6243b(i15, "invalid width character", str4);
                                            }
                                            i16 = (i16 * 10) + c2;
                                            if (i16 > 999999) {
                                                throw j40.m6242a(i5, i11, "width too large", str4);
                                            }
                                            i15 = i17;
                                            i3 = 3;
                                        }
                                    }
                                    i13 |= i18;
                                    i5 = i15;
                                    ch6Var = l65Var2;
                                    i12 = i14;
                                    str3 = str6;
                                }
                            } else {
                                if (true != z3) {
                                    i13 = 0;
                                } else {
                                    i13 = 128;
                                }
                                while (true) {
                                    if (i5 != i11) {
                                        l65Var2 = ch6Var;
                                        i14 = i12;
                                        kg6Var = new kg6(i13, -1, -1);
                                        str6 = str3;
                                    } else {
                                        i15 = i5 + 1;
                                        i14 = i12;
                                        cCharAt3 = str4.charAt(i5);
                                        str6 = str3;
                                        if (cCharAt3 >= ' ') {
                                        }
                                        l65Var2 = ch6Var;
                                        if (cCharAt3 > '9') {
                                            throw j40.m6243b(i5, "invalid flag", str4);
                                        }
                                        i16 = cCharAt3 - '0';
                                        while (true) {
                                            if (i15 == i11) {
                                                kg6Var2 = new kg6(i13, i16, -1);
                                                kg6Var = kg6Var2;
                                                break;
                                            }
                                            i17 = i15 + 1;
                                            cCharAt4 = str4.charAt(i15);
                                            if (cCharAt4 == '.') {
                                                kg6Var = new kg6(i13, i16, kg6.m6764e(i17, i11, str4));
                                                break;
                                            }
                                            c2 = (char) (cCharAt4 - '0');
                                            if (c2 >= '\n') {
                                                throw j40.m6243b(i15, "invalid width character", str4);
                                            }
                                            i16 = (i16 * 10) + c2;
                                            if (i16 > 999999) {
                                                throw j40.m6242a(i5, i11, "width too large", str4);
                                            }
                                            i15 = i17;
                                            i3 = 3;
                                        }
                                    }
                                    i13 |= i18;
                                    i5 = i15;
                                    ch6Var = l65Var2;
                                    i12 = i14;
                                    str3 = str6;
                                }
                            }
                            eg6Var = eg6.f4383f[(cCharAt2 | ' ') - 97];
                            if (i14 == 0) {
                                eg6Var = null;
                            }
                            i19 = i11 + 1;
                            if (eg6Var != null) {
                                kg6Var.getClass();
                                i23 = eg6Var.f4387c;
                                i24 = eg6Var.f4386b;
                                if (i24 == 1) {
                                    z4 = true;
                                } else {
                                    if (i24 != 2) {
                                    }
                                    z4 = false;
                                }
                                if (kg6Var.m6766b(i23, z4)) {
                                    throw j40.m6242a(iM1867b, i19, "invalid format specifier", str4);
                                }
                                if (i < 10) {
                                    Map map2 = w75.f18134e;
                                    if (kg6Var.m6765a()) {
                                        AbstractC2439kx[] abstractC2439kxArr2 = (w75[]) w75.f18134e.get(eg6Var);
                                        w95.m10912G(abstractC2439kxArr2, "default parameter");
                                        u75Var = abstractC2439kxArr2[i];
                                    }
                                }
                                y75Var = new w75(i, eg6Var, kg6Var);
                                u75Var = y75Var;
                            } else {
                                if (cCharAt2 != 't') {
                                }
                                if (kg6Var.m6766b(160, false)) {
                                    throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                }
                                i20 = i11 + 2;
                                if (i20 <= str4.length()) {
                                    throw j40.m6243b(iM1867b, "truncated format specifier", str4);
                                }
                                t75Var = (t75) t75.f15930b.get(Character.valueOf(str4.charAt(i19)));
                                if (t75Var != null) {
                                    throw j40.m6243b(i19, "illegal date/time conversion", str4);
                                }
                                u75Var = new u75(kg6Var, i, t75Var);
                                i19 = i20;
                            }
                            i21 = u75Var.f9513b;
                            if (i21 < 32) {
                                br0Var.f1680b |= 1 << i21;
                            }
                            br0Var.f1681c = Math.max(br0Var.f1681c, i21);
                            c85.m1866a(br0Var.f1682d, iM1867b, str4, sb2);
                            objArr3 = (Object[]) br0Var.f1684f;
                            i22 = u75Var.f9513b;
                            if (i22 < objArr3.length) {
                                obj = objArr3[i22];
                                if (obj != null) {
                                    u75Var.mo6946F(br0Var, obj);
                                } else {
                                    sb2.append("null");
                                }
                            } else {
                                sb2.append("[ERROR: MISSING LOG ARGUMENT]");
                            }
                            br0Var.f1682d = i19;
                            iM1867b = c85.m1867b(i19, str4);
                            ch6Var = l65Var2;
                            level4 = level3;
                            str2 = str5;
                            str3 = str6;
                        }
                    } else {
                        l65Var = ch6Var;
                        level2 = level4;
                        if (p65Var == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            C0522cg.m1953m("cannot get literal argument if a template context exists");
                            return;
                        }
                        objArr = yd6Var.f19624g;
                        if (objArr == null) {
                            C0522cg.m1953m("cannot get literal argument before calling log()");
                            return;
                        }
                        sb.append(og6.m8131a(objArr[0]));
                    }
                    int i28 = o65.f11640a;
                    mg6Var = new mg6(sb);
                    l65Var.mo1970a(by3Var, mg6Var);
                    if (mg6Var.f10593b) {
                        sb.append(" ]");
                    }
                }
                string = sb.toString();
            } else {
                int i29 = o65.f11640a;
                if (yd6Var.f19623f == null && ch6Var.mo1971b() <= set.size() && set.containsAll(ch6Var.mo1972c())) {
                    if (!(yd6Var.f19623f == null)) {
                        C0522cg.m1953m("cannot get literal argument if a template context exists");
                        return;
                    }
                    Object[] objArr4 = yd6Var.f19624g;
                    if (objArr4 == null) {
                        C0522cg.m1953m("cannot get literal argument before calling log()");
                        return;
                    } else {
                        string = og6.m8131a(objArr4[0]);
                        level2 = level4;
                    }
                } else {
                    sb = new StringBuilder();
                    we6Var = yd6Var.f19621d;
                    if (we6Var != null) {
                        C0522cg.m1953m("cannot request log site information prior to postProcess()");
                        return;
                    }
                    if (rl5.m9570G(2, we6Var, sb)) {
                        sb.append(ServerSentEventKt.SPACE);
                    }
                    if (z5 || yd6Var.f19623f == null) {
                        p65Var = yd6Var.f19623f;
                        if (p65Var != null) {
                            if (p65Var != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            str2 = "cannot get arguments unless a template context exists";
                            if (!z2) {
                                C0522cg.m1953m("cannot get arguments unless a template context exists");
                                return;
                            }
                            objArr2 = yd6Var.f19624g;
                            str3 = "cannot get arguments before calling log()";
                            if (objArr2 == null) {
                                C0522cg.m1953m("cannot get arguments before calling log()");
                                return;
                            }
                            br0Var = new br0(p65Var, objArr2, sb);
                            sb2 = (StringBuilder) br0Var.f1685g;
                            p65 p65Var4 = (p65) br0Var.f1683e;
                            z75 z75Var3 = p65Var4.f13190a;
                            str4 = p65Var4.f13191b;
                            z75Var3.getClass();
                            iM1867b = c85.m1867b(0, str4);
                            i = -1;
                            i2 = 0;
                            while (true) {
                                i3 = 3;
                                if (iM1867b < 0) {
                                    l65Var = ch6Var;
                                    level2 = level4;
                                    String str11 = str2;
                                    String str12 = str3;
                                    i4 = br0Var.f1680b;
                                    if (((i4 + 1) & i4) == 0 || (br0Var.f1681c > 31 && i4 != -1)) {
                                        throw new j40(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i4))), 11);
                                    }
                                    c85.m1866a(br0Var.f1682d, str4.length(), str4, sb2);
                                    if (!(yd6Var.f19623f != null)) {
                                        C0522cg.m1953m(str11);
                                        return;
                                    }
                                    Object[] objArr5 = yd6Var.f19624g;
                                    if (objArr5 == null) {
                                        C0522cg.m1953m(str12);
                                        return;
                                    } else {
                                        if (objArr5.length <= br0Var.f1681c + 1) {
                                            break;
                                        }
                                        sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                                        break;
                                    }
                                }
                                i5 = iM1867b + 1;
                                i6 = i5;
                                i7 = 0;
                                while (true) {
                                    if (i6 >= str4.length()) {
                                        throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                    }
                                    i8 = i6 + 1;
                                    level3 = level4;
                                    cCharAt = str4.charAt(i6);
                                    i9 = i6;
                                    c = (char) (cCharAt - '0');
                                    str5 = str2;
                                    if (c < '\n') {
                                        i26 = (i7 * 10) + c;
                                        if (i26 >= 1000000) {
                                            throw j40.m6242a(iM1867b, i8, "index too large", str4);
                                        }
                                        i7 = i26;
                                        i6 = i8;
                                        level4 = level3;
                                        str2 = str5;
                                    }
                                }
                                if (cCharAt != '$') {
                                    i10 = -1;
                                    if (cCharAt != '<') {
                                        i = i2;
                                        i2++;
                                    } else {
                                        if (i == -1) {
                                            throw j40.m6242a(iM1867b, i8, "invalid relative parameter", str4);
                                        }
                                        if (i8 == str4.length()) {
                                            throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                        }
                                        str4.charAt(i8);
                                        i5 = i8;
                                        i8 = i9 + 2;
                                    }
                                } else {
                                    if (i9 - i5 == 0) {
                                        throw j40.m6242a(iM1867b, i8, "missing index", str4);
                                    }
                                    if (str4.charAt(i5) == '0') {
                                        throw j40.m6242a(iM1867b, i8, "index has leading zero", str4);
                                    }
                                    i25 = i7 - 1;
                                    if (i8 == str4.length()) {
                                        throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                    }
                                    str4.charAt(i8);
                                    i5 = i8;
                                    i = i25;
                                    i8 = i9 + 2;
                                    i10 = -1;
                                }
                                i11 = i8 + i10;
                                while (true) {
                                    if (i11 >= str4.length()) {
                                        throw new j40(j40.m6244c(iM1867b, -1, "unterminated parameter", str4), 11);
                                    }
                                    if (((char) ((str4.charAt(i11) & (-33)) - 65)) < 26) {
                                        break;
                                    }
                                    i11++;
                                    str3 = str3;
                                    i3 = 3;
                                }
                                cCharAt2 = str4.charAt(i11);
                                i12 = cCharAt2 & ' ';
                                if (i12 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                kg6 kg6Var5 = kg6.f9197e;
                                if (i5 == i11 || z3) {
                                    if (true != z3) {
                                        i13 = 0;
                                    } else {
                                        i13 = 128;
                                    }
                                    while (true) {
                                        if (i5 != i11) {
                                            i15 = i5 + 1;
                                            i14 = i12;
                                            cCharAt3 = str4.charAt(i5);
                                            str6 = str3;
                                            if (cCharAt3 >= ' ' || cCharAt3 > '0') {
                                                l65Var2 = ch6Var;
                                                if (cCharAt3 > '9') {
                                                    throw j40.m6243b(i5, "invalid flag", str4);
                                                }
                                                i16 = cCharAt3 - '0';
                                                while (true) {
                                                    if (i15 == i11) {
                                                        kg6Var2 = new kg6(i13, i16, -1);
                                                    } else {
                                                        i17 = i15 + 1;
                                                        cCharAt4 = str4.charAt(i15);
                                                        if (cCharAt4 == '.') {
                                                            kg6Var = new kg6(i13, i16, kg6.m6764e(i17, i11, str4));
                                                            break;
                                                        }
                                                        c2 = (char) (cCharAt4 - '0');
                                                        if (c2 >= '\n') {
                                                            throw j40.m6243b(i15, "invalid width character", str4);
                                                        }
                                                        i16 = (i16 * 10) + c2;
                                                        if (i16 > 999999) {
                                                            throw j40.m6242a(i5, i11, "width too large", str4);
                                                        }
                                                        i15 = i17;
                                                        i3 = 3;
                                                    }
                                                }
                                            } else {
                                                l65Var2 = ch6Var;
                                                int i30 = ((int) ((kg6.f9196d >>> ((cCharAt3 - ' ') * 3)) & 7)) - 1;
                                                if (i30 >= 0) {
                                                    i18 = 1 << i30;
                                                    if ((i13 & i18) != 0) {
                                                        throw j40.m6243b(i5, "repeated flag", str4);
                                                    }
                                                    i13 |= i18;
                                                    i5 = i15;
                                                    ch6Var = l65Var2;
                                                    i12 = i14;
                                                    str3 = str6;
                                                } else {
                                                    if (cCharAt3 != '.') {
                                                        throw j40.m6243b(i5, "invalid flag", str4);
                                                    }
                                                    kg6Var2 = new kg6(i13, -1, kg6.m6764e(i15, i11, str4));
                                                }
                                            }
                                            kg6Var = kg6Var2;
                                            break;
                                        } else {
                                            l65Var2 = ch6Var;
                                            i14 = i12;
                                            kg6Var = new kg6(i13, -1, -1);
                                        }
                                        eg6Var = eg6.f4383f[(cCharAt2 | ' ') - 97];
                                        if (i14 == 0 && (eg6Var == null || (eg6Var.f4387c & 128) == 0)) {
                                            eg6Var = null;
                                        }
                                        i19 = i11 + 1;
                                        if (eg6Var != null) {
                                            kg6Var.getClass();
                                            i23 = eg6Var.f4387c;
                                            i24 = eg6Var.f4386b;
                                            if (i24 == 1) {
                                                z4 = true;
                                            } else if (i24 != 2 || i24 == i3 || i24 == 4) {
                                                z4 = false;
                                            } else {
                                                if (i24 != 5) {
                                                    throw null;
                                                }
                                                z4 = true;
                                            }
                                            if (kg6Var.m6766b(i23, z4)) {
                                                throw j40.m6242a(iM1867b, i19, "invalid format specifier", str4);
                                            }
                                            if (i < 10) {
                                                Map map3 = w75.f18134e;
                                                if (kg6Var.m6765a()) {
                                                    AbstractC2439kx[] abstractC2439kxArr3 = (w75[]) w75.f18134e.get(eg6Var);
                                                    w95.m10912G(abstractC2439kxArr3, "default parameter");
                                                    u75Var = abstractC2439kxArr3[i];
                                                }
                                            }
                                            y75Var = new w75(i, eg6Var, kg6Var);
                                            u75Var = y75Var;
                                        } else if (cCharAt2 != 't' || cCharAt2 == 'T') {
                                            if (kg6Var.m6766b(160, false)) {
                                                throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                            }
                                            i20 = i11 + 2;
                                            if (i20 <= str4.length()) {
                                                throw j40.m6243b(iM1867b, "truncated format specifier", str4);
                                            }
                                            t75Var = (t75) t75.f15930b.get(Character.valueOf(str4.charAt(i19)));
                                            if (t75Var != null) {
                                                throw j40.m6243b(i19, "illegal date/time conversion", str4);
                                            }
                                            u75Var = new u75(kg6Var, i, t75Var);
                                            i19 = i20;
                                        } else {
                                            if (cCharAt2 != 'h' && cCharAt2 != 'H') {
                                                throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                            }
                                            if (!kg6Var.m6766b(160, false)) {
                                                throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                            }
                                            y75Var = new y75(kg6Var, i);
                                            u75Var = y75Var;
                                        }
                                        i21 = u75Var.f9513b;
                                        if (i21 < 32) {
                                            br0Var.f1680b |= 1 << i21;
                                        }
                                        br0Var.f1681c = Math.max(br0Var.f1681c, i21);
                                        c85.m1866a(br0Var.f1682d, iM1867b, str4, sb2);
                                        objArr3 = (Object[]) br0Var.f1684f;
                                        i22 = u75Var.f9513b;
                                        if (i22 < objArr3.length) {
                                            obj = objArr3[i22];
                                            if (obj != null) {
                                                u75Var.mo6946F(br0Var, obj);
                                            } else {
                                                sb2.append("null");
                                            }
                                        } else {
                                            sb2.append("[ERROR: MISSING LOG ARGUMENT]");
                                        }
                                        br0Var.f1682d = i19;
                                        iM1867b = c85.m1867b(i19, str4);
                                        ch6Var = l65Var2;
                                        level4 = level3;
                                        str2 = str5;
                                        str3 = str6;
                                    }
                                } else {
                                    kg6Var = kg6.f9197e;
                                    l65Var2 = ch6Var;
                                    i14 = i12;
                                }
                                str6 = str3;
                                eg6Var = eg6.f4383f[(cCharAt2 | ' ') - 97];
                                if (i14 == 0) {
                                    eg6Var = null;
                                }
                                i19 = i11 + 1;
                                if (eg6Var != null) {
                                    kg6Var.getClass();
                                    i23 = eg6Var.f4387c;
                                    i24 = eg6Var.f4386b;
                                    if (i24 == 1) {
                                        z4 = true;
                                    } else {
                                        if (i24 != 2) {
                                        }
                                        z4 = false;
                                    }
                                    if (kg6Var.m6766b(i23, z4)) {
                                        throw j40.m6242a(iM1867b, i19, "invalid format specifier", str4);
                                    }
                                    if (i < 10) {
                                        Map map4 = w75.f18134e;
                                        if (kg6Var.m6765a()) {
                                            AbstractC2439kx[] abstractC2439kxArr4 = (w75[]) w75.f18134e.get(eg6Var);
                                            w95.m10912G(abstractC2439kxArr4, "default parameter");
                                            u75Var = abstractC2439kxArr4[i];
                                        }
                                    }
                                    y75Var = new w75(i, eg6Var, kg6Var);
                                    u75Var = y75Var;
                                } else {
                                    if (cCharAt2 != 't') {
                                    }
                                    if (kg6Var.m6766b(160, false)) {
                                        throw j40.m6242a(iM1867b, i19, "invalid format specification", str4);
                                    }
                                    i20 = i11 + 2;
                                    if (i20 <= str4.length()) {
                                        throw j40.m6243b(iM1867b, "truncated format specifier", str4);
                                    }
                                    t75Var = (t75) t75.f15930b.get(Character.valueOf(str4.charAt(i19)));
                                    if (t75Var != null) {
                                        throw j40.m6243b(i19, "illegal date/time conversion", str4);
                                    }
                                    u75Var = new u75(kg6Var, i, t75Var);
                                    i19 = i20;
                                }
                                i21 = u75Var.f9513b;
                                if (i21 < 32) {
                                    br0Var.f1680b |= 1 << i21;
                                }
                                br0Var.f1681c = Math.max(br0Var.f1681c, i21);
                                c85.m1866a(br0Var.f1682d, iM1867b, str4, sb2);
                                objArr3 = (Object[]) br0Var.f1684f;
                                i22 = u75Var.f9513b;
                                if (i22 < objArr3.length) {
                                    obj = objArr3[i22];
                                    if (obj != null) {
                                        u75Var.mo6946F(br0Var, obj);
                                    } else {
                                        sb2.append("null");
                                    }
                                } else {
                                    sb2.append("[ERROR: MISSING LOG ARGUMENT]");
                                }
                                br0Var.f1682d = i19;
                                iM1867b = c85.m1867b(i19, str4);
                                ch6Var = l65Var2;
                                level4 = level3;
                                str2 = str5;
                                str3 = str6;
                            }
                        } else {
                            l65Var = ch6Var;
                            level2 = level4;
                            if (p65Var == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                C0522cg.m1953m("cannot get literal argument if a template context exists");
                                return;
                            }
                            objArr = yd6Var.f19624g;
                            if (objArr == null) {
                                C0522cg.m1953m("cannot get literal argument before calling log()");
                                return;
                            }
                            sb.append(og6.m8131a(objArr[0]));
                        }
                        int i210 = o65.f11640a;
                        mg6Var = new mg6(sb);
                        l65Var.mo1970a(by3Var, mg6Var);
                        if (mg6Var.f10593b) {
                            sb.append(" ]");
                        }
                    } else {
                        sb.append("(REDACTED) ");
                        sb.append(yd6Var.f19623f.f13191b);
                        level2 = level4;
                    }
                    string = sb.toString();
                }
            }
            Throwable th = (Throwable) yd6Var.m11593c().mo4042F(ke6.f9140a);
            int iM8592c0 = oq4.m8592c0(level2);
            if (iM8592c0 == 2) {
                Log.v(str, string, th);
                return;
            }
            if (iM8592c0 == 3) {
                Log.d(str, string, th);
                return;
            }
            if (iM8592c0 == 4) {
                Log.i(str, string, th);
            } else if (iM8592c0 != 5) {
                Log.e(str, string, th);
            } else {
                Log.w(str, string, th);
            }
        }
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: b */
    public final boolean mo210b(Level level) {
        int iM8592c0 = oq4.m8592c0(level);
        return Log.isLoggable(this.f2089b, iM8592c0) || Log.isLoggable(TtmlNode.COMBINE_ALL, iM8592c0);
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: c */
    public final void mo211c(yd6 yd6Var) {
        m1861e(yd6Var, this.f2089b, this.f2090c, this.f2091d, this.f2092e);
    }
}
