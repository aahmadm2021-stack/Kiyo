# خريطة أنظمة الغرف، الـ VIP، القنابل، متجر الإطارات والدخوليات، الهدايا، وSVGA — com.kiyo.mobile

> يمنع هذا التقرير الخلط بين **الغرف الصوتية (Audio/Voice Rooms)** و**غرف البث المرئي (Video Live Rooms)**، ويحدد آلية عمل كل ميزة (VIP، القنابل/صناديق الحظ، **متجر الإطارات والدخوليات**، والهدايا) ومكان ملفات `.svga` ودور كل منها في الشاشات.

- **كلاسات الغرف الصوتية (`Audio/Voice`)**: 27 | **كلاسات البث المرئي (`Video Live`)**: 46
- **كلاسات الـ `VIP / Noble`**: 45 | **موارد VIP المكتشفة**: 60
- **كلاسات القنابل / صناديق الحظ (`Bomb / LuckyBox / RedPacket`)**: 40
- **كلاسات متجر الإطارات والدخوليات (`Mall / DressUp / Frames / Mounts`)**: 58 | **موارد الإطارات والدخوليات**: 63
- **كلاسات الهدايا**: 216 | **ملفات ومراجع `.svga` / `.pag` / الرسوميات**: 150

---

## 1. الفصل الصارم بين أنواع الغرف وآلية عمل كل نوع (Audio vs. Video Rooms)

| وجه المقارنة | أ) الغرف الصوتية (Audio / Voice Room) | ب) غرف الفيديو المباشر (Video Live Room) |
| --- | --- | --- |
| **مكوّن الوسائط (RTC)** | بث صوتي فقط (`enableLocalVideo(false)` / Voice Seats) + مؤثرات BGM وموجات الصوت | كاميرا كاملة (`SurfaceView` / `TextureView` + `setupLocalVideo` + فلاتر تجميل) |
| **آلية التفاعل** | شبكة مقاعد مايك (1 مضيف + مقاعد ضيوف) مع طلب مايك، قفل/فتح المقعد، كتم المايك | بث المضيف الفردي (`Master`) أو فيديو متعدد/PK (`Slave`/`Multi`) + تذاكر بث مدفوعة |
| **أدوار المستخدمين** | صاحب الغرفة (`Master`) -> الضيف على المايك (`OnMic`) -> المشرف (`RoomManager`) -> المستمع -> المحظور | المذيع (`Master`) -> الضيف المشارك (`Slave`) -> المشرف (`RoomManager`) -> المشاهد -> المحظور |
| **الشاشات التابعة حصراً** | `AudioRoomBlackListActivity`, `AudioRoomBlackAdapter`, `MultiMicroApplyAdapter`, `MultiMicroApplyMasterDialog`, `MultiMicroApplySettingsDialog` | `VideoRoomMasterFinishedActivity`, `PaidLiveDetailAdapter`, `PaidLiveListDetailAdapter`, `PaidLivePrepareAdapter`, `VideoRoomClosedAdapter` |

### أ) كلاسات وملفات Layout الغرف الصوتية (Audio / Voice Room Only)
| الكلاس | الدور داخل الغرفة الصوتية | الإشارات البرمجية |
| --- | --- | --- |
| `AudioRoomBlackListActivity` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `AudioRoomBlackAdapter` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `MultiMicroApplyAdapter` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyMasterDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `MultiMicroApplySettingsDialog` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroInviteListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `AudioRoomDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, micPosition |
| `VideoMultiMicroView` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch, micPosition |
| `AudioRoomSlideLayout` | Room Component / Overlay | NameMatch |
| `AudioRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `AudioRoomOnlineItemBinding` | Room Component / Overlay | NameMatch |
| `FragmentAudioRoomDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `ItemCustomChatRoomBgBinding` | Room Component / Overlay | NameMatch |
| `ItemNormalChatRoomBgBinding` | Room Component / Overlay | NameMatch |
| `LayoutDialogMultiMicroApplyBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutDialogMultiMicroSettingsBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutMultiMicroApplyListItemBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | Room Component / Overlay | NameMatch |
| `ChatRoomMessage` | Room Component / Overlay | NameMatch |
| `IMChatRoomMember` | Room Component / Overlay | NameMatch |
| `IAudioRoomModeCoreClient` | Room Component / Overlay | NameMatch |
| `GameRoomMusicPlayer` | Room Component / Overlay | NameMatch |
| `AgoraRtcEngine` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |
| `IBaseRtcEngine` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |
| `RtcEngineManager` | Room Moderator / Banned Control (المشرف / الحظر) | adjustAudioMixingVolume, startAudioMixing |
| `PlayerCoreImpl` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |

- **ملفات XML الخاصة بالغرف الصوتية/المايكات (40)**: `res/layout/audio_room_online_item.xml`, `res/layout/dialog_audio_micro_apply_list.xml`, `res/layout/dialog_layout_micro_model_switch.xml`, `res/layout/dialog_layout_room_model.xml`, `res/layout/dialog_lian_micro_apply.xml`, `res/layout/dialog_lian_micro_close.xml`, `res/layout/dialog_lian_micro_wait.xml`, `res/layout/dialog_micro_apply_list.xml`, `res/layout/dialog_record_voice.xml`, `res/layout/fragment_audio_room_detail.xml`, `res/layout/fragment_live_preview.xml`, `res/layout/item_micro_apply_connecting.xml`, `res/layout/item_micro_apply_normal.xml`, `res/layout/item_room_model_seat.xml`, `res/layout/layout_dialog_invite_up_micro_waiting.xml`, `res/layout/layout_dialog_multi_micro_apply.xml`, `res/layout/layout_dialog_multi_micro_settings.xml`, `res/layout/layout_empty_micro_apply_list.xml`, `res/layout/layout_mic_apply_tips.xml`, `res/layout/layout_micro_user_info.xml`, `res/layout/layout_multi_micro_apply_list_item.xml`, `res/layout/layout_video_micro_guest.xml`, `res/layout/layout_widget_audio_micro_bitrhday_1.xml`, `res/layout/layout_widget_audio_micro_bitrhday_2.xml`, `res/layout/layout_widget_audio_micro_bitrhday_3.xml`, `res/layout/layout_widget_audio_micro_date.xml`, `res/layout/layout_widget_audio_micro_kalaoke_2.xml`, `res/layout/layout_widget_audio_micro_karaoke_1.xml`, `res/layout/layout_widget_audio_micro_karaoke_3.xml`, `res/layout/layout_widget_audio_micro_motion.xml`, `res/layout/layout_widget_audio_micro_normal.xml`, `res/layout/layout_widget_audio_micro_normal15.xml`, `res/layout/layout_widget_audio_micro_normal30.xml`, `res/layout/layout_widget_audio_micro_pair.xml`, `res/layout/layout_widget_audio_room_movie_controll_view.xml`, `res/layout/layout_widget_multi_audio_micro.xml`, `res/layout/layout_widget_pk_micro_item.xml`, `res/layout/layout_widget_room_game_micro.xml`, `res/layout/layout_widget_voice_seek_view.xml`, `res/layout/list_item_attention_ordinary_seat.xml`

### ب) كلاسات وملفات Layout غرف البث المرئي (Video Live Room Only)
| الكلاس | الدور داخل غرفة الفيديو | الإشارات البرمجية |
| --- | --- | --- |
| `VideoRoomMasterFinishedActivity` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `PaidLiveDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareAdapter` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomClosedAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineUserAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomMasterExitDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `PaidLiveDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `LivePreviewFragment` | Room Component / Overlay | switchCamera, startPreview |
| `VideoRoomDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `VideoRoomMasterDetailFragment` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomMasterMultiDetailFragment` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomSlaveDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `VideoRoomSlaveMultiDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `LiveRoomFaceUnityDialog` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineDialog` | Room Component / Overlay | NameMatch |
| `VideoRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `ActivityVideoRoomMasterFinishedBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogLayoutPaidLiveDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogLayoutPaidLiveListDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogLayoutPaidLivePrepareBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogLiveRoomFaceunityBinding` | Room Component / Overlay | NameMatch |
| `DialogPaidLiveDetailListItemBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogPaidLiveListDetailListItemBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogPaidLivePrepareListItemBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogVideoRoomMasterExitBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `FragmentLivePreviewBinding` | Room Component / Overlay | SurfaceView, surfaceView |
| `FragmentVideoMasterMultiRoomDetailBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `FragmentVideoSlaveMultiRoomDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `ItemHomeLiveRoomBinding` | Room Component / Overlay | NameMatch |
| `ItemHomeLiveRoomHotBinding` | Room Component / Overlay | NameMatch |
| `LayoutDialogVideoRoomOnlineBinding` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineItemBinding` | Room Component / Overlay | NameMatch |
| `VideoRoomMessage` | Room Component / Overlay | NameMatch |
| `VideoRoomTagInfo` | Room Component / Overlay | NameMatch |
| `LiveRoomFinishInfo` | Room Component / Overlay | NameMatch |
| `VideoRoomAuthStatusInfo` | Room Component / Overlay | NameMatch |
| `FaceBeautySource` | Room Component / Overlay | SurfaceView, TextureView, faceunity, setupLocalVideo |

- **ملفات XML الخاصة بغرف الفيديو والبث المدفوع (40)**: `res/layout/activity_login_main.xml`, `res/layout/activity_video_room_master_finished.xml`, `res/layout/dialog_layout_paid_live_detail.xml`, `res/layout/dialog_layout_paid_live_list_detail.xml`, `res/layout/dialog_layout_paid_live_prepare.xml`, `res/layout/dialog_layout_pk_invite_wait.xml`, `res/layout/dialog_layout_pk_invited_info.xml`, `res/layout/dialog_layout_pk_invited_reject.xml`, `res/layout/dialog_layout_pk_item_banner.xml`, `res/layout/dialog_layout_pk_item_info.xml`, `res/layout/dialog_layout_pk_prepared_start.xml`, `res/layout/dialog_layout_pk_prepared_start_friend.xml`, `res/layout/dialog_layout_pk_prepared_start_search.xml`, `res/layout/dialog_layout_room_master_background.xml`, `res/layout/dialog_live_room_faceunity.xml`, `res/layout/dialog_paid_live_detail_list_item.xml`, `res/layout/dialog_paid_live_list_detail_list_item.xml`, `res/layout/dialog_paid_live_prepare_list_item.xml`, `res/layout/dialog_video_room_master_exit.xml`, `res/layout/fragment_live_preview.xml`, `res/layout/fragment_video_master_multi_room_detail.xml`, `res/layout/fragment_video_master_room_detail.xml`, `res/layout/fragment_video_slave_multi_room_detail.xml`, `res/layout/fragment_video_slave_room_detail.xml`, `res/layout/item_home_live_room.xml`, `res/layout/item_home_live_room_hot.xml`, `res/layout/layout_dialog_pk_matching.xml`, `res/layout/layout_dialog_pk_prepare_connect.xml`, `res/layout/layout_dialog_pk_prepare_rule.xml`, `res/layout/layout_dialog_video_room_online.xml`, `res/layout/layout_room_video_master_bottom_view.xml`, `res/layout/layout_room_video_multi_master_bottom_view.xml`, `res/layout/layout_room_video_slave_bottom_view.xml`, `res/layout/layout_widget_pk_connect.xml`, `res/layout/layout_widget_pk_micro_item.xml`, `res/layout/layout_widget_pk_page_detail.xml`, `res/layout/layout_widget_pk_timer.xml`, `res/layout/layout_widget_video_pk_progress.xml`, `res/layout/nim_capture_video_activity.xml`, `res/layout/nim_watch_video_activity.xml`

### ج) الطبقات المشتركة داخل الغرفة (Chat / Overlays / Controls)
| الكلاس | الوظيفة |
| --- | --- |
| `IRoomSearchView` | Room Component / Overlay |
| `RoomFrameActivity` | Room Component / Overlay |
| `CustomRoomBackgroundActivity` | Room Component / Overlay |
| `RoomChoosePhotoActivity` | Room Component / Overlay |
| `RoomFinishedActivity` | Room Component / Overlay |
| `RoomInviteActivity` | Room Component / Overlay |
| `RoomManagerListActivity` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomPersonalChatDialog` | Room Component / Overlay |
| `RoomPlayTipActivity` | Room Component / Overlay |
| `RoomSelectBackgroundActivity` | Room Component / Overlay |
| `RoomSettingsActivity` | Room Component / Overlay |
| `RoomSettingsByAudienceActivity` | Co-Host / Audience / Viewer (المساعد / المشاهد) |
| `RoomTopicActivity` | Room Component / Overlay |
| `RoomLuckyBagRecordActivity` | Room Component / Overlay |
| `RoomSelectBackgroundDialog` | Room Component / Overlay |
| `UploadCustomRoomBackgroundDialog` | Room Component / Overlay |
| `LiveCheckWarnDialog` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomExceptionUserDialog` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomContributeListDialog` | Room Component / Overlay |
| `RoomCommonTipDialog` | Room Component / Overlay |
| `RoomGameExitDialog` | Room Component / Overlay |
| `RoomGameFuncDialog` | Room Component / Overlay |
| `RoomGameLevelDialog` | Room Component / Overlay |
| `SendFeeRoomGiftDialog` | Room Component / Overlay |
| `BaseRoomDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) |
| `RoomLevelContributerRankFragment` | Room Component / Overlay |
| `RoomLevelInfoFragment` | Room Component / Overlay |
| `RoomLevelManagerFragment` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomLevelRewardFragment` | Room Component / Overlay |
| `RoomLevelTaskFragment` | Room Component / Overlay |

---

## 2. نظام الـ VIP والنبلاء (الأدوار، الامتيازات، والموارد)
- **دور المشتري/المُهدي (`Buyer/Sender`)**: شاشات الشراء والتجديد وإهداء الـ VIP لصديق.
- **دور حامل الـ VIP (`VIP Holder`)**: شارة المستوى (`vipGrade`/`nobleLevel`)، مركبة دخول `SVGA` عند دخول الغرفة، إطار صورة (`Avatar Frame`)، فقاعة دردشة، وضع التخفي/مكافحة الطرد (`stealth`/`antiKick`) حسب الكود.
- **دور الزائر غير المشترك (`Non-VIP`)**: يرى شارات وامتيازات الـ VIP للآخرين وتظهر له أزرار الترقية/الاشتراك.

| كلاس الـ VIP | الدور / المسؤولية | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `VipMicroWaveView` | VIP Model / Controller | VipMicroWaveView |
| `UserInfoActivity` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoModifyActivity` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoHeadView` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `FansListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `FriendsListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `PrivateChatListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VisitorsListFragment` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VipAdDialog` | VIP Model / Controller | VipAdDialog |
| `ItemMineMainVipBinding` | VIP Model / Controller | ItemMineMainVipBinding |
| `LayoutDialogVipBinding` | VIP Model / Controller | LayoutDialogVipBinding |
| `ListItemOnlineUserVipEmptyBinding` | VIP Model / Controller | ListItemOnlineUserVipEmptyBinding |
| `ListItemOnlineUserVipTitleBinding` | VIP Model / Controller | ListItemOnlineUserVipTitleBinding |
| `ListItemVipOrdinarySeatsEmptyBinding` | VIP Model / Controller | ListItemVipOrdinarySeatsEmptyBinding |
| `ListItemVipOrdinarySeatsTitleBinding` | VIP Model / Controller | ListItemVipOrdinarySeatsTitleBinding |
| `ListItemVipPremiumSeatsEmptyBinding` | VIP Model / Controller | ListItemVipPremiumSeatsEmptyBinding |
| `ListItemVipPremiumSeatsTitleBinding` | VIP Model / Controller | ListItemVipPremiumSeatsTitleBinding |
| `RankingItemInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `HomeRoom` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `RankItemInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomRankInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `MicroApplyInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomClosedInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomLevelInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `LuckyBagInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `LuckyBagRecordInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `PkReadyInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionVipInfo` | VIP Tiers & Privileges Showcase | AttentionVipInfo |
| `BaseVipListInfo` | VIP Tiers & Privileges Showcase | BaseVipListInfo |
| `FanNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `FanVipInfo` | VIP Tiers & Privileges Showcase | FanVipInfo |
| `FriendNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `FriendVipInfo` | VIP Tiers & Privileges Showcase | FriendVipInfo |
| `SupporterInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipDetailInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VisitorsInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `WatchHistoryInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipGradeInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `ShareMemberInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `IVipClient` | VIP Model / Controller | IVipClient |
| `IVipCore` | VIP Model / Controller | IVipCore |
| `VipCoreImpl` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VipResUtil` | VIP Model / Controller | VipResUtil |

- **ملفات Layout الـ VIP (8)**: `res/layout/item_mine_main_vip.xml`, `res/layout/layout_dialog_vip.xml`, `res/layout/list_item_online_user_vip_empty.xml`, `res/layout/list_item_online_user_vip_title.xml`, `res/layout/list_item_vip_ordinary_seats_empty.xml`, `res/layout/list_item_vip_ordinary_seats_title.xml`, `res/layout/list_item_vip_premium_seats_empty.xml`, `res/layout/list_item_vip_premium_seats_title.xml`
- **موارد وصور VIP في `res/` و`assets/` (60)**: `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip5.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip6.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip7.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip8.webp`, `res/drawable/bitmap_become_vip_btn.xml`, `res/drawable/bitmap_become_vip_next_icon.xml`, `res/drawable/bitmap_ic_online_become_vip_end.xml`, `res/drawable/bitmap_online_vip_member1.xml`, `res/drawable/bitmap_online_vip_member2.xml`, `res/drawable/bitmap_online_vip_member3.xml`, `res/drawable/bitmap_online_vip_member4.xml`, `res/drawable/bitmap_online_vip_member5.xml`, `res/drawable/bitmap_online_vip_member6.xml`, `res/drawable/bitmap_online_vip_member7.xml`, `res/drawable/bitmap_online_vip_member8.xml`, `res/drawable/ic_user_info_noble_frame_bg_vip1.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip2.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip3.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip4.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip5.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip6.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip7.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip8.webp`, `res/mipmap-xxhdpi-v4/bg_become_vip_btn.webp`, `res/mipmap-xxhdpi-v4/bg_chat_vip1.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip2.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip3.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip4.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip5.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip6.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip7.9.png`, `res/mipmap-xxhdpi-v4/bg_chat_vip8.9.png`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip4.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip5.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip6.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip7.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip8.webp`, `res/mipmap-xxhdpi-v4/bg_user_info_vip1.png`, `res/mipmap-xxhdpi-v4/bg_user_info_vip2.png`, `res/mipmap-xxhdpi-v4/bg_user_info_vip3.png`
- **واجهات VIP API / URLs**: `https://beta.kiyo.wooyavip.com/`, `https://kiyo.res.wooyavip.com/`, `wss://kiyo.im.wooyavip.com/`, `https://kiyo.game.wooyavip.com`
- **نصوص VIP المستخرجة**: `become_vip`: "Become VIP" | `bg_user_info_dress_up_vip5`: "bg_user_info_dress_up_vip5" | `bg_user_info_dress_up_vip6`: "bg_user_info_dress_up_vip6" | `bg_user_info_dress_up_vip7`: "bg_user_info_dress_up_vip7" | `bg_user_info_dress_up_vip8`: "bg_user_info_dress_up_vip8" | `bg_user_info_vip1`: "bg_user_info_vip1" | `bg_user_info_vip2`: "bg_user_info_vip2" | `bg_user_info_vip3`: "bg_user_info_vip3" | `bg_user_info_vip4`: "bg_user_info_vip4" | `bg_user_info_vip5`: "bg_user_info_vip5" | `bg_user_info_vip6`: "bg_user_info_vip6" | `bg_user_info_vip7`: "bg_user_info_vip7" | `bg_user_info_vip8`: "bg_user_info_vip8" | `distinguish_guest_hint`: "You don't have VIP\n VIP is a symbol of the noble status in this room" | `gift_item_title_vip`: "VIP" | `gift_title_become_vip`: "Become to VIP to give exclusive gifts." | `go_vip`: "Confirm" | `ic_xz_vip1`: "ic_xz_vip1" | `ic_xz_vip2`: "ic_xz_vip2" | `ic_xz_vip3`: "ic_xz_vip3" | `ic_xz_vip4`: "ic_xz_vip4" | `ic_xz_vip5`: "ic_xz_vip5" | `ic_xz_vip6`: "ic_xz_vip6" | `ic_xz_vip7`: "ic_xz_vip7" | `ic_xz_vip8`: "ic_xz_vip8"

---

## 3. نظام القنابل وصناديق الحظ والظرف الأحمر (Bombs / LuckyBox / RedPacket — آلية العمل)
> **تسلسل العمل القياسي في الكود**:
> 1. **الإطلاق/الشحن (`Launch`)**: تفعيل القنبلة/الصندوق عبر إنفاق عملات/هدايا بالغرفة أو شحن عداد التقدم.
> 2. **العد التنازلي والبث (`Countdown & Broadcast`)**: إرسال إشعار Socket/IM لجميع من في الغرفة مع مؤقت عد تنازلي عائم فوق الغرفة.
> 3. **الالتقاط (`Claim / Grab`)**: عند انتهاء العد التنازلي يضغط الحضور لالتقاط المكافأة وفق شروط الأهلية (متابعة/تواجد بالغرفة).
> 4. **التشغيل البصري (`Visuals`)**: تشغيل أنيميشن `.svga` للانفجار/الفتح وعرض قائمة الفائزين.

| كلاس القنبلة / الصندوق | المرحلة في دورة العمل | الإشارات والحقول المكتشفة |
| --- | --- | --- |
| `RedPacketModel` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RedPacketModel |
| `RoomLuckyBagRecordActivity` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordActivity |
| `RoomBannerAdapter` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `RoomLuckyBagRecordAdapter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordAdapter |
| `AudioRoomDetailFragment` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | countdown, luckyBag |
| `BaseRoomDetailFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | redpacket, LuckyBox |
| `RoomLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagFragment |
| `WorldLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | WorldLuckyBagFragment |
| `LuckyBagBannerView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagBannerView |
| `LuckyBagFloatView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagFloatView |
| `LuckyBagTypeView` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagTypeView |
| `RoomBannerViewPager` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `RoomBannerDialog` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `LuckyBagReceiveDetailDialog` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagReceiveDetailDialog |
| `LuckyBagReceiveDialog` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagReceiveDialog |
| `RoomLuckyBagDialog` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagDialog |
| `BaseRoomDetailPresenter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | redpacket, LuckyBox |
| `PrivateChatListAdapter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | redpacket, LuckyBox |
| `RecentListFragment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `BaseWebViewActivity` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `CommonWebViewActivity` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ActivityLuckyBagRecordListItemBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | ActivityLuckyBagRecordListItemBinding |
| `ActivityLuckyBagRecordListItemHeaderBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | ActivityLuckyBagRecordListItemHeaderBinding |
| `DialogAudioBirthdayBoxGiftBinding` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | DialogAudioBirthdayBoxGiftBinding |
| `DialogLayoutRoomLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLayoutRoomLuckyBagBinding |
| `DialogLuckyBagReceiveBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLuckyBagReceiveBinding |
| `DialogLuckyBagReceiveDetailBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLuckyBagReceiveDetailBinding |
| `FragmentRoomLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | FragmentRoomLuckyBagBinding |
| `FragmentWorldLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | FragmentWorldLuckyBagBinding |
| `LayoutWidgetLuckyBagBannerBinding` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LayoutWidgetLuckyBagBannerBinding |
| `LayoutWidgetLuckyBagFloatBinding` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LayoutWidgetLuckyBagFloatBinding |
| `LayoutWidgetLuckyBagTypeBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LayoutWidgetLuckyBagTypeBinding |
| `RedPacketAttachment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ActionDialogInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RedPacketInfoV2` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ShareRedBagInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `WebViewInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RoomLuckyBoxAddGold` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBoxAddGold |
| `LuckyBagInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagInfo |
| `LuckyBagRecordInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagRecordInfo |

- **ملفات Layout القنابل والصناديق (10)**: `res/layout/activity_lucky_bag_record_list_item.xml`, `res/layout/activity_lucky_bag_record_list_item_header.xml`, `res/layout/dialog_layout_room_lucky_bag.xml`, `res/layout/dialog_lucky_bag_receive.xml`, `res/layout/dialog_lucky_bag_receive_detail.xml`, `res/layout/fragment_room_lucky_bag.xml`, `res/layout/fragment_world_lucky_bag.xml`, `res/layout/layout_widget_lucky_bag_banner.xml`, `res/layout/layout_widget_lucky_bag_float.xml`, `res/layout/layout_widget_lucky_bag_type.xml`
- **أصول القنابل في `res/` و`assets/` (28)**: `assets/images/blue_gift_bomb2_1x.png`, `assets/images/gift_bomb_1x.png`, `assets/images/green_gift_bomb2_1x.png`, `assets/images/orange_gift_bomb2_1x.png`, `assets/images/pink_gift_bomb2_1x.png`, `assets/images/purple_gift_bomb2_1x.png`, `assets/images/red_gift_bomb2_1x.png`, `assets/images/yellow_gift_bomb2_1x.png`, `assets/luckyPound/level_1_boom.svga`, `res/color/selector_lucky_bag_type.xml`, `res/drawable/bitmap_ic_room_lucky_bag_receive_next.xml`, `res/drawable/selector_lucky_bag_type_checkable.xml`, `res/drawable/shape_lucky_bag_indicator_22.xml`, `res/drawable/shape_lucky_bag_type_checked.xml`, `res/drawable/shape_lucky_bag_type_normal.xml`, `res/mipmap-ar-xxhdpi-v4/ic_lucky_bag_title_bg.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_big.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_close.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_content_bg.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_full_banner_bg.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_record_item_header_bg.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_rule.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_send.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_small.webp`, `res/mipmap-xxhdpi-v4/ic_lucky_bag_title_bg.webp`, `res/mipmap-xxhdpi-v4/ic_room_lucky_bag_receive_bg.webp`, `res/mipmap-xxhdpi-v4/ic_room_lucky_bag_receive_close.webp`, `res/mipmap-xxhdpi-v4/ic_room_lucky_bag_receive_next.webp`
- **واجهات API / URLs للقنابل**: _None_
- **نصوص القنابل المستخرجة**: `added_to_treasure_chest`: "add %d coins into" | `create_lucky_bag_tips`: "Start Room Lucky Bag" | `find_title_discoveries_type_lucky_bag`: "Lucky Bags" | `find_title_discoveries_type_lucky_pound`: "Bomb" | `grab_lucky_bag_tips_fail`: "Better luck next time" | `grab_lucky_bag_tips_success`: "Congratulations you get the Lucky Bag!" | `lucky_bag_detail`: "Lucky Bag" | `lucky_bag_record_received`: "Received %d pieces" | `lucky_bag_room_record_total`: "Total %1d Pieces，Amount %2d Coins" | `lucky_bag_rules`: "Lucky Bag rules" | `lucky_bag_word_record_total`: "Amount %d Coins" | `lucky_bags`: "Lucky Bags" | `receive_lucky_bag_count`: "x%d Pieces" | `red_packet_display`: "Full server broadcast（Quantity &gt; 10000）" | `red_packet_limit`: "Only users on mic can claim（Quantity &gt; 1000）" | `red_packet_rule`: "Red packet rule" | `red_packet_withdraw`: "Bonus withdrawal" | `room_lucky_bag_banner`: "%1s Send a Super Lucky Bag: %2s" | `room_lucky_bags`: "Room Lucky Bags" | `room_lucky_pound_banner_tips`: "%s room detonated gift bomb"

---

## 4. نظام الهدايا وملفات `.svga` والرسوميات المتحركة (المكان والدور الدقيق)

### أ) كلاسات الهدايا ولوحة الإرسال
| كلاس الهدية | الدور والمكان | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `MsgViewHolderGift` | Gift Logic / Controller | giftName |
| `PlantBeanPresenter` | Gift DTO / Pricing & Media Model | PlantBeanPresenter |
| `PlantBeanRuleListPresenter` | Gift DTO / Pricing & Media Model | PlantBeanRuleListPresenter |
| `PlantRankListPresenter` | Gift Logic / Controller | PlantRankListPresenter |
| `PlantRewardListPresenter` | Gift Logic / Controller | PlantRewardListPresenter |
| `FindSquarePresenter` | Gift Logic / Controller | FindSquarePresenter |
| `ISendGiftView` | Gift Logic / Controller | ISendGiftView |
| `SendGiftPresenter` | Gift Logic / Controller | SendGiftPresenter |
| `HomePresenter` | Gift Logic / Controller | HomePresenter |
| `MainPresenter` | Gift Logic / Controller | MainPresenter |
| `SearchRoomPresenter` | Gift Logic / Controller | SearchRoomPresenter |
| `InitPresenter` | Gift Logic / Controller | InitPresenter |
| `BaseCertMvpPresenter` | Gift Logic / Controller | BaseCertMvpPresenter |
| `LoginPresenter` | Gift Logic / Controller | LoginPresenter |
| `MainMessagePresenter` | Gift Logic / Controller | MainMessagePresenter |
| `PrivateChatListPresenter` | Gift Logic / Controller | PrivateChatListPresenter |
| `RankListPresenter` | Gift Logic / Controller | RankListPresenter |
| `RankingListPresenter` | Gift Logic / Controller | RankingListPresenter |
| `RedPackagePresenter` | Gift Logic / Controller | RedPackagePresenter |
| `DressUpPresenter` | Gift Logic / Controller | DressUpPresenter |
| `RoomModelBirthdayGiftAdapter` | Gift DTO / Pricing & Media Model | RoomModelBirthdayGiftAdapter |
| `RoomGameLevelDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `SendFeeRoomGiftDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SendFeeRoomGiftDialog |
| `ComingMsgView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `GiftEffectsPlayView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftEffectsPlayView |
| `GiftLazyView` | Gift Logic / Controller | GiftLazyView |
| `GiftTrackView` | Gift Logic / Controller | GiftTrackView |
| `ComboGiftView` | Gift Logic / Controller | ComboGiftView |
| `GiftEffectsView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | SVGAImageView, sVGAImageView, playGiftVoice, svgaImageview |
| `GiftThresholdView` | Gift Logic / Controller | SVGAImageView |
| `LuckyGiftBarView` | Gift Logic / Controller | LuckyGiftBarView |
| `LuckyGiftFullTipView` | Gift Logic / Controller | SVGAImageView, sVGAImageView, giftName |
| `LuckyGiftView` | Gift Logic / Controller | LuckyGiftView |
| `AudioMicView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `PkPageDetailView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `RoomMissionUpdateView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `PersonalChatFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `UserInfoDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `RoomModeBirthdayGiftDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | RoomModeBirthdayGiftDialog |
| `PlantBeansDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `SendGiftActivity` | Gift Logic / Controller | SendGiftActivity |
| `GiftAvatarAdapter` | Gift Logic / Controller | GiftAvatarAdapter |
| `GiftType` | Gift Logic / Controller | GiftType |
| `GiftRvPagerFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | GiftType, giftType, giftName |
| `GiftPagerSelector` | Gift Logic / Controller | GiftType |
| `GiftTabAdapter` | Gift Logic / Controller | GiftTabAdapter |
| `GiftTabView` | Gift Logic / Controller | GiftTabView |
| `GiftTickWalletFloatView` | Gift Logic / Controller | GiftTickWalletFloatView |
| `RoomModel` | Gift DTO / Pricing & Media Model | giftId, comboCount |
| `RoomApplyMicroPresenter` | Gift Logic / Controller | RoomApplyMicroPresenter |

- **ملفات Layout الهدايا (30)**: `res/layout/activity_dress_up_mall_backpack.xml`, `res/layout/activity_gift_broadcast_list.xml`, `res/layout/activity_gift_broadcast_record_list.xml`, `res/layout/activity_gift_good_list_item.xml`, `res/layout/activity_gift_wall_state_edit_list_item.xml`, `res/layout/activity_gift_wall_state_eidt.xml`, `res/layout/activity_send_gift.xml`, `res/layout/dialog_audio_birthday_box_gift.xml`, `res/layout/dialog_bottom_gift_rv.xml`, `res/layout/dialog_gift_number.xml`, `res/layout/dialog_layout_send_fee_room_gift.xml`, `res/layout/fragment_gift_broadcast_list.xml`, `res/layout/fragment_room_gift_list.xml`, `res/layout/item_combo_gift_layout.xml`, `res/layout/item_gift_broadcast_banner_type.xml`, `res/layout/item_gift_broadcast_type.xml`, `res/layout/item_letter_gift_s1.xml`, `res/layout/item_letter_gift_s2.xml`, `res/layout/item_letter_gift_s3.xml`, `res/layout/item_lucky_gift_bar_layout.xml`, `res/layout/item_mine_main_gift.xml`, `res/layout/item_room_birthday_gift.xml`, `res/layout/item_user_info_gift_wall_content.xml`, `res/layout/item_user_info_gift_wall_divider.xml`, `res/layout/layout_gift_msg.xml`, `res/layout/layout_lucky_gift_view.xml`, `res/layout/layout_msg_view_holder_gift.xml`, `res/layout/layout_widget_gift_badge.xml`, `res/layout/layout_widget_gift_effects.xml`, `res/layout/layout_widget_gift_effects_play_view.xml`
- **واجهات Gift / SVGA APIs**: `https://res.kiyolive.com/gift/`

### ب) الفهرس الدقيق لملفات ومراجع `.svga` و`.pag` وLottie (150)
| المسار أو المرجع | المصدر | الحجم | الدور الوظيفي | المكان داخل التطبيق |
| --- | --- | ---: | --- | --- |
| `assets/giftCount/10.svga` | APK assets/ | 100.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/1314.svga` | APK assets/ | 979.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/188.svga` | APK assets/ | 199.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/520.svga` | APK assets/ | 269.0 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/66.svga` | APK assets/ | 27.1 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/99.svga` | APK assets/ | 76.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/loading/loading_audio_pk_matching.svga` | APK assets/ | 0.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/loading/loading_circle.svga` | APK assets/ | 152.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/loading/loading_kiyo.svga` | APK assets/ | 778.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/loading/loading_kiyo_text.svga` | APK assets/ | 389.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/local_resource.json` | APK assets/ | 24.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyGift/lucky_gift_tips_1.svga` | APK assets/ | 388.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_2.svga` | APK assets/ | 398.9 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_3.svga` | APK assets/ | 383.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_4.svga` | APK assets/ | 415.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/level_1_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_boom.svga` | APK assets/ | 343.4 KB | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `assets/luckyPound/level_2_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_45.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_60.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_70.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_80.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_90.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_25.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_35.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_45.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_60.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_70.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_80.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_90.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_100.json` | APK assets/ | 14.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_100.json` | APK assets/ | 14.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_45.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_60.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_70.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_80.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_90.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/mine/bg_mine.svga` | APK assets/ | 130.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/minimizeState/audio.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/onlineState/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomGift/ic_room_gift.svga` | APK assets/ | 17.6 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/roomGift/ic_room_gift_tick.svga` | APK assets/ | 491.0 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/roomMode/room_pair_success.svga` | APK assets/ | 3435.8 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomPk/audio_pk_touzi.svga` | APK assets/ | 544.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/ic_pk_result_wait.svga` | APK assets/ | 2.4 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_countdown.svga` | APK assets/ | 4.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_start.svga` | APK assets/ | 385.5 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPlant/plantbean.svga` | APK assets/ | 162.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomPlant/plantbeanreward.svga` | APK assets/ | 20.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/slaveLoading/slave_enter_room_loading.svga` | APK assets/ | 318.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/supplierconfig.json` | APK assets/ | 0.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/test/test_voice_wave.svga` | APK assets/ | 175.0 KB | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `assets/test/test_voice_wave1.svga` | APK assets/ | 435.8 KB | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `com.tongdaxing.xchat_core.manager.svg.Svga` | Code Ref (`KiyoLiveApplication`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svga` | Code Ref (`KiyoLiveApplication`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.manager.svg.SVGA` | Code Ref (`InitModel`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svgaplayer.SVGA` | Code Ref (`RoomHourRankListAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.ext.SVGA` | Code Ref (`RoomHourRankListAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `R.id.svga` | Code Ref (`RoomHourRankListAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `SVGAParserManager.SVGA` | Code Ref (`RoomHourRankListAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `minimizeState/audio.svga` | Code Ref (`RoomMovieAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.g.svga` | Code Ref (`ComingMsgView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetComingMsgBindingInflate.svga` | Code Ref (`ComingMsgView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `slaveLoading/slave_enter_room_loading.svga` | Code Ref (`EnterTransitionView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.i.svga` | Code Ref (`GiftEffectsView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/level_1_boom.svga` | Code Ref (`GiftEffectsView`) | - | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `giftCount/10.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/66.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/99.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/188.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/520.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/1314.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyGift/lucky_gift_tips_1.svga` | Code Ref (`LuckyGiftFullTipView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyGift/lucky_gift_tips_2.svga` | Code Ref (`LuckyGiftFullTipView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyGift/lucky_gift_tips_3.svga` | Code Ref (`LuckyGiftFullTipView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyGift/lucky_gift_tips_4.svga` | Code Ref (`LuckyGiftFullTipView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `listItemGuestMicroBinding.svga` | Code Ref (`AudioMicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `audioMicView.i.svga` | Code Ref (`AudioMicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPk/pk_approach_countdown.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPk/pk_approach_start.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `fragmentPrivateChatBinding3.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentPrivateChatBinding.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `onlineState/microredwave.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentPrivateChatBinding6.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentPrivateChatBinding2.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPlant/plantbean.svga` | Code Ref (`PlantBeansDialog`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.shencoder.pagergridlayoutmanager.Pag` | Code Ref (`DynamicFaceDialog`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.a.svga` | Code Ref (`GiftPagerSelector`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `this.c.svga` | Code Ref (`DynamicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.bean.SVGA` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding3.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.kiyo.mobile.room.avroom.widget.micro.Svga` | Code Ref (`DressUpMallActivity`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `layoutWidgetAnimationPlayerViewBindingInflate.svga` | Code Ref (`AnimationPlayerView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.b.svga` | Code Ref (`MinimizeView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetThemeItemBindingInflate.svga` | Code Ref (`ThemeView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.svga` | Code Ref (`ActivityMainSplashBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.kiyo.mobile.room.gift.widget.Pag` | Code Ref (`DialogBottomFaceBinding`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `R.layout.pag` | Code Ref (`PagerNavigatorLayoutBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.pag` | Code Ref (`AccountInfo`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |

---

## 5. متجر الإطارات والدخوليات والزينة (Frames, Entrances/Mounts & Dress-Up Mall)
> **أدوار المتجر والمقتنيات**:
> - **المشتري / المُهدي (`Buyer / Gifter`)**: يتصفح أقسام المتجر (**إطارات الصورة**، **الدخوليات والمركبات**، **فقاعات الدردشة**، **موجات المايك**)، يعاين الـ `SVGA` أو الإطار قبل الدفع، يحدد المدة (7/15/30 يوم)، ثم يشتري لنفسه (`buyDress`/`buyProp`) أو يهدي لصديق (`giveProp`/`giveFriend`).
> - **المالك / المرتدي (`Owner / Wearer`)**: يدير مقتنياته من الحقيبة/الخزانة (`MyBag` / `Wardrobe`)، يقوم بالارتداء (`wear`/`equip`) أو الخلع (`takeOff`/`unwear`) وتجديد العناصر قبل انتهاء `expireTime`.
> - **الحضور بالغرفة والزائر (`Room Audience / Visitor`)**: يشاهد **الإطار** حول صورة المستخدم في مقاعد المايك والـ Chat والملف الشخصي، وعند دخول المالك للغرفة يُعرض تأثير **الدخولية (`Entrance Mount SVGA`)** تلقائياً للجميع عبر حدث الدخول.
>
> **آلية العمل في 4 خطوات**:
> 1. **العرض والمعاينة (`Preview`)**: تحميل تبويبات المتجر وتجربة أنيميشن الدخولية/الإطار محلياً قبل الشراء.
> 2. **الشراء/الإهداء (`Purchase/Gift`)**: خصم العملات وإضافة العنصر إلى حقيبة المستلم بتاريخ صلاحية (`expireTime`).
> 3. **التجهيز (`Equip/Wear`)**: تعيين `isUsing=1` وتحديث حقول المستخدم (`headwearUrl`, `mountUrl`, `bubbleUrl`).
> 4. **العرض المتزامن (`Room & Profile Sync`)**: بث المعرفات عند دخول الغرفة لتشغيل `.svga` الدخولية ورسم الإطار على الصورة الرمزية.

| كلاس المتجر / الزينة | المرحلة / الدور | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `DressUpPresenter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `RoomHourRankListAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize |
| `RoomLevelInfoFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `AudioMicNormalLayout` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `AudioMicroView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl |
| `TurntableCreateDialog` | متجر الزينة والمظهر (Cosmetic Store / Model) | EntranceFeeAdapter, entranceFeeAdapterF6 |
| `DressUpMallActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear, voiceWave |
| `DressUpMallBackpackActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `DressUpMallItemAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DressUpMallItemAdapter |
| `DressUpPreviewEnterDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `DressUpPreviewRoomChatDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `DressUpPreviewUserInfoDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `DressUpMallItemFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `UserInfoActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | HeadWearDetailDialog, Entrances, carUrl, headwear, Equip |
| `DressUpWallAdapter` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DressUpWallAdapter |
| `HeadWearDetailDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, HeadWearDetailDialog, headWearDetailDialog, headwearCustomize, headwearCustomize2 |
| `UserInfoDressUpListFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `RecordVoiceBarView` | متجر الزينة والمظهر (Cosmetic Store / Model) | voiceWave |
| `VoiceWaveView` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | VoiceWaveView |
| `WearPreviewView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearCustomize |
| `ActivityDressUpMallBackpackBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ActivityDressUpMallBackpackBinding |
| `ActivityDressUpMallBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | voiceWave |
| `DialogDressUpPreviewEnterBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogDressUpPreviewEnterBinding |
| `DialogDressUpPreviewRoomChatBgBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogDressUpPreviewRoomChatBgBinding |
| `DialogHeadwearDetailBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DialogHeadwearDetailBinding |
| `DialogShopUseRulesBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogShopUseRulesBinding |
| `DialogTurntableOutBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, avatarFrame |
| `DialogTurntableWinBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, avatarFrame |
| `DressUpMagicIndicatorItemBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DressUpMagicIndicatorItemBinding |
| `FragmentDressUpMallBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | FragmentDressUpMallBinding |
| `FragmentDressUpMallListItemBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | FragmentDressUpMallListItemBinding |
| `FragmentLayoutRankListDecorationBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | FragmentLayoutRankListDecorationBinding |
| `FragmentLayoutRoomLevelInfoBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `FragmentLayoutRoomLevelInfoNewBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `ItemUserInfoDressupWallContentBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ItemUserInfoDressupWallContentBinding |
| `LayoutAvatarHeadwearBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | LayoutAvatarHeadwearBinding |
| `LayoutWidgetUserInfoSupporterBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `ViewRecordVoiceBarBinding` | متجر الزينة والمظهر (Cosmetic Store / Model) | voiceWave |
| `IMChatRoomMember` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear_customize, headwear_name, headwear_url, headwear_vgg_url |
| `RankingItemInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearVggUrl, headwear_url |
| `ComboGiftVoInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `GiftReceiveInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearName, headwearUrl, headwearVggUrl |
| `GameFullBannerAttachment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearUrl, headwearVggUrl |
| `GiftAttachment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearName, headwearUrl |
| `LuckyGiftAttachment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearUrl, headwearVggUrl |
| `RoomTurntableAttachment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl, headwearCustomize, Equip |
| `RankItemInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearUrl, headwearVggUrl |
| `RoomRankInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearUrl, headwearVggUrl |
| `BubbleInfo` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | BubbleInfo |
| `GameNotifyBannerBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearCustomize, headwearUrl, headwearVggUrl |

- **ملفات Layout المتجر والإطارات والدخوليات (12)**: `res/layout/activity_dress_up_mall.xml`, `res/layout/activity_dress_up_mall_backpack.xml`, `res/layout/dialog_dress_up_preview_enter.xml`, `res/layout/dialog_dress_up_preview_room_chat_bg.xml`, `res/layout/dialog_headwear_detail.xml`, `res/layout/dialog_shop_use_rules.xml`, `res/layout/dress_up_magic_indicator_item.xml`, `res/layout/fragment_dress_up_mall.xml`, `res/layout/fragment_dress_up_mall_list_item.xml`, `res/layout/fragment_layout_rank_list_decoration.xml`, `res/layout/item_user_info_dressup_wall_content.xml`, `res/layout/layout_avatar_headwear.xml`
- **موارد الإطارات (`Frames / Headwear` — 21)**: `res/drawable/ic_user_info_noble_frame_bg_vip1.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip2.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip3.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip4.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip5.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip6.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip7.webp`, `res/drawable/ic_user_info_noble_frame_bg_vip8.webp`, `res/drawable/tooltip_frame_dark.xml`, `res/drawable/tooltip_frame_light.xml`, `res/mipmap-xxhdpi-v4/ic_audio_pk_invite_headwear.png`, `res/mipmap-xxhdpi-v4/ic_game_turntable_avatar_frame.png`, `res/mipmap-xxhdpi-v4/ic_headwear_birthday.webp`, `res/mipmap-xxhdpi-v4/ic_rank_contribute_headwear_second.webp`, `res/mipmap-xxhdpi-v4/ic_rank_contribute_headwear_thrid.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_create_headwear1.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_create_headwear2.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_create_headwear3.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_panel_headwear_first.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_panel_headwear_second.webp`, `res/mipmap-xxhdpi-v4/icon_audio_pk_panel_headwear_third.webp`
- **موارد الدخوليات والمركبات (`Entrances / Mounts / Cars` — 2)**: `res/mipmap-xxhdpi-v4/car_time.png`, `res/mipmap-xxhdpi-v4/ic_car_try_out.webp`
- **موارد الفقاعات والزينة (`Bubbles / Waves / Decor` — 40)**: `assets/test/test_voice_wave.svga`, `assets/test/test_voice_wave1.svga`, `res/drawable-hdpi-v4/nim_loading_small_white.png`, `res/drawable-xhdpi-v4/ic_dress_select_bg.webp`, `res/drawable-xhdpi-v4/icon_music_pause_small.webp`, `res/drawable-xhdpi-v4/nim_g_ic_failed_small.png`, `res/drawable-xxhdpi-v4/ic_user_info_couple_decoration.webp`, `res/drawable-xxhdpi-v4/ic_user_info_couple_decoration_heart.webp`, `res/drawable-xxhdpi-v4/ic_user_info_couple_decoration_line.webp`, `res/drawable-xxhdpi-v4/pretty_id_small_level_1.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_10.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_11.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_12.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_2.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_3.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_4.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_5.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_6.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_7.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_8.9.png`, `res/drawable-xxhdpi-v4/pretty_id_small_level_9.9.png`, `res/drawable/nim_progress_small_white.xml`, `res/mipmap-ar-xxhdpi-v4/ic_pk_result_lose_small.webp`, `res/mipmap-ar-xxhdpi-v4/ic_pk_result_win_small.webp`, `res/mipmap-xxhdpi-v4/bg_dress_up_bottom.webp`, `res/mipmap-xxhdpi-v4/bg_dress_up_btn_buy.webp`, `res/mipmap-xxhdpi-v4/bg_dress_up_btn_give.webp`, `res/mipmap-xxhdpi-v4/bg_dress_up_item_bg.webp`, `res/mipmap-xxhdpi-v4/bg_dress_up_item_strike_normal.png`, `res/mipmap-xxhdpi-v4/bg_dress_up_item_strike_selected.webp`
- **واجهات Store / DressUp APIs**: `https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=`
- **نصوص المتجر المستخرجة**: `ask_camera`: "Please give the app album permission so that it can be used normally." | `bg_dress_up_mall_top`: "bg_dress_up_mall_top" | `bg_dress_up_my_top`: "bg_dress_up_my_top" | `bg_user_info_dress_up_vip5`: "bg_user_info_dress_up_vip5" | `bg_user_info_dress_up_vip6`: "bg_user_info_dress_up_vip6" | `bg_user_info_dress_up_vip7`: "bg_user_info_dress_up_vip7" | `bg_user_info_dress_up_vip8`: "bg_user_info_dress_up_vip8" | `bill_dress_record`: "Mall payout" | `blocked_small_gifts_effects`: "Special effects for small gifts in this room have been blocked" | `car`: "Ride" | `car_level_title`: "Level %s" | `charge_tips`: "Please select the amount of recharge" | `choice_withdraw_amount`: "Please select the withdrawal amount" | `com_accountkit_email_loading_title`: "Verifying your email address …" | `com_accountkit_email_login_title`: "Enter your email address" | `com_accountkit_email_verify_title`: "Open the email and confirm your email address" | `come_msg_tip_car`: "Come in %s" | `come_msg_tip_not_car`: "Coming" | `common_google_play_services_wear_update_text`: "New version of Google Play services needed. It will update itself shortly." | `complimentary_car`: "Give a car" | `complimentary_head_wear`: "Gift headdress" | `dress_mall_activity_tag`: "Activity" | `dress_mall_level_tag`: "Grade" | `dress_up_mall`: "Mall" | `dress_up_preview`: "Previewing"
