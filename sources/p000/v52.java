package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v52 {
    public static final C2905b Companion = new C2905b(null);

    /* JADX INFO: renamed from: b */
    public static final Set f17472b = i15.m4789u("HK", "MO", "TW");

    /* JADX INFO: renamed from: a */
    public final l91 f17473a;

    /* JADX INFO: renamed from: v52$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C2904a extends oa1 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C2904a f17474a = new C2904a();

        public C2904a() {
            super(0, Locale.class, "getDefault", "getDefault()Ljava/util/Locale;", 0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return Locale.getDefault();
        }
    }

    public /* synthetic */ v52(l91 l91Var, int i, si0 si0Var) {
        this((i & 1) != 0 ? C2904a.f17474a : l91Var);
    }

    /* JADX INFO: renamed from: a */
    public final String m10582a() {
        Locale locale = (Locale) this.f17473a.invoke();
        String language = locale.getLanguage();
        if (language != null) {
            int iHashCode = language.hashCode();
            if (iHashCode != 3365) {
                if (iHashCode != 3374) {
                    if (iHashCode != 3391) {
                        if (iHashCode == 3886 && language.equals("zh")) {
                            String script = locale.getScript();
                            if (nz1.m7903b(script, "Hans")) {
                                return "zh-Hans";
                            }
                            return (nz1.m7903b(script, "Hant") || f17472b.contains(locale.getCountry())) ? "zh-Hant" : "zh-Hans";
                        }
                    } else if (language.equals("ji")) {
                        return "yi";
                    }
                } else if (language.equals("iw")) {
                    return "he";
                }
            } else if (language.equals("in")) {
                return TtmlNode.ATTR_ID;
            }
        }
        language.getClass();
        return language;
    }

    /* JADX INFO: renamed from: v52$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2905b {
        public /* synthetic */ C2905b(si0 si0Var) {
            this();
        }

        private C2905b() {
        }
    }

    public v52(l91 l91Var) {
        l91Var.getClass();
        this.f17473a = l91Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v52() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
