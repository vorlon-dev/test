package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ys1 {

    /* JADX INFO: renamed from: a */
    public static final ys1 f19985a = new ys1();

    /* JADX INFO: renamed from: b */
    public static final List f19986b = i10.m4763p0("android", "app", TtmlNode.COMBINE_ALL);

    private ys1() {
    }

    /* JADX INFO: renamed from: a */
    public static String m11739a(at1 at1Var, zl1 zl1Var) {
        at1Var.getClass();
        Map map = at1Var.f1081b;
        String strM10320a = ((u52) zl1Var).m10320a();
        for (String str : f19986b) {
            if (map.containsKey(str)) {
                Object obj = map.get(str);
                obj.getClass();
                Map map2 = (Map) obj;
                if (!map2.containsKey(strM10320a)) {
                    strM10320a = "default";
                }
                return (String) map2.get(strM10320a);
            }
        }
        return null;
    }
}
