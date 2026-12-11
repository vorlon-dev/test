package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.cb1;
import p000.n91;
import p000.w52;
import p000.y01;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface MultiFactorTotpHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void generateSecret(String str, n91 n91Var);

    void getAssertionForEnrollment(String str, String str2, n91 n91Var);

    void getAssertionForSignIn(String str, String str2, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new cb1(29));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MultiFactorTotpHostApi multiFactorTotpHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, multiFactorTotpHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MultiFactorTotpHostApi multiFactorTotpHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            multiFactorTotpHostApi.generateSecret((String) obj2, new y01(reply, 8));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalTotpSecret) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MultiFactorTotpHostApi multiFactorTotpHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorTotpHostApi.getAssertionForEnrollment((String) obj2, (String) obj3, new y01(reply, 9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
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
        public static final void setUp$lambda$2$0(MultiFactorTotpHostApi multiFactorTotpHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorTotpHostApi.getAssertionForSignIn((String) obj2, (String) obj3, new y01(reply, 7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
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

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MultiFactorTotpHostApi multiFactorTotpHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.generateSecret".concat(strConcat), getCodec());
            if (multiFactorTotpHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: cn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        MultiFactorTotpHostApi multiFactorTotpHostApi2 = multiFactorTotpHostApi;
                        switch (i2) {
                            case 0:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$0$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$1$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$2$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.getAssertionForEnrollment".concat(strConcat), getCodec());
            if (multiFactorTotpHostApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: cn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        MultiFactorTotpHostApi multiFactorTotpHostApi2 = multiFactorTotpHostApi;
                        switch (i3) {
                            case 0:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$0$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$1$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$2$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.getAssertionForSignIn".concat(strConcat), getCodec());
            if (multiFactorTotpHostApi == null) {
                basicMessageChannel3.setMessageHandler(null);
            } else {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: cn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        MultiFactorTotpHostApi multiFactorTotpHostApi2 = multiFactorTotpHostApi;
                        switch (i4) {
                            case 0:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$0$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$1$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorTotpHostApi.Companion.setUp$lambda$2$0(multiFactorTotpHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, MultiFactorTotpHostApi multiFactorTotpHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, multiFactorTotpHostApi, null, 4, null);
        }
    }
}
