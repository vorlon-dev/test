package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o53 {

    /* JADX INFO: renamed from: a */
    public static final o53 f11607a = new o53();

    /* JADX INFO: renamed from: b */
    public static final bb4 f11608b = tx3.m10191s(C2592a.f11609a);

    /* JADX INFO: renamed from: o53$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2592a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C2592a f11609a = new C2592a();

        public C2592a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            String strM7992m1;
            String strM7992m2;
            String strM7992m3;
            o53.f11607a.getClass();
            List listM8001v1 = o74.m8001v1("5.11.0", new String[]{"-"}, 2, 2);
            List listM8001v2 = o74.m8001v1((CharSequence) listM8001v1.get(0), new String[]{"."}, 0, 6);
            String str = (String) h10.m4364F0(0, listM8001v2);
            String str2 = "00";
            if (str == null || (strM7992m1 = o74.m7992m1(2, str)) == null) {
                strM7992m1 = "00";
            }
            String str3 = (String) h10.m4364F0(1, listM8001v2);
            if (str3 == null || (strM7992m2 = o74.m7992m1(2, str3)) == null) {
                strM7992m2 = "00";
            }
            String str4 = (String) h10.m4364F0(2, listM8001v2);
            if (str4 != null && (strM7992m3 = o74.m7992m1(2, str4)) != null) {
                str2 = strM7992m3;
            }
            String strM1375n = ba0.m1375n(strM7992m1, strM7992m2, str2);
            if (listM8001v1.size() <= 1) {
                return strM1375n;
            }
            return strM1375n + '-' + ((String) listM8001v1.get(1));
        }
    }

    private o53() {
    }

    /* JADX INFO: renamed from: a */
    public static String m7961a() {
        return (String) f11608b.getValue();
    }
}
