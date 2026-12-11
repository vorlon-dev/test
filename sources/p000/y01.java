package p000;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.auth.MultiFactoResolverHostApi;
import io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi;
import io.flutter.plugins.firebase.auth.MultiFactorTotpSecretHostApi;
import io.flutter.plugins.firebase.auth.MultiFactorUserHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y01 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19313a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicMessageChannel.Reply f19314b;

    public /* synthetic */ y01(BasicMessageChannel.Reply reply, int i) {
        this.f19313a = i;
        this.f19314b = reply;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f19313a;
        BasicMessageChannel.Reply reply = this.f19314b;
        Result result = (Result) obj;
        switch (i) {
            case 0:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 1:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 2:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0$0(reply, result);
            case 3:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 4:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0$0(reply, result);
            case 5:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0$0(reply, result);
            case 6:
                return MultiFactoResolverHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 7:
                return MultiFactorTotpHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 8:
                return MultiFactorTotpHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 9:
                return MultiFactorTotpHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 10:
                return MultiFactorTotpSecretHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 11:
                return MultiFactorTotpSecretHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 12:
                return MultiFactorUserHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 13:
                return MultiFactorUserHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 14:
                return MultiFactorUserHostApi.Companion.setUp$lambda$3$0$0(reply, result);
            case 15:
                return MultiFactorUserHostApi.Companion.setUp$lambda$4$0$0(reply, result);
            default:
                return MultiFactorUserHostApi.Companion.setUp$lambda$1$0$0(reply, result);
        }
    }
}
