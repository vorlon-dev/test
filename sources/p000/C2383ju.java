package p000;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ju */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2383ju {

    /* JADX INFO: renamed from: c */
    public static final String f8698c;

    /* JADX INFO: renamed from: d */
    public static final Set f8699d;

    /* JADX INFO: renamed from: e */
    public static final C2383ju f8700e;

    /* JADX INFO: renamed from: f */
    public static final C2383ju f8701f;

    /* JADX INFO: renamed from: a */
    public final String f8702a;

    /* JADX INFO: renamed from: b */
    public final String f8703b;

    static {
        String strM8060O = AbstractC2606oe.m8060O("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f8698c = strM8060O;
        String strM8060O2 = AbstractC2606oe.m8060O("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM8060O3 = AbstractC2606oe.m8060O("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f8699d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new wr0("proto"), new wr0("json"))));
        f8700e = new C2383ju(strM8060O, null);
        f8701f = new C2383ju(strM8060O2, strM8060O3);
    }

    public C2383ju(String str, String str2) {
        this.f8702a = str;
        this.f8703b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C2383ju m6582a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            C0522cg.m1952l("Version marker missing from extras");
            return null;
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            C0522cg.m1952l("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            C0522cg.m1952l("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = strArrSplit[1];
        return new C2383ju(str2, str3.isEmpty() ? null : str3);
    }
}
