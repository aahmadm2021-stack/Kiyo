# المخطط التفصيلي الكامل للغرفة الصوتية (Audio / Voice Room 1:1 Blueprint) — com.kiyo.mobile

> يحتوي هذا الملف على كل **شاشات وحوارات الغرفة الصوتية**، **طوبولوجيا مقاعد المايك**، **جميع الإعدادات والمؤثرات الصوتية**، **كل الأيقونات والـ Drawables موزعة حسب مكانها في الواجهة**، مع **ملفات XML الكاملة بعد فك الرموز**.

- **إجمالي شاشات ومكونات الغرفة الصوتية**: 57 | **ملفات XML الخاصة بالغرفة**: 67
- **إجمالي الأيقونات والرسوميات المستخدمة في الغرفة**: 119 | **عناصر الإعدادات والتحكم بالصوت**: 34

---

## 1. شاشات، تبويبات، وحوارات الغرفة الصوتية (Screen-by-Screen & Role Map)
| الكلاس | المنطقة داخل الغرفة الصوتية | الدور / الصلاحية | ملف الـ XML المرتبط | عناصر النقر / IDs |
| --- | --- | --- | --- | --- |
| `AgoraRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioRoomDetailFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/fragment_audio_room_detail.xml` | - |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomSlideLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `FragmentAudioRoomDetailBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/fragment_audio_room_detail.xml` | animate_room_bg, audio_pk_float_view, audio_pk_panel_view, giftSelector, gift_view, iv_room_bg, lucky_gift_bar, micro_container |
| `IAudioRoomModeCoreClient` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IBaseRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_widget_audio_room_movie_controll_view.xml` | bg_mask_bottom, bg_mask_top |
| `MultiRoomInviteAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_multi_room_invite_list_item.xml` | - |
| `PlayerCoreImpl` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `RoomFunctionDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_room_function.xml` | - |
| `RtcDisplayView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LayoutDialogMultiMicroApplyBinding` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_dialog_multi_micro_apply.xml` | - |
| `MultiMicroApplyAdapter` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_multi_micro_apply_list_item.xml` | - |
| `MultiMicroApplyMasterDialog` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_dialog_multi_micro_apply.xml` | - |
| `MultiMicroInviteListFragment` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | On-Mic Speaker <-> Listener View | `-` | - |
| `VideoMultiMicroView` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | iv_micro_dynamic |
| `AudioRoomBlackAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/list_item_room_black.xml` | - |
| `AudioRoomBlackListActivity` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `AudioRoomOnlineItemBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/audio_room_online_item.xml` | item_avatar_ranking_iv |
| `IRoomBlackView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `IRoomManagerView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `LayoutDialogVideoRoomOnlineBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | bg_top, blank_close, iv_close_dialog |
| `ListItemRoomBlackBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/list_item_room_black.xml` | - |
| `RoomBlackPresenter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagerListActivity` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagerListAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/list_item_room_normal.xml` | - |
| `RoomManagerPresenter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagers` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomRankInfo` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | - |
| `RtcEngineManager` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `VideoRoomOnlineDialog` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | blank_close, iv_close_dialog |
| `VideoRoomOnlineItemBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | item_avatar_ranking_iv, iv_headwear |
| `VideoRoomOnlineUserAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Room Owner / Admin Gated | `res/layout/list_item_online_user_normal.xml` | iv_vip_level_bg |
| `ChatRoomMessage` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `-` | - |
| `IMChatRoomMember` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | Room Owner / Admin Gated | `-` | - |
| `MessageView` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/layout_message_tab_view.xml` | - |
| `ActivityCustomRoomBackgroundBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/activity_custom_room_background.xml` | - |
| `ActivityRoomSettingBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/activity_room_setting.xml` | - |
| `ActivityRoomSettingsByAudienceBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/activity_room_settings_by_audience.xml` | - |
| `CustomRoomBackgroundActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/activity_custom_room_background.xml` | - |
| `CustomRoomBackgroundPresenter` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `-` | - |
| `DialogLayoutUploadCustomRoomBackgroundBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/dialog_layout_upload_custom_room_background.xml` | - |
| `IRoomSettingView` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `ItemCustomChatRoomBgBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/item_custom_chat_room_bg.xml` | - |
| `ItemNormalChatRoomBgBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/item_normal_chat_room_bg.xml` | iv_room_bg |
| `LayoutDialogMultiMicroSettingsBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/layout_dialog_multi_micro_settings.xml` | - |
| `MultiMicroApplySettingsDialog` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/layout_dialog_multi_micro_settings.xml` | - |
| `RoomSettingsActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/activity_room_setting.xml` | - |
| `RoomSettingsByAudienceActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/activity_room_settings_by_audience.xml` | - |
| `RoomSettingsModel` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomSettingsPresenter` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `UploadCustomRoomBackgroundDialog` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/dialog_layout_upload_custom_room_background.xml` | - |
| `LayoutMicApplyTipsBinding` | 7) قوائم المايك وطلبات الصعود (Mic Click Sheet & Queue) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_mic_apply_tips.xml` | - |
| `LayoutMultiMicroApplyListItemBinding` | 7) قوائم المايك وطلبات الصعود (Mic Click Sheet & Queue) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_multi_micro_apply_list_item.xml` | - |
| `MultiMicroApplyListFragment` | 7) قوائم المايك وطلبات الصعود (Mic Click Sheet & Queue) | Host Accepts/Rejects <-> Listener Requests Mic | `-` | - |
| `GameRoomMusicPlayer` | 8) المؤثرات الصوتية والموسيقى والعائمة (Mixer, BGM, Float) | All Room Participants | `-` | - |

---

## 2. طوبولوجيا مقاعد المايك وآلية التفاعل (Mic Grid & Seat States)
- Layout `dialog_room_function.xml` -> Grid columns `spanCount = 4`
- **حالات المقعد القياسية**: `Empty (+)` (فارغ/انضم للمايك) | `Locked` (مقفل من المالك/المشرف) | `Host / Boss Seat (#0)` (كرسي المضيف بتاج/إطار خاص) | `Occupied + Avatar Frame` (مستخدم على المايك + إطار) | `Speaking Wave/Ripple` (حلقة نبض صوتي) | `Muted` (أيقونة كتم المايك).

---

## 3. إعدادات الغرفة الصوتية وإعدادات الـ Audio SDK
| المعرف / الحقل | المصدر / النوع | النص أو الوظيفة | الملف |
| --- | --- | --- | --- |
| `tv_small_gift_effect` | XML <TextView> | Small gift special effects | `activity_room_setting.xml` |
| `tv_title` | XML <TextView> | - | `dialog_lian_micro_apply.xml` |
| `tv_room_lian_micro_online_num` | XML <TextView> | - | `dialog_lian_micro_apply.xml` |
| `hint` | XML <TextView> | - | `dialog_lian_micro_apply.xml` |
| `tv_reject_pre` | XML <TextView> | Reject | `layout_dialog_invite_up_micro_waiting.xml` |
| `tv_reject_time` | XML <TextView> | - | `layout_dialog_invite_up_micro_waiting.xml` |
| `btn_rule` | XML <TextView> | Rule | `layout_widget_audio_micro_bitrhday_2.xml` |
| `btn_rule` | XML <TextView> | Rule | `layout_widget_audio_micro_bitrhday_3.xml` |
| `btn_rule` | XML <TextView> | Rule | `layout_widget_audio_micro_date.xml` |
| `btn_rule` | XML <TextView> | Rule | `layout_widget_audio_micro_motion.xml` |
| `btn_rule` | XML <TextView> | Rule | `layout_widget_audio_micro_pair.xml` |
| `tv_music` | XML <TextView> | Music | `layout_widget_voice_seek_view.xml` |
| `tv_voice` | XML <TextView> | Voice | `layout_widget_voice_seek_view.xml` |
| `music_voice_number` | XML <TextView> | 0% | `layout_widget_voice_seek_view.xml` |
| `voice_number` | XML <TextView> | 0% | `layout_widget_voice_seek_view.xml` |
| `tv_mic_position` | XML <TextView> | - | `list_item_guest_micro.xml` |
| `charm_tv` | XML <TextView> | - | `list_item_guest_micro.xml` |
| `pair_tv` | XML <TextView> | 0 | `list_item_guest_micro.xml` |
| `voice_trans_text` | XML <TextView> | - | `nim_voice_trans_layout.xml` |
| `roomPwd` | Java Room Config | - | `RoomSettingsActivity` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `enableAudioVolumeIndication` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setChannelProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setAudioProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `RtcEngineManager` |
| `startAudioMixing` | RTC Audio SDK | - | `RtcEngineManager` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `startAudioMixing` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `roomPwd` | Java Room Config | - | `RoomSettingsModel` |
| `roomNotice` | Java Room Config | - | `RoomSettingsModel` |
| `roomPwd` | Java Room Config | - | `RoomSettingsPresenter` |

- **واجهات API الغرفة الصوتية (0)**: _None_
- **نصوص الغرفة الصوتية والإعدادات (`strings.xml`)**: `abc_searchview_description_voice`: "Voice search" | `about_slogan`: "KIYO voice chat，very delicate voice" | `acc_block_success`: "Successfully banned" | `add_room_blacklist`: "Add to blacklist successfully" | `add_room_member`: "Join" | `add_room_member_pay`: "Whether to pay %s gold coins to become a room member" | `add_to_black_list_tip`: "Add to blacklist? He will not be able to enter this room after joining" | `add_to_personal_black_list_has_no_enter_room`: "Are you sure add to room blacklist?He can not enter after adding" | `add_to_room_black_list`: "Add to the room blacklist" | `add_to_room_black_list_success`: "Success, he will not be able to enter" | `admin_no_data`: "You have no room to manage" | `all_in_the_room`: "All In The Room" | `all_micro`: "All mic" | `all_micro_select`: "All" | `all_room`: "All Room User" | `already_live_current_room`: "You have started broadcasting this type of live room." | `android.credentials.TYPE_PASSWORD_CREDENTIAL`: "Password" | `apply_connecting_audio`: "Applying" | `apply_connecting_micro`: "%s is applying" | `audio_micro_apply_btn`: "Request Mic" | `audio_micro_apply_can_not`: "The host is not accepting applications to be on the microphone for the time being" | `audio_micro_apply_hint`: "Join the discussion and speak freely with everyone" | `audio_micro_apply_list_can_not`: "Mic requests are disabled." | `audio_micro_apply_list_empty`: "No mic requests yet." | `audio_micro_apply_list_title`: "Application List" | `audio_micro_apply_title`: "Apply to be on the microphone" | `audio_micro_apply_wait`: "Application in progress" | `audio_micro_left_state_tip`: "Offline" | `audio_micro_no_empty_mic`: "Failed to connect, no available slots" | `audio_minimize_open_live_preview_tips`: "Do you want to exit the current room and enter the live page?" | `audio_room_owner_back_mic`: "Return to Default Mic Position" | `audio_room_pk_auto_match_fail`: "Failed to find opponent,please try again later" | `audio_room_pk_btn`: "PK" | `audio_room_pk_click_to_cancel_matching`: "Click to cancel match" | `audio_room_pk_exter_gh`: "exter" | `audio_room_pk_friend_invite`: "Invites you to a PK match!" | `audio_room_pk_guru_gh`: "guru" | `audio_room_pk_house_rank`: "Room ranking" | `audio_room_pk_in_pk_leave_hint`: "Please don't leave while pk is in progress" | `audio_room_pk_invite_agree`: "Agree"

---

## 4. فهرس أيقونات الغرفة الصوتية موزعة حسب المكان (Icons & Drawables by UI Slot)
| المرجع (`@drawable`/`@mipmap`) | المكان داخل الغرفة | النوع / المواصفات | المسار على القرص | مستخدم في |
| --- | --- | --- | --- | --- |
| `@drawable/bg_micro_apply_list` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/bg_micro_apply_list.xml | dialog_audio_micro_apply_list.xml, dialog_lian_micro_apply.xml, dialog_lian_micro_close.xml, dialog_lian_micro_wait.xml |
| `@drawable/bg_micro_connecting_tips` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ff0cbfac | res/drawable/bg_micro_connecting_tips.xml | item_micro_apply_connecting.xml |
| `@mipmap/bg_room_audio_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_room_audio_default.webp | fragment_audio_room_detail.xml, layout_widget_room_game_micro.xml, AudioRoomDetailFragment.java |
| `@mipmap/bg_room_mode_new` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_room_mode_new.webp | item_room_model_seat.xml |
| `@drawable/bg_video_micro_guest_name` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #a6969696 | res/drawable/bg_video_micro_guest_name.xml | layout_video_micro_guest.xml |
| `@drawable/bitmap_ic_room_video_contribute` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable/bitmap_ic_room_video_contribute.xml | layout_widget_multi_audio_micro.xml |
| `@drawable/bitmap_room_birthday_rule` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable-xxhdpi-v4/bitmap_room_birthday_rule.xml | layout_widget_audio_micro_bitrhday_2.xml, layout_widget_audio_micro_bitrhday_3.xml |
| `@drawable/bitmap_room_date_rule` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable-xxhdpi-v4/bitmap_room_date_rule.xml | layout_widget_audio_micro_date.xml |
| `@drawable/bitmap_room_pair_rule` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable-xxhdpi-v4/bitmap_room_pair_rule.xml | layout_widget_audio_micro_pair.xml |
| `@mipmap/ic__audio_room_hour` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic__audio_room_hour.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_audio_room_diamond` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_room_diamond.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_hang_up` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_hang_up.webp | item_micro_apply_connecting.xml |
| `@mipmap/ic_lian_micro_dialog_apply` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_apply.webp | dialog_lian_micro_apply.xml |
| `@mipmap/ic_lian_micro_dialog_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_close.webp | dialog_lian_micro_close.xml |
| `@mipmap/ic_multi_free_micro_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_close.webp | layout_dialog_multi_micro_settings.xml, dialog_audio_micro_apply_list.xml, dialog_micro_apply_list.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_free_micro_open` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_open.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_free_micro_window_back` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_window_back.webp | layout_dialog_multi_micro_settings.xml |
| `@mipmap/ic_multi_micro_apply_setting` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_apply_setting.webp | layout_dialog_multi_micro_apply.xml |
| `@mipmap/ic_multi_micro_item_close_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_item_close_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_multi_micro_item_mask` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_item_mask.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_multi_micro_seat_four_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_four_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_four_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_four_normal.webp | layout_dialog_multi_micro_settings.xml |
| `@mipmap/ic_multi_micro_seat_nine_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_nine_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_normal.webp | layout_dialog_multi_micro_settings.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_nine_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_select.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_normal.webp | layout_dialog_multi_micro_settings.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_select.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_video_no_people_apply` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_video_no_people_apply.webp | MultiMicroApplyListFragment.java |
| `@mipmap/ic_owner_offline_state` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_owner_offline_state.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_room_lock_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_lock_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_room_male` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_male.webp | list_item_guest_micro.xml |
| `@mipmap/ic_room_seat_choice` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_choice.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_seat_eight` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_eight.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_seat_thirteen` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_thirteen.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_slave_anchor_level` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_room_slave_anchor_level.png | layout_video_micro_guest.xml, layout_widget_pk_micro_item.xml, multi_normal_micro_item.xml |
| `@mipmap/ic_room_up_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_up_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_solo_room_pk_open_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_solo_room_pk_open_mic.png | layout_widget_pk_micro_item.xml |
| `@mipmap/ic_user_info_add_attention` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_user_info_add_attention.webp | list_item_fan_premium_seat.xml |
| `@mipmap/ic_user_info_attentioned` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_user_info_attentioned.webp | list_item_fan_ordinary_seat.xml |
| `@mipmap/ic_video_micro_guest_down_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_video_micro_guest_down_mic.webp | layout_video_micro_guest.xml |
| `@mipmap/ic_video_room_diamond` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_video_room_diamond.webp | multi_normal_micro_item.xml |
| `@mipmap/icon_connecting` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_connecting.webp | layout_video_micro_guest.xml |
| `@drawable/icon_micro_apply_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/drawable-xxhdpi-v4/icon_micro_apply_default.png | layout_empty_micro_apply_list.xml |
| `@mipmap/icon_room_action` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_action.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/icon_room_audio_micro_apply_rule` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/icon_room_audio_micro_apply_rule.png | dialog_audio_micro_apply_list.xml |
| `@mipmap/icon_room_birthday_gift` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/icon_room_birthday_gift.png | layout_widget_audio_micro_motion.xml |
| `@mipmap/icon_room_date_charm` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_date_charm.webp | layout_widget_audio_micro_date.xml |
| `@mipmap/icon_room_date_yz1` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_date_yz1.webp | layout_widget_audio_micro_date.xml |
| `@mipmap/icon_room_date_yz2` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_date_yz2.webp | layout_widget_audio_micro_date.xml |
| `@mipmap/icon_room_date_yz3` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_date_yz3.webp | layout_widget_audio_micro_date.xml |
| `@mipmap/icon_room_date_yz4` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_date_yz4.webp | layout_widget_audio_micro_date.xml |
| `@mipmap/icon_room_deal_up_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_deal_up_mic.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/icon_room_karaoke_mode_lyricism` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_karaoke_mode_lyricism.webp | layout_widget_audio_micro_karaoke_1.xml |
| `@mipmap/icon_room_lock_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/icon_room_lock_micro.png | list_item_guest_micro.xml |
| `@mipmap/icon_room_micro_expand` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_micro_expand.webp | layout_widget_audio_micro_motion.xml |
| `@mipmap/icon_room_model_music` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_model_music.webp | layout_widget_audio_micro_motion.xml |
| `@drawable/icon_room_mute_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/drawable-xhdpi-v4/icon_room_mute_micro.png | list_item_guest_micro.xml |
| `@mipmap/icon_room_notice` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_notice.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/icon_room_pair_value` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_pair_value.webp | list_item_guest_micro.xml |
| `@mipmap/icon_room_up_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_up_micro.webp | list_item_guest_micro.xml |
| `@mipmap/mic_glamour` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/mic_glamour.webp | list_item_guest_micro.xml |
| `@drawable/multi_micro_dynamic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable/multi_micro_dynamic.xml | multi_normal_micro_item.xml |
| `@mipmap/nim_avatar_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/nim_avatar_default.webp | list_item_room_normal.xml, dialog_lian_micro_wait.xml, item_micro_apply_normal.xml, list_item_attention_ordinary_seat.xml |
| `@drawable/selector_room_video_attention_btn` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/selector_room_video_attention_btn.xml | layout_micro_user_info.xml, layout_widget_multi_audio_micro.xml, layout_widget_pk_micro_item.xml |
| `@drawable/shape_r_8_color_white_semicircle` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/shape_r_8_color_white_semicircle.xml | dialog_record_voice.xml |
| `@drawable/shape_rank_online_item` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #fff1f2f5 · r=8dp | res/drawable/shape_rank_online_item.xml | list_item_attention_ordinary_seat.xml, list_item_attention_premium_seat.xml, list_item_fan_ordinary_seat.xml, list_item_fan_premium_seat.xml |
| `@drawable/shape_trans_r_90` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #1a000000 · r=@dimen/dp_20 | res/drawable/shape_trans_r_90.xml | layout_micro_user_info.xml |
| `@drawable/shape_white_r_10` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_10 | res/drawable/shape_white_r_10.xml | list_item_attention_ordinary_seat.xml, list_item_fan_ordinary_seat.xml, list_item_friend_ordinary_seat.xml |
| `@drawable/shape_white_r_16` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_16 | res/drawable/shape_white_r_16.xml | layout_dialog_invite_up_micro_waiting.xml |
| `@drawable/shape_white_round_12` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_12 | res/drawable/shape_white_round_12.xml | dialog_layout_micro_model_switch.xml |
| `@drawable/bitmap_become_vip_btn` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_become_vip_btn.xml | list_item_online_user_vip_title.xml |
| `@drawable/bitmap_become_vip_next_icon` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_become_vip_next_icon.xml | list_item_online_user_vip_title.xml |
| `@drawable/dialog_background` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=@dimen/dp_8 | res/drawable/dialog_background.xml | dialog_layout_upload_custom_room_background.xml |
| `@mipmap/ic_audio_manager_flag` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_manager_flag.webp | list_item_online_user_normal.xml |
| `@mipmap/ic_custom_status` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_custom_status.webp | CustomRoomBackgroundActivity.java |
| `@mipmap/ic_online_vip_member_empty` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_online_vip_member_empty.webp | list_item_online_user_vip_empty.xml |
| `@mipmap/ic_title_end` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_title_end.webp | activity_custom_room_background.xml |
| `@mipmap/ic_title_start` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_title_start.webp | activity_custom_room_background.xml |
| `@mipmap/ic_upload_first` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_upload_first.webp | activity_custom_room_background.xml |
| `@mipmap/ic_upload_image` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_upload_image.webp | activity_custom_room_background.xml, CustomRoomBackgroundActivity.java |
| `@mipmap/icon_custom_upload_success` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_custom_upload_success.webp | dialog_layout_upload_custom_room_background.xml |
| `@drawable/icon_gold` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/icon_gold.xml | activity_custom_room_background.xml |
| `@mipmap/icon_room_model_renewal_close` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxhdpi-v4/icon_room_model_renewal_close.png | dialog_record_voice.xml |
| `@mipmap/icon_sex_man_pressed` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_sex_man_pressed.webp | MultiRoomInviteAdapter.java |
| `@mipmap/icon_sex_wom_pressed` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_sex_wom_pressed.webp | MultiRoomInviteAdapter.java |
| `@mipmap/icon_upload_fourth` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_upload_fourth.webp | activity_custom_room_background.xml |
| `@mipmap/icon_upload_third` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_upload_third.webp | activity_custom_room_background.xml |
| `@mipmap/icon_yu_chat_list_empty` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_yu_chat_list_empty.webp | list_item_online_user_normal_empty.xml |
| `@drawable/shape_custom_upload_img` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #ffcbcbcb · r=@dimen/dp_10 | res/drawable/shape_custom_upload_img.xml | activity_custom_room_background.xml |
| `@mipmap/upload_image_second` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi-v4/upload_image_second.webp | activity_custom_room_background.xml |
| `@drawable/bg_music_play` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/drawable-xxhdpi-v4/bg_music_play.webp | layout_widget_voice_seek_view.xml |
| `@drawable/bitmap_ic_room_custom_info` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | Drawable XML | res/drawable/bitmap_ic_room_custom_info.xml | item_custom_chat_room_bg.xml |
| `@mipmap/ic_private_chat` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_private_chat.webp | item_room_bottom_function.xml |
| `@mipmap/ic_room_custom_info_time` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_custom_info_time.webp | item_normal_chat_room_bg.xml |
| `@mipmap/ic_room_msg` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_msg.webp | layout_game_room_bottom_view.xml |
| `@mipmap/ic_room_msg_mark` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | PNG Bitmap | res/mipmap-xhdpi-v4/ic_room_msg_mark.png | item_room_bottom_function.xml |
| `@mipmap/ic_room_select_mark` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_select_mark.webp | item_normal_chat_room_bg.xml |
| `@mipmap/ic_room_video_more` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_video_more.webp | layout_game_room_bottom_view.xml |
| `@mipmap/ic_youtube_volume` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_youtube_volume.webp | layout_widget_audio_room_movie_controll_view.xml |
| `@mipmap/icon_private_chat` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_private_chat.webp | layout_game_room_bottom_view.xml |
| `@drawable/icon_room_music_voice` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/drawable-xhdpi-v4/icon_room_music_voice.webp | layout_widget_voice_seek_view.xml |
| `@drawable/music_voice_seekbar` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | Shape XML · #66ffffff · r=1dp | res/drawable/music_voice_seekbar.xml | layout_widget_voice_seek_view.xml |
| `@mipmap/bg_room_func` | 4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) | PNG Bitmap | res/mipmap-xxhdpi-v4/bg_room_func.9.png | dialog_room_function.xml |
| `@drawable/bitmap_icon_arrow_right` | 4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) | Drawable XML | res/drawable/bitmap_icon_arrow_right.xml | activity_room_setting.xml |
| `@mipmap/icon_black_list_empty` | 4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_black_list_empty.webp | AudioRoomBlackListActivity.java |
| `@drawable/custom_seek_youtube_horizontal` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · #ffefa83c | res/drawable/custom_seek_youtube_horizontal.xml | layout_widget_audio_room_movie_controll_view.xml |
| `@mipmap/ic_audio_record_bar_start` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_record_bar_start.webp | view_record_voice_bar.xml |
| `@mipmap/ic_audio_record_cancel` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_record_cancel.png | dialog_record_voice.xml |
| `@mipmap/ic_audio_record_confirm` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_record_confirm.webp | dialog_record_voice.xml |
| `@mipmap/ic_audio_record_start` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_record_start.png | dialog_record_voice.xml |
| `@mipmap/ic_movie_youtube_current_next` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_movie_youtube_current_next.webp | layout_widget_audio_room_movie_controll_view.xml |
| `@mipmap/ic_movie_youtube_list` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_movie_youtube_list.webp | layout_widget_audio_room_movie_controll_view.xml |
| `@mipmap/ic_movie_youtube_thumb` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_movie_youtube_thumb.webp | layout_widget_audio_room_movie_controll_view.xml |
| `@mipmap/ic_room_youxi` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_youxi.webp | fragment_audio_room_detail.xml |
| `@drawable/icon_photo_delete` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/drawable-xxhdpi-v4/icon_photo_delete.webp | list_item_room_normal.xml |
| `@drawable/icon_room_voice_point` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/drawable-xhdpi-v4/icon_room_voice_point.webp | layout_widget_voice_seek_view.xml |
| `@drawable/nim_progress_small_white` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/drawable/nim_progress_small_white.xml | nim_voice_trans_layout.xml |
| `@drawable/nim_red_round_button_selector` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Selector XML | res/drawable/nim_red_round_button_selector.xml | nim_voice_trans_layout.xml |

- **مؤثرات وأنيميشن الغرفة الصوتية (`.svga`/Lottie/Waves — 35)**: `res/drawable-xhdpi-v4/icon_adjust_voice.webp`, `res/drawable-xhdpi-v4/icon_room_music_voice.webp`, `res/drawable-xhdpi-v4/icon_room_voice_point.webp`, `res/drawable-xxhdpi-v4/bg_audio_room_dialog_mask.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip5.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip6.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip7.webp`, `res/drawable-xxhdpi-v4/bg_video_micro_guest_vip8.webp`, `res/drawable-xxhdpi-v4/ic_lian_mic_close.webp`, `res/drawable-xxhdpi-v4/ic_lian_mic_open.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_challenge1.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_challenge2.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_create.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_create_head.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_float.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_invite_btn.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_invite_friends.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_invite_to_pk.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_item.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_mine.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_panel_collapse.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_panel_expand.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_panel_line.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_pick_fail.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_rank_tab.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_result.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_time.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_victory.webp`, `res/mipmap-xxhdpi-v4/bg_audio_pk_wait_invite.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip4.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip5.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip7.webp`, `res/mipmap-xxhdpi-v4/bg_premium_seat_vip8.webp`, `res/mipmap-xxhdpi-v4/bg_room_audio_default.webp`, `res/mipmap-xxhdpi-v4/ic_audio_avatar_hat_third.webp`

---

## 5. ملفات XML الكاملة للغرفة الصوتية ومقاعد المايك والإعدادات (67)
### `res/layout/fragment_audio_room_detail.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.kiyo.mobile.room.avroom.widget.room.RoomConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/cl_master_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_bg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="visible"
      android:src="@mipmap/bg_room_audio_default"
      android:scaleType="fitCenter"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.ui.widget.AnimationPlayerView
      android:id="@id/animate_room_bg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      android:contentDescription="@null"
      app:iconAsPlaceholder="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:loops="0"
      app:scaleType="fitXY" />
  <androidx.legacy.widget.Space
      android:id="@id/space_top"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicroView
      android:id="@id/micro_container"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/message_view"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <com.kiyo.mobile.room.avroom.widget.movie.YoutubeView
      android:id="@id/youtube"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_top_time"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="end"
      android:paddingLeft="@dimen/dp_5 /* 5dp */"
      android:paddingRight="@dimen/dp_5 /* 5dp */"
      android:alpha="0.4"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
      android:paddingHorizontal="@dimen/dp_5 /* 5dp */"
      app:d_radius="@dimen/dp_5 /* 5dp */"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top"
      app:solidColor="@color/black_transparent_40 /* #66000000 */" />
  <com.kiyo.mobile.room.avroom.widget.bottom.AudioBottomView
      android:id="@id/bottom_view"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_55 /* 55dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/gline_center"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal"
      app:layout_constraintGuide_percent="0.4" />
  <View
      android:id="@id/sp_msg_blank"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@color/color_red_ccfa3c55 /* #CCFA3C55 */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/gline_center" />
  <View
      android:id="@id/sp_msg_top"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      app:layout_constraintBottom_toBottomOf="@id/micro_container"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/sp_msg_bottom"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/bottom_view"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/b_msg_top"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="top"
      app:constraint_referenced_ids="sp_msg_blank,sp_msg_top" />
  <com.kiyo.mobile.room.avroom.widget.room.AudioRoomSlideLayout
      android:id="@id/slide_layout"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:paddingBottom="@dimen/dp_10 /* 10dp */"
      android:layout_marginTop="118dp"
      app:layout_constraintBottom_toTopOf="@id/bottom_view"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <com.kiyo.mobile.room.avroom.widget.msg.MessageView
      android:id="@id/message_view"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/sp_msg_bottom"
      app:layout_constraintTop_toBottomOf="@id/micro_container" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/cl_right_view"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bottom_view"
      app:layout_constraintTop_toTopOf="parent">
    <com.kiyo.mobile.room.avroom.widget.audioPk.AudioPkFloatView
        android:id="@id/audio_pk_float_view"
        android:layout_width="@dimen/dp_50 /* 50dp */"
        android:layout_height="@dimen/dp_65 /* 65dp */"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
        android:scaleType="fitCenter"
        android:contentDescription="@null"
        android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
        app:layout_constraintBottom_toTopOf="@id/ludo_game"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView
        android:id="@id/ludo_game"
        android:layout_width="@dimen/dp_55 /* 55dp */"
        android:layout_height="@dimen/dp_55 /* 55dp */"
        android:padding="@dimen/dp_5 /* 5dp */"
        android:visibility="gone"
        android:scaleType="fitCenter"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/dp_15 /* 15dp */"
        android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
        app:layout_constraintBottom_toTopOf="@id/lucky_bag"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView
        android:id="@id/lucky_bag"
        android:layout_width="@dimen/dp_60 /* 60dp */"
        android:layout_height="@dimen/dp_60 /* 60dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
        app:layout_constraintBottom_toTopOf="@id/turntable"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView
        android:id="@id/turntable"
        android:layout_width="@dimen/dp_70 /* 70dp */"
        android:layout_height="wrap_content"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/lucky_pound"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView
        android:id="@id/lucky_pound"
        android:layout_width="@dimen/dp_70 /* 70dp */"
        android:layout_height="@dimen/dp_80 /* 80dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/room_level_task"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView
        android:id="@id/room_level_task"
        android:layout_width="@dimen/dp_64 /* 64dp */"
        android:layout_height="@dimen/dp_64 /* 64dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/ic_room_banner"
        app:layout_constraintEnd_toEndOf="parent" />
    <com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager
        android:id="@id/ic_room_banner"
        android:layout_width="@dimen/dp_48 /* 48dp */"
        android:layout_height="@dimen/dp_48 /* 48dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/dp_16 /* 16dp */"
        app:bvp_indicator_radius="@dimen/dp_5 /* 5dp */"
        app:bvp_indicator_slide_mode="worm"
        app:bvp_indicator_style="circle"
        app:bvp_page_style="multi_page_scale"
        app:bvp_scroll_duration="450"
        app:layout_constraintBottom_toTopOf="@id/ic_room_youxi"
        app:layout_constraintEnd_toEndOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/ic_room_youxi"
        android:layout_width="@dimen/dp_48 /* 48dp */"
        android:layout_height="@dimen/dp_48 /* 48dp */"
        android:visibility="gone"
        android:src="@mipmap/ic_room_youxi"
        android:layout_marginEnd="@dimen/dp_16 /* 16dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.kiyo.mobile.room.avroom.widget.audioPk.AudioPkPanelView
      android:id="@id/audio_pk_panel_view"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:scaleType="fitCenter"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView
      android:id="@id/message_operation_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView
      android:id="@id/cmv_msg"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView
      android:id="@id/gift_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.kiyo.mobile.room.avroom.widget.lucky.LuckyGiftBarView
      android:id="@id/lucky_gift_bar"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/message_view" />
  <com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagBannerView
      android:id="@id/lucky_bag_banner"
      android:layout_width="@dimen/dp_345 /* 345dp */"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_48 /* 48dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <com.kiyo.mobile.room.avroom.widget.couple.CoupleBannerView
      android:id="@id/couple_banner_view"
      android:layout_width="@dimen/dp_345 /* 345dp */"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_56 /* 56dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <com.kiyo.mobi
```

### `res/layout/dialog_audio_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/dialog_audio_micro_apply_list_0">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/bg_micro_apply_list"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18 /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingTop="@dimen/dp_20 /* 20dp */"
      android:paddingBottom="@dimen/dp_20 /* 20dp */"
      android:layout_marginLeft="@dimen/dp_32 /* 32dp */"
      android:layout_marginRight="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_20 /* 20dp */"
      android:text="@string/audio_micro_apply_list_title /* "Application List" */"
      android:singleLine="true"
      android:layout_marginHorizontal="@dimen/dp_32 /* 32dp */"
      android:paddingVertical="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintWidth_max="wrap" />
  <ImageView
      android:id="@id/ic_rule"
      android:layout_width="@dimen/dp_32 /* 32dp */"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:padding="@dimen/dp_8 /* 8dp */"
      android:src="@mipmap/icon_room_audio_micro_apply_rule"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/tv_title"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_num"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="15sp"
      android:textColor="#ff333333"
      android:layout_marginBottom="@dimen/dp_312 /* 312dp */"
      android:text="@string/link_to_micro_member_count /* "Apply member: %d" */"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/switch_micro"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_3 /* 3dp */"
      android:src="@mipmap/ic_multi_free_micro_close"
      android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_num"
      app:layout_constraintEnd_toEndOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="#ff333333"
      android:text="@string/link_to_micro /* "Guest live" */"
      android:layout_marginEnd="8dp"
      app:layout_constraintBottom_toBottomOf="@id/switch_micro"
      app:layout_constraintEnd_toStartOf="@id/switch_micro"
      app:layout_constraintTop_toTopOf="@id/switch_micro" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_300 /* 300dp */"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/srl_base_refresh"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/rv_base_list"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_layout_micro_model_switch.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="323dp"
    android:layout_height="309dp"
    android:layout_gravity="center"
    android:tag="layout/dialog_layout_micro_model_switch_0"
    android:background="@drawable/shape_white_round_12">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_20 /* 20dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:layout_marginTop="@dimen/dp_28 /* 28dp */"
      android:text="@string/mic_mode /* "Mic Mode" */"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_mode_eight_bg"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:layout_marginBottom="@dimen/dp_25 /* 25dp */"
      android:src="@mipmap/ic_room_seat_eight"
      android:layout_marginStart="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_confirm"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_eight_choice"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:src="@mipmap/ic_room_seat_choice"
      app:layout_constraintBottom_toBottomOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintTop_toTopOf="@id/iv_micro_mode_eight_bg" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_eight_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textColor="@color/color_666666 /* #FF666666 */"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:text="@string/default_seats /* "8 seats" */"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_mode_eight_bg" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_mode_twelve_bg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_25 /* 25dp */"
      android:src="@mipmap/ic_room_seat_thirteen"
      android:layout_marginEnd="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_confirm"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_twelve_choice"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_seat_choice"
      app:layout_constraintBottom_toBottomOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintTop_toTopOf="@id/iv_micro_mode_twelve_bg" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_twelve_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textColor="@color/color_666666 /* #FF666666 */"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:text="@string/thirteen_seats /* "12 seats" */"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_mode_twelve_bg" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_confirm"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:textSize="@dimen/dp_20 /* 20dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_32 /* 32dp */"
      android:layout_marginRight="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_32 /* 32dp */"
      android:text="@string/ok /* "Confirm" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_32 /* 32dp */"
      app:d_radius="@dimen/dp_22 /* 22dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE99A29 /* #FFE99A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:startColor="@color/color_FFFFC876 /* #FFFFC876 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_lian_micro_apply.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/bg_micro_apply_list"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18 /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_25 /* 25dp */"
      android:paddingTop="@dimen/dp_20 /* 20dp */"
      android:paddingRight="@dimen/dp_25 /* 25dp */"
      android:paddingBottom="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_20 /* 20dp */"
      android:paddingHorizontal="@dimen/dp_25 /* 25dp */"
      android:paddingVertical="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_room_lian_micro_online_num" />
  <TextView
      android:id="@id/tv_room_lian_micro_online_num"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_14 /* 14dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_27 /* 27dp */"
      android:layout_alignParentEnd="true"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/icon" />
  <ImageView
      android:id="@id/icon"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_34 /* 34dp */"
      android:src="@mipmap/ic_lian_micro_dialog_apply"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null"
      app:layout_constraintBottom_toTopOf="@id/hint"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <TextView
      android:id="@id/hint"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="@color/color_999999 /* #FF999999 */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_108 /* 108dp */"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_room_lian_micro_video"
      android:layout_width="@dimen/dp_158 /* 158dp */"
      android:layout_height="@dimen/dp_56 /* 56dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      android:text="@string/want_video_line /* "Video Living" */"
      app:d_radius="@dimen/dp_28 /* 28dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE95A29 /* #FFE95A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/btn_room_lian_micro_audio"
      app:layout_constraintStart_toStartOf="parent"
      app:startColor="@color/color_FFFFCB50 /* #FFFFCB50 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_room_lian_micro_audio"
      android:layout_width="@dimen/dp_158 /* 158dp */"
      android:layout_height="@dimen/dp_56 /* 56dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      android:text="@string/want_audio_line /* "Voice Living" */"
      app:d_radius="@dimen/dp_28 /* 28dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FF5A00FF /* #FF5A00FF */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/btn_room_lian_micro_video"
      app:startColor="@color/color_FFFF69F5 /* #FFFF69F5 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_apply"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_56 /* 56dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginLeft="@dimen/dp_75 /* 75dp */"
      android:layout_marginRight="@dimen/dp_75 /* 75dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      android:text="@string/audio_micro_apply_btn /* "Request Mic" */"
      android:layout_marginHorizontal="@dimen/dp_75 /* 75dp */"
      app:d_radius="@dimen/dp_28 /* 28dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE95A29 /* #FFE95A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:startColor="@color/color_FFFFCB50 /* #FFFFCB50 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_lian_micro_close.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/bg_micro_apply_list"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18 /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_25 /* 25dp */"
      android:paddingTop="@dimen/dp_20 /* 20dp */"
      android:paddingRight="@dimen/dp_25 /* 25dp */"
      android:paddingBottom="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_46 /* 46dp */"
      android:paddingHorizontal="@dimen/dp_25 /* 25dp */"
      android:paddingVertical="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/iv_micro" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_34 /* 34dp */"
      android:src="@mipmap/ic_lian_micro_dialog_close"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null"
      app:layout_constraintBottom_toTopOf="@id/tv_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_content"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="@color/color_999999 /* #FF999999 */"
      android:gravity="center"
      android:paddingBottom="112dp"
      android:layout_below="@id/iv_micro"
      android:layout_centerHorizontal="true"
      app:layout_constraintBottom_toBottomOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_lian_micro_wait.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/bg_micro_apply_list"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/blank_top" />
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_33 /* 33dp */"
      app:layout_constraintBottom_toTopOf="@id/iv_room_lian_micro_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_lian_micro_avatar"
      android:layout_width="@dimen/dp_81 /* 81dp */"
      android:layout_height="@dimen/dp_81 /* 81dp */"
      android:layout_marginTop="@dimen/dp_33 /* 33dp */"
      android:layout_marginBottom="@dimen/dp_16 /* 16dp */"
      android:src="@mipmap/nim_avatar_default"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toTopOf="@id/tv_nick"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_20 /* 20dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:ellipsize="end"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_23 /* 23dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_content" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_content"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_14 /* 14dp */"
      android:textColor="@color/color_FFBCBCBC /* #FFBCBCBC */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/dp_77 /* 77dp */"
      app:layout_constraintBottom_toTopOf="@id/btn_room_lian_micro_cancel" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_room_lian_micro_cancel"
      android:layout_width="0dp"
      android:layout_height="58dp"
      android:textSize="@dimen/dp_14 /* 14dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_40 /* 40dp */"
      android:layout_marginRight="@dimen/dp_40 /* 40dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      android:text="@string/cancel_apply /* "Cancel" */"
      android:layout_centerHorizontal="true"
      android:layout_marginHorizontal="@dimen/dp_40 /* 40dp */"
      app:d_radius="@dimen/dp_29 /* 29dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:solidColor="@color/color_EEEEEE /* #FFEEEEEE */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/dialog_micro_apply_list_0">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/bg_micro_apply_list"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18 /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingLeft="20dp"
      android:paddingTop="@dimen/dp_20 /* 20dp */"
      android:paddingRight="20dp"
      android:paddingBottom="@dimen/dp_20 /* 20dp */"
      android:layout_marginBottom="@dimen/dp_20 /* 20dp */"
      android:text="@string/link_micro_list /* "Guest live" */"
      android:paddingHorizontal="20dp"
      android:paddingVertical="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_num"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="15sp"
      android:textColor="#ff333333"
      android:layout_marginBottom="@dimen/dp_20 /* 20dp */"
      android:text="@string/link_to_micro_member_count /* "Apply member: %d" */"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/rv_apply_list"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/switch_micro"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_3 /* 3dp */"
      android:src="@mipmap/ic_multi_free_micro_close"
      android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_num"
      app:layout_constraintEnd_toEndOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="#ff333333"
      android:text="@string/link_to_micro /* "Guest live" */"
      android:layout_marginEnd="8dp"
      app:layout_constraintBottom_toBottomOf="@id/switch_micro"
      app:layout_constraintEnd_toStartOf="@id/switch_micro"
      app:layout_constraintTop_toTopOf="@id/switch_micro" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/rv_apply_list"
      android:layout_width="match_parent"
      android:layout_height="300dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_micro_apply_connecting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_72 /* 72dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/civ_avatar"
      android:layout_width="@dimen/dp_44 /* 44dp */"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:padding="@dimen/dp_half /* 0.5dp */"
      android:layout_marginBottom="@dimen/dp_1 /* 1dp */"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="#ffffa641"
      app:strokeWidth="@dimen/dp_1 /* 1dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/iv_type_video"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:paddingBottom="@dimen/dp_1 /* 1dp */"
      android:visibility="gone"
      android:text="@string/rank_on_live /* "Live" */"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintCircle="@id/civ_avatar"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_20 /* 20dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintWidth_min="@dimen/dp_38 /* 38dp */"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/iv_type_audio"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:paddingBottom="@dimen/dp_1 /* 1dp */"
      android:visibility="gone"
      android:text="@string/voice /* "Voice" */"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FF5A00FF /* #FF5A00FF */"
      app:layout_constraintCircle="@id/civ_avatar"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_20 /* 20dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintWidth_min="@dimen/dp_38 /* 38dp */"
      app:startColor="@color/color_FFFF69F5 /* #FFFF69F5 */" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="16sp"
      android:textColor="#ff333333"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:maxLines="1"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_status"
      app:layout_constraintEnd_toStartOf="@id/iv_shut_down"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/civ_avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_connecting"
      android:layout_width="@dimen/dp_4 /* 4dp */"
      android:layout_height="@dimen/dp_4 /* 4dp */"
      android:background="@drawable/bg_micro_connecting_tips"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/tv_status"
      app:layout_constraintStart_toStartOf="@id/tv_nick"
      app:layout_constraintTop_toTopOf="@id/tv_status" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_status"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff9e9e9e"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:text="@string/connecting_live /* "is Living" */"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/iv_connecting"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/iv_shut_down"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_10 /* 10dp */"
      android:paddingRight="@dimen/dp_10 /* 10dp */"
      android:text="@string/hang_up /* "Hang up" */"
      android:drawablePadding="@dimen/dp_3 /* 3dp */"
      android:contentDescription="@null"
      android:drawableStart="@mipmap/ic_hang_up"
      android:layout_marginEnd="20dp"
      android:paddingHorizontal="@dimen/dp_10 /* 10dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE3D400 /* #FFE3D400 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="@color/color_FF6ED400 /* #FF6ED400 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_micro_apply_normal.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="72dp">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/civ_avatar"
      android:layout_width="41dp"
      android:layout_height="41dp"
      android:layout_marginBottom="1dp"
      android:src="@mipmap/nim_avatar_default"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="16sp"
      android:textColor="#ff333333"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_status"
      app:layout_constraintEnd_toStartOf="@id/tv_reject"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/civ_avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_status"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff9e9e9e"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_nick"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/iv_type_video"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:paddingBottom="@dimen/dp_1 /* 1dp */"
      android:visibility="gone"
      android:text="@string/rank_on_live /* "Live" */"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintCircle="@id/civ_avatar"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_20 /* 20dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintWidth_min="@dimen/dp_38 /* 38dp */"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/iv_type_audio"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:paddingBottom="@dimen/dp_1 /* 1dp */"
      android:visibility="gone"
      android:text="@string/voice /* "Voice" */"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FF5A00FF /* #FF5A00FF */"
      app:layout_constraintCircle="@id/civ_avatar"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_20 /* 20dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintWidth_min="@dimen/dp_38 /* 38dp */"
      app:startColor="@color/color_FFFF69F5 /* #FFFF69F5 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_8 /* 8dp */"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/reject /* "Reject" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_accept"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/color_EEEEEE /* #FFEEEEEE */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_accept"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_8 /* 8dp */"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/connect /* "Connect" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_room_model_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/seats_btn"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textColor="@color/color_FFFF7E00 /* #FFFF7E00 */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_20 /* 20dp */"
      android:paddingRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:paddingHorizontal="@dimen/dp_20 /* 20dp */"
      app:d_radius="@dimen/dp_19 /* 19dp */"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/color_FFFFF2E5 /* #FFFFF2E5 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/bg_new"
      android:layout_width="@dimen/dp_49 /* 49dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:src="@mipmap/bg_room_mode_new"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tag_new"
      android:layout_width="@dimen/dp_49 /* 49dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/color_FF370D00 /* #FF370D00 */"
      android:gravity="center"
      android:text="@string/room_background_new /* "NEW" */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/g_new"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="bg_new,tag_new" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_dialog_invite_up_micro_waiting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:background="@drawable/shape_white_r_16"
    android:layout_marginLeft="@dimen/dp_30 /* 30dp */"
    android:layout_marginRight="@dimen/dp_30 /* 30dp */"
    android:layout_marginHorizontal="@dimen/dp_30 /* 30dp */">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_content"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:layout_marginLeft="@dimen/dp_50 /* 50dp */"
      android:layout_marginTop="@dimen/dp_36 /* 36dp */"
      android:layout_marginRight="@dimen/dp_50 /* 50dp */"
      android:text="@string/invited_up_micro_tips /* "You were invited to live, do you agree to join Multi-live?" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_50 /* 50dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_reject"
      android:layout_width="@dimen/dp_128 /* 128dp */"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:layout_marginTop="@dimen/dp_26 /* 26dp */"
      android:layout_marginBottom="@dimen/dp_26 /* 26dp */"
      android:layout_marginVertical="@dimen/dp_26 /* 26dp */"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_confirm"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_content"
      app:solidColor="#fff7f2f2" />
  <TextView
      android:id="@id/tv_reject_pre"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/color_ffb0b0b0 /* #FFB0B0B0 */"
      android:text="@string/invite_up_micro_reject /* "Reject" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/btn_reject"
      app:layout_constraintEnd_toStartOf="@id/tv_reject_time"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="@id/btn_reject"
      app:layout_constraintTop_toTopOf="@id/btn_reject" />
  <TextView
      android:id="@id/tv_reject_time"
      android:layout_width="@dimen/dp_35 /* 35dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/color_FFFF6300 /* #FFFF6300 */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/btn_reject"
      app:layout_constraintEnd_toEndOf="@id/btn_reject"
      app:layout_constraintStart_toEndOf="@id/tv_reject_pre"
      app:layout_constraintTop_toTopOf="@id/btn_reject" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_confirm"
      android:layout_width="@dimen/dp_128 /* 128dp */"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:text="@string/connect /* "Connect" */"
      android:textDirection="locale"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE99A29 /* #FFE99A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/btn_reject"
      app:layout_constraintTop_toBottomOf="@id/tv_content"
      app:startColor="@color/color_FFFFC876 /* #FFFFC876 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_dialog_multi_micro_apply.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_apply_0">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="@id/magic_indicator"
      app:leftTopRadius="@dimen/dp_18 /* 18dp */"
      app:rightTopRadius="@dimen/dp_18 /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seats_settings"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/ic_multi_micro_apply_setting"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/magic_indicator"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/magic_indicator" />
  <com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/magic_indicator"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:paddingTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_360 /* 360dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.kiyo.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewpager"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_360 /* 360dp */"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/magic_indicator" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_dialog_multi_micro_settings.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_settings_0">
  <View
      android:id="@id/blank_close"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bg"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:leftTopRadius="@dimen/dp_18 /* 18dp */"
      app:rightTopRadius="@dimen/dp_18 /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seats_settings_close"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_multi_free_micro_window_back"
      android:layout_marginStart="@dimen/dp_13 /* 13dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18 /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingTop="@dimen/dp_15 /* 15dp */"
      android:paddingBottom="@dimen/dp_15 /* 15dp */"
      android:text="@string/setting /* "Setting" */"
      android:textDirection="locale"
      android:paddingVertical="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_auto" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_save"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_39 /* 39dp */"
      android:layout_marginRight="@dimen/dp_39 /* 39dp */"
      android:layout_marginBottom="@dimen/dp_28 /* 28dp */"
      android:text="@string/save /* "Save" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_39 /* 39dp */"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_four"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_four_normal"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_four_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_four_seats /* "4 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_four"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_four"
      app:layout_constraintStart_toStartOf="@id/iv_seat_four" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_six"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_six_normal"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintEnd_toStartOf="@id/iv_seat_nine"
      app:layout_constraintStart_toEndOf="@id/iv_seat_four" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_six_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_six_seats /* "6 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_six"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_six"
      app:layout_constraintStart_toStartOf="@id/iv_seat_six" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_nine"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_nine_normal"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintEnd_toEndOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_nine_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_nine_seats /* "9 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_nine"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_nine"
      app:layout_constraintStart_toStartOf="@id/iv_seat_nine" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seats_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:layout_marginBottom="@dimen/dp_18 /* 18dp */"
      android:text="@string/room_seat /* "Room Seat" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/iv_seat_four"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_free_micro_switch"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_multi_free_micro_close"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_auto_tips"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_auto" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_auto"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
      android:text="@string/automatically_connect /* "Automatically Connect" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_auto_tips"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_auto_tips"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="#ff9e9e9e"
      android:layout_marginBottom="@dimen/dp_42 /* 42dp */"
      android:text="@string/the_audience_in_your_room_can_connect_freely /* "The audience in your room can connect freely" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      android:layout_marginEnd="@dimen/dp_40 /* 40dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_seats_title"
      app:layout_constraintEnd_toStartOf="@id/iv_free_micro_switch"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_empty_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="300dp">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_apply_default"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/tv_micro_apply_default"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:srcCompat="@drawable/icon_micro_apply_default" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_micro_apply_default"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff999999"
      android:layout_marginTop="20dp"
      android:layout_marginBottom="8dp"
      android:text="@string/has_no_people_start_link_to_micro /* "0 member applying" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_apply_default" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_micro_user_info.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/dp_46 /* 46dp */">
  <View
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="@dimen/dp_34 /* 34dp */"
      android:tag="layout/layout_micro_user_info_0"
      android:background="@drawable/shape_trans_r_90"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.ui.widget.WearPreviewView
      android:id="@id/avatar"
      android:layout_width="@dimen/dp_44 /* 44dp */"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:tag="layout/layout_micro_user_info_1"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_noble_frame"
      android:layout_width="@dimen/dp_12 /* 12dp */"
      android:layout_height="@dimen/dp_12 /* 12dp */"
      android:tag="layout/layout_micro_user_info_2"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_6 /* 6dp */"
      android:scaleType="centerCrop"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="@id/avatar"
      app:layout_constraintTop_toTopOf="@id/avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="marquee"
      android:tag="layout/layout_micro_user_info_3"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:minWidth="@dimen/dp_55 /* 55dp */"
      android:singleLine="true"
      android:marqueeRepeatLimit="-1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_2 /* 2dp */"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_id"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toEndOf="@id/avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:layout_goneMarginEnd="@dimen/dp_12 /* 12dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_level"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:tag="layout/layout_micro_user_info_4"
      android:visibility="gone"
      android:layout_marginStart="@dimen/dp_2 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_id"
      app:layout_constraintStart_toEndOf="@id/avatar"
      app:layout_constraintTop_toTopOf="@id/tv_id" />
  <com.kiyo.mobile.ui.widget.PrettyIDView
      android:id="@id/tv_id"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:ellipsize="marquee"
      android:gravity="center"
      android:tag="layout/layout_micro_user_info_5"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:layout_marginTop="@dimen/dp_2 /* 2dp */"
      android:minWidth="@dimen/dp_55 /* 55dp */"
      android:singleLine="true"
      android:marqueeRepeatLimit="-1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_3 /* 3dp */"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/iv_room_level"
      app:layout_constraintTop_toBottomOf="@id/tv_nick"
      app:layout_goneMarginEnd="@dimen/dp_12 /* 12dp */"
      app:layout_goneMarginStart="@dimen/dp_0 /* 0dp */"
      app:piv_isSmall="true"
      app:piv_noLevelColor="@color/white /* #FFFFFFFF */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_follow"
      android:layout_width="@dimen/dp_15 /* 15dp */"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:tag="layout/layout_micro_user_info_6"
      android:visibility="gone"
      android:src="@drawable/selector_room_video_attention_btn"
      android:scaleType="fitCenter"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_nick"
      app:layout_constraintTop_toTopOf="@id/tv_nick" />
</merge>
```

### `res/layout/layout_multi_micro_apply_list_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_65 /* 65dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_42 /* 42dp */"
      android:layout_height="@dimen/dp_42 /* 42dp */"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:ellipsize="end"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_media"
      app:layout_constraintEnd_toStartOf="@id/tv_reject"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_media"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ff9e9e9e /* #FF9E9E9E */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_8 /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/reject /* "Reject" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_connect"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/color_EEEEEE /* #FFEEEEEE */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_connect"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_8 /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/connect /* "Connect" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_cancel"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_cancel"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_8 /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/cancel /* "Cancel" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:endColor="@color/color_FFE96A29 /* #FFE96A29 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="@color/color_FFFFA51D /* #FFFFA51D */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half /* 0.5dp */"
      android:background="@color/color_ffececec /* #FFECECEC */"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_video_micro_guest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/cl_video_micro_guest"
    android:layout_width="@dimen/dp_82 /* 82dp */"
    android:layout_height="@dimen/dp_106 /* 106dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/iv_room_video_micro_guest_avatar_bg"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:scaleType="centerCrop"
      android:layout_marginEnd="@dimen/dp_1 /* 1dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:shapeAppearance="@style/ShapeableImageViewCorner8Style" />
  <FrameLayout
      android:id="@id/fl_guest"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:layout_marginEnd="@dimen/dp_1 /* 1dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.VipMicroWaveView
      android:id="@id/wave_view"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_gravity="center"
      android:visibility="gone"
      android:layout_marginEnd="@dimen/dp_2 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_room_video_micro_guest_avatar" />
  <com.kiyo.mobile.room.avroom.widget.micro.SvgaMicroWaveView
      android:id="@id/svga_wave"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:visibility="gone"
      android:scaleType="fitCenter"
      android:adjustViewBounds="true"
      android:layout_marginEnd="@dimen/dp_2 /* 2dp */"
      app:autoPlay="true"
      app:layout_constraintBottom_toBottomOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_room_video_micro_guest_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_room_video_micro_guest_avatar"
      app:loopCount="0" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_video_micro_guest_avatar"
      android:layout_width="@dimen/dp_30 /* 30dp */"
      android:layout_height="@dimen/dp_30 /* 30dp */"
      android:layout_marginTop="@dimen/dp_33 /* 33dp */"
      android:src="@mipmap/icon_connecting"
      android:contentDescription="@null"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_name_bg"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="27dp"
      android:background="@drawable/bg_video_micro_guest_name"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_room_video_micro_guest_name"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:maxLines="1"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_room_video_micro_guest_name_tips"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_goneMarginBottom="@dimen/dp_6 /* 6dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_room_video_micro_guest_name_tips"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:visibility="visible"
      android:layout_marginLeft="@dimen/dp_5 /* 5dp */"
      android:layout_marginRight="@dimen/dp_5 /* 5dp */"
      android:layout_marginBottom="@dimen/dp_6 /* 6dp */"
      android:singleLine="true"
      android:layout_marginHorizontal="@dimen/dp_5 /* 5dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_background_state"
      android:layout_width="@dimen/dp_28 /* 28dp */"
      android:layout_height="@dimen/dp_30 /* 30dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_slave_anchor_level"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/btn_room_video_micro_guest_down_mic"
      android:layout_width="@dimen/dp_26 /* 26dp */"
      android:layout_height="@dimen/dp_18 /* 18dp */"
      android:visibility="gone"
      android:layout_marginLeft="@dimen/dp_5 /* 5dp */"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:src="@mipmap/ic_video_micro_guest_down_mic"
      android:contentDescription="@null"
      app:layout_constraintLeft_toLeftOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_bitrhday_1.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginEnd="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintEnd_toStartOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_bitrhday_2.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <TextView
      android:id="@id/btn_rule"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_28 /* 28dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bitmap_room_birthday_rule"
      android:text="@string/medal_rule_title /* "Rule" */"
      android:paddingStart="@dimen/dp_10 /* 10dp */"
      android:paddingEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_41 /* 41dp */"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_41 /* 41dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_30 /* 30dp */"
      app:layout_constraintEnd_toEndOf="@id/amv3"
      app:layout_constraintTop_toBottomOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_30 /* 30dp */"
      app:layout_constraintStart_toStartOf="@id/amv4"
      app:layout_constraintTop_toBottomOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toBottomOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_38 /* 38dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv7" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_bitrhday_3.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <TextView
      android:id="@id/btn_rule"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_28 /* 28dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bitmap_room_birthday_rule"
      android:text="@string/medal_rule_title /* "Rule" */"
      android:paddingStart="@dimen/dp_10 /* 10dp */"
      android:paddingEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv3"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/btn_rule" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv10" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv10" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv10" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_date.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/gline_center"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      app:layout_constraintGuide_percent="0.5" />
  <ImageView
      android:id="@id/yz_1"
      android:layout_width="212dp"
      android:layout_height="175dp"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      android:src="@mipmap/icon_room_date_yz4"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintEnd_toEndOf="@id/amv2"
      app:layout_constraintStart_toStartOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <ImageView
      android:id="@id/yz_2"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv4"
      app:layout_constraintEnd_toEndOf="@id/amv5"
      app:layout_constraintStart_toStartOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <ImageView
      android:id="@id/yz_3"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv6"
      app:layout_constraintDimensionRatio="172:143"
      app:layout_constraintEnd_toEndOf="@id/amv7"
      app:layout_constraintStart_toStartOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <ImageView
      android:id="@id/yz_4"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:background="@color/black /* #FF000000 */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/icon_room_date_yz1"
      app:layout_constraintBottom_toBottomOf="@id/amv8"
      app:layout_constraintEnd_toEndOf="@id/amv9"
      app:layout_constraintStart_toStartOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <ImageView
      android:id="@id/yz_5"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:background="@color/black /* #FF000000 */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/icon_room_date_yz2"
      app:layout_constraintBottom_toBottomOf="@id/amv10"
      app:layout_constraintEnd_toEndOf="@id/amv11"
      app:layout_constraintStart_toStartOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv10" />
  <ImageView
      android:id="@id/yz_6"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:background="@color/black /* #FF000000 */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/icon_room_date_yz3"
      app:layout_constraintBottom_toBottomOf="@id/amv12"
      app:layout_constraintEnd_toEndOf="@id/amv13"
      app:layout_constraintStart_toStartOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <ImageView
      android:id="@id/yz_7"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:background="@color/black /* #FF000000 */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/icon_room_date_yz4"
      app:layout_constraintBottom_toBottomOf="@id/amv14"
      app:layout_constraintEnd_toEndOf="@id/amv15"
      app:layout_constraintStart_toStartOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv14" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_98 /* 98dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_98 /* 98dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="@id/amv2"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_38 /* 38dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_38 /* 38dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/gline_center"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_38 /* 38dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toEndOf="@id/gline_center"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_38 /* 38dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/gline_center"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toBottomOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toEndOf="@id/gline_center"
      app:layout_constraintTop_toBottomOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toBottomOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/gline_center"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toBottomOf="@id/amv9" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toEndOf="@id/gline_center"
      app:layout_constraintTop_toBottomOf="@id/amv10" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_30 /* 30dp */"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toBottomOf="@id/amv11" />
  <ImageView
      android:id="@id/cp_line_1"
      android:layout_width="@dimen/dp_60 /* 60dp */"
      android:layout_height="@dimen/dp_42 /* 42dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintEnd_toEndOf="@id/amv2"
      app:layout_constraintStart_toStartOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <ImageView
      android:id="@id/cp_line_2"
      android:layout_width="@dimen/dp_45 /* 45dp */"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv4"
      app:layout_constraintEnd_toEndOf="@id/amv5"
      app:layout_constraintStart_toStartOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <ImageView
      android:id="@id/cp_line_3"
      android:layout_width="@dimen/dp_45 /* 45dp */"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv6"
      app:layout_constraintEnd_toEndOf="@id/amv7"
      app:layout_constraintStart_toStartOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <ImageView
      android:id="@id/cp_line_4"
      android:layout_width="@dimen/dp_45 /* 45dp */"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv8"
      app:layout_constraintEnd_toEndOf="@id/amv9"
      app:layout_constraintStart_toStartOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <ImageView
      android:id="@id/cp_line_5"
      android:layout_width="@dimen/dp_45 /* 45dp */"
      android:layout_height="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_30 /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@i
```

### `res/layout/layout_widget_audio_micro_kalaoke_2.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_48 /* 48dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_48 /* 48dp */"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv12" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_karaoke_1.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_35 /* 35dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_35 /* 35dp */"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/karaoke_mode"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/icon_room_karaoke_mode_lyricism"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_karaoke_3.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_35 /* 35dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_35 /* 35dp */"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv2" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv4" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv8" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv12" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_motion.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.motion.widget.MotionLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/ml"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:tag="layout/layout_widget_audio_micro_motion_0"
    android:clipChildren="false"
    app:layoutDescription="@xml/scene_audio_mic">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioBirthdayDecView
      android:id="@id/birthday_dec"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintLeft_toLeftOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageView
      android:id="@id/yz_1"
      android:layout_width="212dp"
      android:layout_height="175dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintEnd_toEndOf="@id/amv2"
      app:layout_constraintStart_toStartOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <ImageView
      android:id="@id/yz_2"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv4"
      app:layout_constraintEnd_toEndOf="@id/amv5"
      app:layout_constraintStart_toStartOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv4" />
  <ImageView
      android:id="@id/yz_3"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="0dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv6"
      app:layout_constraintDimensionRatio="172:143"
      app:layout_constraintEnd_toEndOf="@id/amv7"
      app:layout_constraintStart_toStartOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <ImageView
      android:id="@id/yz_4"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv8"
      app:layout_constraintEnd_toEndOf="@id/amv9"
      app:layout_constraintStart_toStartOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv8" />
  <ImageView
      android:id="@id/yz_5"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv10"
      app:layout_constraintEnd_toEndOf="@id/amv11"
      app:layout_constraintStart_toStartOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv10" />
  <ImageView
      android:id="@id/yz_6"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv12"
      app:layout_constraintEnd_toEndOf="@id/amv13"
      app:layout_constraintStart_toStartOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv12" />
  <ImageView
      android:id="@id/yz_7"
      android:layout_width="@dimen/dp_160 /* 160dp */"
      android:layout_height="133dp"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv14"
      app:layout_constraintEnd_toEndOf="@id/amv15"
      app:layout_constraintStart_toStartOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv14" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv0"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv3"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv8"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintStart_toEndOf="@id/amv7"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv16"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv17"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv17"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv18"
      app:layout_constraintStart_toEndOf="@id/amv16"
      app:layout_constraintTop_toTopOf="@id/amv16" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv18"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv19"
      app:layout_constraintStart_toEndOf="@id/amv17"
      app:layout_constraintTop_toTopOf="@id/amv16" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv19"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv20"
      app:layout_constraintStart_toEndOf="@id/amv18"
      app:layout_constraintTop_toTopOf="@id/amv16" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv20"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv19"
      app:layout_constraintTop_toTopOf="@id/amv16" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv21"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv22"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv16" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv22"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv23"
      app:layout_constraintStart_toEndOf="@id/amv21"
      app:layout_constraintTop_toTopOf="@id/amv21" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv23"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv24"
      app:layout_constraintStart_toEndOf="@id/amv22"
      app:layout_constraintTop_toTopOf="@id/amv21" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv24"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv25"
      app:layout_constraintStart_toEndOf="@id/amv23"
      app:layout_constraintTop_toTopOf="@id/amv21" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv25"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv24"
      app:layout_constraintTop_toTopOf="@id/amv21" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv26"
      android:layout_width="0d
```

### `res/layout/layout_widget_audio_micro_normal.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv3"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv8"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv7"
      app:layout_constraintTop_toTopOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv5" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv9" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv9" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv9" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_normal15.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv3"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv7"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv8"
      app:layout_constraintStart_toEndOf="@id/amv6"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintStart_toEndOf="@id/amv7"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv6" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_108 /* 108dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv11" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_normal30.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:background="@color/black_transparent_20 /* #33000000 */"
      app:layout_constraintEnd_toStartOf="@id/amv2"
      app:layout_constraintHorizontal_chainStyle="spread"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv3"
      app:layout_constraintStart_toEndOf="@id/amv1"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintStart_toEndOf="@id/amv2"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintEnd_toStartOf="@id/amv8"
      app:layout_constraintHorizontal_chainStyle="spread"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintStart_toEndOf="@id/amv7"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv11"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintStart_toEndOf="@id/amv10"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintHorizontal_chainStyle="spread"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv15"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv15"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv16"
      app:layout_constraintStart_toEndOf="@id/amv14"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv16"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv17"
      app:layout_constraintStart_toEndOf="@id/amv15"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv17"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv18"
      app:layout_constraintStart_toEndOf="@id/amv16"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv18"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv17"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv19"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintEnd_toStartOf="@id/amv20"
      app:layout_constraintHorizontal_chainStyle="spread"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv13" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv20"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv21"
      app:layout_constraintStart_toEndOf="@id/amv19"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv21"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv22"
      app:layout_constraintStart_toEndOf="@id/amv20"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv22"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv23"
      app:layout_constraintStart_toEndOf="@id/amv21"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv23"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv24"
      app:layout_constraintStart_toEndOf="@id/amv22"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv24"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv23"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv25"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintEnd_toStartOf="@id/amv26"
      app:layout_constraintHorizontal_chainStyle="spread"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/amv19" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv26"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv27"
      app:layout_constraintStart_toEndOf="@id/amv25"
      app:layout_constraintTop_toTopOf="@id/amv25" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv27"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv28"
      app:layout_constraintStart_toEndOf="@id/amv26"
      app:layout_constraintTop_toTopOf="@id/amv25" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv28"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv29"
      app:layout_constraintStart_toEndOf="@id/amv27"
      app:layout_constraintTop_toTopOf="@id/amv25" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv29"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toStartOf="@id/amv30"
      app:layout_constraintStart_toEndOf="@id/amv28"
      app:layout_constraintTop_toTopOf="@id/amv25" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv30"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_96 /* 96dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv29"
      app:layout_constraintTop_toTopOf="@id/amv25" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_audio_micro_pair.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv2"
      android:layout_width="@dimen/dp_107 /* 107dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv1"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_35 /* 35dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv3"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv4"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv1" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv4"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv5"
      app:layout_constraintStart_toEndOf="@id/amv3"
      app:layout_constraintTop_toTopOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv5"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv6"
      app:layout_constraintStart_toEndOf="@id/amv4"
      app:layout_constraintTop_toTopOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv6"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv5"
      app:layout_constraintTop_toTopOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv7"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv8"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv3" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv8"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv9"
      app:layout_constraintStart_toEndOf="@id/amv7"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv9"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv10"
      app:layout_constraintStart_toEndOf="@id/amv8"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv10"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv9"
      app:layout_constraintTop_toTopOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv11"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toStartOf="@id/amv12"
      app:layout_constraintHorizontal_chainStyle="spread_inside"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/amv7" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv12"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv13"
      app:layout_constraintStart_toEndOf="@id/amv11"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv13"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toStartOf="@id/amv14"
      app:layout_constraintStart_toEndOf="@id/amv12"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioMicView
      android:id="@id/amv14"
      android:layout_width="@dimen/dp_80 /* 80dp */"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/amv13"
      app:layout_constraintTop_toTopOf="@id/amv11" />
  <TextView
      android:id="@id/btn_rule"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_28 /* 28dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bitmap_room_pair_rule"
      android:text="@string/medal_rule_title /* "Rule" */"
      android:paddingStart="@dimen/dp_10 /* 10dp */"
      android:paddingEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/amv1"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.AudioPairConsoleView
      android:id="@id/pair_console"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginEnd="@dimen/dp_30 /* 30dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_widget_multi_audio_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:animateLayoutChanges="true">
  <androidx.constraintlayout.widget.ConstraintLayout
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_multi_audio_micro_0"
      android:clipChildren="false">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:id="@id/content_info"
        android:layout_width="0dp"
        android:layout_height="@dimen/dp_72 /* 72dp */"
        android:layout_marginEnd="@dimen/dp_78 /* 78dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent">
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/tv_info_content"
          android:layout_width="0dp"
          android:layout_height="@dimen/dp_48 /* 48dp */"
          android:layout_marginStart="@dimen/dp_16 /* 16dp */"
          app:d_radius="@dimen/dp_24 /* 24dp */"
          app:drawableType="shape"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="@id/content_middle"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent"
          app:solidColor="@color/black_transparent_20 /* #33000000 */" />
      <com.kiyo.mobile.room.avroom.widget.micro.VipMicroWaveView
          android:id="@id/wave_view"
          android:layout_width="@dimen/dp_72 /* 72dp */"
          android:layout_height="@dimen/dp_72 /* 72dp */"
          android:layout_gravity="center"
          android:visibility="gone"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="@id/iv_avatar"
          app:layout_constraintStart_toStartOf="@id/iv_avatar"
          app:layout_constraintTop_toTopOf="parent" />
      <com.kiyo.mobile.room.avroom.widget.micro.SvgaMicroWaveView
          android:id="@id/svga_wave"
          android:layout_width="@dimen/dp_72 /* 72dp */"
          android:layout_height="@dimen/dp_72 /* 72dp */"
          android:visibility="gone"
          android:scaleType="fitCenter"
          android:adjustViewBounds="true"
          app:autoPlay="true"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="@id/iv_avatar"
          app:layout_constraintStart_toStartOf="@id/iv_avatar"
          app:layout_constraintTop_toTopOf="parent"
          app:loopCount="0" />
      <com.kiyo.mobile.ui.widget.WearPreviewView
          android:id="@id/iv_avatar"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:layout_gravity="center"
          android:layout_marginStart="@dimen/dp_8 /* 8dp */"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
          android:id="@id/iv_face_frame"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:scaleType="centerInside"
          android:layout_marginStart="@dimen/dp_8 /* 8dp */"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
          android:id="@id/iv_online_state"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:visibility="gone"
          android:layout_marginTop="@dimen/dp_4 /* 4dp */"
          android:src="@mipmap/ic_owner_offline_state"
          android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
          app:layout_constraintEnd_toEndOf="@id/iv_avatar"
          app:layout_constraintTop_toTopOf="@id/iv_avatar" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:id="@id/content_middle"
          android:layout_width="0dp"
          android:layout_height="wrap_content"
          android:paddingEnd="@dimen/dp_12 /* 12dp */"
          android:layout_marginStart="@dimen/dp_76 /* 76dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_info_content"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintHorizontal_bias="0"
          app:layout_constraintHorizontal_chainStyle="packed"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="@id/tv_info_content"
          app:layout_constraintWidth_max="wrap">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_room_title"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textStyle="bold"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:ellipsize="marquee"
            android:focusable="true"
            android:focusableInTouchMode="true"
            android:minWidth="@dimen/dp_55 /* 55dp */"
            android:text="@string/app_name /* "Kiyo" */"
            android:singleLine="true"
            android:drawablePadding="@dimen/dp_8 /* 8dp */"
            android:marqueeRepeatLimit="-1"
            android:textDirection="locale"
            android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
            app:autoSizeMaxTextSize="@dimen/dp_16 /* 16dp */"
            app:autoSizeMinTextSize="@dimen/dp_14 /* 14dp */"
            app:autoSizeTextType="uniform"
            app:layout_constrainedWidth="true"
            app:layout_constraintBottom_toTopOf="@id/tv_room_uid"
            app:layout_constraintEnd_toStartOf="@id/iv_follow"
            app:layout_constraintHorizontal_bias="0"
            app:layout_constraintHorizontal_chainStyle="packed"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_goneMarginEnd="@dimen/dp_20 /* 20dp */" />
        <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
            android:id="@id/iv_follow"
            android:layout_width="@dimen/dp_18 /* 18dp */"
            android:layout_height="@dimen/dp_18 /* 18dp */"
            android:visibility="gone"
            android:src="@drawable/selector_room_video_attention_btn"
            android:scaleType="fitCenter"
            android:contentDescription="@null"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toEndOf="@id/tv_room_title"
            app:layout_constraintTop_toTopOf="parent" />
        <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
            android:id="@id/iv_room_level"
            android:layout_width="wrap_content"
            android:layout_height="@dimen/dp_18 /* 18dp */"
            android:visibility="gone"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toStartOf="@id/tv_room_uid"
            app:layout_constraintHorizontal_bias="0"
            app:layout_constraintHorizontal_chainStyle="packed"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_room_title" />
        <com.kiyo.mobile.ui.widget.PrettyIDView
            android:id="@id/tv_room_uid"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:ellipsize="marquee"
            android:focusable="true"
            android:focusableInTouchMode="true"
            android:minWidth="@dimen/dp_55 /* 55dp */"
            android:singleLine="true"
            android:marqueeRepeatLimit="-1"
            android:layout_marginStart="@dimen/dp_3 /* 3dp */"
            app:layout_constrainedWidth="true"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toEndOf="@id/iv_room_level"
            app:layout_constraintTop_toBottomOf="@id/tv_room_title"
            app:layout_goneMarginStart="@dimen/dp_0 /* 0dp */"
            app:piv_noLevelColor="#ffd0bde5" />
      </androidx.constraintlayout.widget.ConstraintLayout>
    </androidx.constraintlayout.widget.ConstraintLayout>
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/tv_contribute_num"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:textSize="@dimen/dp_12 /* 12dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:paddingLeft="@dimen/dp_10 /* 10dp */"
        android:paddingRight="@dimen/dp_10 /* 10dp */"
        android:layout_marginTop="@dimen/dp_8 /* 8dp */"
        android:minWidth="@dimen/dp_55 /* 55dp */"
        android:text="0"
        android:lines="1"
        android:drawablePadding="@dimen/dp_4 /* 4dp */"
        android:drawableStart="@mipmap/ic_audio_room_diamond"
        android:textDirection="locale"
        android:layout_marginStart="@dimen/dp_8 /* 8dp */"
        android:paddingHorizontal="@dimen/dp_10 /* 10dp */"
        app:d_radius="@dimen/dp_15 /* 15dp */"
        app:drawableType="shape"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/content_info"
        app:solidColor="@color/black_transparent_20 /* #33000000 */" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/tv_hour"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:textSize="@dimen/dp_12 /* 12dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:paddingLeft="@dimen/dp_8 /* 8dp */"
        android:paddingRight="@dimen/dp_8 /* 8dp */"
        android:layout_marginTop="@dimen/dp_8 /* 8dp */"
        android:minWidth="@dimen/dp_70 /* 70dp */"
        android:text="50+"
        android:drawablePadding="@dimen/dp_4 /* 4dp */"
        android:drawableStart="@mipmap/ic__audio_room_hour"
        android:drawableEnd="@drawable/bitmap_ic_room_video_contribute"
        android:textDirection="locale"
        android:layout_marginStart="@dimen/dp_8 /* 8dp */"
        android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
        app:d_radius="@dimen/dp_15 /* 15dp */"
        app:drawableType="shape"
        app:layout_constraintStart_toEndOf="@id/tv_contribute_num"
        app:layout_constraintTop_toBottomOf="@id/content_info"
        app:solidColor="@color/black_transparent_20 /* #33000000 */" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_anchor_mission_lv"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:layout_marginTop="@dimen/dp_8 /* 8dp */"
        android:layout_marginStart="@dimen/dp_8 /* 8dp */"
        app:layout_constraintStart_toEndOf="@id/tv_hour"
        app:layout_constraintTop_toBottomOf="@id/content_info" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_operate"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:layout_marginTop="@dimen/dp_24 /* 24dp */"
        android:src="@mipmap/icon_room_action"
        android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_room_notice"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:visibility="gone"
        android:layout_marginTop="@dimen/dp_24 /* 24dp */"
        android:src="@mipmap/icon_room_notice"
        android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
        app:layout_constraintEnd_toStartOf="@id/iv_operate"
        app:layout_constraintTop_toTopOf="parent" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_room_apply_up_mic"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:visib
```

### `res/layout/layout_widget_pk_micro_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/video_micro_view_bg /* #FF303430 */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_blur_avatar"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_pk_micro_item_0"
      android:visibility="gone"
      android:scaleType="centerCrop" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_1"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar, tv_nick, tv_competitor" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="@dimen/dp_70 /* 70dp */"
      android:tag="layout/layout_widget_pk_micro_item_2"
      android:padding="@dimen/dp_half /* 0.5dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_nick"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="@color/white /* #FFFFFFFF */"
      app:strokeWidth="@dimen/dp_1 /* 1dp */" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center_horizontal"
      android:tag="layout/layout_widget_pk_micro_item_3"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_competitor"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_competitor"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center_horizontal"
      android:tag="layout/layout_widget_pk_micro_item_4"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:text="@string/pk_competitor /* "PK competitor" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_background"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_5"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_background, iv_background_state" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_background"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_pk_micro_item_6"
      android:scaleType="centerCrop" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_background_state"
      android:layout_width="@dimen/dp_56 /* 56dp */"
      android:layout_height="@dimen/dp_61 /* 61dp */"
      android:tag="layout/layout_widget_pk_micro_item_7"
      android:src="@mipmap/ic_room_slave_anchor_level"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_detail"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_8"
      android:visibility="gone"
      app:constraint_referenced_ids="dt_background, iv_detail_avatar, tv_detail_nick, iv_follow" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_background"
      android:layout_width="@dimen/dp_95 /* 95dp */"
      android:layout_height="@dimen/dp_26 /* 26dp */"
      android:tag="layout/layout_widget_pk_micro_item_9"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:layout_marginBottom="@dimen/dp_11 /* 11dp */"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/black_transparent_30 /* #4D000000 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_detail_avatar"
      android:layout_width="@dimen/dp_16 /* 16dp */"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:tag="layout/layout_widget_pk_micro_item_10"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintStart_toStartOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_detail_nick"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:tag="layout/layout_widget_pk_micro_item_11"
      android:layout_marginLeft="@dimen/dp_3 /* 3dp */"
      android:layout_marginRight="@dimen/dp_3 /* 3dp */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintStart_toEndOf="@id/iv_detail_avatar"
      app:layout_constraintTop_toTopOf="@id/dt_background"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_follow"
      android:layout_width="@dimen/dp_20 /* 20dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:tag="layout/layout_widget_pk_micro_item_12"
      android:src="@drawable/selector_room_video_attention_btn"
      android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintEnd_toEndOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.kiyo.mobile.room.avroom.widget.pk.PkContributeView
      android:id="@id/rv_left_list"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:orientation="horizontal"
      android:tag="layout/layout_widget_pk_micro_item_13"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:overScrollMode="never"
      android:layout_marginStart="@dimen/dp_1 /* 1dp */"
      app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:pk_gravity="START" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_result_left"
      android:layout_width="@dimen/dp_50 /* 50dp */"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:tag="layout/layout_widget_pk_micro_item_14"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_2 /* 2dp */"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toTopOf="@id/rv_left_list"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_result_right"
      android:layout_width="@dimen/dp_50 /* 50dp */"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:tag="layout/layout_widget_pk_micro_item_15"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_2 /* 2dp */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toTopOf="@id/rv_right_list"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.pk.PkContributeView
      android:id="@id/rv_right_list"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:orientation="horizontal"
      android:tag="layout/layout_widget_pk_micro_item_16"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:overScrollMode="never"
      android:layout_marginEnd="@dimen/dp_1 /* 1dp */"
      app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:pk_gravity="END" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_state"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_17"
      android:padding="@dimen/dp_6 /* 6dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_2 /* 2dp */"
      android:src="@mipmap/ic_solo_room_pk_open_mic"
      android:layout_marginEnd="@dimen/dp_9 /* 9dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_background" />
</merge>
```

### `res/layout/layout_widget_room_game_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_default_background"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_room_game_micro_0"
      android:src="@mipmap/bg_room_audio_default"
      android:scaleType="centerCrop"
      android:contentDescription="@null" />
  <ViewFlipper
      android:id="@id/view_flipper"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_room_game_micro_1"
      android:visibility="gone"
      android:inAnimation="@anim/anim_fade_in"
      android:outAnimation="@anim/anim_fade_out"
      android:flipInterval="5000"
      android:contentDescription="@null" />
</merge>
```

### `res/layout/list_item_attention_ordinary_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <View
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:background="@drawable/shape_white_r_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_toEndOf="@id/imageView"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_attention_premium_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintDimensionRatio="346:72"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_marginEnd="@dimen/dp_100 /* 100dp */"
      android:layout_toEndOf="@id/imageView"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_fan_ordinary_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <View
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:background="@drawable/shape_white_r_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_toEndOf="@id/imageView"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toStartOf="@id/btn_attention"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/btn_attention"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:paddingLeft="@dimen/dp_10 /* 10dp */"
      android:paddingRight="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/ic_user_info_attentioned"
      android:paddingHorizontal="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_fan_premium_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintDimensionRatio="346:72"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_toEndOf="@id/imageView"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toStartOf="@id/btn_attention"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/btn_attention"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_user_info_add_attention"
      android:paddingStart="@dimen/dp_10 /* 10dp */"
      android:paddingEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_friend_ordinary_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <View
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:background="@drawable/shape_white_r_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_toEndOf="@id/imageView"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_friend_premium_seat.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/dp_15 /* 15dp */"
    android:paddingTop="@dimen/dp_5 /* 5dp */"
    android:paddingRight="@dimen/dp_15 /* 15dp */"
    android:paddingBottom="@dimen/dp_5 /* 5dp */"
    android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
    android:paddingVertical="@dimen/dp_5 /* 5dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintDimensionRatio="346:72"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/imageView"
      android:layout_width="@dimen/dp_52 /* 52dp */"
      android:layout_height="@dimen/dp_52 /* 52dp */"
      android:layout_marginTop="@dimen/dp_10 /* 10dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      android:src="@mipmap/nim_avatar_default"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginVertical="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_userName"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_16 /* 16sp */"
      android:textColor="#ff383950"
      android:ellipsize="end"
      android:lines="1"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_marginEnd="@dimen/dp_100 /* 100dp */"
      android:layout_toEndOf="@id/imageView"
      app:layout_constraintBottom_toBottomOf="@id/imageView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/imageView"
      app:layout_constraintTop_toTopOf="@id/imageView" />
  <com.kiyo.mobile.ui.home.widget.DynamicView
      android:id="@id/dv_onLive"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:dynamic_background_resource="@drawable/shape_rank_online_item"
      app:dynamic_text_color="#fff2475c"
      app:layout_constraintCircle="@id/imageView"
      app:layout_constraintCircleAngle="180"
      app:layout_constraintCircleRadius="@dimen/dp_26 /* 26dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/list_item_guest_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:tag="layout/list_item_guest_micro_0"
    android:clipChildren="false">
  <androidx.legacy.widget.Space
      android:id="@id/wave_space"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.VipMicroWaveView
      android:id="@id/wave_view"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_gravity="center"
      android:visibility="gone"
      android:layout_centerHorizontal="true"
      app:layout_constraintBottom_toBottomOf="@id/wave_space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/wave_space" />
  <com.kiyo.mobile.room.avroom.widget.micro.SvgaMicroWaveView
      android:id="@id/svga_wave"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:visibility="gone"
      android:scaleType="fitCenter"
      android:adjustViewBounds="true"
      app:autoPlay="true"
      app:layout_constraintBottom_toBottomOf="@id/wave_space"
      app:layout_constraintTop_toTopOf="@id/wave_space"
      app:loopCount="0" />
  <androidx.legacy.widget.Space
      android:id="@id/iv_space"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/wave_space"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/wave_space"
      app:layout_constraintStart_toStartOf="@id/wave_space"
      app:layout_constraintTop_toTopOf="@id/wave_space"
      app:layout_constraintWidth_percent="0.63" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/avatar"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space"
      app:layout_constraintStart_toStartOf="@id/iv_space"
      app:layout_constraintTop_toTopOf="@id/iv_space" />
  <RelativeLayout
      android:id="@id/g1"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space"
      app:layout_constraintStart_toStartOf="@id/iv_space"
      app:layout_constraintTop_toTopOf="@id/iv_space">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_mic_gender"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:src="@mipmap/ic_room_male"
        android:scaleType="centerCrop" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/tv_mic_index"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_8 /* 8dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_alignParentBottom="true" />
  </RelativeLayout>
  <View
      android:id="@id/blank_wear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/wave_space"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/wave_space"
      app:layout_constraintStart_toStartOf="@id/wave_space"
      app:layout_constraintTop_toTopOf="@id/wave_space"
      app:layout_constraintWidth_percent="0.85" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_headwear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/blank_wear"
      app:layout_constraintEnd_toEndOf="@id/blank_wear"
      app:layout_constraintStart_toStartOf="@id/blank_wear"
      app:layout_constraintTop_toTopOf="@id/blank_wear" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/svga_wear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="@id/blank_wear"
      app:layout_constraintEnd_toEndOf="@id/blank_wear"
      app:layout_constraintStart_toStartOf="@id/blank_wear"
      app:layout_constraintTop_toTopOf="@id/blank_wear" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/up_image"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:src="@mipmap/icon_room_up_micro"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space"
      app:layout_constraintStart_toStartOf="@id/iv_space"
      app:layout_constraintTop_toTopOf="@id/iv_space" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/lock_image"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      android:src="@mipmap/icon_room_lock_micro"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space"
      app:layout_constraintStart_toStartOf="@id/iv_space"
      app:layout_constraintTop_toTopOf="@id/iv_space" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/mute_image"
      android:layout_width="@dimen/dp_15 /* 15dp */"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:background="@drawable/icon_room_mute_micro"
      android:visibility="invisible"
      android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/g2"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_space"
      app:layout_constraintEnd_toEndOf="@id/iv_space"
      app:layout_constraintStart_toStartOf="@id/iv_space"
      app:layout_constraintTop_toTopOf="@id/iv_space">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_noble_frame"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:visibility="gone"
        android:scaleType="fitCenter"
        app:layout_constraintDimensionRatio="1:1"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintWidth_percent="0.47" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <ImageView
      android:id="@id/iv_owner"
      android:layout_width="@dimen/dp_14 /* 14dp */"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:visibility="gone"
      app:layout_constraintStart_toStartOf="@id/blank_wear"
      app:layout_constraintTop_toTopOf="@id/blank_wear" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/nick_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/nick"
      app:layout_constraintEnd_toEndOf="@id/nick"
      app:layout_constraintStart_toStartOf="@id/nick"
      app:layout_constraintTop_toTopOf="@id/nick"
      app:solidColor="@color/white_alpha_60 /* #99FFFFFF */" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/nick"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:ellipsize="marquee"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_3 /* 3dp */"
      android:paddingRight="@dimen/dp_3 /* 3dp */"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:visibility="gone"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:lines="1"
      android:singleLine="true"
      android:marqueeRepeatLimit="-1"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      android:paddingHorizontal="@dimen/dp_3 /* 3dp */"
      app:layout_constraintTop_toBottomOf="@id/blank_wear" />
  <TextView
      android:id="@id/tv_mic_position"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white_op_60 /* #99FFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_3 /* 3dp */"
      android:paddingRight="@dimen/dp_3 /* 3dp */"
      android:visibility="gone"
      android:lines="1"
      android:includeFontPadding="false"
      android:paddingHorizontal="@dimen/dp_3 /* 3dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/blank_wear"
      app:layout_constraintWidth_max="wrap" />
  <View
      android:id="@id/blank_nick"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      app:layout_constraintTop_toBottomOf="@id/blank_wear" />
  <View
      android:id="@id/blank_charm"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:layout_marginTop="@dimen/dp_3 /* 3dp */"
      app:layout_constraintTop_toBottomOf="@id/blank_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/charm_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/blank_charm"
      app:layout_constraintEnd_toEndOf="@id/charm_tv"
      app:layout_constraintStart_toStartOf="@id/charm_iv"
      app:layout_constraintTop_toTopOf="@id/blank_charm"
      app:solidColor="@color/white_alpha_60 /* #99FFFFFF */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/charm_iv"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/mic_glamour"
      android:paddingStart="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/blank_charm"
      app:layout_constraintEnd_toStartOf="@id/charm_tv"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/blank_charm" />
  <TextView
      android:id="@id/charm_tv"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:paddingLeft="@dimen/dp_3 /* 3dp */"
      android:paddingTop="@dimen/dp_2 /* 2dp */"
      android:paddingRight="@dimen/dp_3 /* 3dp */"
      android:paddingBottom="@dimen/dp_2 /* 2dp */"
      android:maxLines="1"
      android:layout_centerHorizontal="true"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_3 /* 3dp */"
      android:paddingVertical="@dimen/dp_2 /* 2dp */"
      app:autoSizeMaxTextSize="@dimen/dp_9 /* 9dp */"
      app:autoSizeMinTextSize="@dimen/dp_7 /* 7dp */"
      app:autoSizeTextType="uniform"
      app:layout_constraintBottom_toBottomOf="@id/blank_charm"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/charm_iv"
      app:layout_
```

### `res/layout/multi_normal_micro_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:tag="layout/multi_normal_micro_item_0"
    android:padding="@dimen/dp_half /* 0.5dp */"
    android:layoutDirection="0">
  <FrameLayout
      android:id="@id/video_container"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:background="@color/transparent /* #00000000 */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/space"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintDimensionRatio="1:1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/up_image"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_up_micro"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/lock_image"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_lock_micro"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_loading"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_transition, iv_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_transition"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_57 /* 57dp */"
      android:layout_height="@dimen/dp_57 /* 57dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_headwear"
      android:layout_width="@dimen/dp_76 /* 76dp */"
      android:layout_height="@dimen/dp_76 /* 76dp */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/svga_wear"
      android:layout_width="@dimen/dp_76 /* 76dp */"
      android:layout_height="@dimen/dp_76 /* 76dp */"
      android:visibility="gone"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_background"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_background, iv_background_state" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_background"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_background_state"
      android:layout_width="@dimen/dp_56 /* 56dp */"
      android:layout_height="@dimen/dp_61 /* 61dp */"
      android:src="@mipmap/ic_room_slave_anchor_level"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_info_mask, tv_nick, tv_diamond_count" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_info_mask"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_multi_micro_item_mask"
      android:scaleType="fitCenter"
      android:adjustViewBounds="true"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="left"
      android:layout_marginLeft="@dimen/dp_6 /* 6dp */"
      android:layout_marginRight="@dimen/dp_6 /* 6dp */"
      android:layout_marginBottom="@dimen/dp_4 /* 4dp */"
      android:layout_marginHorizontal="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_diamond_count"
      app:layout_constraintEnd_toStartOf="@id/rv_contribute"
      app:layout_constraintStart_toStartOf="@id/tv_diamond_count" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_diamond_count"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_8 /* 8dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/dp_6 /* 6dp */"
      android:drawablePadding="@dimen/dp_2 /* 2dp */"
      android:drawableStart="@mipmap/ic_video_room_diamond"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintStart_toStartOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.multi.MultiContributeView
      android:id="@id/rv_contribute"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:orientation="horizontal"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_6 /* 6dp */"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_close_micro_state"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:src="@mipmap/ic_multi_micro_item_close_micro"
      android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_micro_dynamic"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:src="@drawable/multi_micro_dynamic"
      android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_strike"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/transparent /* #00000000 */"
      app:strikeColor="@color/color_ffff4a72 /* #FFFF4A72 */"
      app:strikeWidth="@dimen/dp_half /* 0.5dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_host_tab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_6 /* 6dp */"
      android:paddingTop="@dimen/dp_2 /* 2dp */"
      android:paddingRight="@dimen/dp_6 /* 6dp */"
      android:paddingBottom="@dimen/dp_2 /* 2dp */"
      android:visibility="gone"
      android:text="@string/host /* "Host" */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_6 /* 6dp */"
      android:paddingVertical="@dimen/dp_2 /* 2dp */"
      app:drawableType="shape"
      app:endColor="@color/color_ffff7a7a /* #FFFF7A7A */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:rightBottomRadius="@dimen/dp_4 /* 4dp */"
      app:startColor="@color/color_ffff4a72 /* #FFFF4A72 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_guest_tab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_12 /* 12dp */"
      android:paddingTop="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_12 /* 12dp */"
      android:paddingBottom="@dimen/dp_4 /* 4dp */"
      android:visibility="gone"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_12 /* 12dp */"
      android:paddingVertical="@dimen/dp_4 /* 4dp */"
      app:drawableType="shape"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:rightBottomRadius="@dimen/dp_4 /* 4dp */"
      app:solidColor="@color/black_transparent_14 /* #24000000 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_room_bottom_function.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center_horizontal"
    android:orientation="vertical">
  <ImageView
      android:id="@id/iv_bottom_function"
      android:layout_width="@dimen/dp_48 /* 48dp */"
      android:layout_height="@dimen/dp_48 /* 48dp */"
      android:src="@mipmap/ic_private_chat"
      android:layout_marginStart="8dp"
      android:layout_marginEnd="8dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <ImageView
      android:id="@id/iv_room_msg_mark"
      android:layout_width="8dp"
      android:layout_height="8dp"
      android:visibility="gone"
      android:layout_marginTop="12dp"
      android:src="@mipmap/ic_room_msg_mark"
      android:layout_marginStart="18dp"
      android:layout_alignParentEnd="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_bias="0.506"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_bottom_function"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:layout_marginStart="8dp"
      android:layout_marginEnd="8dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_bottom_function" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_game_room_bottom_view.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_55 /* 55dp */"
    android:gravity="center_vertical">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/icon_room_send_msg"
      android:layout_width="@dimen/dp_38 /* 38dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_game_room_bottom_view_0"
      android:src="@mipmap/ic_room_msg"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/icon_room_send_gift"
      android:layout_width="@dimen/dp_46 /* 46dp */"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:tag="layout/layout_game_room_bottom_view_1"
      android:contentDescription="@null"
      app:autoPlay="true"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:loopCount="0"
      app:source="roomGift/ic_room_gift.svga" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/icon_room_private_chat"
      android:layout_width="@dimen/dp_38 /* 38dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_game_room_bottom_view_2"
      android:src="@mipmap/icon_private_chat"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/rl_room_operate"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_msg_count"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:tag="layout/layout_game_room_bottom_view_3"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_16 /* 16dp */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:d_radius="@dimen/dp_50 /* 50dp */"
      app:drawableType="shape"
      app:layout_constraintCircle="@id/icon_room_private_chat"
      app:layout_constraintCircleAngle="45"
      app:layout_constraintCircleRadius="@dimen/dp_22 /* 22dp */"
      app:solidColor="@color/color_FF495C /* #FFFF495C */"
      app:strikeColor="@color/white /* #FFFFFFFF */"
      app:strikeWidth="@dimen/dp_1 /* 1dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/rl_room_operate"
      android:layout_width="@dimen/dp_38 /* 38dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_game_room_bottom_view_4"
      android:background="@mipmap/ic_room_video_more"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</merge>
```

### `res/layout/view_record_voice_bar.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/dp_28 /* 28dp */">
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bg"
      android:layout_width="0dp"
      android:layout_height="match_parent"
      app:drawableType="shape"
      app:endColor="@color/color_FF5610D4 /* #FF5610D4 */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:leftBottomRadius="@dimen/dp_14 /* 14dp */"
      app:leftTopRadius="@dimen/dp_14 /* 14dp */"
      app:startColor="@color/color_FFD456FF /* #FFD456FF */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/icon"
      android:layout_width="@dimen/dp_28 /* 28dp */"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:paddingLeft="@dimen/dp_6 /* 6dp */"
      android:paddingRight="@dimen/dp_6 /* 6dp */"
      android:src="@mipmap/ic_audio_record_bar_start"
      android:paddingHorizontal="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_start"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:visibility="gone"
      android:text="@string/record_voice_bar_start /* "Record" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/icon"
      app:layout_constraintTop_toTopOf="parent" />
  <com.kiyo.mobile.ui.widget.VoiceWaveView
      android:id="@id/voice_wave"
      android:layout_width="@dimen/dp_23 /* 23dp */"
      android:layout_height="@dimen/dp_12 /* 12dp */"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_start"
      app:layout_constraintTop_toTopOf="parent"
      app:lineColor="@color/ps_color_white /* #FFFFFFFF */"
      app:lineSpace="3dp"
      app:lineWidth="2dp"
      app:waveMode="left_right" />
  <TextView
      android:id="@id/tv_time"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/voice_wave"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_edit"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:visibility="gone"
      android:text="@string/record_voice_bar_edit /* "Edit" */"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_time"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/blank_end"
      android:layout_width="@dimen/dp_10 /* 10dp */"
      android:layout_height="match_parent"
      app:layout_constraintStart_toEndOf="@id/tv_edit" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/activity_room_setting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_setting_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasRightTitle="true"
      app:rightTitle="@string/save /* "Save" */"
      app:rightTitleColor="@color/color_bt_text /* #FFB96A1B */"
      app:rightTitleSize="@dimen/dp_17 /* 17dp */"
      app:title="@string/room_setting /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true"
      android:overScrollMode="never">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="wrap_content">
      <View
          android:id="@id/bg1"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/pwd_text"
          app:layout_constraintTop_toTopOf="@id/name_text" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/name_text"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/color_666666 /* #FF666666 */"
          android:gravity="center"
          android:layout_marginTop="@dimen/dp_14 /* 14dp */"
          android:text="@string/room_name /* "Room name" */"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/name_edit"
          android:layout_width="0dp"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:textColorHint="@color/text_color_secondary /* #FF999999 */"
          android:background="@null"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:hint="@string/please_set_room_title /* "Please set the room title" */"
          android:maxLength="15"
          android:textCursorDrawable="@null"
          android:layout_marginStart="15dp"
          android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
          android:layout_toEndOf="@id/name_text"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/name_text"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toEndOf="@id/name_text"
          app:layout_constraintTop_toTopOf="@id/name_text" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/name_text" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/pwd_text"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textSize="14dp"
          android:textColor="@color/color_666666 /* #FF666666 */"
          android:gravity="center"
          android:text="@string/password /* "Password" */"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/name_text" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/pwd_edit"
          android:layout_width="0dp"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:textColorHint="@color/text_color_secondary /* #FF999999 */"
          android:background="@null"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:hint="@string/please_set_room_password /* "Please set the room password" */"
          android:maxLength="8"
          android:inputType="number"
          android:textCursorDrawable="@null"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
          android:layout_toEndOf="@id/pwd_text"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/pwd_text"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toEndOf="@id/pwd_text"
          app:layout_constraintTop_toTopOf="@id/pwd_text" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/pwd_text" />
      <View
          android:id="@id/bg2"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/rl_room_topic"
          app:layout_constraintTop_toTopOf="@id/bg_layout" />
      <View
          android:id="@id/blank"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_14 /* 14dp */"
          app:layout_constraintTop_toBottomOf="@id/pwd_text" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bg_layout"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_background /* "Theme" */"
          android:drawableEnd="@drawable/bitmap_icon_arrow_right"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/blank" />
      <View
          android:id="@id/bg_layout_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/bg_layout" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/fl_avatar_mode"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_avatar /* "Cover Photo of the Room" */"
          android:drawableEnd="@drawable/bitmap_icon_arrow_right"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/bg_layout" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/fl_avatar_mode" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_title_room_model"
          android:layout_width="0dp"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:text="@string/room_model /* "Room mode" */"
          android:layout_weight="1"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toStartOf="@id/tv_room_model"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/fl_avatar_mode" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_model"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:layout_marginEnd="@dimen/dp_18 /* 18dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toStartOf="@id/ic_room_model"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <ImageView
          android:id="@id/ic_room_model"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@drawable/bitmap_icon_arrow_right"
          android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <View
          android:id="@id/room_model_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_model" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_entry_information"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:layout_marginTop="@dimen/dp_22 /* 22dp */"
          android:text="@string/room_settings_entry_information /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_model" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_room_entry_information"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_entry_information"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toTopOf="@id/tv_room_entry_information" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_entry_information_tips"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_12 /* 12dp */"
          android:textColor="@color/color_999999 /* #FF999999 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_12 /* 12dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_settings_entry_information_tips /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/dp_4 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information" />
      <View
          android:id="@id/line_room_entry"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:layout_marginTop="@dimen/dp_18 /* 18dp */"
          app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information_tips" />
      <TextView
          android:id="@id/tv_small_gift_effect"
          android:layout_width="0dp"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:text="@string/user_is_special_effects /* "Small gift special effects" */"
          android:layout_weight="1"
          andr
```

### `res/layout/activity_room_settings_by_audience.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_settings_by_audience_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="true"
      app:title="@string/live_room_setting /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/tv_all_notices"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_62 /* 62dp */"
          android:background="@color/color_fffcfcfc /* #FFFCFCFC */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textStyle="bold"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:text="@string/room_settings_all_notices_title /* "All notifications" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
          app:layout_constraintStart_toStartOf="@id/tv_all_notices"
          app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_all_notices"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:tag="binding_1"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
          app:layout_constraintEnd_toEndOf="@id/tv_all_notices"
          app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:text="@string/room_settings_coin_return_notice /* "Lucky Gift Notification" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/view_coin_return_notice_divider"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_all_notices" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_coin_return_notice"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:tag="binding_2"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/view_coin_return_notice_divider"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_all_notices" />
      <View
          android:id="@id/view_coin_return_notice_divider"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_62 /* 62dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_all_notices" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:text="@string/room_settings_gift_announcement /* "Gift Announcement" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/view_gift_announcement_divider"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/view_coin_return_notice_divider" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_gift_announcement"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:tag="binding_3"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/view_gift_announcement_divider"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toBottomOf="@id/view_coin_return_notice_divider" />
      <View
          android:id="@id/view_gift_announcement_divider"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_62 /* 62dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/view_coin_return_notice_divider" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_entry_information"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:layout_marginTop="@dimen/dp_22 /* 22dp */"
          android:text="@string/room_settings_entry_information /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/view_gift_announcement_divider" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_room_entry_information"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:tag="binding_4"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_entry_information"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toTopOf="@id/tv_room_entry_information" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_entry_information_tips"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_12 /* 12dp */"
          android:textColor="@color/color_999999 /* #FF999999 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_12 /* 12dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_settings_entry_information_tips /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/dp_4 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information" />
      <View
          android:id="@id/view_room_entry_information_divider"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_18 /* 18dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information_tips" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_gift_effect"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_14 /* 14dp */"
          android:textColor="@color/color_333333 /* #FF333333 */"
          android:layout_marginTop="@dimen/dp_22 /* 22dp */"
          android:text="@string/room_settings_gift_effect /* "Gift special effects" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/dp_15 /* 15dp */"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/view_room_entry_information_divider" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_gift_effect"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16 /* 16dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:tag="binding_5"
          android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/dp_8 /* 8dp */"
          app:kswTextOff="@string/close_room_effect /* "OFF" */"
          app:kswTextOn="@string/open_room_effect /* "ON" */"
          app:kswThumbColor="@color/white /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_gift_effect"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toTopOf="@id/tv_gift_effect" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_gift_effect_tips"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_12 /* 12dp */"
          android:textColor="@color/color_999999 /* #FF999999 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_12 /* 12dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_settings_gift_effect_tips /* "Including gift trajectory and gift special effects." */"
          android:lineSpa
```
