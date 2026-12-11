package okhttp3.internal.publicsuffix;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.platform.ContextAwarePlatform;
import okhttp3.internal.platform.Platform;
import p000.gu0;
import p000.h44;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AssetPublicSuffixList extends BasePublicSuffixList {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: e */
    public final String f12658e = "PublicSuffixDatabase.list";

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    /* JADX INFO: renamed from: b */
    public final h44 mo8511b() throws IOException {
        AssetManager assets;
        Platform.Companion.getClass();
        Object obj = Platform.f12639a;
        ContextAwarePlatform contextAwarePlatform = obj != null ? (ContextAwarePlatform) obj : null;
        Context contextMo8487a = contextAwarePlatform != null ? contextAwarePlatform.mo8487a() : null;
        if (contextMo8487a == null || (assets = contextMo8487a.getAssets()) == null) {
            gu0.m4318i("Platform applicationContext not initialized");
            return null;
        }
        InputStream inputStreamOpen = assets.open(this.f12658e);
        inputStreamOpen.getClass();
        return ym4.m11674G(inputStreamOpen);
    }
}
