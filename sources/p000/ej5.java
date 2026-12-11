package p000;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ej5 implements Iterable, mi5 {

    /* JADX INFO: renamed from: a */
    public final String f4441a;

    public ej5(String str) {
        if (str != null) {
            this.f4441a = str;
        } else {
            C0522cg.m1952l("StringValue cannot be null.");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x02e4 A[PHI: r8
  0x02e4: PHI (r8v6 boolean) = (r8v12 boolean), (r8v13 boolean), (r8v16 boolean) binds: [B:100:0x02d0, B:101:0x02d2, B:103:0x02e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        String str2;
        int i;
        int i2;
        int i3;
        boolean zIsEmpty;
        lb4 lb4Var2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                C0522cg.m1952l(str.concat(" is not a String function"));
                return null;
            }
        }
        int iHashCode = str.hashCode();
        String strZzc = "undefined";
        String str3 = this.f4441a;
        z = false;
        boolean z = false;
        switch (iHashCode) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    yk3.m11658u("hasOwnProperty", 1, arrayList);
                    mi5 mi5VarM1542S = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    boolean zEquals = SessionDescription.ATTR_LENGTH.equals(mi5VarM1542S.zzc());
                    fb5 fb5Var = mi5.f10631s;
                    if (zEquals) {
                        return fb5Var;
                    }
                    double dDoubleValue = mi5VarM1542S.zzd().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str3.length()) ? mi5.f10632t : fb5Var;
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -1776922004:
                if (str.equals("toString")) {
                    yk3.m11658u("toString", 0, arrayList);
                    return this;
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    yk3.m11658u("toLocaleLowerCase", 0, arrayList);
                    return new ej5(str3.toLowerCase());
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -1361633751:
                if (str.equals("charAt")) {
                    yk3.m11660w("charAt", 1, arrayList);
                    int iM11636B = arrayList.isEmpty() ? 0 : (int) yk3.m11636B(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue());
                    return (iM11636B < 0 || iM11636B >= str3.length()) ? mi5.f10633u : new ej5(String.valueOf(str3.charAt(iM11636B)));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -1354795244:
                if (str.equals("concat")) {
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb = new StringBuilder(str3);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sb.append(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i4)).zzc());
                        }
                        return new ej5(sb.toString());
                    }
                    return this;
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    yk3.m11658u("toLowerCase", 0, arrayList);
                    return new ej5(str3.toLowerCase(Locale.ENGLISH));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -906336856:
                if (str.equals("search")) {
                    yk3.m11660w("search", 1, arrayList);
                    Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc()).matcher(str3);
                    return matcher.find() ? new jd5(Double.valueOf(matcher.start())) : new jd5(Double.valueOf(-1.0d));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    yk3.m11658u("toLocaleUpperCase", 0, arrayList);
                    return new ej5(str3.toUpperCase());
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    yk3.m11660w("lastIndexOf", 2, arrayList);
                    String strZzc2 = arrayList.size() > 0 ? ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc() : "undefined";
                    double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue();
                    return new jd5(Double.valueOf(str3.lastIndexOf(strZzc2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : yk3.m11636B(dDoubleValue2)))));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    yk3.m11658u("toUpperCase", 0, arrayList);
                    return new ej5(str3.toUpperCase(Locale.ENGLISH));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 3568674:
                if (str.equals(str2)) {
                    yk3.m11658u("toUpperCase", 0, arrayList);
                    return new ej5(str3.trim());
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 103668165:
                if (str.equals("match")) {
                    yk3.m11660w("match", 1, arrayList);
                    Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc()).matcher(str3);
                    return matcher2.find() ? new ga5(Arrays.asList(new ej5(matcher2.group()))) : mi5.f10627o;
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 109526418:
                if (str.equals("slice")) {
                    yk3.m11660w("slice", 2, arrayList);
                    double dM11636B = yk3.m11636B(!arrayList.isEmpty() ? ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue() : 0.0d);
                    double dMax = dM11636B < 0.0d ? Math.max(((double) str3.length()) + dM11636B, 0.0d) : Math.min(dM11636B, str3.length());
                    double dM11636B2 = yk3.m11636B(arrayList.size() > 1 ? ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue() : str3.length());
                    int i5 = (int) dMax;
                    return new ej5(str3.substring(i5, Math.max(0, ((int) (dM11636B2 < 0.0d ? Math.max(((double) str3.length()) + dM11636B2, 0.0d) : Math.min(dM11636B2, str3.length()))) - i5) + i5));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 109648666:
                if (str.equals("split")) {
                    yk3.m11660w("split", 2, arrayList);
                    if (str3.length() == 0) {
                        return new ga5(Arrays.asList(this));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        String strZzc3 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc();
                        long jM11635A = arrayList.size() > 1 ? ((long) yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())) & KeyboardMap.kValueMask : 2147483647L;
                        if (jM11635A == 0) {
                            return new ga5();
                        }
                        String[] strArrSplit = str3.split(Pattern.quote(strZzc3), ((int) jM11635A) + 1);
                        int length = strArrSplit.length;
                        if (!strZzc3.isEmpty() || length <= 0) {
                            i3 = zIsEmpty;
                            z = zIsEmpty;
                            i2 = length;
                            i3 = z;
                        } else {
                            zIsEmpty = strArrSplit[0].isEmpty();
                            i2 = length - 1;
                            if (!strArrSplit[i2].isEmpty()) {
                                i3 = zIsEmpty;
                                z = zIsEmpty;
                                i2 = length;
                                i3 = z;
                            }
                        }
                        i3 = zIsEmpty;
                        z = zIsEmpty;
                        if (length > jM11635A) {
                            i2--;
                        }
                        while (i3 < i2) {
                            arrayList2.add(new ej5(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new ga5(arrayList2);
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 530542161:
                if (str.equals("substring")) {
                    yk3.m11660w("substring", 2, arrayList);
                    int iM11636B2 = !arrayList.isEmpty() ? (int) yk3.m11636B(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) : 0;
                    int iM11636B3 = arrayList.size() > 1 ? (int) yk3.m11636B(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue()) : str3.length();
                    int iMin = Math.min(Math.max(iM11636B2, 0), str3.length());
                    int iMin2 = Math.min(Math.max(iM11636B3, 0), str3.length());
                    return new ej5(str3.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 1094496948:
                if (str.equals("replace")) {
                    yk3.m11660w("replace", 2, arrayList);
                    boolean zIsEmpty2 = arrayList.isEmpty();
                    mi5 mi5VarMo386g = mi5.f10626n;
                    if (!zIsEmpty2) {
                        strZzc = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc();
                        if (arrayList.size() > 1) {
                            mi5VarMo386g = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                        }
                    }
                    String str4 = strZzc;
                    int iIndexOf = str3.indexOf(str4);
                    if (iIndexOf >= 0) {
                        if (mi5VarMo386g instanceof se5) {
                            mi5VarMo386g = ((se5) mi5VarMo386g).mo386g(lb4Var, Arrays.asList(new ej5(str4), new jd5(Double.valueOf(iIndexOf)), this));
                        }
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strZzc4 = mi5VarMo386g.zzc();
                        String strSubstring2 = str3.substring(str4.length() + iIndexOf);
                        return new ej5(n32.m7636l(new StringBuilder(strSubstring.length() + String.valueOf(strZzc4).length() + strSubstring2.length()), strSubstring, strZzc4, strSubstring2));
                    }
                    return this;
                }
                C0522cg.m1952l("Command not supported");
                return null;
            case 1943291465:
                if (str.equals("indexOf")) {
                    yk3.m11660w("indexOf", 2, arrayList);
                    if (arrayList.size() <= 0) {
                        lb4Var2 = lb4Var;
                    } else {
                        lb4Var2 = lb4Var;
                        strZzc = ((bm0) lb4Var2.f9771c).m1542S(lb4Var2, (mi5) arrayList.get(0)).zzc();
                    }
                    return new jd5(Double.valueOf(str3.indexOf(strZzc, (int) yk3.m11636B(arrayList.size() < 2 ? 0.0d : ((bm0) lb4Var2.f9771c).m1542S(lb4Var2, (mi5) arrayList.get(1)).zzd().doubleValue()))));
                }
                C0522cg.m1952l("Command not supported");
                return null;
            default:
                C0522cg.m1952l("Command not supported");
                return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ej5) {
            return this.f4441a.equals(((ej5) obj).f4441a);
        }
        return false;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return new ej5(this.f4441a);
    }

    public final int hashCode() {
        return this.f4441a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new aj5(this, 1);
    }

    public final String toString() {
        String str = this.f4441a;
        return n32.m7636l(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }

    @Override // p000.mi5
    public final String zzc() {
        return this.f4441a;
    }

    @Override // p000.mi5
    public final Double zzd() {
        String str = this.f4441a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // p000.mi5
    public final Boolean zze() {
        return Boolean.valueOf(!this.f4441a.isEmpty());
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return new aj5(this, 0);
    }
}
