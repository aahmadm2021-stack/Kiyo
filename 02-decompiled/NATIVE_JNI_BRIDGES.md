# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.kiyo.mobile

- **عدد ملفات `.so`**: 29
- **استدعاءات `System.loadLibrary`**: 5
- **دوال `native` المصرح بها في JADX**: 23

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28749 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libartemis.so` | ELF64 | Yes | FULL | Yes | Yes | 130 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libconscrypt_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 2078 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libfusionstorage.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9211 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libkiyoandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 62 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libmp3lame.so` | ELF64 | Yes | FULL | Yes | Yes | 237 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 9 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libquicclient-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 5155 KB |
| `lib/arm64-v8a/librealm-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 8327 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 305 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libartemis.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (10)**: `JNI_OnLoad`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_dig`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_initialize_1native`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmpIpv6_pingIcmpIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmp_pingIcmp`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTcp_tcpPing`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTelnet_telnet`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouterIpv6_tracerouteIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouter_traceroute`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisUdp_udpPing`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libconscrypt_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libfusionstorage.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (13)**: `JNI_OnLoad`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_disposeNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_getDownloadURLNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_initNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyCheckState`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyFailureNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_pickUpCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setListenerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimerProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimestampProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_triggerTimerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updateCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updatePolicyNative`

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (44)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetMessageDelayStaticsInfo`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libkiyoandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libmp3lame.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_czt_mp3recorder_util_LameUtil_init`, `Java_com_czt_mp3recorder_util_LameUtil_encode`, `Java_com_czt_mp3recorder_util_LameUtil_flush`, `Java_com_czt_mp3recorder_util_LameUtil_close`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libquicclient-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_netease_nimlib_quic_QuicClient_nativeClose`, `Java_com_netease_nimlib_quic_QuicClient_nativeConnect`, `Java_com_netease_nimlib_quic_QuicClient_nativeCreate`, `Java_com_netease_nimlib_quic_QuicClient_nativeDestroy`, `Java_com_netease_nimlib_quic_QuicClient_nativeGetQuicStats`, `Java_com_netease_nimlib_quic_QuicClient_nativeSend`

### `lib/arm64-v8a/librealm-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_realm_RealmQuery_nativeSerializeQuery`, `Java_io_realm_internal_CheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_CheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_CheckedRow_nativeGetColumnType`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnType`, `Java_io_realm_internal_CheckedRow_nativeGetLong`, `Java_io_realm_internal_UncheckedRow_nativeGetLong`, `Java_io_realm_internal_CheckedRow_nativeGetBoolean`, `Java_io_realm_internal_UncheckedRow_nativeGetBoolean`, `Java_io_realm_internal_CheckedRow_nativeGetFloat`, `Java_io_realm_internal_UncheckedRow_nativeGetFloat`, `Java_io_realm_internal_CheckedRow_nativeGetDouble`, `Java_io_realm_internal_UncheckedRow_nativeGetDouble`, `Java_io_realm_internal_CheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_UncheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_CheckedRow_nativeGetString`, `Java_io_realm_internal_UncheckedRow_nativeGetString`, `Java_io_realm_internal_CheckedRow_nativeGetByteArray`, `Java_io_realm_internal_UncheckedRow_nativeGetByteArray`, `Java_io_realm_internal_CheckedRow_nativeGetLink`, `Java_io_realm_internal_UncheckedRow_nativeGetLink`, `Java_io_realm_internal_CheckedRow_nativeIsNullLink`, `Java_io_realm_internal_UncheckedRow_nativeIsNullLink`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.czt.mp3recorder.util.LameUtil calls System.loadLibrary("mp3lame")`
- `com.juxiao.jni.JniUtils calls System.loadLibrary("kiyoandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`
- `com.turingfd.sdk.pri_mini.c3 calls System.loadLibrary("turingpri_mini")`

## 4. الدوال الأصلية (`native`)
- `com.czt.mp3recorder.util.LameUtil -> native void close()`
- `com.czt.mp3recorder.util.LameUtil -> native int encode(short[] sArr, short[] sArr2, int i, byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native int flush(byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native void init(int i, int i6, int i7, int i8, int i9)`
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j90_D97A2DB9093760EF()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k90_D97A2DB9093760EF(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l90_D97A2DB9093760EF(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`
