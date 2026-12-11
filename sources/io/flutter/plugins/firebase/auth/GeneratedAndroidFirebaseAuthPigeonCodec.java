package io.flutter.plugins.firebase.auth;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class GeneratedAndroidFirebaseAuthPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (b == -127) {
            Long l = (Long) readValue(byteBuffer);
            if (l != null) {
                return ActionCodeInfoOperation.Companion.ofRaw((int) l.longValue());
            }
            return null;
        }
        if (b == -126) {
            Object value = readValue(byteBuffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return InternalMultiFactorSession.Companion.fromList(list);
            }
            return null;
        }
        if (b == -125) {
            Object value2 = readValue(byteBuffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return InternalPhoneMultiFactorAssertion.Companion.fromList(list2);
            }
            return null;
        }
        if (b == -124) {
            Object value3 = readValue(byteBuffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return InternalMultiFactorInfo.Companion.fromList(list3);
            }
            return null;
        }
        if (b == -123) {
            Object value4 = readValue(byteBuffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return AuthPigeonFirebaseApp.Companion.fromList(list4);
            }
            return null;
        }
        if (b == -122) {
            Object value5 = readValue(byteBuffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return InternalActionCodeInfoData.Companion.fromList(list5);
            }
            return null;
        }
        if (b == -121) {
            Object value6 = readValue(byteBuffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return InternalActionCodeInfo.Companion.fromList(list6);
            }
            return null;
        }
        if (b == -120) {
            Object value7 = readValue(byteBuffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return InternalAdditionalUserInfo.Companion.fromList(list7);
            }
            return null;
        }
        if (b == -119) {
            Object value8 = readValue(byteBuffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return InternalAuthCredential.Companion.fromList(list8);
            }
            return null;
        }
        if (b == -118) {
            Object value9 = readValue(byteBuffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return InternalUserInfo.Companion.fromList(list9);
            }
            return null;
        }
        if (b == -117) {
            Object value10 = readValue(byteBuffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return InternalUserDetails.Companion.fromList(list10);
            }
            return null;
        }
        if (b == -116) {
            Object value11 = readValue(byteBuffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return InternalUserCredential.Companion.fromList(list11);
            }
            return null;
        }
        if (b == -115) {
            Object value12 = readValue(byteBuffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return InternalAuthCredentialInput.Companion.fromList(list12);
            }
            return null;
        }
        if (b == -114) {
            Object value13 = readValue(byteBuffer);
            List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
            if (list13 != null) {
                return InternalActionCodeSettings.Companion.fromList(list13);
            }
            return null;
        }
        if (b == -113) {
            Object value14 = readValue(byteBuffer);
            List<? extends Object> list14 = value14 instanceof List ? (List) value14 : null;
            if (list14 != null) {
                return InternalFirebaseAuthSettings.Companion.fromList(list14);
            }
            return null;
        }
        if (b == -112) {
            Object value15 = readValue(byteBuffer);
            List<? extends Object> list15 = value15 instanceof List ? (List) value15 : null;
            if (list15 != null) {
                return InternalSignInProvider.Companion.fromList(list15);
            }
            return null;
        }
        if (b == -111) {
            Object value16 = readValue(byteBuffer);
            List<? extends Object> list16 = value16 instanceof List ? (List) value16 : null;
            if (list16 != null) {
                return InternalVerifyPhoneNumberRequest.Companion.fromList(list16);
            }
            return null;
        }
        if (b == -110) {
            Object value17 = readValue(byteBuffer);
            List<? extends Object> list17 = value17 instanceof List ? (List) value17 : null;
            if (list17 != null) {
                return InternalIdTokenResult.Companion.fromList(list17);
            }
            return null;
        }
        if (b == -109) {
            Object value18 = readValue(byteBuffer);
            List<? extends Object> list18 = value18 instanceof List ? (List) value18 : null;
            if (list18 != null) {
                return InternalUserProfile.Companion.fromList(list18);
            }
            return null;
        }
        if (b != -108) {
            return super.readValueOfType(b, byteBuffer);
        }
        Object value19 = readValue(byteBuffer);
        List<? extends Object> list19 = value19 instanceof List ? (List) value19 : null;
        if (list19 != null) {
            return InternalTotpSecret.Companion.fromList(list19);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        byteArrayOutputStream.getClass();
        if (obj instanceof ActionCodeInfoOperation) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(byteArrayOutputStream, Long.valueOf(((ActionCodeInfoOperation) obj).getRaw()));
            return;
        }
        if (obj instanceof InternalMultiFactorSession) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, ((InternalMultiFactorSession) obj).toList());
            return;
        }
        if (obj instanceof InternalPhoneMultiFactorAssertion) {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, ((InternalPhoneMultiFactorAssertion) obj).toList());
            return;
        }
        if (obj instanceof InternalMultiFactorInfo) {
            byteArrayOutputStream.write(132);
            writeValue(byteArrayOutputStream, ((InternalMultiFactorInfo) obj).toList());
            return;
        }
        if (obj instanceof AuthPigeonFirebaseApp) {
            byteArrayOutputStream.write(133);
            writeValue(byteArrayOutputStream, ((AuthPigeonFirebaseApp) obj).toList());
            return;
        }
        if (obj instanceof InternalActionCodeInfoData) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
            writeValue(byteArrayOutputStream, ((InternalActionCodeInfoData) obj).toList());
            return;
        }
        if (obj instanceof InternalActionCodeInfo) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_E_AC3);
            writeValue(byteArrayOutputStream, ((InternalActionCodeInfo) obj).toList());
            return;
        }
        if (obj instanceof InternalAdditionalUserInfo) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_HD);
            writeValue(byteArrayOutputStream, ((InternalAdditionalUserInfo) obj).toList());
            return;
        }
        if (obj instanceof InternalAuthCredential) {
            byteArrayOutputStream.write(137);
            writeValue(byteArrayOutputStream, ((InternalAuthCredential) obj).toList());
            return;
        }
        if (obj instanceof InternalUserInfo) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS);
            writeValue(byteArrayOutputStream, ((InternalUserInfo) obj).toList());
            return;
        }
        if (obj instanceof InternalUserDetails) {
            byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_UHD);
            writeValue(byteArrayOutputStream, ((InternalUserDetails) obj).toList());
            return;
        }
        if (obj instanceof InternalUserCredential) {
            byteArrayOutputStream.write(140);
            writeValue(byteArrayOutputStream, ((InternalUserCredential) obj).toList());
            return;
        }
        if (obj instanceof InternalAuthCredentialInput) {
            byteArrayOutputStream.write(141);
            writeValue(byteArrayOutputStream, ((InternalAuthCredentialInput) obj).toList());
            return;
        }
        if (obj instanceof InternalActionCodeSettings) {
            byteArrayOutputStream.write(142);
            writeValue(byteArrayOutputStream, ((InternalActionCodeSettings) obj).toList());
            return;
        }
        if (obj instanceof InternalFirebaseAuthSettings) {
            byteArrayOutputStream.write(143);
            writeValue(byteArrayOutputStream, ((InternalFirebaseAuthSettings) obj).toList());
            return;
        }
        if (obj instanceof InternalSignInProvider) {
            byteArrayOutputStream.write(144);
            writeValue(byteArrayOutputStream, ((InternalSignInProvider) obj).toList());
            return;
        }
        if (obj instanceof InternalVerifyPhoneNumberRequest) {
            byteArrayOutputStream.write(145);
            writeValue(byteArrayOutputStream, ((InternalVerifyPhoneNumberRequest) obj).toList());
            return;
        }
        if (obj instanceof InternalIdTokenResult) {
            byteArrayOutputStream.write(146);
            writeValue(byteArrayOutputStream, ((InternalIdTokenResult) obj).toList());
        } else if (obj instanceof InternalUserProfile) {
            byteArrayOutputStream.write(147);
            writeValue(byteArrayOutputStream, ((InternalUserProfile) obj).toList());
        } else if (!(obj instanceof InternalTotpSecret)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(148);
            writeValue(byteArrayOutputStream, ((InternalTotpSecret) obj).toList());
        }
    }
}
