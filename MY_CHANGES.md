# Personal SmartTube customizations: Midnight

Midnight is appended to the existing color schemes and selected by default for
fresh installs. Existing saved scheme indices are preserved. These changes
are visual only; no playback logic, networking, or submodule sources changed.

## Files changed

- `MY_CHANGES.md` — this merge reference.
- `common/src/main/java/com/liskovsoft/smartyoutubetv2/common/prefs/MainUIData.java` — registers Midnight after all eight existing schemes and uses it when there is no saved UI state.
- `common/src/main/res/values/strings.xml` — adds the Midnight display name.
- `smarttubetv/src/main/res/values/colors.xml` — adds the Midnight palette.
- `smarttubetv/src/main/res/values/styles.xml` — adds the Browse, Player, Preferences and GuidedStep theme variants, plus card text, outline, sidebar, orb, clock, overlay and progress styling. Other schemes inherit their original card colors.
- `smarttubetv/src/main/res/values/dimens.xml` — increases global rounded card corners to 14dp and grid/row card spacing to 18dp.
- `smarttubetv/src/main/res/drawable/midnight_card_outline.xml` — adds a transparent rounded white 2dp focus stroke (was red; changed at owner request).
- `smarttubetv/src/main/res/drawable/progress_bar_midnight.xml` — adds red progress and muted red track colors.
- `smarttubetv/src/main/res/drawable-v21/player_background_suggestions.xml` — uses the theme's suggestions overlay color on Android 5+; older Android keeps the original drawable. The existing controls gradient already matches the requested design.
- `smarttubetv/src/main/res/layout/lb_title_view.xml` — theme-colors account and auxiliary browse orbs.
- `smarttubetv/src/main/res/layout-ldrtl/lb_title_view.xml` — same orb changes for right-to-left layouts.
- `smarttubetv/src/main/res/layout/lb_search_bar.xml` — theme-colors auxiliary search orbs.
- `smarttubetv/src/main/res/layout/lb_title_view_logo.xml` — softens clock/date shadow in Midnight.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/VideoCardPresenter.java` — reads selected/default title and subtitle colors from the theme, applies Midnight typography, and draws a focus outline without replacing Leanback's foreground overlay.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/ChannelCardPresenter.java` — uses theme text colors so selected channel cards remain readable.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/SettingsCardPresenter.java` — uses theme text and focus background colors but preserves the previous white focus background in other schemes.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/vineyard/TagPresenter.java` — applies the same theme colors to search tags.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/IconHeaderItemPresenter.java` — applies 60% unselected sidebar opacity and light selected labels in Midnight only.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/CustomListRowPresenter.java` — keeps Midnight row headings at full opacity so their chosen text colors remain visible.

# Personal SmartTube customizations: Cinema

Cinema is enabled by default through the separate **Cinema layout** switch in
Main UI settings. The existing color scheme selection is preserved when the
switch is turned off and the app is restarted, using the existing UI settings
restart behavior. Cinema uses a focused-video hero and backdrop, a collapsible
icon rail, larger cards, Manrope typography, and a warm coral accent.

## Files changed for Cinema

- `MY_CHANGES.md` — records the Cinema changes and verification.
- `common/src/main/java/com/liskovsoft/smartyoutubetv2/common/prefs/MainUIData.java` — appends the persisted boolean without changing older preference indices.
- `common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/presenters/settings/MainUISettingsPresenter.java` — adds the Cinema switch and existing restart notification.
- `common/src/main/res/values/strings.xml` — adds the switch label.
- `common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/presenters/BrowsePresenter.java` — adds a Cinema-only Search section and its search action.
- `leanback-1.0.0/src/main/java/androidx/leanback/app/BrowseSupportFragment.java` — optionally retains an 88dp collapsed rail, expands it to 260dp, and applies the translucent rail panel.
- `leanback-1.0.0/src/main/java/androidx/leanback/app/HeadersSupportFragment.java` — retains header children while the Cinema rail is collapsed.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/BrowseActivity.java` — selects the Cinema browse theme when enabled.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/BrowseFragment.java` — owns the backdrop lifecycle, transitions, badge visibility, and rail Search action.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/CinemaBackdrop.java` — renders the debounced thumbnail, scrims, animated hero, content offset, and small clock.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/common/UriBackgroundManager.java` — routes existing browse row/grid selection events to the Cinema hero and backdrop.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/video/GridFragmentHelper.java` — adjusts Cinema video and Shorts dimensions and spacing calculations.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/IconHeaderItemPresenter.java` — styles rail labels, icons, selected pill, and opacity.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/VideoCardPresenter.java` — styles single-line titles, thumbnail corners, focus outlines, secondary lines, and duration badges.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/widgets/browse/NavigateTitleView.java` — hides the Cinema browse search/account orbs and original clock.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/playback/PlaybackActivity.java` — selects the Cinema player theme.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/playback/PlaybackFragment.java` — selects the Cinema controls gradient.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/dialogs/AppDialogActivity.java` — selects the Cinema settings theme.
- `smarttubetv/src/main/res/values/colors.xml` — adds the Cinema palette.
- `smarttubetv/src/main/res/values/styles.xml` — adds Cinema themes, row typography, spacing, progress colors, and surfaces.
- `smarttubetv/src/main/res/drawable/cinema_card_outline.xml` — coral thumbnail outline and translucent glow.
- `smarttubetv/src/main/res/drawable/progress_bar_cinema.xml` — Cinema card progress drawable.
- `smarttubetv/src/main/res/drawable/player_background_controls_cinema.xml` — Cinema player controls gradient.
- `smarttubetv/src/main/res/font/manrope_regular.ttf` — static 400-weight instance from the official Manrope font.
- `smarttubetv/src/main/res/font/manrope_medium.ttf` — static 500-weight instance.
- `smarttubetv/src/main/res/font/manrope_bold.ttf` — static 700-weight instance.
- `docs/fonts/Manrope-OFL.txt` — official SIL Open Font License.

The existing Leanback small zoom is 1.10. Dialogs use the Cinema surface color
and theme font. Optional backdrop blur and custom dialog clipping are omitted.
Account settings are reachable through the rail Settings section.

## Build

The machine's global Java launcher does not have a registered runtime.
Use the installed JDK 17 at
`/Users/mo/Developer/MyTube/Studio-JBR17/Contents/Home` with
`./gradlew :smarttubetv:assembleStstableDebug`.

The stable debug build completed successfully. The arm64-v8a APK was installed
on emulator-5554, its app data was cleared, and SmartTube was launched. The
same process remained alive after DPAD_RIGHT, DPAD_DOWN, DPAD_LEFT,
DPAD_LEFT, and DPAD_RIGHT, with no SmartTube crash found in logcat.
The browse hero, backdrop, focus styling, collapsed rail, and expanded rail
were visually inspected. Player playback and the classic-mode restart were
not individually exercised.

## Cinema polish

- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/CinemaBackdrop.java` — darkens the backdrop with the 45% tint and three-stop scrims, reduces saturation to 0.7, keeps hero coordinates fixed, and normalizes metadata separators while dropping redundant channel handles and preserving available views, age and duration.
- `leanback-1.0.0/src/main/java/androidx/leanback/app/BrowseSupportFragment.java` — draws the expanded 260dp rail over a solid #F20B0D12 panel with a 24dp edge fade and retains the collapsed gradient.
- `leanback-1.0.0/src/main/java/androidx/leanback/app/HeadersSupportFragment.java` — exposes the existing Leanback header scaling option.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/ui/browse/BrowseFragment.java` — disables header scaling only in Cinema and synchronizes selection styling when the rail transitions.
- `smarttubetv/src/main/java/com/liskovsoft/smartyoutubetv2/tv/presenter/IconHeaderItemPresenter.java` — aligns focused and unfocused labels and uses a shared padded selection pill with a rounded compact form when collapsed.
- `MY_CHANGES.md` — records the polish and verification.

Rebuilt the stable debug APK and reinstalled it using `adb install -r` on
emulator-5554, preserving app data. Relaunched and navigated with the D-pad.
Visually inspected the expanded and collapsed rail, the Top 20 Music Videos
backdrop, and the corrected Shakira metadata. No SmartTube crashes appeared
in logcat and the same process remained alive throughout navigation.

# Personal SmartTube customizations: Familiar

Main UI now offers **Layout style**: Familiar (fresh-install default), Cinema,
and Classic SmartTube. The new integer is appended at profile-data index 25;
an explicitly saved legacy Cinema=true at index 24 migrates to Cinema when
the integer is absent. Cinema's existing hero/backdrop remains Cinema-only.
Classic returns to the existing non-Cinema layout and selected color scheme
(including the previously added Midnight option).

- MainUIData, MainUISettingsPresenter and strings: layout choice and migration.
- BrowseActivity, BrowseFragment, BrowsePresenter, BrowseSupportFragment,
  NavigateTitleView and IconHeaderItemPresenter: solid charcoal browse canvas,
  small clock, hidden top bar branding/orbs, 82dp collapsed rail and 260dp
  overlay guide, Search entry, white focus pill, and a generic vertical-video icon.
- VideoCardPresenter, ChannelCardPresenter, GridFragmentHelper,
  CustomListRowPresenter and CustomVerticalGridPresenter: Roboto card text,
  232x131dp thumbnails, vertical Shorts, white thumbnail outlines,
  rounded duration/live badges, circular channel avatars, and available
  metadata formatted in up to two lines.
- SearchTagsActivity and AppDialogActivity: Familiar dark search and dialog
  themes, plus white focused preference rows.
- PlaybackActivity, DetailsDescriptionPresenter and ControlButtonPresenterSelector:
  Familiar player palette, title/channel typography, red progress and white
  circular focused controls. Playback and network behavior are unchanged.
- Familiar themes, colors, outline, progress and generic icon drawables:
  independent native visual identity; no newly added third-party brand assets.

Simplifications: the existing Leanback zoom and system keyboard remain; the
account remains accessible via Settings instead of an always-visible guide
avatar. Metadata is limited to what is already supplied by the app.
Classic retains the pre-existing non-Cinema custom color/spacing options
rather than removing those earlier personalizations.

Verification: JDK 17 `./gradlew :smarttubetv:assembleStstableDebug` succeeded.
Installed the arm64-v8a APK on emulator-5554 only, cleared
org.smarttube.stable and launched via monkey. Navigated with D-pad
right/down/left/up/center, visually checked collapsed and expanded guide,
and opened Search. PID 7977 remained alive throughout the final navigation;
no AndroidRuntime crash for org.smarttube.stable was found. Player styling
and all layout-switch combinations were not independently visually verified.
No submodule, playback engine or networking sources were changed.

## Familiar spacing and guide layering

- `BrowseFragment.java`: adds a Familiar-only 38dp content inset and opaque
  charcoal browse surface. The first row heading now starts at approximately
  56dp, leaving the top-right clock clear.
- `BrowseSupportFragment.java`: raises the Familiar guide dock above the main
  content/title and hides the outgoing fragment during asynchronous section
  replacement, so stale controls cannot bleed through the expanded panel.
- `SearchTagsActivity.java`: gives Familiar Search its own opaque surface and
  hides the search fragment before returning to the parent activity.

Home investigation: the stock BrowsePresenter already has a signed-out
first-run workaround that boots into Music rather than empty Home. The
emulator's Home request logged a null access token and a signed-out feed
response containing a sign-in prompt instead of video rows. The stock
Sign In empty-state was also visible on the emulator. Home loading and
authentication were left unchanged.

Verification: JDK 17 stable debug build succeeded; installed arm64 with
`adb -s emulator-5554 install -r` without clearing app data. Relaunched via
monkey and visually checked the new 56dp heading offset, opened Search,
returned to the guide, selected Home and Kids, and navigated the cards.
The guide was opaque, Search controls were absent on other sections, and
PID 8412 remained alive with no AndroidRuntime crash messages.

## Opaque Familiar and Cinema settings panels

The settings activity retains its translucent window so the underlying screen
is visible outside the side panel. Familiar and Cinema now give the actual
preference container and nested preference layouts opaque backgrounds of
#212121 and #151821 respectively, including matching title backgrounds.
The modern modes disable transparent preference-item styling, while Familiar
retains its existing white focused-row pill.

Rebuilt the stable debug APK with JDK 17, installed on emulator-5554 using
`install -r` with app data preserved, and relaunched. Visually checked User
interface and the nested Layout style dialog in both modes. The panels were
opaque, the surrounding settings grid remained visible, and Familiar's white
focus pill remained intact. No AndroidRuntime crashes were logged for either
test process. Left Familiar selected for review.
