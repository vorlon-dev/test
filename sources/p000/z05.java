package p000;

import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z05 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f20199a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static String f20200b;

    /* JADX INFO: renamed from: c */
    public static Integer f20201c;

    /* JADX INFO: renamed from: d */
    public static String f20202d;

    /* JADX INFO: renamed from: e */
    public static aa3 f20203e;

    /* JADX INFO: renamed from: f */
    public static aa3 f20204f;

    /* JADX INFO: renamed from: g */
    public static aa3 f20205g;

    /* JADX INFO: renamed from: a */
    public static void m11858a(String str) {
        Stream streamFilter;
        String strM10951m;
        if (f20200b != null) {
            return;
        }
        try {
            String strM11454a = y05.m11454a();
            if (strM11454a.startsWith("//")) {
                strM11454a = "https:".concat(strM11454a);
            } else if (strM11454a.startsWith("/")) {
                strM11454a = "https://www.youtube.com".concat(strM11454a);
            }
            new URL(strM11454a);
            try {
                str = AbstractC3062yw.f20067q.m4798l(strM11454a).f14300b;
                f20200b = str;
            } catch (Exception e) {
                throw new aa3("Could not get JavaScript base player's code", e);
            }
        } catch (Exception unused) {
            try {
                String str2 = AbstractC3062yw.f20067q.m4798l("https://www.youtube.com/embed/" + str).f14300b;
                kh1 kh1Var = new kh1();
                StringReader stringReader = new StringReader(str2);
                y93 y93Var = new y93(kh1Var);
                y93Var.f19484a.getClass();
                un0 un0Var = new un0();
                kh1Var.f9218d = un0Var;
                un0Var.f17088z = y93Var;
                kh1Var.f9215a = y93Var;
                kh1Var.f9222h = y93Var.f19486c;
                C2393jy c2393jy = new C2393jy(stringReader);
                kh1Var.f9216b = c2393jy;
                u93 u93Var = y93Var.f19485b;
                u93Var.getClass();
                c2393jy.f8794y = null;
                u93Var.getClass();
                kh1Var.f9217c = new gg4(kh1Var);
                kh1Var.f9219e = new ArrayList(32);
                kh1Var.f9223i = y93Var.m11540a();
                xf4 xf4Var = new xf4(2, kh1Var);
                kh1Var.f9224j = xf4Var;
                kh1Var.f9221g = xf4Var;
                kh1Var.f9220f = "";
                kh1Var.f9226l = ji1.f8478a;
                kh1Var.f9227m = null;
                final int i = 0;
                kh1Var.f9228n = false;
                kh1Var.f9229o = null;
                kh1Var.f9230p = null;
                kh1Var.f9231q = new ArrayList();
                kh1Var.f9232r = new ArrayList();
                kh1Var.f9233s = new ArrayList();
                kh1Var.f9234t = new wf4(3, kh1Var);
                final int i2 = 1;
                kh1Var.f9235u = true;
                kh1Var.f9236v = false;
                while (true) {
                    if (kh1Var.f9221g.f299a == 7) {
                        ArrayList arrayList = kh1Var.f9219e;
                        if (arrayList == null) {
                            break;
                        } else if (arrayList.isEmpty()) {
                            kh1Var.f9219e = null;
                        } else {
                            kh1Var.m6779F();
                        }
                    } else {
                        gg4 gg4Var = kh1Var.f9217c;
                        sf4 sf4Var = gg4Var.f5887k;
                        while (!gg4Var.f5881e) {
                            gg4Var.f5879c.mo370d(gg4Var, gg4Var.f5877a);
                        }
                        boolean zM1559o = sf4Var.f15422d.m1559o();
                        ag4 ag4Var = sf4Var;
                        if (!zM1559o) {
                            gg4Var.f5881e = false;
                            ag4Var = gg4Var.f5880d;
                        }
                        kh1Var.f9221g = ag4Var;
                        kh1Var.m6782I(ag4Var);
                        ag4Var.mo367f();
                    }
                }
                C2393jy c2393jy2 = kh1Var.f9216b;
                if (c2393jy2 != null) {
                    c2393jy2.close();
                    kh1Var.f9216b = null;
                    kh1Var.f9217c = null;
                    kh1Var.f9219e = null;
                }
                final un0 un0Var2 = kh1Var.f9218d;
                un0Var2.getClass();
                oq4.m8561A("script");
                final at0 at0VarM7743U = nj3.m7743U("script");
                if (at0VarM7743U.mo1232f()) {
                    at0VarM7743U.mo1231e();
                    streamFilter = jd1.m6423c0(un0Var2, gq0.class).filter(new Predicate() { // from class: qs0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            int i3 = i;
                            gq0 gq0Var = un0Var2;
                            at0 at0Var = at0VarM7743U;
                            switch (i3) {
                                case 0:
                                    return at0Var.m1230d(gq0Var, (yt2) obj);
                                default:
                                    return at0Var.mo1228b(gq0Var, (gq0) obj);
                            }
                        }
                    });
                } else {
                    at0VarM7743U.mo1231e();
                    streamFilter = jd1.m6423c0(un0Var2, gq0.class).filter(new Predicate() { // from class: qs0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            int i3 = i2;
                            gq0 gq0Var = un0Var2;
                            at0 at0Var = at0VarM7743U;
                            switch (i3) {
                                case 0:
                                    return at0Var.m1230d(gq0Var, (yt2) obj);
                                default:
                                    return at0Var.mo1228b(gq0Var, (gq0) obj);
                            }
                        }
                    });
                }
                jq0 jq0Var = (jq0) streamFilter.collect(Collectors.toCollection(new C2134iy(2)));
                at0VarM7743U.mo1231e();
                Iterator<E> it = jq0Var.iterator();
                while (it.hasNext()) {
                    ((gq0) it.next()).mo6326d("name", "player/base");
                }
                Iterator<E> it2 = jq0Var.iterator();
                do {
                    if (!it2.hasNext()) {
                        try {
                            strM10951m = w95.m10951m(str2, y05.f19317b);
                            break;
                        } catch (w93 e2) {
                            throw new aa3("Embedded watch page didn't provide JavaScript base player's URL", e2);
                        }
                    }
                    strM10951m = ((gq0) it2.next()).mo6325c("src");
                } while (!strM10951m.contains("base.js"));
                Pattern pattern = y05.f19316a;
                if (strM10951m.startsWith("//")) {
                    strM10951m = "https:".concat(strM10951m);
                } else if (strM10951m.startsWith("/")) {
                    strM10951m = "https://www.youtube.com".concat(strM10951m);
                }
                try {
                    new URL(strM10951m);
                    try {
                        str = AbstractC3062yw.f20067q.m4798l(strM10951m).f14300b;
                    } catch (Exception e3) {
                        throw new aa3("Could not get JavaScript base player's code", e3);
                    }
                } catch (MalformedURLException e4) {
                    throw new aa3("The extracted and built JavaScript URL is invalid", e4);
                }
            } catch (Exception e5) {
                throw new aa3("Could not fetch embedded watch page", e5);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Integer m11859b(String str) throws Exception {
        Integer num = f20201c;
        if (num != null) {
            return num;
        }
        aa3 aa3Var = f20205g;
        if (aa3Var != null) {
            throw aa3Var;
        }
        m11858a(str);
        try {
            f20201c = Integer.valueOf(a15.m92b(f20200b));
        } catch (aa3 e) {
            f20205g = e;
            throw e;
        } catch (NumberFormatException e2) {
            f20205g = new aa3("Could not convert signature timestamp to a number", e2);
        } catch (Exception e3) {
            f20205g = new aa3("Could not get signature timestamp", e3);
            throw e3;
        }
        return f20201c;
    }

    /* JADX INFO: renamed from: c */
    public static String m11860c(String str, String str2) throws Exception {
        String strM10951m;
        Pattern pattern = b15.f1253a;
        if (str2.contains("&n=") || str2.contains("?n=")) {
            try {
                strM10951m = w95.m10951m(str2, b15.f1253a);
            } catch (w93 unused) {
                strM10951m = null;
            }
        } else {
            strM10951m = null;
        }
        if (strM10951m == null) {
            return str2;
        }
        String str3 = (String) f20199a.get(strM10951m);
        if (str3 != null) {
            return str2.replace(strM10951m, str3);
        }
        m11858a(str);
        aa3 aa3Var = f20203e;
        if (aa3Var != null) {
            throw aa3Var;
        }
        if (f20202d == null) {
            try {
                f20202d = b15.m1308a(f20200b, b15.m1309b(f20200b));
            } catch (aa3 e) {
                f20203e = e;
                throw e;
            } catch (Exception e2) {
                f20203e = new aa3("Could not get throttling parameter deobfuscation JavaScript function", e2);
                throw e2;
            }
        }
        try {
            Object[] objArr = m80.f10407a;
            int i = mq4.f10741a;
            throw null;
        } catch (Exception e3) {
            throw new aa3("Could not run throttling parameter deobfuscation JavaScript function", e3);
        }
    }
}
