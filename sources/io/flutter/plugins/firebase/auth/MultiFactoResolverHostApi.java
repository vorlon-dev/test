package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.cb1;
import p000.eh1;
import p000.n91;
import p000.w52;
import p000.y01;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface MultiFactoResolverHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void resolveSignIn(String str, InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion, String str2, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new cb1(28));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MultiFactoResolverHostApi multiFactoResolverHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, multiFactoResolverHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MultiFactoResolverHostApi multiFactoResolverHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            multiFactoResolverHostApi.resolveSignIn((String) obj2, (InternalPhoneMultiFactorAssertion) list.get(1), (String) list.get(2), new y01(reply, 6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, MultiFactoResolverHostApi multiFactoResolverHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactoResolverHostApi.resolveSignIn".concat(str.length() > 0 ? ".".concat(str) : ""), getCodec());
            if (multiFactoResolverHostApi != null) {
                basicMessageChannel.setMessageHandler(new eh1(multiFactoResolverHostApi, 7));
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, MultiFactoResolverHostApi multiFactoResolverHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, multiFactoResolverHostApi, null, 4, null);
        }
    }
}
