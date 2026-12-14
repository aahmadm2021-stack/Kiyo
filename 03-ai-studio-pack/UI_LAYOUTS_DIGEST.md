# UI Layouts, Themes, Styles, Drawables & Design Tokens Digest — com.kiyo.mobile

## Visual Design System Snapshot — com.kiyo.mobile
- **UI Rendering Engine**: Jetpack Compose + Android XML Layouts (809 files)
- **App Theme**: `@style/MyMaterialTheme` | **App Icon**: `@mipmap/ic_launcher`
- **Dark Theme (`values-night`)**: Present
- **App XML Drawables (`<shape>/<vector>/<selector>`)**: 35 prioritized files included below

### Core Theme Palette & Typography Tokens
- `colorPrimary`: `@color/white`
- `colorPrimaryVariant`: `?attr/colorPrimary`
- `colorOnPrimary`: `@color/m3_sys_color_dark_on_primary`
- `colorSecondary`: `@color/m3_sys_color_dark_secondary`
- `colorSurface`: `@color/m3_sys_color_dark_surface`
- `android:windowBackground`: `@android:color/transparent`
- `android:statusBarColor`: `@android:color/transparent`
- `android:textColorPrimary`: `@color/black`
- `android:fontFamily`: `sans-serif-medium`
- `fontFamily`: `sans-serif-medium`


## res/values/colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <color name="GreyWhite">#FFF7F7F7</color>
  <color name="action_bar_black_title_1f1f1f">#FF1F1F1F</color>
  <color name="action_bar_black_title_color">#FF252525</color>
  <color name="appColor">#FFFED700</color>
  <color name="app_bg">#FFF0F0F0</color>
  <color name="ayp_drop_shadow">#66000000</color>
  <color name="ayp_item_selected">#90FFFFFF</color>
  <color name="ayp_menu_icons">#FF757575</color>
  <color name="ayp_menu_text">#FF222222</color>
  <color name="ayp_red">#FFF44336</color>
  <color name="back_font">#FF051B28</color>
  <color name="black">#FF000000</color>
  <color name="black_transparent_0">#00000000</color>
  <color name="black_transparent_10">#1A000000</color>
  <color name="black_transparent_14">#24000000</color>
  <color name="black_transparent_15">#26000000</color>
  <color name="black_transparent_20">#33000000</color>
  <color name="black_transparent_30">#4D000000</color>
  <color name="black_transparent_40">#66000000</color>
  <color name="black_transparent_50">#80000000</color>
  <color name="black_transparent_60">#99000000</color>
  <color name="black_transparent_80">#CD000000</color>
  <color name="black_transparent_90">#E6000000</color>
  <color name="bright_foreground_disabled_material_dark">#80FFFFFF</color>
  <color name="bright_foreground_disabled_material_light">#80000000</color>
  <color name="button_material_dark">#FF5A595B</color>
  <color name="button_material_light">#FFD6D7D7</color>
  <color name="call_notification_answer_color">#FF1D873B</color>
  <color name="call_notification_decline_color">#FFD93025</color>
  <color name="cardview_dark_background">#FF424242</color>
  <color name="cardview_light_background">#FFFFFFFF</color>
  <color name="cardview_shadow_end_color">#03000000</color>
  <color name="cardview_shadow_start_color">#37000000</color>
  <color name="colorAccent">#FF000000</color>
  <color name="colorPrimaryDark">#FFFAFAFA</color>
  <color name="color_05FFF6">#FF05FFF6</color>
  <color name="color_0DFF640A">#0DFF640A</color>
  <color name="color_1A1A1A">#FF1A1A1A</color>
  <color name="color_1A555555">#1A555555</color>
  <color name="color_1afa5e70">#1AFA5E70</color>
  <color name="color_222222">#FF222222</color>
  <color name="color_252525">#FF252525</color>
  <color name="color_2f0d78">#FF2F0D78</color>
  <color name="color_331A1A1A">#331A1A1A</color>
  <color name="color_333333">#FF333333</color>
  <color name="color_33FFBC22">#33FFBC22</color>
  <color name="color_33FFFFFF">#33FFFFFF</color>
  <color name="color_340070">#FF340070</color>
  <color name="color_383950">#FF383950</color>
  <color name="color_41FE88">#FF41FE88</color>
  <color name="color_4FFFFFFF">#4FFFFFFF</color>
  <color name="color_666666">#FF666666</color>
  <color name="color_66926619">#66926619</color>
  <color name="color_66BCC0C3">#66BCC0C3</color>
  <color name="color_7c7d7f">#FF7C7D7F</color>
  <color name="color_80333333">#80333333</color>
  <color name="color_80555555">#80555555</color>
  <color name="color_80FFFFFF">#80FFFFFF</color>
  <color name="color_8332CC">#FF8332CC</color>
  <color name="color_843804">#FF843804</color>
  <color name="color_974107">#FF974107</color>
  <color name="color_999999">#FF999999</color>
  <color name="color_99FFFFFF">#99FFFFFF</color>
  <color name="color_A8A8A8">#FFA8A8A8</color>
  <color name="color_CC333333">#CC333333</color>
  <color name="color_CCCCCC">#FFCCCCCC</color>
  <color name="color_D8281F">#FFD8281F</color>
  <color name="color_E6000000">#E6000000</color>
  <color name="color_E6BCBCBC">#E6BCBCBC</color>
  <color name="color_EEEEEE">#FFEEEEEE</color>
  <color name="color_F57495">#FFF57495</color>
  <color name="color_F6F6F6">#FFF6F6F6</color>
  <color name="color_FA5B72">#FFFA5B72</color>
  <color name="color_FA5D70">#FFFA5D70</color>
  <color name="color_FEC018">#FFFEC018</color>
  <color name="color_FF00285B">#FF00285B</color>
  <color name="color_FF003A07">#FF003A07</color>
  <color name="color_FF00520A">#FF00520A</color>
  <color name="color_FF00529B">#FF00529B</color>
  <color name="color_FF0059BD">#FF0059BD</color>
  <color name="color_FF008305">#FF008305</color>
  <color name="color_FF00C130">#FF00C130</color>
  <color name="color_FF00DBF4">#FF00DBF4</color>
  <color name="color_FF01171F">#FF01171F</color>
  <color name="color_FF0386FC">#FF0386FC</color>
  <color name="color_FF052701">#FF052701</color>
  <color name="color_FF0933B7">#FF0933B7</color>
  <color name="color_FF0A51B6">#FF0A51B6</color>
  <color name="color_FF0BC998">#FF0BC998</color>
  <color name="color_FF0C30A1">#FF0C30A1</color>
  <color name="color_FF0D213B">#FF0D213B</color>
  <color name="color_FF0F0500">#FF0F0500</color>
  <color name="color_FF110600">#FF110600</color>
  <color name="color_FF130500">#FF130500</color>
  <color name="color_FF1669CB">#FF1669CB</color>
  <color name="color_FF1D150A">#FF1D150A</color>
  <color name="color_FF261A1A">#FF261A1A</color>
  <color name="color_FF27D1AE">#FF27D1AE</color>
  <color name="color_FF280707">#FF280707</color>
  <color name="color_FF2B0707">#FF2B0707</color>
  <color name="color_FF2EC80C">#FF2EC80C</color>
  <color name="color_FF2FD4EF">#FF2FD4EF</color>
  <color name="color_FF32E6B5">#FF32E6B5</color>
  <color name="color_FF333333">#FF333333</color>
  <color name="color_FF370D00">#FF370D00</color>
  <color name="color_FF3C0C0C">#FF3C0C0C</color>
  <color name="color_FF4079FF">#FF4079FF</color>
  <color name="color_FF412403">#FF412403</color>
  <color name="color_FF44CEFF">#FF44CEFF</color>
  <color name="color_FF463BA9">#FF463BA9</color>
  <color name="color_FF495C">#FFFF495C</color>
  <color name="color_FF495C_20">#33FF495C</color>
  <color name="color_FF4B2828">#FF4B2828</color>
  <color name="color_FF502D02">#FF502D02</color>
  <color name="color_FF510C8F">#FF510C8F</color>
  <color name="color_FF518AFA">#FF518AFA</color>
  <color name="color_FF551DA7">#FF551DA7</color>
  <color name="color_FF5610D4">#FF5610D4</color>
  <color name="color_FF591F00">#FF591F00</color>
  <color name="color_FF5A00FF">#FF5A00FF</color>
  <color name="color_FF623535">#FF623535</color>
  <color name="color_FF646464">#FF646464</color>
  <color name="color_FF666666">#FF666666</color>
  <color name="color_FF671F09">#FF671F09</color>
  <color name="color_FF6862FF">#FF6862FF</color>
  <color name="color_FF6ED400">#FF6ED400</color>
  <color name="color_FF712F00">#FF712F00</color>
  <color name="color_FF71998C">#FF71998C</color>
  <color name="color_FF75470E">#FF75470E</color>
  <color name="color_FF774F34">#FF774F34</color>
  <color name="color_FF7F1313">#FF7F1313</color>
  <color name="color_FF86351D">#FF86351D</color>
  <color name="color_FF89219F">#FF89219F</color>
  <color name="color_FF8DA289">#FF8DA289</color>
  <color name="color_FF9376FF">#FF9376FF</color>
  <color name="color_FF973FFC">#FF973FFC</color>
  <color name="color_FF986D2E">#FF986D2E</color>
  <color name="color_FF998A71">#FF998A71</color>
  <color name="color_FF9A6F30">#FF9A6F30</color>
  <color name="color_FF9C9C9C">#FF9C9C9C</color>
  <color name="color_FF9FA4AD">#FF9FA4AD</color>
  <color name="color_FFA16C2F">#FFA16C2F</color>
  <color name="color_FFA229E9">#FFA229E9</color>
  <color name="color_FFA437C8">#FFA437C8</color>
  <color name="color_FFA55800">#FFA55800</color>
  <color name="color_FFA8A8">#FFFFA8A8</color>
  <color name="color_FFB34500">#FFB34500</color>
  <color name="color_FFB8BACC">#FFB8BACC</color>
  <color name="color_FFB90946">#FFB90946</color>
  <color name="color_FFB96A1B">#FFB96A1B</color>
  <color name="color_FFBA6D00">#FFBA6D00</color>
  <color name="color_FFBA985D">#FFBA985D</color>
  <color name="color_FFBC7F30">#FFBC7F30</color>
  <color name="color_FFBCB6B4">#FFBCB6B4</color>
  <color name="color_FFBCBCBC">#FFBCBCBC</color>
  <color name="color_FFBDBDBD">#FFBDBDBD</color>
  <color name="color_FFC261">#FFFFC261</color>
  <color name="color_FFC38146">#FFC38146</color>
  <color name="color_FFC400">#FFFFC400</color>
  <color name="color_FFC5BCCC">#FFC5BCCC</color>
  <color name="color_FFC69D78">#FFC69D78</color>
  <color name="color_FFC89D66">#FFC89D66</color>
  <color name="color_FFC90D">#FFFFC90D</color>
  <color name="color_FFCAA168">#FFCAA168</color>
  <color name="color_FFCBA068">#FFCBA068</color>
  <color name="color_FFCC3C12">#FFCC3C12</color>
  <color name="color_FFCCCCCC">#FFCCCCCC</color>
  <color name="color_FFD1A070">#FFD1A070</color>
  <color name="color_FFD24F0E">#FFD24F0E</color>
  <color name="color_FFD3B6">#FFFFD3B6</color>
  <color name="color_FFD456FF">#FFD456FF</color>
  <color name="color_FFD4844A">#FFD4844A</color>
  <color name="color_FFD49F01">#FFD49F01</color>
  <color name="color_FFD5A471">#FFD5A471</color>
  <color name="color_FFD900A4">#FFD900A4</color>
  <color name="color_FFE3D400">#FFE3D400</color>
  <color name="color_FFE47931">#FFE47931</color>
  <color name="color_FFE4B5B5">#FFE4B5B5</color>
  <color name="color_FFE6CC96">#FFE6CC96</color>
  <color name="color_FFE6CC9F">#FFE6CC9F</color>
  <color name="color_FFE95029">#FFE95029</color>
  <color name="color_FFE95A29">#FFE95A29</color>
  <color name="color_FFE96A29">#FFE96A29</color>
  <color name="color_FFE99A29">#FFE99A29</color>
  <color name="color_FFE9BC82">#FFE9BC82</color>
  <color name="color_FFECB267">#FFECB267</color>
  <color name="color_FFECBC02">#FFECBC02</color>
  <color name="color_FFEFA83C">#FFEFA83C</color>
  <color name="color_FFF0A942">#FFF0A942</color>
  <color name="color_FFF0D124">#FFF0D124</color>
  <color name="color_FFF39F">#FFFFF39F</color>
  <color name="color_FFF43667">#FFF43667</color>
  <color name="color_FFF5BF52">#FFF5BF52</color>
  <color name="color_FFF6F7FA">#FFF6F7FA</color>
  <color name="color_FFF7B73B">#FFF7B73B</color>
  <color name="color_FFF7FF17">#FFF7FF17</color>
  <color name="color_FFF8E1B2">#FFF8E1B2</color>
  <color name="color_FFF8E71C">#FFF8E71C</color>
  <color name="color_FFF9B721">#FFF9B721</color>
  <color name="color_FFF9F8F4">#FFF9F8F4</color>
  <color name="color_FFF9F9F9">#FFF9F9F9</color>
  <color name="color_FFFA5E70">#FFFA5E70</color>
  <color name="color_FFFAFAFA">#FFFAFAFA</color>
  <color name="color_FFFC9003">#FFFC9003</color>
  <color name="color_FFFCE054">#FFFCE054</color>
  <color name="color_FFFDC424">#FFFDC424</color>
  <color name="color_FFFDE055">#FFFDE055</color>
  <color name="color_FFFDE7C1">#FFFDE7C1</color>
  <color name="color_FFFF3D3D">#FFFF3D3D</color>
  <color name="color_FFFF4545">#FFFF4545</color>
  <color name="color_FFFF47E3">#FFFF47E3</color>
  <color name="color_FFFF6100">#FFFF6100</color>
  <color name="color_FFFF6300">#FFFF6300</color>
  <color name="color_FFFF69F5">#FFFF69F5</color>
  <color name="color_FFFF6F00">#FFFF6F00</color>
  <color name="color_FFFF7119">#FFFF7119</color>
  <color name="color_FFFF7A00">#FFFF7A00</color>
  <color name="color_FFFF7E00">#FFFF7E00</color>
  <color name="color_FFFF8F31">#FFFF8F31</color>
  <color name="color_FFFF9700">#FFFF9700</color>
  <color name="color_FFFF9854">#FFFF9854</color>
  <color name="color_FFFFA51D">#FFFFA51D</color>
  <color name="color_FFFFA937">#FFFFA937</color>
  <color name="color_FFFFAE2D">#FFFFAE2D</color>
  <color name="color_FFFFAF3E">#FFFFAF3E</color>
  <color name="color_FFFFB247">#FFFFB247</color>
  <color name="color_FFFFB36D">#FFFFB36D</color>
  <color name="color_FFFFB500">#FFFFB500</color>
  <color name="color_FFFFBA28">#FFFFBA28</color>
  <color name="color_FFFFBC0F">#FFFFBC0F</color>
  <color name="color_FFFFBD9A">#FFFFBD9A</color>
  <color name="color_FFFFBE00">#FFFFBE00</color>
  <color name="color_FFFFC839">#FFFFC839</color>
  <color name="color_FFFFC859">#FFFFC859</color>
  <color name="color_FFFFC876">#FFFFC876</color>
  <color name="color_FFFFCA00">#FFFFCA00</color>
  <color name="color_FFFFCA08">#FFFFCA08</color>
  <color name="color_FFFFCB50">#FFFFCB50</color>
  <color name="color_FFFFCF5E">#FFFFCF5E</color>
  <color name="color_FFFFD054">#FFFFD054</color>
  <color name="color_FFFFD39A">#FFFFD39A</color>
  <color name="color_FFFFD486">#FFFFD486</color>
  <color name="color_FFFFD6A4">#FFFFD6A4</color>
  <color name="color_FFFFD82E">#FFFFD82E</color>
  <color name="color_FFFFD90D">#FFFFD90D</color>
  <color name="color_FFFFDF5F">#FFFFDF5F</color>
  <color name="color_FFFFE181">#FFFFE181</color>
  <color name="color_FFFFE1A1">#FFFFE1A1</color>
  <color name="color_FFFFE416">#FFFFE416</color>
  <color name="color_FFFFE7B4">#FFFFE7B4</color>
  <color name="color_FFFFE7BD">#FFFFE7BD</color>
  <color name="color_FFFFEAC6">#FFFFEAC6</color>
  <color name="color_FFFFECD5">#FFFFECD5</color>
  <color name="color_FFFFEED1">#FFFFEED1</color>
  <color name="color_FFFFEF9C">#FFFFEF9C</color>
  <color name="color_FFFFF2CA">#FFFFF2CA</color>
  <color name="color_FFFFF2E5">#FFFFF2E5</color>
  <color name="color_FFFFF3DD">#FFFFF3DD</color>
  <color name="color_FFFFF4D0">#FFFFF4D0</color>
  <color name="color_FFFFF4D3">#FFFFF4D3</color>
  <color name="color_FFFFF598">#FFFFF598</color>
  <color name="color_FFFFF600">#FFFFF600</color>
  <color name="color_FFFFF9EE">#FFFFF9EE</color>
  <color name="color_FFFFFC1E">#FFFFFC1E</color>
  <color name="color_FFFFFD00">#FFFFFD00</color>
  <color name="color_activity_blue_bg">#F7389FFF</color>
  <color name="color_b160f6">#FFB160F6</color>
  <color name="color_b3b3b3">#FFB3B3B3</color>
  <color name="color_background">#FFECF1F5</color>
  <color name="color_black_333333">#FF333333</color>
  <color name="color_black_b3000000">#B3000000</color>
  <color name="color_black_ff333333">#FF333333</color>
  <color name="color_black_ff666666">#FF666666</color>
  <color name="color_black_ff999999">#FF999999</color>
  <color name="color_blue_0888ff">#FF0888FF</color>
  <color name="color_bt_text">#FFB96A1B</color>
  <color name="color_c0c1c8">#FFC0C1C8</color>
  <color name="color_check_switch">#FFD1A070</color>
  <color name="color_e5e5e5">#FFE5E5E5</color>
  <color name="color_eb6715">#FFEB6715</color>
  <color name="color_f5f5f5">#FFF5F5F5</color>
  <color name="color_f7f7f7">#FFF7F7F7</color>
  <color name="color_f8f8f8">#FFF8F8F8</color>
  <color name="color_ff0e00b5">#FF0E00B5</color>
  <color name="color_ff2D3A47">#FF2D3A47</color>
  <color name="color_ff2b2c40">#FF2B2C40</color>
  <color name="color_ff2e2e2e">#FF2E2E2E</color>
  <color name="color_ff32cf8f">#FF32CF8F</color>
  <color name="color_ff3492ff">#FF3492FF</color>
  <color name="color_ff383950">#FF383950</color>
  <color name="color_ff3a3a3a">#FF3A3A3A</color>
  <color name="color_ff555555">#FF555555</color>
  <color name="color_ff565656">#FF565656</color>
  <color name="color_ff595957">#FF595957</color>
  <color name="color_ff717171">#FF717171</color>
  <color name="color_ff808080">#FF808080</color>
  <color name="color_ff8737ff">#FF8737FF</color>
  <color name="color_ff894fff">#FF894FFF</color>
  <color name="color_ff8c8c8c">#FF8C8C8C</color>
  <color name="color_ff920934">#FF920934</color>
  <color name="color_ff999999">#FF999999</color>
  <color name="color_ff9e9e9e">#F
```

## res/values/themes.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Themes extracted from resources.arsc (values: 312 entries) -->
<resources>
  <style name="AccountKit.ActionBar" parent="ThemeOverlay.AppCompat.ActionBar">
    <item name="android:background">?attr/com_accountkit_header_background_color</item>
    <item name="colorControlNormal">?attr/com_accountkit_header_text_color</item>
  </style>
  <style name="ActivityTranslucent" parent="Theme.AppCompat.Light.NoActionBar">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:windowAnimationStyle">@null</item>
    <item name="android:background">@android:color/transparent</item>
    <item name="android:backgroundDimEnabled">false</item>
    <item name="android:windowDisablePreview">true</item>
    <item name="android:colorBackgroundCacheHint">@null</item>
    <item name="android:windowActionBar">false</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
  </style>
  <style name="AppTheme" parent="Theme.AppCompat.Light.DarkActionBar">
    <item name="android:textColorPrimary">@color/black</item>
    <item name="actionBarSize">@dimen/action_bar_height</item>
    <item name="colorAccent">@color/color_blue_0888ff</item>
    <item name="colorPrimary">@color/white</item>
    <item name="colorPrimaryDark">@color/color_gray_d9d9d9</item>
    <item name="toolbarNavigationButtonStyle">@style/myToolbarNavigationButtonStyle</item>
  </style>
  <style name="AppTheme.AppBarOverlay" parent="ThemeOverlay.AppCompat.ActionBar">
    <item name="android:itemTextAppearance">?android:attr/actionMenuTextAppearance</item>
  </style>
  <style name="AppTheme.NewNoActionBar" parent="AppTheme">
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="AppTheme.NoActionBar" parent="MyMaterialTheme">
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="AppTheme.NoActionBar.Transparent" parent="AppTheme.NoActionBar">
    <item name="android:screenOrientation">portrait</item>
    <item name="android:configChanges">keyboardHidden|orientation|screenSize</item>
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowAnimationStyle">@android:style/Animation.Translucent</item>
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="Base.Theme.AccountKit" parent="Base.Theme.AppCompat">
    <item name="android:progressBarStyle">@style/AccountKit.ProgressBar</item>
    <item name="android:spinnerStyle">@style/AccountKit.Spinner</item>
    <item name="android:spinnerItemStyle">@style/AccountKit.SpinnerItem</item>
    <item name="colorControlNormal">?attr/com_accountkit_input_text_color</item>
    <item name="colorPrimaryDark">?attr/com_accountkit_status_bar_color</item>
    <item name="com_accountkit_background_color">@android:color/black</item>
    <item name="com_accountkit_border_button_background_color">@android:color/transparent</item>
    <item name="com_accountkit_border_button_disabled_text_color">?attr/com_accountkit_button_disabled_background_color</item>
    <item name="com_accountkit_border_button_text_color">?attr/com_accountkit_button_background_color</item>
    <item name="com_accountkit_button_background_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_button_border_color">?attr/com_accountkit_button_background_color</item>
    <item name="com_accountkit_button_disabled_background_color">?attr/com_accountkit_input_background_color</item>
    <item name="com_accountkit_button_disabled_border_color">?attr/com_accountkit_button_disabled_background_color</item>
    <item name="com_accountkit_button_disabled_text_color">?attr/com_accountkit_input_text_color</item>
    <item name="com_accountkit_button_pressed_background_color">?attr/com_accountkit_header_background_color</item>
    <item name="com_accountkit_button_pressed_border_color">?attr/com_accountkit_button_pressed_background_color</item>
    <item name="com_accountkit_button_pressed_text_color">?attr/com_accountkit_header_text_color</item>
    <item name="com_accountkit_button_text_color">?attr/com_accountkit_primary_text_color</item>
    <item name="com_accountkit_content_body_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_bottom_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_footer_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_header_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_layout_weight">0</item>
    <item name="com_accountkit_content_margin_end">@dimen/com_accountkit_content_margin_end</item>
    <item name="com_accountkit_content_margin_start">@dimen/com_accountkit_content_margin_start</item>
    <item name="com_accountkit_content_max_width">@dimen/com_accountkit_content_max_width</item>
    <item name="com_accountkit_content_min_height">@dimen/com_accountkit_content_min_height</item>
    <item name="com_accountkit_content_text_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_top_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_header_background_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_header_text_color">?attr/com_accountkit_primary_text_color</item>
    <item name="com_accountkit_icon_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_input_accent_color">?attr/com_accountkit_input_text_color</item>
    <item name="com_accountkit_input_background_color">?attr/com_accountkit_secondary_color</item>
    <item name="com_accountkit_input_border_color">?attr/com_accountkit_input_background_color</item>
    <item name="com_accountkit_input_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_primary_color">?android:attr/colorPrimary</item>
    <item name="com_accountkit_primary_text_color">?android:attr/textColorPrimary</item>
    <item name="com_accountkit_secondary_color">?android:attr/colorAccent</item>
    <item name="com_accountkit_secondary_text_color">?android:attr/colorForeground</item>
    <item name="com_accountkit_status_bar_color">@android:color/darker_gray</item>
    <item name="com_accountkit_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_title_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_toolbar_elevation">0dp</item>
    <item name="toolbarStyle">@style/AccountKit.Toolbar</item>
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="Base.Theme.AppCompat" parent="Base.V23.Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.CompactMenu">
    <item name="android:listViewStyle">@style/Widget.AppCompat.ListView.Menu</item>
    <item name="android:windowAnimationStyle">@style/Animation.AppCompat.DropDownUp</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog" parent="Base.V21.Theme.AppCompat.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Dialog.Alert" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.FixedSize" parent="Base.Theme.AppCompat.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.MinWidth" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.DialogWhenLarge" parent="Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.Light" parent="Base.V23.Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.AppCompat.Light.DarkActionBar" parent="Base.Theme.AppCompat.Light">
    <item name="actionBarPopupTheme">@style/ThemeOverlay.AppCompat.Light</item>
    <item name="actionBarTheme">@style/ThemeOverlay.AppCompat.Dark.ActionBar</item>
    <item name="actionBarWidgetTheme">@null</item>
    <item name="actionModeTheme">?attr/actionBarTheme</item>
    <item name="colorPrimary">@color/primary_material_dark</item>
    <item name="colorPrimaryDark">@color/primary_dark_material_dark</item>
    <item name="listChoiceBackgroundIndicator">@drawable/abc_list_selector_holo_dark</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog" parent="Base.V21.Theme.AppCompat.Light.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.Alert" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.FixedSize" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.MinWidth" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.DialogWhenLarge" parent="Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.Material3.Dark" parent="Base.V24.Theme.Material3.Dark">
  </style>
  <style name="Base.Theme.Material3.Dark.BottomSheetDialog" parent="Base.V14.Theme.Material3.Dark.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Dark.Dialog" parent="Base.V24.Theme.Material3.Dark.Dialog">
  </style>
  <style name="Base.Theme.Material3.Light" parent="Base.V24.Theme.Material3.Light">
  </style>
  <style name="Base.Theme.Material3.Light.BottomSheetDialog" parent="Base.V14.Theme.Material3.Light.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Light.Dialog" parent="Base.V24.Theme.Material3.Light.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents" parent="Base.V21.Theme.MaterialComponents">
  </style>
  <style name="Base.Theme.MaterialComponents.Bridge" parent="Base.V14.Theme.MaterialComponents.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.CompactMenu">
    <item name="android:listViewStyle">@style/Widget.AppCompat.ListView.Menu</item>
    <item name="android:windowAnimationStyle">@style/Animation.AppCompat.DropDownUp</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog" parent="Base.V21.Theme.MaterialComponents.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.Alert" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.Bridge" parent="Base.V14.Theme.MaterialComponents.Dialog.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.FixedSize" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Dialog.MinWidth" parent="Base.Theme.MaterialComponents.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.DialogWhenLarge" parent="Theme.MaterialComponents">
  </style>
  <style name="Base.Theme.MaterialComponents.Light" parent="Base.V21.Theme.MaterialComponents.Light">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.DarkActionBar" parent="Base.Theme.MaterialComponents.Light">
    <item name="actionBarTheme">@style/ThemeOverlay.MaterialComponents.Dark.ActionBar</item>
    <item name="actionBarWidgetTheme">@null</item>
    <item name="colorPrimary">@color/primary_material_dark</item>
    <item name="colorPrimaryDark">@color/primary_dark_material_dark</item>
    <item name="listChoiceBackgroundIndicator">@drawable/abc_list_selector_holo_dark</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.DarkActionBar.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.DarkActionBar.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog" parent="Base.V21.Theme.MaterialComponents.Light.Dialog">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.Alert" parent="Base.Theme.MaterialComponents.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.Bridge" parent="Base.V14.Theme.MaterialComponents.Light.Dialog.Bridge">
  </style>
  <style name="Base.Theme.MaterialComponents.Light.Dialog.FixedSize" parent="Base.Theme.MaterialComponents.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_hei
```

## res/values/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values: 878 entries) -->
<resources>
  <style name="AccountKit.AgreementText" parent="Base.AccountKit.AgreementText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.BorderButton" parent="AccountKit.Button">
    <item name="android:textSize">14sp</item>
    <item name="android:gravity">center</item>
    <item name="android:paddingLeft">8dp</item>
    <item name="android:paddingTop">6dp</item>
    <item name="android:paddingRight">12dp</item>
    <item name="android:paddingBottom">6dp</item>
    <item name="android:minWidth">0dp</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:paddingStart">8dp</item>
    <item name="android:paddingEnd">12dp</item>
  </style>
  <style name="AccountKit.Button" parent="Base.AccountKit.Button">
    <item name="android:fontFamily">Roboto-Medium</item>
    <item name="android:stateListAnimator">@null</item>
  </style>
  <style name="AccountKit.ButtonWithIcon" parent="AccountKit.Button">
    <item name="android:paddingLeft">@dimen/com_accountkit_icon_padding_left</item>
    <item name="android:paddingRight">@dimen/com_accountkit_icon_padding_right</item>
    <item name="android:drawablePadding">@dimen/com_accountkit_icon_padding</item>
  </style>
  <style name="AccountKit.Container" parent="Base.AccountKit.Container">
    <item name="android:layout_marginStart">?attr/com_accountkit_content_margin_start</item>
    <item name="android:layout_marginEnd">?attr/com_accountkit_content_margin_end</item>
  </style>
  <style name="AccountKit.FragmentContainer" parent="Base.AccountKit.FragmentContainer">
  </style>
  <style name="AccountKit.IconContainer" parent="Base.AccountKit.IconContainer">
  </style>
  <style name="AccountKit.InputText" parent="Base.AccountKit.InputText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.ProgressBar" parent="Base.AccountKit.ProgressBar">
  </style>
  <style name="AccountKit.Spinner" parent="Base.AccountKit.Spinner">
  </style>
  <style name="AccountKit.SpinnerItem" parent="Base.AccountKit.SpinnerItem">
  </style>
  <style name="AccountKit.Text" parent="Base.AccountKit.Text">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.TitleText" parent="Base.AccountKit.TitleText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.Toolbar" parent="Base.Widget.AppCompat.Toolbar">
    <item name="titleTextAppearance">@style/AccountKit.Toolbar.Title</item>
  </style>
  <style name="AccountKit.Toolbar.Title" parent="Base.AccountKit.Toolbar.Title">
  </style>
  <style name="AlertDialog.AppCompat" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat.Light">
  </style>
  <style name="AndroidThemeColorAccentYellow">
    <item name="android:colorAccent">#FFFFFF00</item>
  </style>
  <style name="Animation.AppCompat.Dialog" parent="Base.Animation.AppCompat.Dialog">
  </style>
  <style name="Animation.AppCompat.DropDownUp" parent="Base.Animation.AppCompat.DropDownUp">
  </style>
  <style name="Animation.AppCompat.Tooltip" parent="Base.Animation.AppCompat.Tooltip">
  </style>
  <style name="Animation.Design.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/design_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/design_bottom_sheet_slide_out</item>
  </style>
  <style name="Animation.MaterialComponents.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/mtrl_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/mtrl_bottom_sheet_slide_out</item>
  </style>
  <style name="AnimationPicker" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/slide_in_bottom</item>
    <item name="android:windowExitAnimation">@anim/slide_out_bottom</item>
  </style>
  <style name="AppToolBar_style">
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="hasLine">false</item>
    <item name="ivMarginLeft">12dp</item>
    <item name="ivPadding">3dp</item>
    <item name="leftImgRes">@drawable/bitmap_icon_arrow_left_black</item>
    <item name="titleColor">@color/color_252525</item>
    <item name="titleSize">@dimen/dp_18</item>
  </style>
  <style name="Base.AccountKit.AgreementText" parent="TextAppearance.AppCompat.Small">
    <item name="android:textSize">@dimen/com_accountkit_agreement_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_text_color</item>
    <item name="android:textColorLink">?attr/com_accountkit_text_color</item>
    <item name="android:layout_marginTop">@dimen/com_accountkit_agreement_text_margin_top</item>
    <item name="android:layout_marginBottom">@dimen/com_accountkit_agreement_text_margin_bottom</item>
  </style>
  <style name="Base.AccountKit.Button" parent="TextAppearance.AppCompat.Button">
    <item name="android:textSize">@dimen/com_accountkit_button_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:minHeight">48dp</item>
    <item name="android:textAllCaps">false</item>
  </style>
  <style name="Base.AccountKit.Container">
    <item name="android:gravity">center</item>
    <item name="android:layout_gravity">top|center_horizontal</item>
    <item name="android:orientation">vertical</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:layout_marginLeft">?attr/com_accountkit_content_margin_start</item>
    <item name="android:layout_marginRight">?attr/com_accountkit_content_margin_end</item>
    <item name="com_accountkit_max_width">?attr/com_accountkit_content_max_width</item>
  </style>
  <style name="Base.AccountKit.FragmentContainer">
    <item name="android:gravity">top|center_horizontal</item>
    <item name="android:layout_gravity">top|center_horizontal</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.AccountKit.IconContainer">
    <item name="android:paddingTop">@dimen/com_accountkit_icon_container_padding_top</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_icon_container_padding_bottom</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.AccountKit.InputText" parent="TextAppearance.AppCompat.Medium">
    <item name="android:textSize">@dimen/com_accountkit_input_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_input_text_color</item>
    <item name="android:paddingLeft">@dimen/com_accountkit_input_text_padding_start</item>
    <item name="android:paddingTop">@dimen/com_accountkit_input_text_padding_top</item>
    <item name="android:paddingRight">@dimen/com_accountkit_input_text_padding_end</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_input_text_padding_bottom</item>
  </style>
  <style name="Base.AccountKit.ProgressBar" parent="Widget.AppCompat.ProgressBar">
    <item name="android:indeterminateDrawable">@drawable/com_accountkit_progress_ring</item>
  </style>
  <style name="Base.AccountKit.Spinner" parent="Widget.AppCompat.Spinner">
    <item name="android:gravity">center</item>
    <item name="android:spinnerMode">0</item>
  </style>
  <style name="Base.AccountKit.SpinnerItem" parent="TextAppearance.AppCompat.Widget.TextView.SpinnerItem">
    <item name="android:paddingLeft">@dimen/com_accountkit_spinner_item_padding_start</item>
    <item name="android:paddingTop">@dimen/com_accountkit_spinner_item_padding_top</item>
    <item name="android:paddingRight">@dimen/com_accountkit_spinner_item_padding_end</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_spinner_item_padding_bottom</item>
  </style>
  <style name="Base.AccountKit.Text" parent="TextAppearance.AppCompat.Medium">
    <item name="android:textSize">@dimen/com_accountkit_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_text_color</item>
  </style>
  <style name="Base.AccountKit.TitleText" parent="TextAppearance.AppCompat.Large">
    <item name="android:textSize">@dimen/com_accountkit_title_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_title_text_color</item>
  </style>
  <style name="Base.AccountKit.Toolbar.Title" parent="TextAppearance.Widget.AppCompat.Toolbar.Title">
    <item name="android:textColor">?attr/com_accountkit_header_text_color</item>
  </style>
  <style name="Base.AlertDialog.AppCompat" parent="android:Widget">
    <item name="android:layout">@layout/abc_alert_dialog_material</item>
    <item name="buttonIconDimen">@dimen/abc_alert_dialog_button_dimen</item>
    <item name="listItemLayout">@layout/select_dialog_item_material</item>
    <item name="listLayout">@layout/abc_select_dialog_material</item>
    <item name="multiChoiceItemLayout">@layout/select_dialog_multichoice_material</item>
    <item name="singleChoiceItemLayout">@layout/select_dialog_singlechoice_material</item>
  </style>
  <style name="Base.AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="Base.Animation.AppCompat.Dialog" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_popup_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_popup_exit</item>
  </style>
  <style name="Base.Animation.AppCompat.DropDownUp" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_grow_fade_in_from_bottom</item>
    <item name="android:windowExitAnimation">@anim/abc_shrink_fade_out_from_bottom</item>
  </style>
  <style name="Base.Animation.AppCompat.Tooltip" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_tooltip_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_tooltip_exit</item>
  </style>
  <style name="Base.CardView" parent="android:Widget">
    <item name="cardCornerRadius">@dimen/cardview_default_radius</item>
    <item name="cardElevation">@dimen/cardview_default_elevation</item>
    <item name="cardMaxElevation">@dimen/cardview_default_elevation</item>
    <item name="cardPreventCornerOverlap">true</item>
    <item name="cardUseCompatPadding">false</item>
  </style>
  <style name="Base.DialogWindowTitle.AppCompat" parent="android:Widget">
    <item name="android:textAppearance">@style/TextAppearance.AppCompat.Title</item>
    <item name="android:maxLines">1</item>
    <item name="android:scrollHorizontally">true</item>
  </style>
  <style name="Base.DialogWindowTitleBackground.AppCompat" parent="android:Widget">
    <item name="android:background">@null</item>
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Icon" parent="android:Widget">
    <item name="android:layout_width">32dp</item>
    <item name="android:layout_height">32dp</item>
    <item name="android:src">@null</item>
    <item name="android:scaleType">fitCenter</item>
    <item name="android:contentDescription">@null</item>
    <item name="android:importantForAccessibility">no</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Panel" parent="android:Widget">
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Text" parent="RtlOverlay.DialogWindowTitle.AppCompat">
    <item name="android:textAppearance">?attr/textAppearanceSubtitle1</item>
    <item name="android:textColor">@color/material_on_surface_emphasis_high_type</item>
    <item name="android:ellipsize">end</item>
    <item name="android:layout_width">wrap_content</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:singleLine">true</item>
  </style>
  <style name="Base.TextAppearance.AppCompat" parent="android:TextAppearance.Material">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body1" parent="android:TextAppearance.Material.Body1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body2" parent="android:TextAppearance.Material.Body2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Button" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="Base.TextAppearance.AppCompat.Caption" parent="android:TextAppearance.Material.Caption">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display1" parent="android:TextAppearance.Material.Display1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display2" parent="android:TextAppearance.Material.Display2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display3" parent="android:TextAppearance.Material.Display3">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display4" parent="android:TextAppearance.Material.Display4">
  </style>
  <style name="Base.TextAppearance.AppCompat.Headline" parent="android:TextAppearance.Material.Headline">
  </style>
  <style name="Base.TextAppearance.AppCompat.Inverse" parent="android:TextAppearance.Material.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Large" parent="android:TextAppearance.Material.Large">
  </style>
  <style name="Base.TextAppearance.AppCompat.Large.Inverse" parent="android:TextAppearance.Material.Large.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Light.Widget.PopupMenu.Large" parent="android:TextAppearance.Material.Widget.PopupMenu.Large">
  </style>
  <style name="Base.TextAppearance.AppCompat.Light.Widget.PopupMenu.Small" parent="android:TextAppearance.Material.Widget.PopupMenu.Small">
  </style>
  <style name="Base.TextAppearance.AppCompat.Medium" parent="android:TextAppearance.Material.Medium">
  </style>
  <style name="Base.TextAppearance.AppCompat.Medium.Inverse" parent="android:TextAppearance.Material.Medium.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Menu" parent="android:TextAppearance.Material.Menu">
  </style>
  <sty
```

## res/values/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="abc_action_bar_content_inset_material">16dp</dimen>
  <dimen name="abc_action_bar_content_inset_with_nav">72dp</dimen>
  <dimen name="abc_action_bar_default_height_material">56dp</dimen>
  <dimen name="abc_action_bar_default_padding_end_material">0dp</dimen>
  <dimen name="abc_action_bar_default_padding_start_material">0dp</dimen>
  <dimen name="abc_action_bar_elevation_material">4dp</dimen>
  <dimen name="abc_action_bar_icon_vertical_padding_material">16dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_end_material">10dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_start_material">6dp</dimen>
  <dimen name="abc_action_bar_stacked_max_height">48dp</dimen>
  <dimen name="abc_action_bar_stacked_tab_max_width">180dp</dimen>
  <dimen name="abc_action_bar_subtitle_bottom_margin_material">5dp</dimen>
  <dimen name="abc_action_bar_subtitle_top_margin_material">-3dp</dimen>
  <dimen name="abc_action_button_min_height_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_overflow_material">36dp</dimen>
  <dimen name="abc_alert_dialog_button_bar_height">48dp</dimen>
  <dimen name="abc_alert_dialog_button_dimen">48dp</dimen>
  <dimen name="abc_button_inset_vertical_material">6dp</dimen>
  <dimen name="abc_button_padding_horizontal_material">8dp</dimen>
  <dimen name="abc_cascading_menus_min_smallest_width">720dp</dimen>
  <dimen name="abc_config_prefDialogWidth">320dp</dimen>
  <dimen name="abc_control_corner_material">2dp</dimen>
  <dimen name="abc_control_inset_material">4dp</dimen>
  <dimen name="abc_control_padding_material">4dp</dimen>
  <dimen name="abc_dialog_corner_radius_material">2dp</dimen>
  <dimen name="abc_dialog_fixed_width_major">320dp</dimen>
  <dimen name="abc_dialog_fixed_width_minor">320dp</dimen>
  <dimen name="abc_dialog_list_padding_bottom_no_buttons">8dp</dimen>
  <dimen name="abc_dialog_list_padding_top_no_title">8dp</dimen>
  <dimen name="abc_dialog_padding_material">24dp</dimen>
  <dimen name="abc_dialog_padding_top_material">18dp</dimen>
  <dimen name="abc_dialog_title_divider_material">8dp</dimen>
  <dimen name="abc_dropdownitem_icon_width">32dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_left">8dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_right">8dp</dimen>
  <dimen name="abc_edit_text_inset_bottom_material">7dp</dimen>
  <dimen name="abc_edit_text_inset_horizontal_material">4dp</dimen>
  <dimen name="abc_edit_text_inset_top_material">10dp</dimen>
  <dimen name="abc_floating_window_z">16dp</dimen>
  <dimen name="abc_list_item_height_large_material">80dp</dimen>
  <dimen name="abc_list_item_height_material">64dp</dimen>
  <dimen name="abc_list_item_height_small_material">48dp</dimen>
  <dimen name="abc_panel_menu_list_width">296dp</dimen>
  <dimen name="abc_progress_bar_height_material">4dp</dimen>
  <dimen name="abc_search_view_preferred_height">48dp</dimen>
  <dimen name="abc_search_view_preferred_width">320dp</dimen>
  <dimen name="abc_seekbar_track_background_height_material">2dp</dimen>
  <dimen name="abc_seekbar_track_progress_height_material">2dp</dimen>
  <dimen name="abc_select_dialog_padding_start_material">20dp</dimen>
  <dimen name="abc_star_big">48dp</dimen>
  <dimen name="abc_star_medium">36dp</dimen>
  <dimen name="abc_star_small">16dp</dimen>
  <dimen name="abc_switch_padding">0px</dimen>
  <dimen name="abc_text_size_body_1_material">14sp</dimen>
  <dimen name="abc_text_size_body_2_material">14sp</dimen>
  <dimen name="abc_text_size_button_material">14sp</dimen>
  <dimen name="abc_text_size_caption_material">12sp</dimen>
  <dimen name="abc_text_size_display_1_material">34sp</dimen>
  <dimen name="abc_text_size_display_2_material">45sp</dimen>
  <dimen name="abc_text_size_display_3_material">56sp</dimen>
  <dimen name="abc_text_size_display_4_material">112sp</dimen>
  <dimen name="abc_text_size_headline_material">24sp</dimen>
  <dimen name="abc_text_size_large_material">22sp</dimen>
  <dimen name="abc_text_size_medium_material">18sp</dimen>
  <dimen name="abc_text_size_menu_header_material">14sp</dimen>
  <dimen name="abc_text_size_menu_material">16sp</dimen>
  <dimen name="abc_text_size_small_material">14sp</dimen>
  <dimen name="abc_text_size_subhead_material">16sp</dimen>
  <dimen name="abc_text_size_subtitle_material_toolbar">16dp</dimen>
  <dimen name="abc_text_size_title_material">20sp</dimen>
  <dimen name="abc_text_size_title_material_toolbar">20dp</dimen>
  <dimen name="action_bar_height">48dp</dimen>
  <dimen name="action_bar_size">16dp</dimen>
  <dimen name="activity_horizontal_margin">16dp</dimen>
  <dimen name="activity_vertical_margin">16dp</dimen>
  <dimen name="appcompat_dialog_background_inset">16dp</dimen>
  <dimen name="avatar_max_size">60dp</dimen>
  <dimen name="avatar_notification_size">48dp</dimen>
  <dimen name="avatar_size_default">50dp</dimen>
  <dimen name="avatar_size_in_contact">30dp</dimen>
  <dimen name="avatar_size_in_session">40dp</dimen>
  <dimen name="avatar_size_robot">40dp</dimen>
  <dimen name="ayp_12sp">12sp</dimen>
  <dimen name="ayp_8dp">8dp</dimen>
  <dimen name="ayp_menu_dialog_container_margin">8dp</dimen>
  <dimen name="ayp_menu_item_padding">12dp</dimen>
  <dimen name="ayp_menu_item_text_size">16sp</dimen>
  <dimen name="barrage_offset">73dp</dimen>
  <dimen name="barrage_offset_nick">45dp</dimen>
  <dimen name="barrage_top_margin_176">176dp</dimen>
  <dimen name="barrage_top_margin_261">261dp</dimen>
  <dimen name="big_fnt">17sp</dimen>
  <dimen name="big_text_size">17sp</dimen>
  <dimen name="bill_item_time">40dp</dimen>
  <dimen name="bill_item_view_margin_end">15dp</dimen>
  <dimen name="bill_item_view_margin_start">15dp</dimen>
  <dimen name="bill_item_view_text_margin_start">15dp</dimen>
  <dimen name="bill_item_view_text_size">15sp</dimen>
  <dimen name="bill_item_view_under_line_height">0.5dp</dimen>
  <dimen name="bottom_component_margin_horizontal">6dp</dimen>
  <dimen name="browser_actions_context_menu_max_width">500dp</dimen>
  <dimen name="browser_actions_context_menu_min_padding">20dp</dimen>
  <dimen name="bubble_head_margin_horizontal">8dp</dimen>
  <dimen name="bubble_layout_margin_side">6dp</dimen>
  <dimen name="bubble_margin_top">2dp</dimen>
  <dimen name="bubble_time_layout_margin_bottom">8dp</dimen>
  <dimen name="bubble_time_layout_margin_top">18dp</dimen>
  <dimen name="cardview_compat_inset_shadow">1dp</dimen>
  <dimen name="cardview_default_elevation">2dp</dimen>
  <dimen name="cardview_default_radius">2dp</dimen>
  <dimen name="clock_face_margin_start">64dp</dimen>
  <dimen name="com_accountkit_agreement_text_margin_bottom">10dp</dimen>
  <dimen name="com_accountkit_agreement_text_margin_top">5dp</dimen>
  <dimen name="com_accountkit_agreement_text_size">11sp</dimen>
  <dimen name="com_accountkit_button_text_size">15sp</dimen>
  <dimen name="com_accountkit_content_margin_bottom">8dp</dimen>
  <dimen name="com_accountkit_content_margin_end">24dp</dimen>
  <dimen name="com_accountkit_content_margin_start">24dp</dimen>
  <dimen name="com_accountkit_content_max_width">350dp</dimen>
  <dimen name="com_accountkit_content_min_height">-1dp</dimen>
  <dimen name="com_accountkit_country_code_text_size">18sp</dimen>
  <dimen name="com_accountkit_icon_container_padding_bottom">25dp</dimen>
  <dimen name="com_accountkit_icon_container_padding_top">25dp</dimen>
  <dimen name="com_accountkit_icon_padding">15dp</dimen>
  <dimen name="com_accountkit_icon_padding_left">10dp</dimen>
  <dimen name="com_accountkit_icon_padding_right">10dp</dimen>
  <dimen name="com_accountkit_input_border">1dp</dimen>
  <dimen name="com_accountkit_input_corner_radius">0dp</dimen>
  <dimen name="com_accountkit_input_text_padding_bottom">10dp</dimen>
  <dimen name="com_accountkit_input_text_padding_end">12dp</dimen>
  <dimen name="com_accountkit_input_text_padding_start">12dp</dimen>
  <dimen name="com_accountkit_input_text_padding_top">10dp</dimen>
  <dimen name="com_accountkit_input_text_size">16sp</dimen>
  <dimen name="com_accountkit_progress_bar_size">86dp</dimen>
  <dimen name="com_accountkit_space_large">30dp</dimen>
  <dimen name="com_accountkit_space_medium">16dp</dimen>
  <dimen name="com_accountkit_spacer_normal">8dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_bottom">3dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_end">23dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_start">23dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_top">3dp</dimen>
  <dimen name="com_accountkit_spinner_triangle_margin">2dp</dimen>
  <dimen name="com_accountkit_text_size">15sp</dimen>
  <dimen name="com_accountkit_title_min_height">46dp</dimen>
  <dimen name="com_accountkit_title_text_size">20sp</dimen>
  <dimen name="com_accountkit_vertical_spacer_large_height">12dp</dimen>
  <dimen name="com_accountkit_vertical_spacer_small_height">12dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius">2dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius_oversized">4dp</dimen>
  <dimen name="com_facebook_button_corner_radius">4dp</dimen>
  <dimen name="com_facebook_button_login_corner_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_width">1dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_height">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_width">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_padding">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_size">11sp</dimen>
  <dimen name="com_facebook_likeview_edge_padding">2dp</dimen>
  <dimen name="com_facebook_likeview_internal_padding">6dp</dimen>
  <dimen name="com_facebook_likeview_text_size">11sp</dimen>
  <dimen name="com_facebook_profilepictureview_preset_size_large">180dp</dimen>
  <dimen name="com_faceboo
```

## res/color/checkbox_themeable_attribute_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="?attr/colorControlActivated" />
  <item android:color="?attr/colorOnSurface" />
</selector>
```

## res/color/color_green_text_view_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="#fff0f3f7" />
  <item android:color="@android:color/black" />
</selector>
```

## res/color/color_picker_preview_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="true" android:color="#ff000000" />
  <item android:state_enabled="false" android:color="#66000000" />
</selector>
```

## res/color/common_google_signin_btn_text_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="@color/common_google_signin_btn_text_dark_disabled" />
  <item android:state_pressed="true" android:color="@color/common_google_signin_btn_text_dark_pressed" />
  <item android:state_focused="true" android:color="@color/common_google_signin_btn_text_dark_focused" />
  <item android:color="@color/common_google_signin_btn_text_dark_default" />
</selector>
```

## res/color/common_google_signin_btn_text_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="@color/common_google_signin_btn_text_light_disabled" />
  <item android:state_pressed="true" android:color="@color/common_google_signin_btn_text_light_pressed" />
  <item android:state_focused="true" android:color="@color/common_google_signin_btn_text_light_focused" />
  <item android:color="@color/common_google_signin_btn_text_light_default" />
</selector>
```

## res/color/common_google_signin_btn_tint.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_pressed="true" android:color="#11000000" />
  <item android:color="@android:color/transparent" />
</selector>
```

## res/color/ksw_md_back_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="#ffa6a6a6" />
  <item android:state_checked="true" android:color="#ffa6d3cf" />
  <item android:state_checked="false" android:color="#ffa6a6a6" />
</selector>
```

## res/color/radiobutton_themeable_attribute_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="?attr/colorControlActivated" />
  <item android:color="?attr/colorOnSurface" />
</selector>
```

## res/color/selector_gift_wall_edit_gift_name.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_selected="false" android:color="@color/color_333333" />
  <item android:state_selected="true" android:color="@color/color_CCCCCC" />
</selector>
```

## res/color/selector_plant_bean_rank_indicator_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="@color/white" />
  <item android:state_checked="false" android:color="#80ffffff" />
</selector>
```

## res/drawable/bg_audio_pk_progress_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#fff8b355"
      android:endColor="#fff58e19"
      android:angle="0"
      android:type="0"
      android:centerColor="#ffffffd1" />
  <corners android:radius="@dimen/dp_20" />
</shape>
```

## res/drawable/bg_audio_room_model_dialog.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:id="@android:id/background">
    <shape>
      <corners android:radius="@dimen/dp_12" />
      <solid android:color="@color/white" />
    </shape>
  </item>
  <item android:gravity="top|center_horizontal" android:drawable="@drawable/bg_audio_room_dialog_mask" />
</layer-list>
```

## res/drawable/bg_barrage_message.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@color/black_transparent_20" />
  <corners android:radius="13dp" />
</shape>
```

## res/drawable/bg_beauty_seek_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:id="@android:id/background">
    <shape>
      <corners android:radius="50dp" />
      <solid android:color="@color/transparent" />
    </shape>
  </item>
  <item
      android:id="@android:id/progress"
      android:paddingTop="30dp"
      android:paddingBottom="30dp">
    <clip>
      <shape>
        <corners android:radius="50dp" />
        <gradient
            android:startColor="@color/color_FFFFBE00"
            android:endColor="@color/color_FFE95029"
            android:angle="0" />
      </shape>
    </clip>
  </item>
</layer-list>
```

## res/drawable/bg_common_touch_while.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_pressed="true" android:drawable="@color/item_hover" />
  <item android:state_focused="true" android:drawable="@color/item_hover" />
  <item android:drawable="@android:color/black" />
</selector>
```

## res/drawable/bg_cp_item_more.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<bitmap
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:src="@mipmap/bg_cp_more"
    android:autoMirrored="true" />
```

## res/drawable/bg_fb_login_bt.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ff1a77f2" />
  <corners android:radius="28dp" />
</shape>
```

## res/drawable/bg_gg_login_bt.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ffffffff" />
  <corners android:radius="28dp" />
</shape>
```

## res/drawable/bg_home_sub_tab_default.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#4d81f6a2"
      android:endColor="#4db9fcc3"
      android:angle="180" />
  <corners android:radius="8dp" />
</shape>
```

## res/drawable/bg_home_sub_tab_select.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#ffb9ffca"
      android:endColor="#ff7dff9e"
      android:angle="0"
      android:centerColor="#ffe4ff9f" />
  <corners android:radius="8dp" />
</shape>
```

## res/drawable/bg_live_msg_default.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#33000000" />
  <corners android:radius="@dimen/dp_12" />
</shape>
```

## res/drawable/bg_login_next.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="true" android:drawable="@drawable/bitmap_icon_login_pressed" />
  <item android:drawable="@drawable/bitmap_icon_login_normal" />
</selector>
```

## res/drawable/bg_luck_bag_type.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <stroke android:width="1dp" android:color="@color/color_ffffd07e" />
  <corners android:radius="4dp" />
</shape>
```

## res/drawable/bg_micro_apply_list.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <corners android:topLeftRadius="16dp" android:topRightRadius="16dp" />
  <solid android:color="@color/white" />
</shape>
```

## res/drawable/bg_micro_connecting_tips.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="1">
  <solid android:color="#ff0cbfac" />
</shape>
```

## res/drawable/bg_mine.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#fffff5e9"
      android:endColor="#fffffaf2"
      android:angle="270" />
</shape>
```

## res/drawable/bg_plant_bean_rank_list_avatar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="1">
  <solid android:color="@color/transparent" />
  <stroke android:width="2dp" android:color="#ffae4b13" />
</shape>
```

## res/drawable/bg_plant_bean_recharge.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ff5c2eff" />
  <corners android:radius="@dimen/dp_14" />
</shape>
```

## res/drawable/bg_plant_bean_record_item_avatar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="1">
  <solid android:color="#1fae4b13" />
</shape>
```

## res/drawable/bg_plant_bean_reward_record.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#ff6c46f3"
      android:endColor="#ff3b22b3"
      android:angle="270" />
  <corners
      android:topLeftRadius="12dp"
      android:topRightRadius="12dp"
      android:bottomLeftRadius="0dp"
      android:bottomRightRadius="0dp" />
</shape>
```

## res/drawable/bg_ranking_chat_tab.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#fffa5c70"
      android:endColor="#fffd7d42"
      android:angle="0" />
  <corners android:radius="40dp" />
  <stroke android:width="@dimen/dp_1" android:color="@color/white" />
</shape>
```

## res/drawable/bg_room_birthday_seek_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:id="@android:id/background">
    <shape>
      <corners android:radius="@dimen/dp_9" />
      <solid android:color="@color/transparent" />
    </shape>
  </item>
  <item android:id="@android:id/progress">
    <clip>
      <shape>
        <corners android:radius="@dimen/dp_9" />
        <gradient
            android:startColor="#ffffb500"
            android:endColor="#ffff7e00"
            android:angle="0" />
      </shape>
    </clip>
  </item>
</layer-list>
```

## res/drawable/bg_room_game_func.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#ff1071de"
      android:endColor="#ff003479"
      android:angle="135"
      android:type="0"
      android:centerColor="#ff0e8abf" />
</shape>
```

## res/drawable/bg_room_level.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners
      android:topLeftRadius="12dp"
      android:topRightRadius="12dp"
      android:bottomLeftRadius="0dp"
      android:bottomRightRadius="0dp" />
  <gradient
      android:startColor="#ff7b17b8"
      android:endColor="#ff422bca"
      android:angle="0" />
</shape>
```

## res/drawable/bg_room_level_manager.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="12dp" />
  <gradient
      android:startColor="#00ffffff"
      android:endColor="#1affffff"
      android:angle="0" />
</shape>
```

## res/values-ar/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-ar: 2750 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">مبروك .أنك أصبحت مضيف للمغامرة</string>
  <string name="abc_action_bar_home_description">التوجه إلى المنزل</string>
  <string name="abc_action_bar_up_description">التنقل إلى أعلى</string>
  <string name="abc_action_menu_overflow_description">خيارات أكثر</string>
  <string name="abc_action_mode_done">تم</string>
  <string name="abc_activity_chooser_view_see_all">عرض الكل</string>
  <string name="abc_activitychooserview_choose_application">اختيار تطبيق</string>
  <string name="abc_capital_off">إيقاف</string>
  <string name="abc_capital_on">مفعّلة</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">حذف</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">فضاء</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">القائمة+</string>
  <string name="abc_search_hint">بحث…</string>
  <string name="abc_searchview_description_clear">محو طلب البحث</string>
  <string name="abc_searchview_description_query">طلب بحث</string>
  <string name="abc_searchview_description_search">البحث</string>
  <string name="abc_searchview_description_submit">إرسال طلب البحث</string>
  <string name="abc_searchview_description_voice">بحث صوتي</string>
  <string name="abc_shareactionprovider_share_with">مشاركة مع</string>
  <string name="abc_shareactionprovider_share_with_application">مشاركة مع %s</string>
  <string name="abc_toolbar_collapse_description">تصغير</string>
  <string name="about_company_name">Time Online Information Technology Co.,Ltd</string>
  <string name="about_slogan">كيو لايف بدردشة الفيديو ,يسر الأذنين.</string>
  <string name="about_slogan_separator">كيو لايف</string>
  <string name="about_version_name">الإصدار %s</string>
  <string name="above_text">الأعلى</string>
  <string name="acc_block_success">تم حظر</string>
  <string name="access_users_home_pager">زيارة الصفحة الرئيسية</string>
  <string name="account_number_must_than_12_byte">حساب أطول من 12 رقمًا</string>
  <string name="account_text">حساب:</string>
  <string name="account_tip">حساب</string>
  <string name="accumulative_division">حصة تراكمية</string>
  <string name="activity_rule">قواعد النشاط</string>
  <string name="ad_to_personal_black_list_success">تم إضافة القائمة السوداء الشخصية ، فلن يتمكن من الدردشة معك بشكل خاص</string>
  <string name="add">زيادة</string>
  <string name="add_attention">تابع</string>
  <string name="add_beans_gold">الفاصوليا+%d</string>
  <string name="add_black_list">تم إدخالك في القائمة السوداء من قبل المشرف</string>
  <string name="add_room_blacklist">تم إضافة إلى القائمة السوداء</string>
  <string name="add_room_member">دخول</string>
  <string name="add_room_member_pay">هل تريد دفع %s كونيزات لتصبح عضوا في الغرفة</string>
  <string name="add_to_black_list">إدخال في القائمة السوداء</string>
  <string name="add_to_black_list_tip">إدخاله في القائمة السوداء؟ لن يتمكن من دخول هذه الغرفة بعد الإدخال</string>
  <string name="add_to_black_tip">هل أنت متأكد من إضافة %s إلى القائمة السوداء؟</string>
  <string name="add_to_personal_black_list">إضافة إلى القائمة السوداء الشخصية</string>
  <string name="add_to_personal_black_list_has_no_chat">هل تتأكد من إضافته إلى القائمة السوداء؟ لا يمكنه إرسال رسالة إليك بعد الإضافة</string>
  <string name="add_to_personal_black_list_has_no_enter_room">هل تتأكد من الإضافته إلى القائمة السوداء للغرف؟ لا يمكنه الدخول بعد الإضافة</string>
  <string name="add_to_room_black_list">اضافة إلى القائمة السوداء الغرفة</string>
  <string name="add_to_room_black_list_success">تم إضافة إلى القائمة السوداء ، لن يكون قادرًا على الدخول</string>
  <string name="added_to_treasure_chest">أضف %d كونيزات إلى</string>
  <string name="admin_no_data">لا يوجد غرفة لإدارة</string>
  <string name="advanced_team">جروب فخام</string>
  <string name="after_second_receive">بعد %d ثوان انقرها</string>
  <string name="agency_title">بيانات الوكالة</string>
  <string name="agent">قائمة الوكيل</string>
  <string name="agora_join_channel_fail_hint">تم فصل الجهاز، يرجى المحاولة مرة أخرى</string>
  <string name="agree">يوافق</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">بالتسجيل ، فإنك توافق على…</string>
  <string name="ait_me">أنا </string>
  <string name="album">ألبوم</string>
  <string name="album_empty">هذا الشخص كسول ، لم يقم بتحميل صورة بعد!</string>
  <string name="all_country">جميع</string>
  <string name="all_friends">جميع الأصدقاء</string>
  <string name="all_in_the_room">الكل في الغرفة</string>
  <string name="all_micro">كل المايكات</string>
  <string name="all_micro_select">كل</string>
  <string name="all_room">كل المستخدمين في الغرفة</string>
  <string name="all_user">جميع</string>
  <string name="already_live_current_room">لقد بدأت في بث هذا النوع من غرف البث المباشر.</string>
  <string name="already_live_should_close_check_result">لديك غرفة صوت يتم بثها. حاليا هل متأكد تريد إغلاق غرفة الصوت وبدء غرفة الفيديو؟</string>
  <string name="already_on_blacklist">كنت في القائمة السوداء من الطرف الآخر</string>
  <string name="already_owned">تم الاستلام</string>
  <string name="already_received">تم استلام</string>
  <string name="am">صباح</string>
  <string name="anchor_not_started">مضيف المفضل لم يبدأ البث بعد  فلنرى الآخرين ~</string>
  <string name="anchor_record">راتب المضيف</string>
  <string name="anchor_reject_connect_line">لا تقبل المضيف حاليًا طلبات تواصل المايك</string>
  <string name="anchor_switch_background_tips">المضيف سوف يعود قريبا</string>
  <string name="and_give_it_to">إرسال الي</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">كلمة المرور</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">مفتاح المرور</string>
  <string name="any_question_about_recharge">اي مشكلة حول الشحن</string>
  <string name="app_error_will_exit">عذرًا ، البرنامج غير طبيعي وسيخرج قريبًا.</string>
  <string name="app_name">كيو لايف</string>
  <string name="app_update_btn">انتقل إلى التحديث</string>
  <string name="app_update_remind">تذكير تحديث الاصدار؟</string>
  <string name="app_user_agreement">قم بتسجيل الدخول للموافقة على اتفاقية كيو لايف &gt;</string>
  <string name="apply_connecting_audio">جاري طلب تواصل مايك بالصوتي</string>
  <string name="apply_connecting_micro">%s تطلب تواصل المايك</string>
  <string name="approved">وافق</string>
  <string name="ask_again">يرجى إعطاء التطبيق الأذونات اللازمة بحيث يمكن للبرنامج العمل بشكل طبيعي</string>
  <string name="ask_camera">يرجى إعطاء إذن الألبوم للتطبيق حتى يمكن استخدامه بشكل طبيعي</string>
  <string name="at_user_send_error">شاشة مغلقة والميزة غير متوفرة</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="attention">متابع</string>
  <string name="attention_fail">فشل متابع</string>
  <string name="attention_success_tip">تم متابع</string>
  <string name="attention_you">متابعتك</string>
  <string name="auction_again">ابدأ المزاد</string>
  <string name="auction_cannot_less_start_price">لا يمكن أن يكون سعرك أقل من أدنى سعر ابتدائي</string>
  <string name="auction_current_highest_price">أعلى سعر المزاد حاليًا</string>
  <string name="auction_has_give_price">الانتهاء من التسعير</string>
  <string name="auction_need_give_price">تحتاج لتقديم السعر</string>
  <string name="auction_no_desc">لا يوجد وصف للمزاد</string>
  <string name="auction_over_highest_price">لتجاوز الأقصى سعر المزاد</string>
  <string name="auction_price_too_low">لا يمكن أن يكون سعرك أقل من أعلى سعر حالي</string>
  <string name="auction_settings">إعدادات المزاد لهذه الجول</string>
  <string name="auction_start">ابدأ المزاد</string>
  <string name="auction_start_price">سعر الإبتدائي</string>
  <string name="auction_start_price_current">سعر الإبتداء الحالي</string>
  <string name="audio_micro_apply_btn">طلب المايك</string>
  <string name="audio_micro_apply_can_not">المضيف لا يقبل الطلبات ليكون على المايك في الوقت الحالي</string>
  <string name="audio_micro_apply_hint">انضم إلى المناقشة وتحدث بحرية مع الجميع</string>
  <string name="audio_micro_apply_list_can_not">طلبات المايك معطلة</string>
  <string name="audio_micro_apply_list_empty">لا توجد طلبات مايك حاليًا</string>
  <string name="audio_micro_apply_list_title">قائمة الطلبات</string>
  <string name="audio_micro_apply_rule_tip">بعد فتح طلب التواصل مع الميكروفون, يمكن للجمهور التقدم بطلب ليكون على المايك، وسوف يدعو المضيف/صاحب الروم المستخدم للتواصل على المايك بعد الموافقة على التطبيق.</string>
  <string name="audio_micro_apply_title">التقدم بطلب للحصول على الميكروفون</string>
  <string name="audio_micro_apply_wait">تطبيق قيد التقدم</string>
  <string name="audio_micro_left_state_tip">غير متصل</string>
  <string name="audio_micro_no_empty_mic">فشل في الاتصال، لا توجد مايك متاحة</string>
  <string name="audio_minimize_open_live_preview_tips">هل تريد الخروج من الغرفة الحالية والدخول إلى الصفحة البث؟</string>
  <string name="audio_pk_pick_fail">آسفين على التأخير. حالياً دا نطابقك ويا مرشح جديد.</string>
  <string name="audio_pk_pick_suf">أطلق تحدّي</string>
  <string name="audio_pk_pick_wait">يرجى الانتظار بالدور</string>
  <string name="audio_room_owner_back_mic">العودة إلى الميكروفون الافتراضي</string>
  <string name="audio_room_pk_auto_match_fail">فشل العثور على الخصم، يرجى المحاولة مرة أخرى في وقت لاحق</string>
  <string name="audio_room_pk_btn">PK</string>
  <string name="audio_room_pk_click_to_cancel_matching">انقر لإلغاء المباراة</string>
  <string name="audio_room_pk_exter_gh">خارجي</string>
  <string name="audio_room_
```

## res/values-en/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-en: 84 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="ps_all_audio">All audio</string>
  <string name="ps_audio">Access to system recording permission denied</string>
  <string name="ps_audio_empty">You can use system recordings to record audio</string>
  <string name="ps_audio_error">The audio is corrupted</string>
  <string name="ps_camera">Get system camera permission denied</string>
  <string name="ps_camera_roll">CameraRoll</string>
  <string name="ps_camera_roll_num">%1$s (%2$d)</string>
  <string name="ps_cancel">Cancel</string>
  <string name="ps_choose_limit_seconds">Only videos from %1$ds to %2$ds can be selected</string>
  <string name="ps_choose_max_seconds">You can only select videos within %1$ds</string>
  <string name="ps_choose_min_seconds">You cannot select a video less than %1$ds</string>
  <string name="ps_completed">Completed</string>
  <string name="ps_confirm">Confirm</string>
  <string name="ps_current_month">This month</string>
  <string name="ps_current_week">This week</string>
  <string name="ps_data_exception">Get album data exception…</string>
  <string name="ps_data_null">There no data here…</string>
  <string name="ps_default_original_image">Original</string>
  <string name="ps_done">Complete</string>
  <string name="ps_done_front_num">%1$d/%2$d Ok</string>
  <string name="ps_editor">Editor</string>
  <string name="ps_empty">you can use your camera to take photos or videos</string>
  <string name="ps_empty_audio_title">No audio file\n</string>
  <string name="ps_empty_title">No video or photos\n</string>
  <string name="ps_error">The picture is corrupted</string>
  <string name="ps_gif_tag">gif</string>
  <string name="ps_go_setting">Go Setting</string>
  <string name="ps_jurisdiction">Read memory card access denied</string>
  <string name="ps_know">OK</string>
  <string name="ps_long_chart">Long</string>
  <string name="ps_message_audio_max_num">Select up to %1$s Audio</string>
  <string name="ps_message_max_num">Select up to %1$s images</string>
  <string name="ps_message_video_max_num">Select up to %1$s Video</string>
  <string name="ps_min_audio_num">The minimum audio selection cannot be less than %1$s</string>
  <string name="ps_min_img_num">The minimum selection of pictures shall not be less than %1$s</string>
  <string name="ps_min_video_num">Video Selection Cannot%1$sNumber</string>
  <string name="ps_not_crop_data">No cropped data</string>
  <string name="ps_original_image">Original (%1$s)</string>
  <string name="ps_pause_audio">Pause</string>
  <string name="ps_photograph">Take Picture</string>
  <string name="ps_play_audio">Play</string>
  <string name="ps_please">Please later…</string>
  <string name="ps_please_select">Please Select</string>
  <string name="ps_preview">Preview</string>
  <string name="ps_preview_image_num">%1$d/%2$d</string>
  <string name="ps_preview_num">Preview(%1$d)</string>
  <string name="ps_prompt">Prompt</string>
  <string name="ps_prompt_audio_content">Save audio to phone？</string>
  <string name="ps_prompt_image_content">Do you want to save pictures to your phone?</string>
  <string name="ps_prompt_video_content">Do you want to save video to your phone?</string>
  <string name="ps_quit_audio">Quit</string>
  <string name="ps_record_video">Record Video</string>
  <string name="ps_rule">not pictures or video</string>
  <string name="ps_save_audio_error">Audio save failed</string>
  <string name="ps_save_image_error">Picture save failed</string>
  <string name="ps_save_success">save successfully until</string>
  <string name="ps_save_video_error">Video save failed</string>
  <string name="ps_select">Choose</string>
  <string name="ps_select_audio_max_second">Select audio for more than %1$d s</string>
  <string name="ps_select_audio_min_second">Select audio for less than %1$d s</string>
  <string name="ps_select_max_size">The selected file is larger than %1$s</string>
  <string name="ps_select_min_size">The selected file is less than %1$s</string>
  <string name="ps_select_no_support">Unsupported selection type</string>
  <string name="ps_select_video_max_second">Select video for more than %1$d s</string>
  <string name="ps_select_video_min_second">Select video for less than %1$d s</string>
  <string name="ps_send">Complete</string>
  <string name="ps_send_num">Complete(%1$d/%2$d)</string>
  <string name="ps_stop_audio">Stop</string>
  <string name="ps_take_picture">Shot</string>
  <string name="ps_tape">Tape</string>
  <string name="ps_use_camera">Using camera</string>
  <string name="ps_use_sound">Using recording function</string>
  <string name="ps_video_error">The video is corrupted</string>
  <string name="ps_video_toast">Video not Preview</string>
  <string name="ps_warning">No Media files!</string>
  <string name="ps_webp_tag">webp</string>
  <string name="ucrop_crop">Crop</string>
  <string name="ucrop_gif_tag">gif</string>
  <string name="ucrop_label_edit_photo">Edit Photo</string>
  <string name="ucrop_label_original">Original</string>
  <string name="ucrop_menu_crop">Crop</string>
  <string name="ucrop_not_crop">not supported crop type</string>
  <string name="ucrop_rotate">Rotate</string>
  <string name="ucrop_scale">Scale</string>
</resources>

```

## res/values-es/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-es: 2747 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Felicitaciones por convertirse en un host de exploración\n</string>
  <string name="abc_action_bar_home_description">Ir a inicio</string>
  <string name="abc_action_bar_up_description">Desplazarse hacia arriba</string>
  <string name="abc_action_menu_overflow_description">Más opciones</string>
  <string name="abc_action_mode_done">Hecho</string>
  <string name="abc_activity_chooser_view_see_all">Ver todo</string>
  <string name="abc_activitychooserview_choose_application">Seleccionar una aplicación</string>
  <string name="abc_capital_off">DESACTIVADO</string>
  <string name="abc_capital_on">ACTIVADO</string>
  <string name="abc_menu_alt_shortcut_label">Alt +</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl +</string>
  <string name="abc_menu_delete_shortcut_label">Suprimir</string>
  <string name="abc_menu_enter_shortcut_label">Intro</string>
  <string name="abc_menu_function_shortcut_label">Función +</string>
  <string name="abc_menu_meta_shortcut_label">Meta +</string>
  <string name="abc_menu_shift_shortcut_label">Mayús +</string>
  <string name="abc_menu_space_shortcut_label">Espacio</string>
  <string name="abc_menu_sym_shortcut_label">Sym +</string>
  <string name="abc_prepend_shortcut_label">Menú +</string>
  <string name="abc_search_hint">Buscar…</string>
  <string name="abc_searchview_description_clear">Borrar consulta</string>
  <string name="abc_searchview_description_query">Consulta de búsqueda</string>
  <string name="abc_searchview_description_search">Buscar</string>
  <string name="abc_searchview_description_submit">Enviar consulta</string>
  <string name="abc_searchview_description_voice">Búsqueda por voz</string>
  <string name="abc_shareactionprovider_share_with">Compartir con</string>
  <string name="abc_shareactionprovider_share_with_application">Compartir con %s</string>
  <string name="abc_toolbar_collapse_description">Ocultar</string>
  <string name="about_company_name">Tiempo En Línea Tecnología de la Información Co., Ltd</string>
  <string name="about_slogan">KIYO chat de vídeo,voz muy delicada</string>
  <string name="about_slogan_separator">KIYO</string>
  <string name="about_version_name">Versión %s</string>
  <string name="above_text">Encima</string>
  <string name="acc_block_success">Prohibido con éxito</string>
  <string name="access_users_home_pager">Visite la página de inicio</string>
  <string name="account_number_must_than_12_byte">La longitud de la cuenta es mayor que 12 dígitos</string>
  <string name="account_text">Número de cuenta:</string>
  <string name="account_tip">Número de cuenta</string>
  <string name="accumulative_division">División acumulativa</string>
  <string name="activity_rule">Reglas de actividad</string>
  <string name="ad_to_personal_black_list_success">Éxito, él puede 't enviarle un mensaje</string>
  <string name="add">Agregar</string>
  <string name="add_attention">Añádase lo siguiente</string>
  <string name="add_beans_gold">Frijoles+%d</string>
  <string name="add_black_list">El administrador le ha puesto en la lista negra</string>
  <string name="add_room_blacklist">Agregar a la lista negra correctamente</string>
  <string name="add_room_member">Juntar</string>
  <string name="add_room_member_pay">Si pagar %s monedas de oro para convertirse en un miembro de la habitación</string>
  <string name="add_to_black_list">Añadir a la lista negra</string>
  <string name="add_to_black_list_tip">¿Añadir a la lista negra? No podrá entrar en esta sala después de unirse</string>
  <string name="add_to_black_tip">¿Está seguro de agregar %s a la lista negra?</string>
  <string name="add_to_personal_black_list">Añadir a la lista negra personal</string>
  <string name="add_to_personal_black_list_has_no_chat">¿Está seguro de añadir a la lista negra? Él no puede enviarle un mensaje después de agregar</string>
  <string name="add_to_personal_black_list_has_no_enter_room">¿Está seguro de agregar a la lista negra de la habitación? No puede entrar después de agregar</string>
  <string name="add_to_room_black_list">Agregar a la lista negra de la sala</string>
  <string name="add_to_room_black_list_success">Éxito, no podrá entrar</string>
  <string name="added_to_treasure_chest">agregar %d monedas en</string>
  <string name="admin_no_data">No tienes espacio para gestionar</string>
  <string name="advanced_team">Equipo avanzado</string>
  <string name="after_second_receive">Después de %d segundos para hacer clic en él</string>
  <string name="agency_title">Datos del gremio</string>
  <string name="agent">Lista de gremios</string>
  <string name="agora_join_channel_fail_hint">Dispositivo desconectado, inténtelo de nuevo</string>
  <string name="agree">Convenir</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">Al registrarse, usted acepta nuestro</string>
  <string name="ait_me">Me </string>
  <string name="album">Álbum</string>
  <string name="album_empty">¡Este tío es tan vago que aún no ha subido ninguna foto!</string>
  <string name="all_country">TODO</string>
  <string name="all_friends">Todos los amigos</string>
  <string name="all_in_the_room">Todo en la habitación</string>
  <string name="all_micro">Todo el micrófono</string>
  <string name="all_micro_select">todo</string>
  <string name="all_room">Todos los usuarios de la sala</string>
  <string name="all_user">Todo</string>
  <string name="already_live_current_room">Ha abierto una sala de este tipo.</string>
  <string name="already_live_should_close_check_result">Actualmente tiene una sala de audio está transmitiendo. ¿Está seguro de que desea cerrar la sala de audio e iniciar la sala de vídeo?</string>
  <string name="already_on_blacklist">Ya está en la lista negra del otro bando</string>
  <string name="already_owned">Recibido</string>
  <string name="already_received">Recopilado</string>
  <string name="am">a.m.</string>
  <string name="anchor_not_started">El anfitrión que te gusta aún no se ha transmitido en vivo,\n ve a ver a otro host primero</string>
  <string name="anchor_record">Salario del host</string>
  <string name="anchor_reject_connect_line">El anfitrión no acepta la vida de los huéspedes</string>
  <string name="anchor_switch_background_tips">El ancla estará de vuelta</string>
  <string name="and_give_it_to">y dársela a</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">Contraseña</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">Llave de acceso</string>
  <string name="any_question_about_recharge">¿Alguna pregunta sobre la recarga?</string>
  <string name="app_error_will_exit">Lo sentimos, el programa es un error y se cerrará.</string>
  <string name="app_name">KIYO</string>
  <string name="app_update_btn">Ir a actualizar</string>
  <string name="app_update_remind">Actualizar si se detecta la última versión</string>
  <string name="app_user_agreement">Registrarse significa que ha leído y aceptado el Acuerdo de usuario de KIYO</string>
  <string name="apply_connecting_audio">Aplicar</string>
  <string name="apply_connecting_micro">%s se está aplicando</string>
  <string name="approved">Aprobado</string>
  <string name="ask_again">Por favor, conceda los permisos necesarios para que el programa funcione.</string>
  <string name="ask_camera">Por favor, dé permiso al álbum de la aplicación para que se pueda usar normalmente.</string>
  <string name="at_user_send_error">El área de chat está cerrada y la función no está disponible</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="attention">Seguir</string>
  <string name="attention_fail">Después de un error</string>
  <string name="attention_success_tip">¡Sigue el éxito,Ambos se siguen el uno al otro!</string>
  <string name="attention_you">Te siguió</string>
  <string name="auction_again">Iniciar una subasta</string>
  <string name="auction_cannot_less_start_price">Su precio no puede ser inferior al precio mínimo de partida</string>
  <string name="auction_current_highest_price">Precio de oferta más alto actual</string>
  <string name="auction_has_give_price">Ya has pujado</string>
  <string name="auction_need_give_price">También debes pujar</string>
  <string name="auction_no_desc">Sin descripción de la subasta</string>
  <string name="auction_over_highest_price">Para superar el precio máximo de puja</string>
  <string name="auction_price_too_low">Su precio no puede ser inferior al precio máximo actual</string>
  <string name="auction_settings">Configuración actual de la ronda de subastas</string>
  <string name="auction_start">Iniciar pujas</string>
  <string name="auction_start_price">Precio de salida:</string>
  <string name="auction_start_price_current">Precio de salida actual</string>
  <string name="audio_micro_apply_btn">Solicitar Micro</string>
  <string name="audio_micro_apply_can_not">El anfitrión no acepta solicitudes para estar en el micrófono por el momento.</string>
  <string name="audio_micro_apply_hint">Únete a la discusión y habla libremente con todos.</string>
  <string name="audio_micro_apply_list_can_not">Peticiones de micro desactivadas.</string>
  <string name="audio_micro_apply_list_empty">Aún no hay solicitudes de micro.</string>
  <string name="audio_micro_apply_list_title">Lista de solicitudes</string>
  <string name="audio_micro_apply_rule_tip">Después de abrir la solicitud para estar en el micrófono, la audiencia puede solicitar estar en el micrófono. El anfitrión o administrador de la sala invitará al usuario a comunicarse por el micrófono una vez aprobada la solicitud.</string>
  <string name="audio_micro_apply_title">Solicitar estar en el micrófono</string>
  <string name="audio_micro_apply_wait">Solicitud en proceso.</string>
  <string name="audio_micro_left_state_tip">Fuera
```

## res/values-fa/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-fa: 2556 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">تبریک می‌گوییم که میزبان کاوشگر هستید</string>
  <string name="abc_action_bar_home_description">پیمایش به صفحه اصلی</string>
  <string name="abc_action_bar_up_description">رفتن به بالا</string>
  <string name="abc_action_menu_overflow_description">گزینه‌های بیشتر</string>
  <string name="abc_action_mode_done">تمام</string>
  <string name="abc_activity_chooser_view_see_all">دیدن همه</string>
  <string name="abc_activitychooserview_choose_application">انتخاب برنامه</string>
  <string name="abc_capital_off">خاموش</string>
  <string name="abc_capital_on">روشن</string>
  <string name="abc_menu_alt_shortcut_label">‎Alt+‎</string>
  <string name="abc_menu_ctrl_shortcut_label">‎Ctrl+‎</string>
  <string name="abc_menu_delete_shortcut_label">حذف</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">‎Function+‎</string>
  <string name="abc_menu_meta_shortcut_label">‎Meta+‎</string>
  <string name="abc_menu_shift_shortcut_label">‎Shift+‎</string>
  <string name="abc_menu_space_shortcut_label">فاصله</string>
  <string name="abc_menu_sym_shortcut_label">‎Sym+‎</string>
  <string name="abc_prepend_shortcut_label">منو+</string>
  <string name="abc_search_hint">جستجو…‏</string>
  <string name="abc_searchview_description_clear">پاک کردن پُرسمان</string>
  <string name="abc_searchview_description_query">درخواست جستجو</string>
  <string name="abc_searchview_description_search">جستجو</string>
  <string name="abc_searchview_description_submit">ارسال پُرسمان</string>
  <string name="abc_searchview_description_voice">جستجوی گفتاری</string>
  <string name="abc_shareactionprovider_share_with">هم‌رسانی با</string>
  <string name="abc_shareactionprovider_share_with_application">هم‌رسانی با %s</string>
  <string name="abc_toolbar_collapse_description">کوچک کردن</string>
  <string name="about_company_name">Time Online Information Technology Co.,Ltd</string>
  <string name="about_slogan">چت صوتی KIYO، صدای بسیار ظریف</string>
  <string name="about_slogan_separator">KIYO</string>
  <string name="about_version_name">%sنسخه</string>
  <string name="above_text">بالا</string>
  <string name="acc_block_success">با موفقیت ممنوع شد</string>
  <string name="access_users_home_pager">از صفحه اصلی بازدید کنید</string>
  <string name="account_number_must_than_12_byte">طول حساب بیشتر از 12 رقم است</string>
  <string name="account_text">:شماره حساب</string>
  <string name="account_tip">حساب</string>
  <string name="accumulative_division">بخش انباشته</string>
  <string name="activity_rule">قوانین فعالیت</string>
  <string name="ad_to_personal_black_list_success">موفق باشید، او نمی تواند برای شما پیامی بفرستد</string>
  <string name="add">اضافه کنید</string>
  <string name="add_attention">موارد زیر را اضافه کنید</string>
  <string name="add_beans_gold">لوبیا + %d</string>
  <string name="add_black_list">شما توسط مدیر در لیست سیاه قرار گرفته اید</string>
  <string name="add_room_blacklist">با موفقیت به لیست سیاه اضافه شد</string>
  <string name="add_room_member">بپیوندید</string>
  <string name="add_room_member_pay">آیا برای عضویت در اتاق، سکه های طلا %s پرداخت شود</string>
  <string name="add_to_black_list">به لیست سیاه اضافه کنید</string>
  <string name="add_to_black_list_tip">به لیست سیاه اضافه شود؟ او پس از عضویت نمی تواند وارد این اتاق شود</string>
  <string name="add_to_black_tip">آیا مطمئن هستید که %s را به لیست سیاه اضافه می کنید؟</string>
  <string name="add_to_personal_black_list">به لیست سیاه شخصی اضافه کنید</string>
  <string name="add_to_personal_black_list_has_no_chat">آیا مطمئن هستید که به لیست سیاه اضافه می شوید؟ او نمی تواند پس از افزودن پیامی برای شما ارسال کند</string>
  <string name="add_to_personal_black_list_has_no_enter_room">آیا مطمئن هستید که به لیست سیاه اتاق اضافه می کنید؟ او نمی تواند پس از افزودن وارد شود</string>
  <string name="add_to_room_black_list">به لیست سیاه اتاق اضافه کنید</string>
  <string name="add_to_room_black_list_success">موفقیت، او نمی تواند وارد شود</string>
  <string name="added_to_treasure_chest">سکه های %d را به آن اضافه کنید</string>
  <string name="admin_no_data">شما جایی برای مدیریت ندارید</string>
  <string name="advanced_team">تیم پیشرفته</string>
  <string name="after_second_receive">بعد از %d ثانیه روی آن کلیک کنید</string>
  <string name="agency_title">داده های آژانس</string>
  <string name="agent">آژانس</string>
  <string name="agora_join_channel_fail_hint">دستگاه قطع شد، لطفاً دوباره امتحان کنید</string>
  <string name="agree">موافقم</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">با ثبت نام، با ما موافقت می کنید</string>
  <string name="ait_me">من</string>
  <string name="album">آلبوم</string>
  <string name="album_empty">！این مرد تنبل است و هنوز عکسی آپلود نکرده است</string>
  <string name="all_country">همه</string>
  <string name="all_friends">همه دوستان</string>
  <string name="all_in_the_room">همه در اتاق</string>
  <string name="all_micro">همه میکروفون ها</string>
  <string name="all_micro_select">همه</string>
  <string name="all_room">کاربر تمام اتاق</string>
  <string name="all_user">همه</string>
  <string name="already_live_current_room">شما شروع به پخش این نوع اتاق زنده کرده اید.</string>
  <string name="already_live_should_close_check_result">شما در حال حاضر یک اتاق صوتی در حال پخش دارید. آیا مطمئنید که می‌خواهید اتاق صوتی را ببندید و اتاق ویدیو را راه‌اندازی کنید؟</string>
  <string name="already_on_blacklist">این کاربر تأیید صحت دوست را روشن کرده است و فقط دوستان می توانند پیام ارسال کنند.</string>
  <string name="already_owned">دریافت کرد</string>
  <string name="already_received">قبلا دریافت شده است</string>
  <string name="am">AM</string>
  <string name="anchor_not_started">میزبانی که دوست دارید هنوز به صورت زنده پخش نشده است،\n ابتدا میزبان دیگری را ببینید</string>
  <string name="anchor_record">حقوق میزبان</string>
  <string name="anchor_reject_connect_line">میزبان اقامت مهمان را نمی پذیرد</string>
  <string name="anchor_switch_background_tips">میزبان به زودی برمی گردد</string>
  <string name="and_give_it_to">و به آن بدهید</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">گذرواژه</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">گذرکلید</string>
  <string name="any_question_about_recharge">آیا در مورد شارژ مجدد سوالی دارید؟</string>
  <string name="app_error_will_exit">با عرض پوزش، برنامه خطا دارد و بسته می شود.</string>
  <string name="app_name">KIYO</string>
  <string name="app_update_btn">برو آپدیت کن</string>
  <string name="app_update_remind">در صورت بروز رسانی آخرین نسخه، تشخیص داده می شود</string>
  <string name="app_user_agreement">برای موافقت با 《قرارداد KIYO》 وارد شوید</string>
  <string name="apply_connecting_audio">اعمال کردن</string>
  <string name="apply_connecting_micro">%s در حال اعمال است</string>
  <string name="approved">تصویب شد</string>
  <string name="ask_again">لطفا مجوزهای لازم را برای اجرای برنامه بدهید.</string>
  <string name="ask_camera">لطفاً به آلبوم برنامه اجازه دهید تا بتوان از آن به طور معمول استفاده کرد.</string>
  <string name="at_user_send_error">منطقه چت بسته است و این ویژگی در دسترس نیست</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="attention">فالو کنید</string>
  <string name="attention_fail">دنبال کردن ناموفق بود</string>
  <string name="attention_success_tip">موفقیت را دنبال کنید </string>
  <string name="attention_you">دنبالت کرد</string>
  <string name="auction_again">حراج را آغاز کنید</string>
  <string name="auction_cannot_less_start_price">قیمت شما نمی تواند کمتر از حداقل قیمت اولیه باشد</string>
  <string name="auction_current_highest_price">بالاترین قیمت پیشنهادی فعلی</string>
  <string name="auction_has_give_price">شما قبلا پیشنهاد داده اید</string>
  <string name="auction_need_give_price">شما همچنین باید پیشنهاد بدهید</string>
  <string name="auction_no_desc">بدون شرح حراج</string>
  <string name="auction_over_highest_price">برای تجاوز از حداکثر قیمت پیشنهادی</string>
  <string name="auction_price_too_low">قیمت شما نمی تواند کمتر از حداکثر قیمت فعلی باشد</string>
  <string name="auction_settings">دور فعلی تنظیمات حراج</string>
  <string name="auction_start">شروع به مناقصه کنید</string>
  <string name="auction_start_price">قیمت شروع:</string>
  <string name="auction_start_price_current">قیمت شروع فعلی</string>
  <string name="audio_micro_apply_btn">درخواست میکروفون</string>
  <string name="audio_micro_apply_can_not">میزبان در حال حاضر درخواست‌های مربوط به حضور در میکروفون را نمی‌پذیرد.</string>
  <string name="audio_micro_apply_hint">به بحث بپیوندید و آزادانه با همه صحبت کنید.</string>
  <string name="audio_micro_apply_list_can_not">درخواست میکروفون غیرفعال است</string>
  <string name="audio_micro_apply_list_empty">فعلاً درخواست میکروفونی ثبت نشده</string>
  <string name="audio_micro_apply_list_title">لیست درخواست‌ها</string>
  <string name="audio_micro_apply_rule_tip">پس از باز شدن درخواست میکروفون، حضار می‌توانند برای حضور در میکروفون درخواست دهند. مدیر میزبان/اتاق پس از تأیید درخواست، از کاربر دعوت می‌کند تا در میکروفون باشد.</string>
  <string name="audio_micro_apply_title">درخواست میکروفون</string>
  <string name="audio_micro_apply_wait">درخواست در حال انجام است.</string>
  <string name="audio_micro_left_state_tip">آفلاین</string>
  <string name="audio_micro_no_empty_mic">اتصال ناموفق بود، میکروفونی در دسترس نبود</string>
  <string name="audio_minimize_open_live_preview_tips">آیا می خواهید از اتاق فعلی خارج شوید و وارد صفحه زنده شوید؟</string>
  <string name="audio_pk_pick_fail">بابت تاخیر عذرخواهی می‌کنیم. در حال حاضر در حال تطبیق شما با یک کاندیدای جدید هستیم.</string>
  <string name="audio_pk_pick_suf">چالش راه‌اندازی</string>
  <string name="audio_pk_pick_wait">لطفاً در صف منتظر بمانید.</string>
  <string name="au
```

## res/values-h320dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="material_timepicker_dialog_buttons_margin_top">8dp</dimen>
</resources>

```

## res/values-h360dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="mtrl_calendar_bottom_padding">4dp</dimen>
  <dimen name="mtrl_calendar_day_corner">18dp</dimen>
  <dimen name="mtrl_calendar_day_height">40dp</dimen>
  <dimen name="mtrl_calendar_day_horizontal_padding">2dp</dimen>
  <dimen name="mtrl_calendar_day_vertical_padding">2dp</dimen>
  <dimen name="mtrl_calendar_day_width">40dp</dimen>
  <dimen name="mtrl_calendar_days_of_week_height">20dp</dimen>
  <dimen name="mtrl_calendar_landscape_header_width">128dp</dimen>
  <dimen name="mtrl_calendar_month_horizontal_padding">4dp</dimen>
</resources>

```

## res/values-h480dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="mtrl_calendar_bottom_padding">0dp</dimen>
  <dimen name="mtrl_calendar_day_corner">22dp</dimen>
  <dimen name="mtrl_calendar_day_height">48dp</dimen>
  <dimen name="mtrl_calendar_day_width">48dp</dimen>
  <dimen name="mtrl_calendar_landscape_header_width">168dp</dimen>
  <dimen name="mtrl_calendar_month_horizontal_padding">0dp</dimen>
</resources>

```

## res/values-h550dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="material_timepicker_dialog_buttons_margin_top">24dp</dimen>
</resources>

```

## res/values-h720dp/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="abc_alert_dialog_button_bar_height">54dp</dimen>
</resources>

```

## res/values-in/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-in: 2744 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Selamat, Anda telah menjadi penjelajah host  n</string>
  <string name="abc_action_bar_home_description">Tunjukkan jalan ke rumah</string>
  <string name="abc_action_bar_up_description">Kembali ke atas</string>
  <string name="abc_action_menu_overflow_description">Opsi lainnya</string>
  <string name="abc_action_mode_done">Selesai</string>
  <string name="abc_activity_chooser_view_see_all">Lihat semua</string>
  <string name="abc_activitychooserview_choose_application">Pilih aplikasi</string>
  <string name="abc_capital_off">NONAKTIF</string>
  <string name="abc_capital_on">AKTIF</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">spasi</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Telusuri...</string>
  <string name="abc_searchview_description_clear">Hapus kueri</string>
  <string name="abc_searchview_description_query">Telusuri kueri</string>
  <string name="abc_searchview_description_search">Telusuri</string>
  <string name="abc_searchview_description_submit">Kirim kueri</string>
  <string name="abc_searchview_description_voice">Penelusuran suara</string>
  <string name="abc_shareactionprovider_share_with">Bagikan dengan</string>
  <string name="abc_shareactionprovider_share_with_application">Bagikan dengan %s</string>
  <string name="abc_toolbar_collapse_description">Ciutkan</string>
  <string name="about_company_name">Time Online Information Technology Co., Ltd</string>
  <string name="about_slogan">Obrolan video langsung KIYO, suara yang sangat halus</string>
  <string name="about_slogan_separator">KIYO</string>
  <string name="about_version_name">Versi %s</string>
  <string name="above_text">Atas</string>
  <string name="acc_block_success">berhasil diblokir</string>
  <string name="access_users_home_pager">Kunjungi beranda</string>
  <string name="account_number_must_than_12_byte">Panjang akun lebih dari 12 digit</string>
  <string name="account_text">nomor akun:</string>
  <string name="account_tip">Akun</string>
  <string name="accumulative_division">Divisi Akumulatif</string>
  <string name="activity_rule">Aturan aktivitas</string>
  <string name="ad_to_personal_black_list_success">Berhasil, dia tidak dapat mengirimi Anda pesan</string>
  <string name="add">Tambah</string>
  <string name="add_attention">Tambahkan yang berikut</string>
  <string name="add_beans_gold">Kacang+%d</string>
  <string name="add_black_list">Anda telah masuk daftar hitam oleh administrator</string>
  <string name="add_room_blacklist">Berhasil menambahkan ke daftar hitam</string>
  <string name="add_room_member">Gabung</string>
  <string name="add_room_member_pay">Apakah akan membayar koin emas %s untuk menjadi anggota kamar</string>
  <string name="add_to_black_list">Tambahkan ke daftar hitam</string>
  <string name="add_to_black_list_tip">Tambahkan ke daftar hitam? Dia tidak akan bisa memasuki kamar ini setelah bergabung</string>
  <string name="add_to_black_tip">Anda yakin akan menambahkan %s ke daftar hitam?</string>
  <string name="add_to_personal_black_list">Tambahkan ke daftar hitam pribadi</string>
  <string name="add_to_personal_black_list_has_no_chat">Anda yakin akan menambahkan ke daftar hitam? Dia tidak dapat mengirimi Anda pesan setelah menambahkan</string>
  <string name="add_to_personal_black_list_has_no_enter_room">Anda yakin menambahkan ke daftar hitam ruang? Dia tidak bisa masuk setelah menambahkan</string>
  <string name="add_to_room_black_list">Tambahkan ke daftar hitam ruangan</string>
  <string name="add_to_room_black_list_success">Sukses, dia tidak akan bisa masuk</string>
  <string name="added_to_treasure_chest">tambahkan %d koin ke</string>
  <string name="admin_no_data">Anda tidak memiliki ruang untuk dikelola</string>
  <string name="advanced_team">Tim tingkat lanjut</string>
  <string name="after_second_receive">Setelah %d detik untuk mengekliknya</string>
  <string name="agency_title">Data agensi</string>
  <string name="agent">Agensi</string>
  <string name="agora_join_channel_fail_hint">Perangkat terputus, silakan coba lagi</string>
  <string name="agree">Setuju</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">Dengan mendaftar, Anda menyetujui</string>
  <string name="ait_me">Saya </string>
  <string name="album">Album</string>
  <string name="album_empty">Orang ini malas dan belum mengunggah foto!</string>
  <string name="all_country">Semua</string>
  <string name="all_friends">Semua teman</string>
  <string name="all_in_the_room">Semua di dalam kamar</string>
  <string name="all_micro">semua mikrofon</string>
  <string name="all_micro_select">semua</string>
  <string name="all_room">semua pengguna kamar</string>
  <string name="all_user">Semua</string>
  <string name="already_live_current_room">Anda telah mulai menyiarkan ruang livestreaming jenis ini.</string>
  <string name="already_live_should_close_check_result">Saat ini Anda memiliki ruang audio yang sedang disiarkan. Yakin ingin menutup ruang audio dan memulai ruang video?</string>
  <string name="already_on_blacklist">Pengguna ini telah mengaktifkan verifikasi teman dan hanya teman yang dapat mengirim pesan.</string>
  <string name="already_owned">Diterima</string>
  <string name="already_received">Sudah diterima</string>
  <string name="am">AM</string>
  <string name="anchor_not_started">Host yang Anda suka belum disiarkan live, \n lihat host lain dulu</string>
  <string name="anchor_record">Gaji penyiar</string>
  <string name="anchor_reject_connect_line">Host tidak menerima tamu yang tinggal</string>
  <string name="anchor_switch_background_tips">Host akan segera kembali</string>
  <string name="and_give_it_to">dan berikan kepada</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">Sandi</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">Kunci sandi</string>
  <string name="any_question_about_recharge">Any question about recharge?</string>
  <string name="app_error_will_exit">Maaf,programnye error dan akan ditutup.</string>
  <string name="app_name">KIYO</string>
  <string name="app_update_btn">Pergi untuk memperbarui</string>
  <string name="app_update_remind">terdeteks jika versi istest adalah update</string>
  <string name="app_user_agreement">Masuk untuk menyetujui 《KIYO Agreement》</string>
  <string name="apply_connecting_audio">Menerapkan</string>
  <string name="apply_connecting_micro">%s sedang menerapkan</string>
  <string name="approved">Disetujui</string>
  <string name="ask_again">Tolong beri izin yang diperlukan untuk membuat program bekerja.</string>
  <string name="ask_camera">Tolong beri izin album aplikasi agar dapat digunakan secara normal.</string>
  <string name="at_user_send_error">Area obrolan ditutup dan fitur tidak tersedia</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s&lt;/font&gt;</string>
  <string name="attention">Mengikuti</string>
  <string name="attention_fail">Mengikuti gagal</string>
  <string name="attention_success_tip">Ikuti kesuksesan</string>
  <string name="attention_you">Mengikuti Anda</string>
  <string name="auction_again">Mulailah lelang</string>
  <string name="auction_cannot_less_start_price">Harga Anda tidak boleh kurang dari harga awal minimum</string>
  <string name="auction_current_highest_price">Harga penawaran tertinggi saat ini</string>
  <string name="auction_has_give_price">Anda sudah menawar</string>
  <string name="auction_need_give_price">Anda juga perlu menawar</string>
  <string name="auction_no_desc">Tidak ada deskripsi lelang</string>
  <string name="auction_over_highest_price">Untuk melebihi harga tawaran maksimum</string>
  <string name="auction_price_too_low">Harga Anda tidak boleh kurang dari harga maksimum saat ini</string>
  <string name="auction_settings">Putaran pengaturan lelang saat ini</string>
  <string name="auction_start">Mulailah mengulur</string>
  <string name="auction_start_price">Harga satrting:</string>
  <string name="auction_start_price_current">Harga awal saat ini</string>
  <string name="audio_micro_apply_btn">Minta Mik</string>
  <string name="audio_micro_apply_can_not">Pembawa acara tidak menerima permohonan untuk menjadi pembicara untuk sementara waktu</string>
  <string name="audio_micro_apply_hint">Bergabunglah dalam diskusi dan berbicaralah dengan bebas dengan semua orang</string>
  <string name="audio_micro_apply_list_can_not">Permintaan mik dinonaktifkan.</string>
  <string name="audio_micro_apply_list_empty">Belum ada permintaan mik.</string>
  <string name="audio_micro_apply_list_title">Daftar Permohonan</string>
  <string name="audio_micro_apply_rule_tip">Setelah pendaftaran untuk menjadi pembicara dibuka, audiens dapat mengajukan permohonan untuk menjadi pembicara, dan pembawa acara/manajer ruangan akan mengundang pengguna untuk berkomunikasi melalui mikrofon setelah permohonan disetujui.</string>
  <string name="audio_micro_apply_title">Ajukan permohonan untuk menjadi pembicara</string>
  <string name="audio_micro_apply_wait">Pendaftaran sedang berlangsung</string>
  <string name="audio_micro_left_state_tip">Offline</string>
  <string name="audio_micro_no_empty_mic">Gagal terhubung, tidak ada slot yang tersedia</string>
  <string name="audio_minimize_open_live_preview_tips">Apakah Anda ingin 
```

## res/values/strings.xml (preview)
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values: 2869 strings, 13422 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Congratulations on becoming an explor host\n</string>
  <string name="abc_action_bar_home_description">Navigate home</string>
  <string name="abc_action_bar_up_description">Navigate up</string>
  <string name="abc_action_menu_overflow_description">More options</string>
  <string name="abc_action_mode_done">Done</string>
  <string name="abc_activity_chooser_view_see_all">See all</string>
  <string name="abc_activitychooserview_choose_application">Choose an app</string>
  <string name="abc_capital_off">OFF</string>
  <string name="abc_capital_on">ON</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Search…</string>
  <string name="abc_searchview_description_clear">Clear query</string>
  <string name="abc_searchview_description_query">Search query</string>
  <string name="abc_searchview_description_search">Search</string>
  <string name="abc_searchview_description_submit">Submit query</string>
  <string name="abc_searchview_description_voice">Voice search</string>
  <string name="abc_shareactionprovider_share_with">Share with</string>
  <string name="abc_shareactionprovider_share_with_application">Share with %s</string>
  <string name="abc_toolbar_collapse_description">Collapse</string>
  <string name="about_company_name">Time Online Information Technology Co.,Ltd</string>
  <string name="about_slogan">KIYO voice chat，very delicate voice</string>
  <string name="about_slogan_separator">KIYO</string>
  <string name="about_version_name">Version %s</string>
  <string name="above_text">Above</string>
  <string name="acc_block_success">Successfully banned</string>
  <string name="access_users_home_pager">Visit homepage</string>
  <string name="account_number_must_than_12_byte">Account length is greater than 12 digits</string>
  <string name="account_text">account number:</string>
  <string name="account_tip">Account</string>
  <string name="accumulative_division">Accumulative Division</string>
  <string name="activity_rule">Activity Rules</string>
  <string name="ad_to_personal_black_list_success">Success, he can't send you a message</string>
  <string name="add">Add</string>
  <string name="add_attention">Add following</string>
  <string name="add_beans_gold">Beans+%d</string>
  <string name="add_black_list">You have been blacklisted by the administrator</string>
  <string name="add_room_blacklist">Add to blacklist successfully</string>
  <string name="add_room_member">Join</string>
  <string name="add_room_member_pay">Whether to pay %s gold coins to become a room member</string>
  <string name="add_to_black_list">Add to blacklist list</string>
  <string name="add_to_black_list_tip">Add to blacklist? He will not be able to enter this room after joining</string>
  <string name="add_to_black_tip">Are you sure to add %s into blacklist?</string>
  <string name="add_to_personal_black_list">Add to personal blacklist</string>
  <string name="add_to_personal_black_list_has_no_chat">Are you sure to add to the blacklist? He can't send you a message after adding</string>
  <string name="add_to_personal_black_list_has_no_enter_room">Are you sure add to room blacklist?He can not enter after adding</string>
  <string name="add_to_room_black_list">Add to the room blacklist</string>
  <string name="add_to_room_black_list_success">Success, he will not be able to enter</string>
  <string name="added_to_treasure_chest">add %d coins into</string>
  <string name="admin_no_data">You have no room to manage</string>
  <string name="advanced_team">Advanced team</string>
  <string name="after_second_receive">After %d seconds to click on it</string>
  <string name="agency_title">Agency data</string>
  <string name="agent">Agency</string>
  <string name="agora_join_channel_fail_hint">Device disconnected, please try again</string>
  <string name="agree">Agree</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">By signing up, you agree to our</string>
  <string name="ait_me">Me </string>
  <string name="album">Album</string>
  <string name="album_empty">This guy is lazy and hasn't uploaded photos yet!</string>
  <string name="all_country">ALL</string>
  <string name="all_friends">All friends</string>
  <string name="all_in_the_room">All In The Room</string>
  <string name="all_micro">All mic</string>
  <string name="all_micro_select">All</string>
  <string name="all_room">All Room User</string>
  <string name="all_user">All</string>
  <string name="already_live_current_room">You have started broadcasting this type of live room.</string>
  <string name="already_live_should_close_check_result">You currently have a audio room is broadcasting. Are you sure you want to close the audio room and start the video room?</string>
  <string name="already_on_blacklist">This user has turned on friend verification and only friends can send message.</string>
  <string name="already_owned">Received</string>
  <string name="already_received">Already received</string>
  <string name="am">AM</string>
  <string name="anchor_not_started">The host you like hasn’t been broadcast live yet,\n go see other host first</string>
  <string name="anchor_record">Host salary</string>
  <string name="anchor_reject_connect_line">Host does not accept guest living</string>
  <string name="anchor_switch_background_tips">Host will come back soon</string>
  <string name="and_give_it_to">and give it to</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">Password</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">Passkey</string>
  <string name="androidx_startup">androidx.startup</string>
  <string name="any_question_about_recharge">Any question about recharge?</string>
  <string name="app_error_will_exit">Sorry, the program is error and will close.</string>
  <string name="app_name">Kiyo</string>
  <string name="app_update_btn">Go Update</string>
  <string name="app_update_remind">Detected if the latest version is updated</string>
  <string name="app_user_agreement">Sign in to agree 《KIYO Agreement》</string>
  <string name="appbar_scrolling_view_behavior">com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior</string>
  <string name="apply_connecting_audio">Applying</string>
  <string name="apply_connecting_micro">%s is applying</string>
  <string name="approved">Approved</string>
  <string name="ask_again">Please give the necessary permissions to make the program work.</string>
  <string name="ask_camera">Please give the app album permission so that it can be used normally.</string>
  <string name="at_user_send_error">The chat area is closed and the feature is not available</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="attention">Follow</string>
  <string name="attention_fail">Following failed</string>
  <string name="attention_success_tip">Follow success</string>
  <string name="attention_you">Followed you</string>
  <string name="auction_again">Initiate an auction</string>
  <string name="auction_cannot_less_start_price">Your price cannot be less than the minimum starting price</string>
  <string name="auction_current_highest_price">Current highest bid price</string>
  <string name="auction_has_give_price">You have already bid</string>
  <string name="auction_need_give_price">You also need to bid</string>
  <string name="auction_no_desc">No auction description</string>
  <string name="auction_over_highest_price">To exceed the maximum bid price</string>
  <string name="auction_price_too_low">Your price cannot be less than the current maximum price</string>
  <string name="auction_settings">Current round of auction settings</string>
  <string name="auction_start">Start bidding</string>
  <string name="auction_start_price">Starting price:</string>
  <string name="auction_start_price_current">Current starting price</string>
  <string name="audio_micro_apply_btn">Request Mic</string>
  <string name="audio_micro_apply_can_not">The host is not accepting applications to be on the microphone for the time being</string>
  <string name="audio_micro_apply_hint">Join the discussion and speak freely with everyone</string>
  <string name="audio_micro_apply_list_can_not">Mic requests are disabled.</string>
  <string name="audio_micro_apply_list_empty">No mic requests yet.</string>
  <string name="audio_micro_apply_list_title">Application List</string>
  <string name="audio_micro_apply_rule_tip">After the application for being on the microphone is opened, the audience can apply to be on the microphone, and the host/room manager will invite the user to communicate on the microphone after the application is approved.</string>
  <string name="audio_micro_apply_title">Apply to be on the microphone</string>
  <string name="audio_micro_apply_wait">Application in progress</string>
  <string name="audio_micro_left_state_tip">Offline</string>
  <string name="audio_micro_no_empty_mic">Failed to connect, no available slots</string>
  <string name="audio_minimize_open_live_preview_tips">Do you want to exit the current room and enter the live page?</string>
  <string name="audio_pk_pick_fail">Sorry for being late. We are currently matching you with a new candidate.</string>
  <string name="audio_pk_pick_suf">launched a challenge</string>
  <string name="audio_pk_pick_wait">Please wait in line.</string>
  <string name="audio_room_owner_back_mic">Return to Default Mic Position</string>
  <string name="audio_room_pk_auto_match_fail">Failed to find opponent,please try again later</string>
  <string name="audio_room_pk_btn">PK</string>
  <string name="audio_room_pk_click_to_cancel_matching">Click to cancel match</string>
  <string name="audio_room_pk_exter_gh">exter</string>
  <string name="audio_room_pk_friend_invite">Invites you to a PK match!</string>
  <string name="audio_room_pk_guru_gh">guru</string>
  <string name="audio_room_pk_house_rank">Room ranking</string>
  <string name="audio_room_pk_in_pk_leave_hint">Please don't leave while pk is in progress</string>
  <string name="audio_room_pk_invite_agree">Agree</string>
  <string name="audio_room_pk_invite_friend">invite friends</string>
  <string name="audio_room_pk_invite_reject">Reject</string>
  <string name="audio_room_pk_match">Random match</string>
  <string name="audio_room_pk_match_successful">Match successfully</string>
  <string name="audio_room_pk_matching">Matching...</string>
  <string name="audio_room_pk_no_caculate_rank">(Does not calculate ranking)</string>
  <string name="audio_room_pk_point_title">points+</string>
  <string name="audio_room_pk_rank_rule">After the start, the competition is based on the value of the gift received</string>
  <string name="audio_room_pk_rank_score">%1$s points</string>
  <string name="audio_room_pk_reward_gold">Coins</string>
  <string name="audio_room_pk_reward_point">Points</string>
  <string name="audio_room_pk_reward_title">Reward</string>
  <string name="audio_room_pk_sage_gh">sage</string>
  <string name="audio_room_pk_season">%s</string>
  <string name="audio_room_pk_start_after_second">Start PK after %1$s s</string>
  <string name="audio_room_pk_starting">PK in progress</string>
  <string name="audio_room_pk_status_draw">Draw</string>
  <string name="audio_room_pk_status_lose">Lose</string>
  <string name="audio_room_pk_status_victory">Victory</string>
  <string name="audio_room_pk_wait_accept">Wait for the other party to accept the PK invitation</string>
  <string name="audio_room_pk_waiting_time">Waiting time: %1$s s</string>
  <string name="audio_room_pk_week_join">This week's pk number</string>
  <string name="audio_room_pk_week_one_more">One more round</string>
  <string name="audio_room_pk_week_rate">This week's win rate</string>
  <string name="automatically_connect">Automatically Connect</string>
  <string name="avatar">Avatar</string>
  <string name="avatar_error">Error, please try again</string>
  <string name="ayp_custom_action_left">YouTube player Custom action left</string>
  <string name="ayp_custom_action_right">YouTube player custom action right</string>
  <string name="ayp_full_screen_button">Full screen button</string>
  <string name="ayp_live">LIVE</string>
  <string name="ayp_null_time">0:00</string>
  <string name="ayp_open_video_in_youtube">Open video in YouTube</string>
  <string name="ayp_play_button">Play button</string>
  <string name="back_to_homepage">Back to home</string>
  <string name="balloon">Balloon</string>
  <string name="ban_dialog_block_id">Ban ID:</string>
  <string name="ban_dialog_details">Ban details:</string>
  <string name="ban_dialog_end_time">Unban Time:</string>
  <string name="ban_dialog_endtime_type_forever">Permanent Ban</string>
  <string name="ban_dialog_reason">Ban reason:</string>
  <string name="ban_dialog_time">Ban time:</string>
  <string name="ban_dialog_time_type_day">1 day</string>
  <string name="ban_dialog_time_type_forever">forever</string>
  <string name="ban_dialog_time_type_month">1 Month</string>
  <string name="ban_dialog_time_type_week">1 week</string>
  <string name="ban_dialog_type">Ban type:</string>
  <string name="ban_item_black">Black-screen/No show</string>
  <string name="ban_item_inviter">Inviter</string>
  <string name="ban_item_other">Other reason</string>
  <string name="ban_item_personal">Personal abuse</string>
  <string name="ban_item_politically">Politically sensitive issue</string>
  <string name="ban_item_sexual">Sexual harassment</string>
  <string name="ban_type_account">Ban account</string>
  <string name="ban_type_account_hint">Are you sure you want to ban this user's account?</string>
  <string name="ban_type_anchor">Ban anchor</string>
  <string name="ban_type_anchor_hint">Are you sure you want to ban this broadcaster from streaming?</string>
  <string name="ban_type_public_chat">Ban public speech</string>
  <string name="ban_type_public_chat_err_hint_myself">Your public screen speaking rights have been banned. For details, please contact the official.</string>
  <string name="ban_type_public_chat_hint">Are you sure you want to ban this user from commenting in public?</string>
  <string name="ban_type_public_chat_notice">You have been banned from the public screen</string>
  <string name="ban_type_unban_time">Unban time:</string>
  <string name="ban_type_upmic">Ban up mic</string>
  <string name="ban_type_upmic_err_hint_myself">Your microphone access has been banned. For details, please contact the official.</string>
  <string name="ban_type_upmic_err_hint_other">The user you invited has been banned from using the microphone. Please try again later.</string>
  <string name="ban_type_upmic_hint">Are you sure you want to ban this user from speaking?</string>
  <string name="ban_type_upmic_notice">You have been banned from speaking on the microphone</string>
  <string name="ban_user_item_abuse">Abuse</string>
  <string name="ban_user_item_defraud">Defraud</string>
  <string name="ban_user_item_delay_salary">Delay salary</string>
  <string name="ban_user_item_harass">Harass</string>
  <string name="ban_user_item_illegal_recharge">Illegal recharge</string>
  <string name="ban_user_item_multiple_account">Multiple account</string>
  <string name="ban_user_item_porn">Porn</string>
  <string name="ban_user_item_refund">Refund</string>
  <string name="ban_user_item_take_user_away">Take user away</string>
  <string name="ban_user_item_troublemaker">Troublemaker</string>
  <string name="banner_cp_up_mic">%1s and %2s have entered as a pair</string>
  <string name="banner_pk">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="barrage_more_than_max">The current barrage text length %1d has exceeded the maximum 40 limit</string>
  <string name="barrage_not_support_ait_msg">Barrage does not support @ message</string>
  <string name="basic_information">Basic information</string>
  <string name="batter">Hit</string>
  <string name="beauty_big_eyes">Big eyes</string>
  <string name="beauty_dawn">Dawn</string>
  <string name="beauty_elegant">Cool</string>
  <string name="beauty_face_lift">Thin face</string>
  <string name="beauty_filter">Filter</string>
  <string name="beauty_matte">Blush</string>
  <string name="beauty_microdermabrasion">Buffing</string>
  <string name="beauty_midsummer">Midsummer</string>
  <string name="beauty_natural">Natural</string>
  <string name="beauty_orign">Orign</string>
  <string name="beauty_oxygen">Oxygen</string>
  <string name="beauty_refreshing">Fresh</string>
  <string name="beauty_shimmer">Shimmer</string>
  <string name="beauty_sticker">Sticker</string>
  <string name="beauty_vitality">Vitality</string>
  <string name="beauty_warm_air">Warm</string>
  <string name="beauty_whitening">Whitering</string>
  <string name="become_couple_rule_content">Send or receive the gift “%s”,you both can become CP</string>
  <string name="become_cp_title">How to become CP</string>
  <string name="become_vip">Become VIP</string>
  <string name="becoming_an_explorer">%s is the explorer</string>
  <string name="behind">Behind</string>
  <string name="benefactor">benefactor:</string>
  <string name="bg_dress_up_mall_top">bg_dress_up_mall_top</string>
  <string name="bg_dress_up_my_top">bg_dress_up_my_top</string>
  <string name="bg_gift_effect_1">bg_gift_effect_1</string>
  <string name="bg_gift_effect_2">bg_gift_effect_2</string>
  <string name="bg_gift_effect_3">bg_gift_effect_3</string>
  <string name="bg_gift_effect_4">bg_gift_effect_4</string>
  <string name="bg_letter_1_1">bg_letter_1_1</string>
  <string name="bg_letter_1_2">bg_letter_1_2</string>
  <string name="bg_letter_1_3">bg_letter_1_3</string>
  <string name="bg_letter_1_4">bg_letter_1_4</string>
  <string name="bg_room_game_func">bg_room_game_func</string>
  <string name="bg_user_info_dress_up_vip5">bg_user_info_dress_up_vip5</string>
  <string name="bg_user_info_dress_up_vip6">bg_user_info_dress_up_vip6</string>
  <string name="bg_user_info_dress_up_vip7">bg_user_info_dress_up_vip7</string>
  <string name="bg_user_info_dress_up_vip8">bg_user_info_dress_up_vip8</string>
  <string name="bg_user_info_vip1">bg_user_info_vip1</string>
  <string name="bg_user_info_vip2">bg_user_info_vip2</string>
  <string name="bg_user_info_vip3">bg_user_info_vip3</string>
  <string name="bg_user_info_vip4">bg_user_info_vip4</string>
  <string name="bg_user_info_vip5">bg_user_info_vip5</string>
  <string name="bg_user_info_vip6">bg_user_info_vip6</string>
  <string name="bg_user_info_vip7">bg_user_info_vip7</string>
  <string name="bg_user_info_vip8">bg_user_info_vip8</string>
  <string name="bill_charge">Recharge record</string>
  <string name="bill_charge_record">Recharge record</string>
  <string name="bill_details">Payment Details</string>
  <string name="bill_dress_record">Mall payout</string>
  <string name="bill_expenditure">expenditure: %s</string>
  <string name="bill_expenses_gift">Spending Gift</string>
  <string name="bill_game_record">Game record</string>
  <string name="bill_gift_expend">Expense gift record</string>
  <string name="bill_gift_income">Income gift record</string>
  <string name="bill_income_gift">Incoming Gift</string>
  <string name="bill_invite_record">Invitation record</string>
  <string name="bill_no_data_text">You don't have any bill recorded</string>
  <string name="bill_red">Invitation record</string>
  <string name="bill_title">Bill</string>
  <string name="bill_withdraw">Withdrawal record</string>
  <string name="bind_account_apply_unbind_tip">After unlinking, you will no longer be able to log in using this method. Confirm?</string>
  <string name="bind_account_apply_unbind_title">Request to unbind</string>
  <string name="bind_account_bind_error_tip">The third-party account has already been linked to another user. Please unlink the original account or try again with a different account.</string>
  <string name="bind_account_bind_success">Binding successful</string>
  <string name="bind_account_bind_success_with_reward">Linking successful! {Account Shield} has been sent to your account</string>
  <string name="bind_account_unbind_error_tip">Your account must retain at least one login method. This is currently the only login method and cannot be unlinked at the moment.</string>
  <string name="bind_account_unbind_success">Unbinding successful</string>
  <string name="bind_complete">Confirm</string>
  <string name="bind_ed">Already bound</string>
  <string name="bind_facebook_msg">KIYO wants to log in using Facebook.com</string>
  <string name="bind_google_msg">KIYO wants to log in using Google.com</string>
  <string name="bind_phone">Binding mobile number</string>
  <string name="bind_phone_cancel">Will do it later</string>
  <string name="bind_phone_confirm">Claim Now</string>
  <string name="bind_phone_fail">Binding phone failed!</string>
  <string name="bind_phone_hint">Your account is not yet linked to a mobile phone number, posing a security risk. Link your account to receive an exclusive limited-edition badge!</string>
  <string name="bind_phone_tip">After you bind your phone number, you can log in with your phone number.</string>
  <string name="bind_phone_tips">Please bind your phone number first.</string>
  <string name="bind_phone_title">Account Security Alert</string>
  <string name="bind_state">Binding result</string>
  <string name="bind_success">Binding success</string>
  <string name="bind_third_part_tips">This will allow APP and websites to share your information</string>
  <string name="birthday">Birthday</string>
  <string name="birthday_empty_tip">Birthdate cannot be empty!</string>
  <string name="black_delete">Delete</string>
  <string name="black_list">Blacklist</string>
  <string name="black_list_count">Blacklist %d users</string>
  <string name="black_list_not_set">No blacklist is set yet</string>
  <string name="black_list_remove_tip">Remove the blacklist?</string>
  <string name="black_operate_success">Successful operation</string>
  <string name="black_people">Add to blacklist</string>
  <string name="black_renewal_success">Success!</string>
  <string name="black_will">Will it</string>
  <string name="blacklist_room">You’re now on blacklist %s</string>
  <string name="blacklist_room_tips">He will not be able to join this room after being blacklist</string>
  <string name="blocked_small_gifts_effects"> Special effects for small gifts in this room have been blocked</string>
  <string name="bonus_info">Divide into details</string>
  <string name="bonus_no_data">You haven't got a recharge score yet.</string>
  <string name="bonus_title">My share reward</string>
  <string name="bottom_sheet_behavior">com.google.android.material.bottomsheet.BottomSheetBehavior</string>
  <string name="bottomsheet_action_expand_halfway">Expand halfway</string>
  <string name="brac_left">(</string>
  <string name="brac_right">)</string>
  <string name="broadcast_content_no_null">Broadcast content cannot be empty！</string>
  <string name="broadcast_must_on_mic_tip">Please take a mic first</string>
  <string name="broadcast_period">The broadcast transmission interval is 60 seconds, please wait a moment.</string>
  <string name="broadcast_send_broadcast">Successfully sent</string>
  <string name="brvah_load_end">No more data</string>
  <string name="brvah_load_failed">load more failed</string>
  <string name="brvah_loading">Loading…</string>
  <string name="buy">Purchase</string>
  <string name="buy_for_myself">Buy</string>
  <string name="buy_mail_item">Confirm to spend %s coins to buy %s (%s days)?</string>
  <string name="buy_room_pwd">Purchase the room lock?</string>
  <string name="buy_success">Purchase success</string>
  <string name="call_notification_answer_action">Answer</string>
  <string name="call_notification_answer_video_action">Video</string>
  <string name="call_notification_decline_action">Decline</string>
  <string name="call_notification_hang_up_action">Hang Up</string>
  <string name="call_notification_incoming_text">Incoming call</string>
  <string name="call_notification_ongoing_text">Ongoing call</string>
  <string name="call_notification_screening_text">Screening an incoming call</string>
  <string name="camera_flip">Switch camera</string>
 
```

## res/menu/contacts_search_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/action_search"
      android:icon="@res/0x7f0801d7"
      android:title="@string/search"
      app:actionViewClass="androidx.appcompat.widget.SearchView"
      app:showAsAction="always" />
</menu>
```

## res/menu/ucrop_menu_activity.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/menu_crop"
      android:icon="@res/0x7f080305"
      android:title="@string/ucrop_menu_crop"
      app:showAsAction="ifRoom" />
  <item
      android:id="@id/menu_loader"
      android:icon="@drawable/ucrop_vector_loader_animated"
      android:enabled="false"
      android:title=""
      app:showAsAction="ifRoom" />
</menu>
```

## res/layout/abc_action_bar_title_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.ActionBar.TitleItem"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/action_bar_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:singleLine="true" />
  <TextView
      android:id="@id/action_bar_subtitle"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:visibility="gone"
      android:layout_marginTop="@dimen/abc_action_bar_subtitle_top_margin_material"
      android:singleLine="true" />
</LinearLayout>
```

## res/layout/abc_action_bar_up_container.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:enabled="false"
    android:gravity="center_vertical"
    android:background="?attr/actionBarItemBackground" />
```

## res/layout/abc_action_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ActionMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textAppearance="?attr/actionMenuTextAppearance"
    android:textColor="?attr/actionMenuTextColor"
    android:gravity="center"
    android:layout_gravity="center"
    android:paddingLeft="8dp"
    android:paddingTop="4dp"
    android:paddingRight="8dp"
    android:paddingBottom="4dp"
    android:focusable="true" />
```

## res/layout/abc_action_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    app:divider="?attr/actionBarDivider"
    app:dividerPadding="12dp" />
```

## res/layout/abc_action_mode_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarContextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionModeStyle"
    android:theme="?attr/actionModeTheme"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:visibility="gone" />
```

## res/layout/abc_action_mode_close_item_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/action_mode_close_button"
    style="?attr/actionModeCloseButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:paddingLeft="12dp"
    android:focusable="true"
    android:clickable="true"
    android:layout_marginRight="16dp"
    android:contentDescription="?attr/actionModeCloseContentDescription"
    android:paddingStart="12dp"
    android:layout_marginEnd="16dp"
    app:srcCompat="?attr/actionModeCloseDrawable" />
```

## res/layout/abc_activity_chooser_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/activity_chooser_view_content"
    style="?attr/activityChooserViewStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:layout_gravity="center"
    class="androidx.appcompat.widget.ActivityChooserView$InnerLayout">
  <FrameLayout
      android:id="@id/expand_activities_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitCenter"
        android:adjustViewBounds="true" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/default_activity_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitCenter"
        android:adjustViewBounds="true" />
  </FrameLayout>
</view>
```

## res/layout/abc_activity_chooser_view_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/list_item"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:orientation="vertical"
    android:background="?attr/selectableItemBackground"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:duplicateParentState="true">
    <ImageView
        android:id="@id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_marginRight="8dp" />
    <TextView
        android:id="@id/title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:ellipsize="marquee"
        android:layout_gravity="center_vertical"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true" />
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_alert_dialog_button_bar_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/buttonPanel"
    style="?attr/buttonBarStyle"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:fillViewport="true"
    android:scrollIndicators="0x3">
  <androidx.appcompat.widget.ButtonBarLayout
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="bottom"
      android:orientation="horizontal"
      android:paddingLeft="12dp"
      android:paddingTop="4dp"
      android:paddingRight="12dp"
      android:paddingBottom="4dp"
      android:layoutDirection="3">
    <Button
        android:id="@android:id/button3"
        style="?attr/buttonBarNeutralButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <android.widget.Space
        android:id="@id/spacer"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:visibility="invisible"
        android:layout_weight="1" />
    <Button
        android:id="@android:id/button2"
        style="?attr/buttonBarNegativeButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <Button
        android:id="@android:id/button1"
        style="?attr/buttonBarPositiveButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
  </androidx.appcompat.widget.ButtonBarLayout>
</ScrollView>
```

## res/layout/abc_alert_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AlertDialogLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/parentPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="start|top"
    android:orientation="vertical">
  <include layout="@layout/abc_alert_dialog_title_material" />
  <FrameLayout
      android:id="@id/contentPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <ImageView
        android:id="@id/scrollIndicatorUp"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="top"
        android:background="#1f000000"
        android:visibility="gone"
        app:backgroundTint="?android:attr/colorForeground" />
    <androidx.core.widget.NestedScrollView
        android:id="@id/scrollView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:clipToPadding="false">
      <LinearLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:orientation="vertical">
        <android.widget.Space
            android:id="@id/textSpacerNoTitle"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
        <TextView
            android:id="@android:id/message"
            style="@style/TextAppearance.AppCompat.Subhead"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:paddingLeft="?attr/dialogPreferredPadding"
            android:paddingRight="?attr/dialogPreferredPadding" />
        <android.widget.Space
            android:id="@id/textSpacerNoButtons"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
      </LinearLayout>
    </androidx.core.widget.NestedScrollView>
    <ImageView
        android:id="@id/scrollIndicatorDown"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="bottom"
        android:background="#1f000000"
        android:visibility="gone"
        app:backgroundTint="?android:attr/colorForeground" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/customPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <FrameLayout
        android:id="@id/custom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content" />
  </FrameLayout>
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      layout="@layout/abc_alert_dialog_button_bar_material" />
</androidx.appcompat.widget.AlertDialogLayout>
```

## res/layout/abc_alert_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/topPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <LinearLayout
      android:id="@id/title_template"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="start|center_vertical"
      android:orientation="horizontal"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding">
    <ImageView
        android:id="@android:id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_marginRight="8dp"
        android:src="@null"
        android:scaleType="fitCenter"
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.DialogTitle
        android:id="@id/alertTitle"
        style="?android:attr/windowTitleStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ellipsize="end"
        android:layout_gravity="start"
        android:singleLine="true"
        android:textAlignment="viewStart" />
  </LinearLayout>
  <android.widget.Space
      android:id="@id/titleDividerNoCustom"
      android:layout_width="match_parent"
      android:layout_height="@dimen/abc_dialog_title_divider_material"
      android:visibility="gone" />
</LinearLayout>
```

## res/layout/abc_cascading_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <TextView
        android:id="@id/title"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <Space
        android:layout_width="0dp"
        android:layout_height="1dp"
        android:layout_weight="1" />
    <TextView
        android:id="@id/shortcut"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceSmallPopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="center" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <TextView
      android:id="@id/title"
      style="?android:attr/windowTitleStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:layout_gravity="start"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding"
      android:singleLine="true"
      android:textAlignment="viewStart" />
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_weight="1"
      layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_expanded_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ExpandedMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/expanded_menu"
    android:layout_width="?attr/panelMenuListWidth"
    android:layout_height="wrap_content" />
```

## res/layout/abc_list_menu_item_checkbox.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<CheckBox
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/checkbox"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_list_menu_item_icon.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/icon"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:duplicateParentState="true"
    android:layout_marginLeft="8dp"
    android:layout_marginTop="8dp"
    android:layout_marginRight="-8dp"
    android:layout_marginBottom="8dp"
    android:scaleType="centerInside"
    android:layout_marginStart="8dp"
    android:layout_marginEnd="-8dp" />
```

## res/layout/abc_list_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/listPreferredItemHeightSmall">
  <RelativeLayout
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_gravity="center_vertical"
      android:duplicateParentState="true"
      android:layout_marginLeft="?attr/listPreferredItemPaddingLeft"
      android:layout_marginRight="?attr/listPreferredItemPaddingRight"
      android:layout_weight="1">
    <TextView
        android:id="@id/title"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceListItemSmall"
        android:ellipsize="marquee"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_alignParentLeft="true"
        android:layout_alignParentTop="true" />
    <TextView
        android:id="@id/shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?android:attr/textAppearanceSmall"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_below="@id/title"
        android:layout_alignParentLeft="true" />
  </RelativeLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_list_menu_item_radio.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RadioButton
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/radio"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_popup_menu_header_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <TextView
      android:id="@android:id/title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearancePopupMenuHeader"
      android:ellipsize="marquee"
      android:layout_gravity="center_vertical"
      android:fadingEdge="0x1000"
      android:singleLine="true"
      android:textAlignment="viewStart" />
</FrameLayout>
```

## res/layout/abc_popup_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <RelativeLayout
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.InternalGroup"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_weight="1">
      <TextView
          android:id="@id/title"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceLargePopupMenu"
          android:ellipsize="marquee"
          android:fadingEdge="0x1000"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_alignParentTop="true" />
      <TextView
          android:id="@id/shortcut"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceSmallPopupMenu"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_below="@id/title" />
    </RelativeLayout>
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="center" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_screen_content_include.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge xmlns:android="http://schemas.android.com/apk/res/android">
  <androidx.appcompat.widget.ContentFrameLayout
      android:id="@id/action_bar_activity_content"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:foreground="?android:attr/windowContentOverlay"
      android:foregroundGravity="top|fill_horizontal" />
</merge>
```

## res/layout/abc_screen_simple.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
  <include layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_screen_simple_overlay_action_mode.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsFrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
</androidx.appcompat.widget.FitWindowsFrameLayout>
```

## res/layout/abc_screen_toolbar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarOverlayLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/decor_content_parent"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ActionBarContainer
      android:id="@id/action_bar_container"
      style="?attr/actionBarStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="top"
      android:layout_alignParentTop="true"
      android:touchscreenBlocksFocus="true">
    <androidx.appcompat.widget.Toolbar
        android:id="@id/action_bar"
        style="?attr/toolbarStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:navigationContentDescription="@string/abc_action_bar_up_description" />
    <androidx.appcompat.widget.ActionBarContextView
        android:id="@id/action_context_bar"
        style="?attr/actionModeStyle"
        android:theme="?attr/actionModeTheme"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:visibility="gone" />
  </androidx.appcompat.widget.ActionBarContainer>
</androidx.appcompat.widget.ActionBarOverlayLayout>
```

## res/layout/abc_search_dropdown_item_icons_2line.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown"
    android:layout_width="match_parent"
    android:layout_height="58dp">
  <ImageView
      android:id="@android:id/icon1"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon1"
      android:layout_width="@dimen/abc_dropdownitem_icon_width"
      android:layout_height="48dp"
      android:visibility="invisible"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@id/edit_query"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Query"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:background="?attr/selectableItemBackground"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@android:id/icon2"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon2"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text2"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="29dp"
      android:textAppearance="?attr/textAppearanceSearchResultSubtitle"
      android:gravity="top"
      android:paddingBottom="4dp"
      android:visibility="gone"
      android:singleLine="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text1"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearanceSearchResultTitle"
      android:singleLine="true"
      android:layout_above="@android:id/text2"
      android:layout_centerVertical="true" />
</RelativeLayout>
```

## res/layout/abc_search_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/search_bar"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="horizontal">
  <TextView
      android:id="@id/search_badge"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:textAppearance="?android:attr/textAppearanceMedium"
      android:textColor="?android:attr/textColorPrimary"
      android:gravity="center_vertical"
      android:visibility="gone"
      android:layout_marginBottom="2dp"
      android:drawablePadding="0dp" />
  <ImageView
      android:id="@id/search_button"
      style="?attr/actionButtonStyle"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center_vertical"
      android:focusable="true"
      android:contentDescription="@string/abc_searchview_description_search" />
  <LinearLayout
      android:id="@id/search_edit_frame"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:orientation="horizontal"
      android:layout_marginLeft="8dp"
      android:layout_marginRight="8dp"
      android:layout_weight="1"
      android:layoutDirection="3">
    <ImageView
        android:id="@id/search_mag_icon"
        style="@style/RtlOverlay.Widget.AppCompat.SearchView.MagIcon"
        android:layout_width="@dimen/abc_dropdownitem_icon_width"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:visibility="gone"
        android:scaleType="centerInside" />
    <LinearLayout
        android:id="@id/search_plate"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:layout_gravity="center_vertical"
        android:orientation="horizontal"
        android:layout_weight="1">
      <view
          android:id="@id/search_src_text"
          android:layout_width="0dp"
          android:layout_height="36dp"
          android:ellipsize="end"
          android:layout_gravity="center_vertical"
          android:background="@null"
          android:paddingLeft="@dimen/abc_dropdownitem_text_padding_left"
          android:paddingRight="@dimen/abc_dropdownitem_text_padding_right"
          android:singleLine="true"
          android:layout_weight="1"
          android:inputType="text|textAutoComplete|textNoSuggestions"
          android:dropDownAnchor="@id/search_edit_frame"
          android:imeOptions="actionSearch"
          android:dropDownHeight="-2"
          android:dropDownHorizontalOffset="0dp"
          android:dropDownVerticalOffset="0dp"
          class="androidx.appcompat.widget.SearchView$SearchAutoComplete" />
      <ImageView
          android:id="@id/search_close_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="8dp"
          android:paddingRight="8dp"
          android:focusable="true"
          android:contentDescription="@string/abc_searchview_description_clear" />
    </LinearLayout>
    <LinearLayout
        android:id="@id/submit_area"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:orientation="horizontal">
      <ImageView
          android:id="@id/search_go_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_submit" />
      <ImageView
          android:id="@id/search_voice_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_voice" />
    </LinearLayout>
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_select_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/select_dialog_listview"
    style="@style/Widget.AppCompat.ListView"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="start"
    android:scrollbars="0x200"
    android:fadingEdge="0x0"
    android:clipToPadding="false"
    android:cacheColorHint="@null"
    android:divider="?attr/listDividerAlertDialog"
    android:overScrollMode="ifContentScrolls"
    android:textAlignment="viewStart"
    app:paddingBottomNoButtons="@dimen/abc_dialog_list_padding_bottom_no_buttons"
    app:paddingTopNoTitle="@dimen/abc_dialog_list_padding_top_no_title"
    class="androidx.appcompat.app.AlertController$RecycleListView" />
```

## res/layout/abc_tooltip.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/message"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textAppearance="@style/TextAppearance.AppCompat.Tooltip"
      android:textColor="?attr/tooltipForegroundColor"
      android:ellipsize="end"
      android:background="?attr/tooltipFrameBackground"
      android:paddingLeft="@dimen/tooltip_horizontal_padding"
      android:paddingTop="@dimen/tooltip_vertical_padding"
      android:paddingRight="@dimen/tooltip_horizontal_padding"
      android:paddingBottom="@dimen/tooltip_vertical_padding"
      android:layout_margin="@dimen/tooltip_margin"
      android:maxWidth="256dp"
      android:maxLines="3"
      android:paddingStart="@dimen/tooltip_horizontal_padding"
      android:paddingEnd="@dimen/tooltip_horizontal_padding" />
</LinearLayout>
```

## res/layout/activity_about.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_about_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:title="@string/title_about_text" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/img_about_logo"
      android:layout_width="@dimen/dp_100"
      android:layout_height="@dimen/dp_100"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="131dp"
      android:src="@mipmap/ic_launcher"
      android:layout_below="@id/toolbar"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/versions"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_14"
      android:textColor="#ffaeadb0"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/dp_19"
      android:layout_below="@id/img_about_logo"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/about_slogan"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_17"
      android:textColor="#ff363537"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/dp_13"
      android:text="KIYO"
      android:layout_below="@id/versions"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_15"
      android:textColor="#ff363537"
      android:gravity="center_horizontal"
      android:layout_gravity="bottom|center_horizontal"
      android:layout_marginLeft="@dimen/dp_20"
      android:layout_marginRight="@dimen/dp_20"
      android:layout_marginBottom="@dimen/dp_20"
      android:text="@string/about_company_name"
      android:layout_alignParentBottom="true"
      android:layout_centerHorizontal="true"
      android:layout_marginHorizontal="@dimen/dp_20" />
</RelativeLayout>
```

## res/layout/activity_add_music_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_70">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/music_name"
      android:layout_width="@dimen/dp_0"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16"
      android:textStyle="bold"
      android:textColor="@color/white"
      android:ellipsize="end"
      android:gravity="start"
      android:layout_marginLeft="@dimen/dp_20"
      android:layout_marginRight="@dimen/dp_20"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20"
      app:layout_constraintBottom_toTopOf="@id/artist_name"
      app:layout_constraintEnd_toStartOf="@id/delete_btn"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/artist_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13"
      android:textColor="@color/white_80_alpha"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/dp_6"
      android:maxWidth="@dimen/dp_150"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/music_name" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_duration"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13"
      android:textColor="@color/white_80_alpha"
      android:includeFontPadding="false"
      android:layout_marginStart="@dimen/dp_5"
      app:layout_constraintBottom_toBottomOf="@id/artist_name"
      app:layout_constraintStart_toEndOf="@id/artist_name"
      app:layout_constraintTop_toTopOf="@id/artist_name" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/delete_btn"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:padding="@dimen/dp_10"
      android:src="@drawable/icon_delete_music"
      android:scaleType="center"
      android:layout_marginEnd="@dimen/dp_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/white_alpha_10"
      android:layout_alignParentBottom="true"
      android:layout_marginStart="20dp"
      app:layout_constraintBottom_toBottomOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_bill.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_bill_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:title="@string/bill_title" />
  <com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/mi_bill_indicator"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_40" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/color_f5f5f5" />
  <com.kiyo.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/vp_bill"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/activity_binder_account.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_binder_account_0"
    android:background="@color/white">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/account_tip" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title_phone"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/color_333333"
      android:gravity="center_vertical"
      android:text="@string/phone"
      android:drawablePadding="@dimen/dp_8"
      android:layout_weight="1"
      android:drawableStart="@mipmap/ic_bind_account_phone"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintEnd_toStartOf="@id/tv_phone"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_phone"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_14"
      android:textColor="@color/color_FFBCBCBC"
      android:gravity="center_vertical"
      android:text="@string/un_bind"
      android:layout_marginEnd="@dimen/dp_18"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_phone"
      app:layout_constraintEnd_toStartOf="@id/ic_phone"
      app:layout_constraintTop_toTopOf="@id/tv_title_phone" />
  <ImageView
      android:id="@id/ic_phone"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@drawable/bitmap_icon_arrow_right"
      android:layout_marginEnd="@dimen/dp_15"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_phone"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title_phone" />
  <View
      android:id="@id/phone_line"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/line_color"
      app:layout_constraintBottom_toBottomOf="@id/tv_phone" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title_google"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/color_333333"
      android:gravity="center_vertical"
      android:text="@string/google"
      android:drawablePadding="@dimen/dp_8"
      android:layout_weight="1"
      android:drawableStart="@mipmap/ic_bind_account_google"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintEnd_toStartOf="@id/tv_google"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/phone_line" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_google"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_14"
      android:textColor="@color/color_FFBCBCBC"
      android:gravity="center_vertical"
      android:text="@string/un_bind"
      android:layout_marginEnd="@dimen/dp_18"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_google"
      app:layout_constraintEnd_toStartOf="@id/ic_google"
      app:layout_constraintTop_toTopOf="@id/tv_title_google" />
  <ImageView
      android:id="@id/ic_google"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@drawable/bitmap_icon_arrow_right"
      android:layout_marginEnd="@dimen/dp_15"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_google"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title_google" />
  <View
      android:id="@id/google_line"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/line_color"
      app:layout_constraintBottom_toBottomOf="@id/tv_google" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title_facebook"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/color_333333"
      android:gravity="center_vertical"
      android:text="@string/facebook"
      android:drawablePadding="@dimen/dp_8"
      android:layout_weight="1"
      android:drawableStart="@mipmap/ic_bind_account_facebook"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintEnd_toStartOf="@id/tv_facebook"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/google_line" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_facebook"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_60"
      android:textSize="@dimen/dp_14"
      android:textColor="@color/color_FFBCBCBC"
      android:gravity="center_vertical"
      android:text="@string/un_bind"
      android:layout_marginEnd="@dimen/dp_18"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_facebook"
      app:layout_constraintEnd_toStartOf="@id/ic_facebook"
      app:layout_constraintTop_toTopOf="@id/tv_title_facebook" />
  <ImageView
      android:id="@id/ic_facebook"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@drawable/bitmap_icon_arrow_right"
      android:layout_marginEnd="@dimen/dp_15"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_facebook"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/tv_title_facebook" />
  <View
      android:id="@id/facebook_line"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/line_color"
      app:layout_constraintBottom_toBottomOf="@id/tv_facebook" />
  <View
      android:id="@id/btn_phone"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_phone"
      app:layout_constraintTop_toTopOf="@id/tv_title_phone" />
  <View
      android:id="@id/btn_google"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_google"
      app:layout_constraintTop_toTopOf="@id/tv_title_google" />
  <View
      android:id="@id/btn_facebook"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/tv_title_facebook"
      app:layout_constraintTop_toTopOf="@id/tv_title_facebook" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_binder_phone_number.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_binder_phone_number_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/bind_phone" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_phone_item"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_60"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="@dimen/dp_110"
      android:layout_marginRight="@dimen/dp_33"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:d_radius="@dimen/dp_30"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/color_FFF9F9F9" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_national_flag"
      android:layout_width="@dimen/dp_27"
      android:layout_height="@dimen/dp_18"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_11"
      app:layout_constraintBottom_toBottomOf="@id/tv_phone_county_code"
      app:layout_constraintStart_toStartOf="@id/dt_phone_item"
      app:layout_constraintTop_toTopOf="@id/tv_phone_county_code" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_phone_county_code"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:textColor="@color/color_333333"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:paddingStart="@dimen/dp_7"
      android:paddingEnd="@dimen/dp_12"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintStart_toEndOf="@id/iv_national_flag"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <View
      android:id="@id/view_line"
      android:layout_width="@dimen/dp_1"
      android:layout_height="@dimen/dp_10"
      android:background="@color/color_ffcecece"
      android:layout_marginStart="@dimen/dp_5"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintStart_toEndOf="@id/tv_phone_county_code"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/phone_edt"
      android:layout_width="@dimen/dp_0"
      android:layout_height="@dimen/dp_0"
      android:textSize="14sp"
      android:textColorHint="@color/color_A8A8A8"
      android:background="@null"
      android:hint="@string/input_phone"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/dp_4"
      android:autofillHints="@string/input_phone"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintEnd_toEndOf="@id/dt_phone_item"
      app:layout_constraintStart_toEndOf="@id/view_line"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_verify_item"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_60"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="@dimen/dp_18"
      android:layout_marginRight="@dimen/dp_33"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:d_radius="@dimen/dp_30"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_phone_item"
      app:solidColor="@color/color_FFF9F9F9" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/code_edt"
      android:layout_width="@dimen/dp_0"
      android:layout_height="@dimen/dp_0"
      android:textSize="@dimen/dp_14"
      android:textColorHint="@color/color_A8A8A8"
      android:gravity="center_vertical"
      android:background="@null"
      android:hint="@string/please_input_verify_code"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/edit_password_selectable"
      android:inputType="number"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      android:layout_marginEnd="@dimen/dp_10"
      android:autofillHints="@string/please_input_verify_code"
      app:layout_constraintBottom_toBottomOf="@id/dt_verify_item"
      app:layout_constraintEnd_toStartOf="@id/code_get_tv"
      app:layout_constraintStart_toStartOf="@id/dt_verify_item"
      app:layout_constraintTop_toTopOf="@id/dt_verify_item" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/code_get_tv"
      android:layout_width="@dimen/dp_76"
      android:layout_height="@dimen/dp_32"
      android:textColor="#ffa16c2f"
      android:gravity="center"
      android:minWidth="@dimen/dp_50"
      android:text="@string/send"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_12"
      app:d_radius="@dimen/dp_16"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/dt_verify_item"
      app:layout_constraintEnd_toEndOf="@id/dt_verify_item"
      app:layout_constraintTop_toTopOf="@id/dt_verify_item"
      app:solidColor="#ffffefd3" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/btn_binder_request"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_45"
      android:enabled="false"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/colorPrimaryDark"
      android:background="@drawable/bg_login_next"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="80dp"
      android:layout_marginRight="@dimen/dp_33"
      android:text="@string/ensure_bind"
      android:textAllCaps="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_verify_item" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_common_web_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_common_web_view_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasRightImg="true"
      app:ivRightImgRes="@drawable/ic_share"
      app:rightImageState="gone"
      app:title="@string/app_name" />
  <ProgressBar
      android:id="@id/progress_bar"
      style="@style/Widget.AppCompat.ProgressBar.Horizontal"
      android:layout_width="match_parent"
      android:layout_height="2dp"
      android:max="100"
      android:progress="0"
      android:progressDrawable="@drawable/progress_drawable" />
  <WebView
      android:id="@id/webview"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/activity_complete_info.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_complete_info_0"
    android:background="@color/white">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/complete_user_info" />
  <com.ruffian.library.widget.REditText
      android:id="@id/ed_input"
      android:layout_width="match_parent"
      android:layout_height="57dp"
      android:textSize="16sp"
      android:textColor="@color/color_333333"
      android:textColorHint="#ffcccccc"
      android:ellipsize="end"
      android:gravity="center_vertical"
      android:paddingLeft="12dp"
      android:paddingTop="8dp"
      android:paddingRight="12dp"
      android:paddingBottom="8dp"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:layout_marginLeft="@dimen/dp_47"
      android:layout_marginTop="@dimen/dp_50"
      android:layout_marginRight="@dimen/dp_47"
      android:hint="@string/nick"
      android:maxLines="1"
      android:maxLength="200"
      android:inputType="text"
      android:imeOptions="actionSend"
      android:layout_marginHorizontal="@dimen/dp_47"
      android:paddingHorizontal="12dp"
      android:paddingVertical="8dp"
      app:background_normal="@color/color_FFFAFAFA"
      app:corner_radius="29dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/tv_male_bg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_40"
      app:icon_normal_top="@drawable/ic_register_male"
      app:icon_selected_top="@drawable/ic_register_male_selected"
      app:layout_constraintEnd_toStartOf="@id/tv_female_bg"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/ed_input" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/tv_male"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="20sp"
      android:gravity="center"
      android:text="@string/gender_male"
      android:drawablePadding="@dimen/dp_6"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/ic_register_selector"
      app:layout_constraintEnd_toEndOf="@id/tv_male_bg"
      app:layout_constraintStart_toStartOf="@id/tv_male_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_male_bg"
      app:text_color_normal="@color/color_FFCCCCCC"
      app:text_color_selected="@color/color_FF333333" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/tv_female_bg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:icon_normal_top="@drawable/ic_register_female"
      app:icon_selected_top="@drawable/ic_register_female_selected"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_male_bg"
      app:layout_constraintTop_toTopOf="@id/tv_male_bg" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/tv_female"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="20sp"
      android:gravity="center"
      android:text="@string/gender_female"
      android:drawablePadding="@dimen/dp_6"
      app:icon_normal_right="@null"
      app:icon_selected_right="@drawable/ic_register_selector"
      app:layout_constraintEnd_toEndOf="@id/tv_female_bg"
      app:layout_constraintStart_toStartOf="@id/tv_female_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_female_bg"
      app:text_color_normal="@color/color_FFCCCCCC"
      app:text_color_selected="@color/color_FF333333" />
  <com.ruffian.library.widget.RTextView
      android:id="@id/dtv_confirm"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_48"
      android:textSize="18sp"
      android:textColor="@color/white"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_47"
      android:layout_marginTop="@dimen/dp_88"
      android:layout_marginRight="@dimen/dp_47"
      android:text="@string/confirm"
      android:layout_marginHorizontal="@dimen/dp_47"
      app:background_normal="@array/bg_complete_info"
      app:corner_radius="@dimen/dp_24"
      app:gradient_orientation="LEFT_RIGHT"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_male"
      app:solidColor="@color/color_FF495C" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_custom_room_background.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_custom_room_background_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="true"
      app:title="@string/custom_back_image_title" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <View
          android:id="@id/view_custom_background"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_230"
          android:background="@drawable/shape_custom_upload_img"
          android:layout_marginLeft="@dimen/dp_15"
          android:layout_marginTop="@dimen/dp_30"
          android:layout_marginRight="@dimen/dp_15"
          android:layout_marginHorizontal="@dimen/dp_15"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <androidx.constraintlayout.widget.Group
          android:id="@id/group_upload_state"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:constraint_referenced_ids="iv_upload_state, tv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_upload_state"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@mipmap/ic_upload_image"
          app:layout_constraintBottom_toTopOf="@id/tv_upload_state"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="@id/view_custom_background"
          app:layout_constraintVertical_chainStyle="packed" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_upload_state"
          android:layout_width="@dimen/dp_0"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_15"
          android:textColor="@color/black_transparent_40"
          android:gravity="center"
          android:layout_marginLeft="@dimen/dp_30"
          android:layout_marginTop="@dimen/dp_13"
          android:layout_marginRight="@dimen/dp_30"
          android:text="@string/upload_tips"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/dp_30"
          app:layout_constraintBottom_toBottomOf="@id/view_custom_background"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/iv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_review_upload"
          android:layout_width="@dimen/dp_250"
          android:layout_height="445dp"
          android:visibility="gone"
          android:layout_marginTop="@dimen/dp_30"
          android:scaleType="centerCrop"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <Space
          android:id="@id/space_review"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/iv_review_upload"
          app:layout_goneMarginTop="@dimen/dp_260" />
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/tv_upload"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_50"
          android:layout_marginLeft="@dimen/dp_25"
          android:layout_marginTop="@dimen/dp_22"
          android:layout_marginRight="@dimen/dp_25"
          android:layout_marginHorizontal="@dimen/dp_25"
          app:d_radius="@dimen/dp_25"
          app:drawableType="shape"
          app:endColor="@color/color_FFBA6D00"
          app:layout_constraintTop_toBottomOf="@id/space_review"
          app:startColor="@color/color_FFECBC02" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_upload_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/text_size_14"
          android:textColor="@color/white"
          android:text="@string/upload"
          app:layout_constraintBottom_toTopOf="@id/tv_upload_price"
          app:layout_constraintEnd_toEndOf="@id/tv_upload"
          app:layout_constraintStart_toStartOf="@id/tv_upload"
          app:layout_constraintTop_toTopOf="@id/tv_upload"
          app:layout_constraintVertical_chainStyle="packed" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_upload_price"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/text_size_12"
          android:textColor="@color/white"
          android:layout_marginTop="@dimen/dp_5"
          android:drawablePadding="@dimen/dp_4"
          android:drawableStart="@drawable/icon_gold"
          app:layout_constraintBottom_toBottomOf="@id/tv_upload"
          app:layout_constraintEnd_toEndOf="@id/tv_upload"
          app:layout_constraintStart_toStartOf="@id/tv_upload"
          app:layout_constraintTop_toBottomOf="@id/tv_upload_title" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_rule_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_20"
          android:textStyle="bold"
          android:textColor="@color/color_FFD49F01"
          android:layout_marginTop="@dimen/dp_24"
          android:text="@string/upload_image_text"
          android:drawablePadding="@dimen/dp_5"
          android:drawableStart="@mipmap/ic_title_start"
          android:drawableEnd="@mipmap/ic_title_end"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_upload" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_first"
          android:layout_width="@dimen/dp_80"
          android:layout_height="@dimen/dp_80"
          android:layout_marginLeft="@dimen/dp_24"
          android:layout_marginTop="@dimen/dp_30"
          android:layout_marginRight="@dimen/dp_24"
          android:src="@mipmap/ic_upload_first"
          android:layout_marginHorizontal="@dimen/dp_24"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/tv_rule_title" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_first"
          android:layout_width="@dimen/dp_0"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_17"
          android:textStyle="bold"
          android:textColor="@color/black"
          android:gravity="start"
          android:text="@string/upload_image_first"
          android:layout_marginStart="@dimen/dp_28"
          android:layout_marginEnd="@dimen/dp_24"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toTopOf="@id/iv_first" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_first"
          android:layout_width="@dimen/dp_0"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_15"
          android:textColor="@color/black_transparent_40"
          android:paddingBottom="@dimen/dp_30"
          android:layout_marginTop="@dimen/dp_7"
          android:text="@string/upload_image_first_tips"
          android:layout_marginStart="@dimen/dp_28"
          android:layout_marginEnd="@dimen/dp_24"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toBottomOf="@id/tv_first" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/b_first"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="bottom"
          app:constraint_referenced_ids="iv_first,hint_first" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_second"
          android:layout_width="@dimen/dp_80"
          android:layout_height="@dimen/dp_80"
          android:layout_marginLeft="@dimen/dp_24"
          android:layout_marginTop="@dimen/dp_5"
          android:layout_marginRight="@dimen/dp_24"
          android:src="@mipmap/upload_image_second"
          android:layout_marginHorizontal="@dimen/dp_24"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="@id/b_first" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_second"
          android:layout_width="@dimen/dp_0"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_17"
          android:textStyle="bold"
          android:textColor="@color/black"
          android:gravity="start"
          android:text="@string/upload_image_second"
          android:layout_marginStart="@dimen/dp_28"
          android:layout_marginEnd="@dimen/dp_24"
          android:layout_toEndOf="@id
```

## res/layout/activity_debug_lazy_fragment.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_lazy_fragment_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/app_name" />
  <com.kiyo.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/view_pager"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_debug_play_lottie.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_play_lottie_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/app_name" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/showGiftView"
      android:layout_width="@dimen/dp_100"
      android:layout_height="@dimen/dp_50"
      android:text="@string/open"
      android:textAllCaps="false"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.airbnb.lottie.LottieAnimationView
      android:id="@id/lottie"
      android:layout_width="@dimen/dp_70"
      android:layout_height="@dimen/dp_70"
      android:layout_marginTop="@dimen/dp_70"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:lottie_autoPlay="false"
      app:lottie_imageAssetsFolder="images/"
      app:lottie_loop="true" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_debug_tool.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_debug_tool_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/app_name" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/showGiftView"
      android:layout_width="@dimen/dp_100"
      android:layout_height="@dimen/dp_50"
      android:text="@string/open"
      android:textAllCaps="false"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/showLazyFragment"
      android:layout_width="@dimen/dp_100"
      android:layout_height="@dimen/dp_50"
      android:text="lazyFragment"
      android:textAllCaps="false"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/showGiftView" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_dress_up_mall.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_dress_up_mall_0"
    android:background="@color/color_FF130500">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/bg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="1125:873"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:id="@id/line"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:layout_marginBottom="@dimen/dp_6"
      app:layout_constraintBottom_toBottomOf="@id/bg" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:barBackColor="@color/transparent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:leftImgRes="@drawable/bitmap_icon_arrow_left_white"
      app:title="@string/dress_up_mall"
      app:titleColor="@color/white" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_rules"
      android:layout_width="@dimen/dp_40"
      android:layout_height="@dimen/dp_40"
      android:padding="@dimen/dp_8"
      android:layout_marginBottom="@dimen/dp_2"
      android:src="@mipmap/icon_shop_rules"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toStartOf="@id/iv_my" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_my"
      android:layout_width="@dimen/dp_40"
      android:layout_height="@dimen/dp_40"
      android:padding="@dimen/dp_8"
      android:layout_marginBottom="@dimen/dp_2"
      android:src="@mipmap/icon_shop_my"
      android:layout_marginEnd="@dimen/dp_8"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.kiyo.mobile.room.avroom.widget.micro.SvgaMicroWaveView
      android:id="@id/voice_wave"
      android:layout_width="@dimen/dp_150"
      android:layout_height="@dimen/dp_150"
      android:visibility="visible"
      android:scaleType="fitCenter"
      android:adjustViewBounds="true"
      app:autoPlay="true"
      app:layout_constraintBottom_toBottomOf="@id/hw_iv"
      app:layout_constraintEnd_toEndOf="@id/hw_iv"
      app:layout_constraintStart_toStartOf="@id/hw_iv"
      app:layout_constraintTop_toTopOf="@id/hw_iv"
      app:loopCount="0" />
  <com.kiyo.mobile.ui.widget.WearPreviewView
      android:id="@id/hw_iv"
      android:layout_width="@dimen/dp_128"
      android:layout_height="@dimen/dp_128"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/mi_dress_type"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_32"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/line" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/m_left"
      android:layout_width="@dimen/dp_12"
      android:layout_height="@dimen/dp_32"
      app:angle="LEFT_RIGHT"
      app:drawableType="gradient"
      app:endColor="@color/transparent"
      app:layout_constraintBottom_toBottomOf="@id/mi_dress_type"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/mi_dress_type"
      app:startColor="@color/color_FF130500" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/m_right"
      android:layout_width="@dimen/dp_12"
      android:layout_height="@dimen/dp_32"
      app:angle="RIGHT_LEFT"
      app:drawableType="gradient"
      app:endColor="@color/transparent"
      app:layout_constraintBottom_toBottomOf="@id/mi_dress_type"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/mi_dress_type"
      app:startColor="@color/color_FF130500" />
  <com.kiyo.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/vp_shop"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0"
      android:layout_marginTop="@dimen/dp_12"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/mi_dress_type" />
  <com.kiyo.mobile.ui.widget.AnimationPlayerView
      android:id="@id/animate_imageview"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      app:animateClearsAfterDetached="true"
      app:animateClearsAfterStop="true"
      app:loops="1"
      app:scaleType="centerCrop" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

