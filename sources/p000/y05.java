package p000;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y05 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f19316a = Pattern.compile("player\\\\/([a-z0-9]{8})\\\\/");

    /* JADX INFO: renamed from: b */
    public static final Pattern f19317b = Pattern.compile("\"jsUrl\":\"(/s/player/[A-Za-z0-9]+/player_ias\\.vflset/[A-Za-z_-]+/base\\.js)\"");

    /* JADX INFO: renamed from: a */
    public static String m11454a() throws aa3 {
        try {
            try {
                return "https://www.youtube.com/s/player/" + w95.m10951m(AbstractC3062yw.f20067q.m4798l("https://www.youtube.com/iframe_api").f14300b, f19316a) + "/player_ias.vflset/en_GB/base.js";
            } catch (w93 e) {
                throw new aa3("IFrame resource didn't provide JavaScript base player's hash", e);
            }
        } catch (Exception e2) {
            throw new aa3("Could not fetch IFrame resource", e2);
        }
    }
}
