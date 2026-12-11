package io.flutter.plugins.urllauncher;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebViewOptions {
    public static final Companion Companion = new Companion(null);
    private final boolean enableDomStorage;
    private final boolean enableJavaScript;
    private final Map<String, String> headers;

    public WebViewOptions(boolean z, boolean z2, Map<String, String> map) {
        map.getClass();
        this.enableJavaScript = z;
        this.enableDomStorage = z2;
        this.headers = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebViewOptions copy$default(WebViewOptions webViewOptions, boolean z, boolean z2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = webViewOptions.enableJavaScript;
        }
        if ((i & 2) != 0) {
            z2 = webViewOptions.enableDomStorage;
        }
        if ((i & 4) != 0) {
            map = webViewOptions.headers;
        }
        return webViewOptions.copy(z, z2, map);
    }

    public final boolean component1() {
        return this.enableJavaScript;
    }

    public final boolean component2() {
        return this.enableDomStorage;
    }

    public final Map<String, String> component3() {
        return this.headers;
    }

    public final WebViewOptions copy(boolean z, boolean z2, Map<String, String> map) {
        map.getClass();
        return new WebViewOptions(z, z2, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(WebViewOptions.class)) {
            if (this == obj) {
                return true;
            }
            WebViewOptions webViewOptions = (WebViewOptions) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Boolean.valueOf(this.enableJavaScript), Boolean.valueOf(webViewOptions.enableJavaScript)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.enableDomStorage), Boolean.valueOf(webViewOptions.enableDomStorage)) && messagesPigeonUtils.deepEquals(this.headers, webViewOptions.headers)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getEnableDomStorage() {
        return this.enableDomStorage;
    }

    public final boolean getEnableJavaScript() {
        return this.enableJavaScript;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        int iHashCode = WebViewOptions.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((iHashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.enableJavaScript))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.enableDomStorage))) * 31) + messagesPigeonUtils.deepHash(this.headers);
    }

    public final List<Object> toList() {
        return i10.m4763p0(Boolean.valueOf(this.enableJavaScript), Boolean.valueOf(this.enableDomStorage), this.headers);
    }

    public String toString() {
        return "WebViewOptions(enableJavaScript=" + this.enableJavaScript + ", enableDomStorage=" + this.enableDomStorage + ", headers=" + this.headers + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final WebViewOptions fromList(List<? extends Object> list) {
            boolean zBooleanValue = ((Boolean) ba0.m1368g(0, list)).booleanValue();
            Object obj = list.get(1);
            obj.getClass();
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            obj2.getClass();
            return new WebViewOptions(zBooleanValue, zBooleanValue2, (Map) obj2);
        }

        private Companion() {
        }
    }
}
