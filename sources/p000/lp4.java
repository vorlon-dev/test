package p000;

import com.zen.music.zenmusic.innertube.YtBrowseBridge;
import io.ktor.client.plugins.UserAgentConfig;
import io.ktor.client.plugins.UserAgentKt;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import io.ktor.websocket.WebSocketExtensionHeader;
import io.ktor.websocket.WebSocketExtensionsConfig;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lp4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10123a;

    public /* synthetic */ lp4(int i) {
        this.f10123a = i;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f10123a) {
            case 0:
                return UserAgentKt.BrowserUserAgent$lambda$2((UserAgentConfig) obj);
            case 1:
                return WebSocketDeflateExtension.Config.manualConfig$lambda$0((List) obj);
            case 2:
                return Boolean.valueOf(WebSocketDeflateExtension.Config.compressCondition$lambda$1((Frame) obj));
            case 3:
                return WebSocketExtensionHeader.parseParameters$lambda$0((String) obj);
            case 4:
                return WebSocketExtensionsConfig.install$lambda$0(obj);
            case 5:
                tr3 tr3Var = (tr3) obj;
                tr3Var.getClass();
                return tr3Var.f16463a;
            case 6:
                return YtBrowseBridge.itemToMap$lambda$0((C2657pe) obj);
            default:
                return YtBrowseBridge.itemToMap$lambda$2((C2657pe) obj);
        }
    }
}
