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
- `smarttubetv/src/main/res/drawable/midnight_card_outline.xml` — adds a transparent rounded red 2dp focus stroke.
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
