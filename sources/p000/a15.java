package p000;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a15 {

    /* JADX INFO: renamed from: a */
    public static final Pattern[] f27a = {Pattern.compile("\\b(?:[a-zA-Z0-9_$]+)&&\\((?:[a-zA-Z0-9_$]+)=([a-zA-Z0-9_$]{2,})\\((\\d+,)decodeURIComponent\\((?:[a-zA-Z0-9_$]+)\\)\\)"), Pattern.compile("\\b(?:[a-zA-Z0-9_$]+)&&\\((?:[a-zA-Z0-9_$]+)=([a-zA-Z0-9_$]{2,})\\(decodeURIComponent\\((?:[a-zA-Z0-9_$]+)\\)\\)"), Pattern.compile("\\bm=([a-zA-Z0-9$]{2,})\\(decodeURIComponent\\(h\\.s\\)\\)"), Pattern.compile("\\bc&&\\(c=([a-zA-Z0-9$]{2,})\\(decodeURIComponent\\(c\\)\\)"), Pattern.compile("(?:\\b|[^a-zA-Z0-9$])([a-zA-Z0-9$]{2,})\\s*=\\s*function\\(\\s*a\\s*\\)\\s*\\{\\s*a\\s*=\\s*a\\.split\\(\\s*\"\"\\s*\\)"), Pattern.compile("([\\w$]+)\\s*=\\s*function\\((\\w+)\\)\\{\\s*\\2=\\s*\\2\\.split\\(\"\"\\)\\s*;")};

    static {
        Pattern.compile("(var [A-z]=['\"].*['\"].split\\(\"[;{]\"\\))");
        Pattern.compile("[;,]([A-Za-z0-9_$]{2,})\\[..");
    }

    /* JADX INFO: renamed from: a */
    public static void m91a(String str) {
        try {
            try {
                Matcher matcherM10952n = w95.m10952n(f27a, str);
                String strGroup = matcherM10952n.group(1);
                if (matcherM10952n.groupCount() > 1) {
                    matcherM10952n.group(2);
                }
                try {
                    String str2 = strGroup + "=function";
                    str2.concat(vx5.m10769h(str, str2));
                } catch (Exception unused) {
                    w95.m10951m(str, Pattern.compile("(" + Pattern.quote(strGroup) + "=function\\([a-zA-Z0-9_]+\\)\\{.+?\\})"));
                }
                Object[] objArr = m80.f10407a;
                int i = mq4.f10741a;
                throw null;
            } catch (w93 e) {
                throw new aa3("Could not find deobfuscation function with any of the known patterns", e);
            }
        } catch (Exception e2) {
            throw new aa3("Could not parse deobfuscation function", e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m92b(String str) throws aa3 {
        try {
            return w95.m10951m(str, Pattern.compile("signatureTimestamp[=:](\\d+)"));
        } catch (aa3 e) {
            throw new aa3("Could not extract signature timestamp from JavaScript code", e);
        }
    }
}
