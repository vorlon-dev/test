package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.auth.MultiFactorUserHostApi;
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
public interface MultiFactorUserHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void enrollPhone(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalPhoneMultiFactorAssertion internalPhoneMultiFactorAssertion, String str, n91 n91Var);

    void enrollTotp(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var);

    void getEnrolledFactors(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void getSession(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void unenroll(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new dn2(1));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MultiFactorUserHostApi multiFactorUserHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, multiFactorUserHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MultiFactorUserHostApi multiFactorUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorUserHostApi.enrollPhone((AuthPigeonFirebaseApp) obj2, (InternalPhoneMultiFactorAssertion) obj3, (String) list.get(2), new y01(reply, 12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MultiFactorUserHostApi multiFactorUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorUserHostApi.enrollTotp((AuthPigeonFirebaseApp) obj2, (String) obj3, (String) list.get(2), new y01(reply, 16));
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(MultiFactorUserHostApi multiFactorUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            multiFactorUserHostApi.getSession((AuthPigeonFirebaseApp) obj2, new y01(reply, 13));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalMultiFactorSession) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(MultiFactorUserHostApi multiFactorUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            multiFactorUserHostApi.unenroll((AuthPigeonFirebaseApp) obj2, (String) obj3, new y01(reply, 14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(MultiFactorUserHostApi multiFactorUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            multiFactorUserHostApi.getEnrolledFactors((AuthPigeonFirebaseApp) obj2, new y01(reply, 15));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((List) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MultiFactorUserHostApi multiFactorUserHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.enrollPhone".concat(strConcat), getCodec());
            if (multiFactorUserHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: fn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        MultiFactorUserHostApi multiFactorUserHostApi2 = multiFactorUserHostApi;
                        switch (i2) {
                            case 0:
                                MultiFactorUserHostApi.Companion.setUp$lambda$0$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorUserHostApi.Companion.setUp$lambda$1$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 2:
                                MultiFactorUserHostApi.Companion.setUp$lambda$2$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 3:
                                MultiFactorUserHostApi.Companion.setUp$lambda$3$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorUserHostApi.Companion.setUp$lambda$4$0(multiFactorUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.enrollTotp".concat(strConcat), getCodec());
            if (multiFactorUserHostApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: fn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        MultiFactorUserHostApi multiFactorUserHostApi2 = multiFactorUserHostApi;
                        switch (i3) {
                            case 0:
                                MultiFactorUserHostApi.Companion.setUp$lambda$0$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorUserHostApi.Companion.setUp$lambda$1$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 2:
                                MultiFactorUserHostApi.Companion.setUp$lambda$2$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 3:
                                MultiFactorUserHostApi.Companion.setUp$lambda$3$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorUserHostApi.Companion.setUp$lambda$4$0(multiFactorUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.getSession".concat(strConcat), getCodec());
            if (multiFactorUserHostApi != null) {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: fn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        MultiFactorUserHostApi multiFactorUserHostApi2 = multiFactorUserHostApi;
                        switch (i4) {
                            case 0:
                                MultiFactorUserHostApi.Companion.setUp$lambda$0$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorUserHostApi.Companion.setUp$lambda$1$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 2:
                                MultiFactorUserHostApi.Companion.setUp$lambda$2$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 3:
                                MultiFactorUserHostApi.Companion.setUp$lambda$3$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorUserHostApi.Companion.setUp$lambda$4$0(multiFactorUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.unenroll".concat(strConcat), getCodec());
            if (multiFactorUserHostApi != null) {
                final int i4 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: fn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        MultiFactorUserHostApi multiFactorUserHostApi2 = multiFactorUserHostApi;
                        switch (i5) {
                            case 0:
                                MultiFactorUserHostApi.Companion.setUp$lambda$0$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorUserHostApi.Companion.setUp$lambda$1$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 2:
                                MultiFactorUserHostApi.Companion.setUp$lambda$2$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 3:
                                MultiFactorUserHostApi.Companion.setUp$lambda$3$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorUserHostApi.Companion.setUp$lambda$4$0(multiFactorUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.getEnrolledFactors".concat(strConcat), getCodec());
            if (multiFactorUserHostApi == null) {
                basicMessageChannel5.setMessageHandler(null);
            } else {
                final int i5 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: fn2
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        MultiFactorUserHostApi multiFactorUserHostApi2 = multiFactorUserHostApi;
                        switch (i6) {
                            case 0:
                                MultiFactorUserHostApi.Companion.setUp$lambda$0$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 1:
                                MultiFactorUserHostApi.Companion.setUp$lambda$1$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 2:
                                MultiFactorUserHostApi.Companion.setUp$lambda$2$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            case 3:
                                MultiFactorUserHostApi.Companion.setUp$lambda$3$0(multiFactorUserHostApi2, obj, reply);
                                break;
                            default:
                                MultiFactorUserHostApi.Companion.setUp$lambda$4$0(multiFactorUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, MultiFactorUserHostApi multiFactorUserHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, multiFactorUserHostApi, null, 4, null);
        }
    }
}
