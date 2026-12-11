package p000;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as4 {
    /* JADX INFO: renamed from: a */
    public static String[] m1214a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* JADX INFO: renamed from: b */
    public static z70 m1215b(View view, z70 z70Var) {
        ContentInfo contentInfoMo10592b = z70Var.f20372a.mo10592b();
        Objects.requireNonNull(contentInfoMo10592b);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoMo10592b);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoMo10592b ? z70Var : new z70(new v70(contentInfoPerformReceiveContent));
    }
}
