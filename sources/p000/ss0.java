package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ss0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15669a;

    /* JADX INFO: renamed from: b */
    public final String f15670b;

    public ss0(String str, int i) {
        this.f15669a = i;
        switch (i) {
            case 3:
                this.f15670b = nz1.m7919y(str);
                break;
            case 4:
                StringBuilder sbM6343b = j74.m6343b();
                j74.m6342a(sbM6343b, str, false);
                this.f15670b = nz1.m7919y(j74.m6352k(sbM6343b));
                break;
            case 5:
                StringBuilder sbM6343b2 = j74.m6343b();
                j74.m6342a(sbM6343b2, str, false);
                this.f15670b = nz1.m7919y(j74.m6352k(sbM6343b2));
                break;
            default:
                this.f15670b = nz1.m7919y(str);
                break;
        }
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public int mo222a() {
        switch (this.f15669a) {
            case 0:
                return 2;
            case 1:
                return 6;
            case 2:
                return 8;
            case 3:
            case 4:
            case 6:
            default:
                return super.mo222a();
            case 5:
                return 10;
            case 7:
                return 10;
            case 8:
                return 2;
            case 9:
                return 1;
        }
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        int i = this.f15669a;
        String str = this.f15670b;
        switch (i) {
            case 0:
                return gq0Var2.m11746m(str);
            case 1:
                C2998xf c2998xfMo4254e = gq0Var2.mo4254e();
                c2998xfMo4254e.getClass();
                ArrayList arrayList = new ArrayList(c2998xfMo4254e.f18924a);
                for (int i2 = 0; i2 < c2998xfMo4254e.f18924a; i2++) {
                    String str2 = c2998xfMo4254e.f18925b[i2];
                    if (!C2998xf.m11275l(str2)) {
                        arrayList.add(new C2871uf(str2, (String) c2998xfMo4254e.f18926c[i2], c2998xfMo4254e));
                    }
                }
                Iterator it = Collections.unmodifiableList(arrayList).iterator();
                while (it.hasNext()) {
                    if (nz1.m7919y(((C2871uf) it.next()).f16948a).startsWith(str)) {
                        return true;
                    }
                }
                return false;
            case 2:
                C2998xf c2998xf = gq0Var2.f6076f;
                if (c2998xf != null) {
                    String strM11280g = c2998xf.m11280g(Constants.CLASS);
                    int length = strM11280g.length();
                    String str3 = this.f15670b;
                    int length2 = str3.length();
                    if (length != 0 && length >= length2) {
                        if (length == length2) {
                            return str3.equalsIgnoreCase(strM11280g);
                        }
                        boolean z = false;
                        int i3 = 0;
                        for (int i4 = 0; i4 < length; i4++) {
                            if (Character.isWhitespace(strM11280g.charAt(i4))) {
                                if (!z) {
                                    continue;
                                } else {
                                    if (i4 - i3 == length2 && strM11280g.regionMatches(true, i3, str3, 0, length2)) {
                                        return true;
                                    }
                                    z = false;
                                }
                            } else if (!z) {
                                i3 = i4;
                                z = true;
                            }
                        }
                        if (z && length - i3 == length2) {
                            return strM11280g.regionMatches(true, i3, str3, 0, length2);
                        }
                    }
                }
                return false;
            case 3:
                gq0Var2.getClass();
                StringBuilder sbM6343b = j74.m6343b();
                new C2608og(sbM6343b, 13).m3899l(gq0Var2);
                return nz1.m7919y(j74.m6352k(sbM6343b)).contains(str);
            case 4:
                return nz1.m7919y(gq0Var2.m4253P()).contains(str);
            case 5:
                gq0Var2.getClass();
                StringBuilder sbM6343b2 = j74.m6343b();
                new kd1(sbM6343b2, 8).m3899l(gq0Var2);
                return nz1.m7919y(j74.m6352k(sbM6343b2).trim()).contains(str);
            case 6:
                Stream map = gq0Var2.f6075e.stream().map(new ib0(2));
                String[] strArr = j74.f8247a;
                return ((String) map.collect(Collector.of(new f74(""), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]))).contains(str);
            case 7:
                gq0Var2.getClass();
                Stream map2 = jd1.m6423c0(gq0Var2, yt2.class).map(new ib0(2));
                String[] strArr2 = j74.f8247a;
                return ((String) map2.collect(Collector.of(new f74(""), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]))).contains(str);
            case 8:
                C2998xf c2998xf2 = gq0Var2.f6076f;
                return str.equals(c2998xf2 != null ? c2998xf2.m11280g(TtmlNode.ATTR_ID) : "");
            case 9:
                return gq0Var2.m11747o(str);
            case 10:
                return gq0Var2.f6074d.f7131c.endsWith(str);
            default:
                return gq0Var2.f6074d.f7131c.startsWith(str);
        }
    }

    public final String toString() {
        int i = this.f15669a;
        String str = this.f15670b;
        switch (i) {
            case 0:
                return n32.m7633i("[", str, "]");
            case 1:
                return n32.m7633i("[^", str, "]");
            case 2:
                return n32.m7632h(".", str);
            case 3:
                return n32.m7633i(":containsData(", str, ")");
            case 4:
                return n32.m7633i(":containsOwn(", str, ")");
            case 5:
                return n32.m7633i(":contains(", str, ")");
            case 6:
                return n32.m7633i(":containsWholeOwnText(", str, ")");
            case 7:
                return n32.m7633i(":containsWholeText(", str, ")");
            case 8:
                return "#".concat(str);
            case 9:
                return str;
            case 10:
                return "*|".concat(str);
            default:
                return str.concat("|*");
        }
    }

    public /* synthetic */ ss0(String str, int i, boolean z) {
        this.f15669a = i;
        this.f15670b = str;
    }
}
