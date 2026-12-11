package p000;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vy0 {
    /* JADX INFO: renamed from: a */
    public static final String m10787a(vy0 vy0Var, String str) {
        vy0Var.getClass();
        switch (str) {
            case "custom":
                return "*/*";
            case "any":
                return "*/*";
            case "dir":
                return "dir";
            case "audio":
                return "audio/*";
            case "image":
                return "image/*";
            case "media":
                return LinkHeader.Parameters.Media;
            case "video":
                return "video/*";
            default:
                return null;
        }
    }
}
