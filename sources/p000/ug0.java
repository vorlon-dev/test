package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ug0 {

    /* JADX INFO: renamed from: b */
    public static final zc0 f16999b = new zc0();

    /* JADX INFO: renamed from: c */
    public static final String f17000c = m10391a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: d */
    public static final String f17001d = m10391a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: e */
    public static final ff0 f17002e = new ff0(1);

    /* JADX INFO: renamed from: a */
    public final ao3 f17003a;

    public ug0(ao3 ao3Var) {
        this.f17003a = ao3Var;
    }

    /* JADX INFO: renamed from: a */
    public static String m10391a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            C0522cg.m1952l("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
