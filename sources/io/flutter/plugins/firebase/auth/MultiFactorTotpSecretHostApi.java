package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.auth.MultiFactorTotpSecretHostApi;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.dn2;
import p000.n91;
import p000.w52;
import p000.y01;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface MultiFactorTotpSecretHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void generateQrCodeUrl(String str, String str2, String str3, n91 n91Var);

    void openInOtpApp(String str, String str2, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new dn2(0));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, multiFactorTotpSecretHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            multiFactorTotpSecretHostApi.generateQrCodeUrl((String) obj2, (String) list.get(1), (String) list.get(2), new y01(reply, 11));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorTotpSecretHostApi.openInOtpApp((String) obj2, (String) obj3, new y01(reply, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpSecretHostApi.generateQrCodeUrl".concat(strConcat), getCodec());
            if (multiFactorTotpSecretHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: en2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi2 = multiFactorTotpSecretHostApi;
                        switch (i2) {
                            case 0:
                                MultiFactorTotpSecretHostApi.Companion.setUp$lambda$0$0(multiFactorTotpSecretHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorTotpSecretHostApi.Companion.setUp$lambda$1$0(multiFactorTotpSecretHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpSecretHostApi.openInOtpApp".concat(strConcat), getCodec());
            if (multiFactorTotpSecretHostApi == null) {
                basicMessageChannel2.setMessageHandler(null);
            } else {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: en2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi2 = multiFactorTotpSecretHostApi;
                        switch (i3) {
                            case 0:
                                MultiFactorTotpSecretHostApi.Companion.setUp$lambda$0$0(multiFactorTotpSecretHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorTotpSecretHostApi.Companion.setUp$lambda$1$0(multiFactorTotpSecretHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, MultiFactorTotpSecretHostApi multiFactorTotpSecretHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, multiFactorTotpSecretHostApi, null, 4, null);
        }
    }
}
