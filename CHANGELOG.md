# OUDS Android library changelog

All notable changes done in OUDS Android library will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [3.1.0](https://github.com/Orange-OpenSource/ouds-android/compare/3.0.0...3.1.0) (2026-12-14)

### Features

- create OudsAssistantChatInput component ([#1727](https://github.com/Orange-OpenSource/ouds-android/issues/1727))
- create OudsChatInput component ([#1745](https://github.com/Orange-OpenSource/ouds-android/issues/1745))

### Bug Fixes

- **deps** update haze to v2.2.0 ([#1785](https://github.com/Orange-OpenSource/ouds-android/issues/1785))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v5.0.3 ([#1784](https://github.com/Orange-OpenSource/ouds-android/issues/1784))
- **deps** update hilt to v2.61 ([#1786](https://github.com/Orange-OpenSource/ouds-android/issues/1786))
- **deps** update dependency org.mockito:mockito-android to v5.25.0 ([#1773](https://github.com/Orange-OpenSource/ouds-android/issues/1773))
- **deps** update gradle to v9.5.3 ([#1772](https://github.com/Orange-OpenSource/ouds-android/issues/1772))
- **deps** update dependency com.android.tools:sdk-common to v32.5.3 ([#1770](https://github.com/Orange-OpenSource/ouds-android/issues/1770))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v5.0.2 ([#1771](https://github.com/Orange-OpenSource/ouds-android/issues/1771))
- **deps** update grpc-java monorepo to v1.86.0 ([#1766](https://github.com/Orange-OpenSource/ouds-android/issues/1766))

## [3.0.0](https://github.com/Orange-OpenSource/ouds-android/compare/2.3.0...3.0.0) (2026-11-30)

### Breaking changes

- add RestrictedOudsApi and InternalOudsApi annotations to some classes and properties ([#1718](https://github.com/Orange-OpenSource/ouds-android/issues/1718))
- remove the data modifier on public classes ([#1716](https://github.com/Orange-OpenSource/ouds-android/issues/1716))
- update minimum Android SDK version to 24 ([#1657](https://github.com/Orange-OpenSource/ouds-android/issues/1657))
- **skeleton** add OudsSkeleton component ([#1571](https://github.com/Orange-OpenSource/ouds-android/issues/1571))

### Features

- create OudsCard component ([#1697](https://github.com/Orange-OpenSource/ouds-android/issues/1697))
- add White Label theme ([#1670](https://github.com/Orange-OpenSource/ouds-android/issues/1670))
- **list-item** update component to version 0.3 adding custom contents, badge and tag as trailing elements
  ([#1603](https://github.com/Orange-OpenSource/ouds-android/issues/1603))

### Bug Fixes

- **deps** update gradle to v9.5.2 ([#1761](https://github.com/Orange-OpenSource/ouds-android/issues/1761))
- **deps** update dependency com.android.tools:sdk-common to v32.5.2 ([#1760](https://github.com/Orange-OpenSource/ouds-android/issues/1760))
- **list-item** add a button role to the navigation list item to respect WCAG 4.1.2 ([#1755](https://github.com/Orange-OpenSource/ouds-android/issues/1755))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.58.0 ([#1750](https://github.com/Orange-OpenSource/ouds-android/issues/1750))
- **deps** update dependency com.google.firebase:firebase-bom to v35.2.0 ([#1748](https://github.com/Orange-OpenSource/ouds-android/issues/1748))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.57.0 ([#1742](https://github.com/Orange-OpenSource/ouds-android/issues/1742))
- **deps** update dependency com.android.tools:sdk-common to v32.5.1 ([#1739](https://github.com/Orange-OpenSource/ouds-android/issues/1739))
- **deps** update gradle to v9.5.1 ([#1740](https://github.com/Orange-OpenSource/ouds-android/issues/1740))
- **deps** update dokka to v2.3.0 ([#1738](https://github.com/Orange-OpenSource/ouds-android/issues/1738))
- **password-input** **text-area** **text-input** fix TalkBack reading order of Password Input, Text Area and Text Input
  ([#1708](https://github.com/Orange-OpenSource/ouds-android/issues/1708))
- **deps** update haze to v2.1.0 ([#1735](https://github.com/Orange-OpenSource/ouds-android/issues/1735))
- **checkbox-item** **radio-button-item** **switch-item** **text-input** **pin-code-input** **password-input** **text-area** error message and helper text are
  not vocalized by Talkback ([#1665](https://github.com/Orange-OpenSource/ouds-android/issues/1665))
- **top-app-bar** adjust the font size of the title in the small top app bar ([#1734](https://github.com/Orange-OpenSource/ouds-android/issues/1734))
- **progress-indicator** progress indicator helper text should be read grouped with the component
  ([#1720](https://github.com/Orange-OpenSource/ouds-android/issues/1720))
- **link** chevron and external link are wrongly vocalized in link ([#1707](https://github.com/Orange-OpenSource/ouds-android/issues/1707))
- (link): update the semantic label for the onClick action on OudsLink ([#1703](https://github.com/Orange-OpenSource/ouds-android/issues/1703))
- update icons pack to version 2.4 ([#1714](https://github.com/Orange-OpenSource/ouds-android/issues/1714))
- **deps** update dependency com.android.tools:sdk-common to v32.5.0 ([#1724](https://github.com/Orange-OpenSource/ouds-android/issues/1724))
- **deps** update gradle to v9.5.0 ([#1725](https://github.com/Orange-OpenSource/ouds-android/issues/1725))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v5.0.1 ([#1733](https://github.com/Orange-OpenSource/ouds-android/issues/1733))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.55.0 ([#1719](https://github.com/Orange-OpenSource/ouds-android/issues/1719))
- **deps** update firebaseappdistribution to v5.3.1 ([#1706](https://github.com/Orange-OpenSource/ouds-android/issues/1706))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.3.0 ([#1700](https://github.com/Orange-OpenSource/ouds-android/issues/1700))
- **deps** update dependency com.google.firebase:firebase-bom to v35.1.0 ([#1701](https://github.com/Orange-OpenSource/ouds-android/issues/1701))
- **deps** update grpc-java monorepo to v1.85.1 ([#1690](https://github.com/Orange-OpenSource/ouds-android/issues/1690))
- **deps** update dependency com.google.firebase:firebase-bom to v35 ([#1648](https://github.com/Orange-OpenSource/ouds-android/issues/1648))

## [2.3.0](https://github.com/Orange-OpenSource/ouds-android/compare/2.2.0...2.3.0) (2026-10-26)

### Features

- create OudsBodyText, OudsLabelText, OudsHeadingText, OudsDisplayText and OudsCodeText components
  ([#1515](https://github.com/Orange-OpenSource/ouds-android/issues/1515))

### Bug Fixes

- **top-app-bar** add heading semantic on top app bar title ([#1668](https://github.com/Orange-OpenSource/ouds-android/issues/1668))
- **navigation-button** TalkBack doesn&#x27;t reach the icon-only button ([#1669](https://github.com/Orange-OpenSource/ouds-android/issues/1669))
- **deps** update grpc-java monorepo to v1.85.0 ([#1667](https://github.com/Orange-OpenSource/ouds-android/issues/1667))
- **navigation-bar** TalkBack doesn&#x27;t vocalize navigation bar item name when selected
  ([#1660](https://github.com/Orange-OpenSource/ouds-android/issues/1660))
- **link** prevent next chevron or external link icon to be alone on a line ([#1644](https://github.com/Orange-OpenSource/ouds-android/issues/1644))
- **deps** update grpc-java monorepo to v1.84.2 ([#1654](https://github.com/Orange-OpenSource/ouds-android/issues/1654))
- **deps** update kotlin monorepo to v2.4.21 ([#1649](https://github.com/Orange-OpenSource/ouds-android/issues/1649))
- **deps** update grpc-java monorepo to v1.84.1 ([#1646](https://github.com/Orange-OpenSource/ouds-android/issues/1646))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.4.2
  ([#1638](https://github.com/Orange-OpenSource/ouds-android/issues/1638))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v5 ([#1637](https://github.com/Orange-OpenSource/ouds-android/issues/1637))

## [2.2.0](https://github.com/Orange-OpenSource/ouds-android/compare/2.1.0...2.2.0) (2026-10-09)

### Features

- **top-app-bar** update API to allow a fully transparent background ([#1596](https://github.com/Orange-OpenSource/ouds-android/issues/1596))
- **pin-code-input** update API to allow to display full value instead of bullets ([#1597](https://github.com/Orange-OpenSource/ouds-android/issues/1597))
- **button** **navigation-button** update button and navigation button components to version 3.4.0
  ([#1582](https://github.com/Orange-OpenSource/ouds-android/issues/1582))
- **alert-message** update alert message component to version 1.2.0 ([#1584](https://github.com/Orange-OpenSource/ouds-android/issues/1584))
- **linear-progress-indicator** **circular-progress-indicator** update circular progress indicator to 1.2.0 and linear progress indicator to 1.1.0
  ([#1543](https://github.com/Orange-OpenSource/ouds-android/issues/1543))

### Bug Fixes

- **text-input** **password-input** **text-area** **pin-code-input** modifier is not applied to the inner text field
  ([#1625](https://github.com/Orange-OpenSource/ouds-android/issues/1625))
- **checkbox** **checkbox-item** border color of unselected checkbox in enabled state is wrong
  ([#1630](https://github.com/Orange-OpenSource/ouds-android/issues/1630))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.54.0 ([#1626](https://github.com/Orange-OpenSource/ouds-android/issues/1626))
- **deps** update paparazzi to v2.0.0-alpha05.1 ([#1620](https://github.com/Orange-OpenSource/ouds-android/issues/1620))
- Fix binary compatibility issue with version 2.1 and add binary compatibility validator plugin
  ([#1598](https://github.com/Orange-OpenSource/ouds-android/issues/1598))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.53.0 ([#1612](https://github.com/Orange-OpenSource/ouds-android/issues/1612))
- **deps** update dependency androidx.annotation:annotation to v1.11.0 ([#1609](https://github.com/Orange-OpenSource/ouds-android/issues/1609))
- **deps** update dependency androidx.core:core to v1.19.1 ([#1608](https://github.com/Orange-OpenSource/ouds-android/issues/1608))
- **deps** update dependency org.mockito:mockito-android to v5.24.0 ([#1606](https://github.com/Orange-OpenSource/ouds-android/issues/1606))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.4.0 ([#1607](https://github.com/Orange-OpenSource/ouds-android/issues/1607))
- **deps** update dependency dev.chrisbanes.haze:haze to v2.0.1 ([#1600](https://github.com/Orange-OpenSource/ouds-android/issues/1600))
- **list-item** **card-item** apply disabled color on trailing text when item is disabled
  ([#1586](https://github.com/Orange-OpenSource/ouds-android/issues/1586))
- **deps** update gradle to v9.4.1 ([#1594](https://github.com/Orange-OpenSource/ouds-android/issues/1594))
- **deps** update dependency com.android.tools:sdk-common to v32.4.1 ([#1593](https://github.com/Orange-OpenSource/ouds-android/issues/1593))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v3.4.0 ([#1588](https://github.com/Orange-OpenSource/ouds-android/issues/1588))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.4.0
  ([#1587](https://github.com/Orange-OpenSource/ouds-android/issues/1587))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v3.2.0 ([#1581](https://github.com/Orange-OpenSource/ouds-android/issues/1581))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.3.0
  ([#1577](https://github.com/Orange-OpenSource/ouds-android/issues/1577))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v3 ([#1573](https://github.com/Orange-OpenSource/ouds-android/issues/1573))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.2.0
  ([#1574](https://github.com/Orange-OpenSource/ouds-android/issues/1574))

## [2.1.0](https://github.com/Orange-OpenSource/ouds-android/compare/2.0.0...2.1.0) (2026-09-14)

### Features

- add agentic AI skills ([#1436](https://github.com/Orange-OpenSource/ouds-android/issues/1436))
- **top-app-bar** add tinted parameter to OudsTopAppBarAction icon ([#1479](https://github.com/Orange-OpenSource/ouds-android/issues/1479))

### Bug Fixes

- **link** display trailing icon inline after the last character ([#1550](https://github.com/Orange-OpenSource/ouds-android/issues/1550))
- **deps** update dependency androidx.compose:compose-bom to v2026.09.00 ([#1560](https://github.com/Orange-OpenSource/ouds-android/issues/1560))
- **deps** update dependency com.google.firebase:firebase-bom to v34.19.0 ([#1558](https://github.com/Orange-OpenSource/ouds-android/issues/1558))
- **password-input** **pin-code-input** **text-area** **text-input** fix a bug where the modifier was not applied to helper text and error message in input
  components ([#1536](https://github.com/Orange-OpenSource/ouds-android/issues/1536))
- **deps** update kotlin monorepo to v2.4.20 ([#1553](https://github.com/Orange-OpenSource/ouds-android/issues/1553))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.52.0 ([#1545](https://github.com/Orange-OpenSource/ouds-android/issues/1545))
- **deps** update dependency com.android.tools:sdk-common to v32.4.0 ([#1538](https://github.com/Orange-OpenSource/ouds-android/issues/1538))
- **deps** update gradle to v9.4.0 ([#1539](https://github.com/Orange-OpenSource/ouds-android/issues/1539))
- **deps** update grpc-java monorepo to v1.84.0 ([#1537](https://github.com/Orange-OpenSource/ouds-android/issues/1537))
- **list-item** trailing text is now horizontally end-aligned ([#1513](https://github.com/Orange-OpenSource/ouds-android/issues/1513))
- **deps** update dependency androidx.compose:compose-bom to v2026.08.00 ([#1507](https://github.com/Orange-OpenSource/ouds-android/issues/1507))
- **deps** update dependency com.android.tools:sdk-common to v32.3.2 ([#1524](https://github.com/Orange-OpenSource/ouds-android/issues/1524))
- **deps** update dependency com.google.firebase:firebase-bom to v34.18.0 ([#1520](https://github.com/Orange-OpenSource/ouds-android/issues/1520))
- **deps** update gradle to v9.3.2 ([#1525](https://github.com/Orange-OpenSource/ouds-android/issues/1525))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.51.0 ([#1527](https://github.com/Orange-OpenSource/ouds-android/issues/1527))
- **deps** update dependency dev.chrisbanes.haze:haze to v1.7.3 ([#1531](https://github.com/Orange-OpenSource/ouds-android/issues/1531))
- error and helper text in various components should not be clickable ([#1500](https://github.com/Orange-OpenSource/ouds-android/issues/1500))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.50.0 ([#1475](https://github.com/Orange-OpenSource/ouds-android/issues/1475))
- **deps** update dependency androidx.appcompat:appcompat to v1.8.0 ([#1506](https://github.com/Orange-OpenSource/ouds-android/issues/1506))

## [2.0.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.7.0...2.0.0) (2026-08-05)

### Breaking changes

- update tokens 2.6.0 ([#1413](https://github.com/Orange-OpenSource/ouds-android/issues/1413))

### Features

- **list-item** add OudsListItem, OudsSmallListItem, OudsCardItem and OudsSmallCardItem version 0.1.0
  ([#1412](https://github.com/Orange-OpenSource/ouds-android/issues/1412))
- add testTag property on OudsComponentContent ([#1423](https://github.com/Orange-OpenSource/ouds-android/issues/1423))
- **link** update link to version 2.4.0 ([#1418](https://github.com/Orange-OpenSource/ouds-android/issues/1418))
- **linear-progress-indicator** **circular-progress-indicator** add functional statuses and gap size parameter to progress indicators
  ([#1449](https://github.com/Orange-OpenSource/ouds-android/issues/1449))
- **progress-indicator** add monochrome progress indicator variants ([#1392](https://github.com/Orange-OpenSource/ouds-android/issues/1392))
- **text-area** update text area to version 1.2.1 ([#1421](https://github.com/Orange-OpenSource/ouds-android/issues/1421))
- update themes drawable resources to version 2.0 ([#1425](https://github.com/Orange-OpenSource/ouds-android/issues/1425))
- **text-input** **password-input** update text input to version 1.4.1 and password input to version 1.3.1
  ([#1420](https://github.com/Orange-OpenSource/ouds-android/issues/1420))
- **filter-chip** **suggestion-chip** update filter chip and suggestion chip to version 1.5.0
  ([#1419](https://github.com/Orange-OpenSource/ouds-android/issues/1419))

### Bug Fixes

- **deps** update dependency androidx.constraintlayout:constraintlayout-compose to v1.1.2
  ([#1470](https://github.com/Orange-OpenSource/ouds-android/issues/1470))
- **deps** update grpc-java monorepo to v1.83.1 ([#1474](https://github.com/Orange-OpenSource/ouds-android/issues/1474))
- **deps** update dependency com.google.firebase:firebase-bom to v34.17.0 ([#1477](https://github.com/Orange-OpenSource/ouds-android/issues/1477))
- texts in all components are not vertically aligned correctly ([#1461](https://github.com/Orange-OpenSource/ouds-android/issues/1461))
- components colors from OudsTheme.components are wrong when using OudsThemeTweak ([#1464](https://github.com/Orange-OpenSource/ouds-android/issues/1464))
- **deps** update dependency androidx.annotation:annotation to v1.10.0 ([#1463](https://github.com/Orange-OpenSource/ouds-android/issues/1463))
- update themes drawable resources to version 2.1 ([#1458](https://github.com/Orange-OpenSource/ouds-android/issues/1458))
- **deps** update dependency com.android.tools:sdk-common to v32.3.1 ([#1456](https://github.com/Orange-OpenSource/ouds-android/issues/1456))
- **deps** update grpc-java monorepo to v1.83.0 ([#1455](https://github.com/Orange-OpenSource/ouds-android/issues/1455))
- **deps** update gradle to v9.3.1 ([#1457](https://github.com/Orange-OpenSource/ouds-android/issues/1457))
- **deps** update dependency com.android.tools:sdk-common to v32.3.0 ([#1440](https://github.com/Orange-OpenSource/ouds-android/issues/1440))
- **deps** update gradle to v9.3.0 ([#1441](https://github.com/Orange-OpenSource/ouds-android/issues/1441))
- **deps** update kotlin monorepo to v2.4.10 ([#1437](https://github.com/Orange-OpenSource/ouds-android/issues/1437))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.49.0 ([#1432](https://github.com/Orange-OpenSource/ouds-android/issues/1432))
- **deps** update dependency com.google.firebase:firebase-bom to v34.16.0 ([#1433](https://github.com/Orange-OpenSource/ouds-android/issues/1433))
- **deps** update grpc-java monorepo to v1.82.2 ([#1435](https://github.com/Orange-OpenSource/ouds-android/issues/1435))
- **deps** update hilt to v2.60.1 ([#1429](https://github.com/Orange-OpenSource/ouds-android/issues/1429))

## [1.7.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.6.0...1.7.0) (2026-07-09)

### Features

- **button** update button to version 3.3.0 and add OudsSmallButton APIs ([#1387](https://github.com/Orange-OpenSource/ouds-android/issues/1387))

### Bug Fixes

- **deps** update dependency androidx.hilt:hilt-navigation-compose to v1.4.0 ([#1414](https://github.com/Orange-OpenSource/ouds-android/issues/1414))
- **deps** update dependency androidx.compose:compose-bom to v2026.06.01 ([#1415](https://github.com/Orange-OpenSource/ouds-android/issues/1415))
- update OudsNavigationBarHeight to the correct value
- **deps** update hilt to v2.60 ([#1395](https://github.com/Orange-OpenSource/ouds-android/issues/1395))
- **deps** update grpc-java monorepo to v1.82.1 ([#1393](https://github.com/Orange-OpenSource/ouds-android/issues/1393))
- **deps** update firebaseappdistribution to v5.3.0 ([#1382](https://github.com/Orange-OpenSource/ouds-android/issues/1382))
- **deps** update firebasebom to v34.15.0 ([#1380](https://github.com/Orange-OpenSource/ouds-android/issues/1380))
- **deps** update composebom to v2026.06.00 ([#1381](https://github.com/Orange-OpenSource/ouds-android/issues/1381))

## [1.6.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.5.0...1.6.0) (2026-06-19)

### Features

- create components - circular progress indicator and linear progress indicator ([#1322](https://github.com/Orange-OpenSource/ouds-android/issues/1322))
- **tokens** update OudsTypography hierarchy and apply modifications in files ([#1371](https://github.com/Orange-OpenSource/ouds-android/issues/1371))
- **suggestion-chip** facilitate the creation of local components ([#1360](https://github.com/Orange-OpenSource/ouds-android/issues/1360))
- **alert-message** **inline-alert** **badge** **button** **checkbox-item** **fab** **filter-chip** **link** **radio-button-item** **suggestion-chip**
  **switch-item** **tag** **text-input** allow the use of untinted fixed images ([#1320](https://github.com/Orange-OpenSource/ouds-android/issues/1320))
- **text-area** allow to fix the height of the component despite the number of entered lines
  ([#1329](https://github.com/Orange-OpenSource/ouds-android/issues/1329))
- **alert-message** **bullet-list** **switch** **radio-button** **checkbox** **text-area** **text-input** **pin-code-input** update api to use rich text
  ([#1217](https://github.com/Orange-OpenSource/ouds-android/issues/1217))
- create component - navigation button ([#1232](https://github.com/Orange-OpenSource/ouds-android/issues/1232))

### Bug Fixes

- **deps** update grpc-java monorepo to v1.82.0 ([#1366](https://github.com/Orange-OpenSource/ouds-android/issues/1366))
- **deps** update firebasebom to v34.14.1 ([#1362](https://github.com/Orange-OpenSource/ouds-android/issues/1362))
- **text-area** text area height is wrong when empty and not focused ([#1349](https://github.com/Orange-OpenSource/ouds-android/issues/1349))
- **deps** update core to v1.19.0 ([#1353](https://github.com/Orange-OpenSource/ouds-android/issues/1353))
- **deps** update googleauthlibraryoauth2http to v1.48.0 ([#1354](https://github.com/Orange-OpenSource/ouds-android/issues/1354))
- update icons to version 1.7 ([#1337](https://github.com/Orange-OpenSource/ouds-android/issues/1337))
- **navigation-bar** update animation of navigation bar indicator with Figma values ([#1341](https://github.com/Orange-OpenSource/ouds-android/issues/1341))
- **deps** update dependency com.google.firebase:firebase-bom to v34.14.0 ([#1343](https://github.com/Orange-OpenSource/ouds-android/issues/1343))
- **deps** update paparazzi to v2.0.0-alpha05 ([#1326](https://github.com/Orange-OpenSource/ouds-android/issues/1326))
- **deps** update dependency androidx.compose:compose-bom to v2026.05.01 ([#1325](https://github.com/Orange-OpenSource/ouds-android/issues/1325))
- **tag** asset color is wrong in muted tag ([#1319](https://github.com/Orange-OpenSource/ouds-android/issues/1319))

## [1.5.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.4.0...1.5.0) (2026-05-18)

### Features

- **text-input** update to component design version 1.4 ([#1285](https://github.com/Orange-OpenSource/ouds-android/issues/1285))
- **text-area** update to component design version 1.2 ([#1299](https://github.com/Orange-OpenSource/ouds-android/issues/1299))
- **password-input** update to component design version 1.3 ([#1284](https://github.com/Orange-OpenSource/ouds-android/issues/1284))
- **pin-code-input** update to component design version 1.3 ([#1281](https://github.com/Orange-OpenSource/ouds-android/issues/1281))
- **input-tag** update to component design version 1.2 ([#1276](https://github.com/Orange-OpenSource/ouds-android/issues/1276))
- **tag** update to component design version 1.5 ([#1275](https://github.com/Orange-OpenSource/ouds-android/issues/1275))
- **icon-badge** update to component design version 1.3 ([#1274](https://github.com/Orange-OpenSource/ouds-android/issues/1274))
- **filter-chip** **suggestion-chip** update to component design version 1.4 ([#1268](https://github.com/Orange-OpenSource/ouds-android/issues/1268))
- **bullet-list** update to component design version 1.1 ([#1283](https://github.com/Orange-OpenSource/ouds-android/issues/1283))

### Bug Fixes

- **deps** update dependency com.google.android.material:material to v1.14.0 ([#1306](https://github.com/Orange-OpenSource/ouds-android/issues/1306))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.47.0 ([#1294](https://github.com/Orange-OpenSource/ouds-android/issues/1294))
- **deps** update dependency androidx.compose:compose-bom to v2026.05.00 ([#1293](https://github.com/Orange-OpenSource/ouds-android/issues/1293))
- **deps** update gradle to v9.2.1 ([#1292](https://github.com/Orange-OpenSource/ouds-android/issues/1292))
- **deps** update dependency com.google.firebase:firebase-bom to v34.13.0 ([#1296](https://github.com/Orange-OpenSource/ouds-android/issues/1296))
- **deps** update dependency androidx.compose:compose-bom to v2026.04.01 ([#1258](https://github.com/Orange-OpenSource/ouds-android/issues/1258))
- **deps** update grpc-java monorepo to v1.81.0 ([#1265](https://github.com/Orange-OpenSource/ouds-android/issues/1265))
- **deps** update gradle to v9.2.0 ([#1253](https://github.com/Orange-OpenSource/ouds-android/issues/1253))
- **deps** update kotlin monorepo to v2.3.21 ([#1255](https://github.com/Orange-OpenSource/ouds-android/issues/1255))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.8 ([#1256](https://github.com/Orange-OpenSource/ouds-android/issues/1256))
- **deps** update gradle to v9.1.1 ([#1225](https://github.com/Orange-OpenSource/ouds-android/issues/1225))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.46.0 ([#1226](https://github.com/Orange-OpenSource/ouds-android/issues/1226))

## [1.4.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.3.0...1.4.0) (2026-04-16)

### Features

- create component - text area ([#1178](https://github.com/Orange-OpenSource/ouds-android/issues/1178))
- create component - bottom sheet ([#1150](https://github.com/Orange-OpenSource/ouds-android/issues/1150))
- **top-app-bar** top app bar avatar should be a component with its own states ([#981](https://github.com/Orange-OpenSource/ouds-android/issues/981))
- create component - pin code input ([#1162](https://github.com/Orange-OpenSource/ouds-android/issues/1162))
- **navigation-bar** update indicator animation ([#1188](https://github.com/Orange-OpenSource/ouds-android/issues/1188))

### Bug Fixes

- 8-digit PIN code input is not displayed correctly on small devices ([#1219](https://github.com/Orange-OpenSource/ouds-android/issues/1219))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.45.0 ([#1221](https://github.com/Orange-OpenSource/ouds-android/issues/1221))
- user input in OudsTextInput, OudsPasswordInput and OudsTextArea disappears when theme changes
  ([#1208](https://github.com/Orange-OpenSource/ouds-android/issues/1208))
- **deps** update dependency com.google.firebase:firebase-bom to v34.12.0 ([#1212](https://github.com/Orange-OpenSource/ouds-android/issues/1212))

## [1.3.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.2.0...1.3.0) (2026-03-30)

### Features

- **alert-message** update to design version 1.1.0 ([#1169](https://github.com/Orange-OpenSource/ouds-android/issues/1169))
- create component - inline alert ([#1118](https://github.com/Orange-OpenSource/ouds-android/issues/1118))
- update OudsPasswordInput API to stable version ([#1120](https://github.com/Orange-OpenSource/ouds-android/issues/1120))
- change &quot;Orange Business Tools&quot; name to &quot;Orange Compact&quot; ([#1119](https://github.com/Orange-OpenSource/ouds-android/issues/1119))
- **bullet-list** add RTL support ([#1095](https://github.com/Orange-OpenSource/ouds-android/issues/1095))
- **text-input** add OudsTextInput samples ([#1111](https://github.com/Orange-OpenSource/ouds-android/issues/1111))
- add OudsTextField alias to OudsTextInput ([#1107](https://github.com/Orange-OpenSource/ouds-android/issues/1107))
- create component - alert message ([#1081](https://github.com/Orange-OpenSource/ouds-android/issues/1081))

### Bug Fixes

- **deps** update dependency androidx.compose:compose-bom to v2026.03.01 ([#1185](https://github.com/Orange-OpenSource/ouds-android/issues/1185))
- **deps** update dependency androidx.browser:browser to v1.10.0 ([#1186](https://github.com/Orange-OpenSource/ouds-android/issues/1186))
- **deps** update dokka to v2.2.0 ([#1187](https://github.com/Orange-OpenSource/ouds-android/issues/1187))
- **alert-message** **inline-alert** **tag** add contentDescription for error and warning default icons
  ([#1167](https://github.com/Orange-OpenSource/ouds-android/issues/1167))
- **bullet-list** improve `OudsBulletList` accessibility ([#1163](https://github.com/Orange-OpenSource/ouds-android/issues/1163))
- **floating-action-button** [a11y] Talkback now reads label of the FAB if icon and label are present
  ([#1151](https://github.com/Orange-OpenSource/ouds-android/issues/1151))
- **deps** update grpc-java monorepo to v1.80.0 ([#1170](https://github.com/Orange-OpenSource/ouds-android/issues/1170))
- **deps** update dependency com.google.firebase:firebase-bom to v34.11.0 ([#1172](https://github.com/Orange-OpenSource/ouds-android/issues/1172))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.3.0 ([#1173](https://github.com/Orange-OpenSource/ouds-android/issues/1173))
- **deps** update kotlin monorepo to v2.3.20 ([#1165](https://github.com/Orange-OpenSource/ouds-android/issues/1165))
- **deps** update dependency androidx.compose:compose-bom to v2026.03.00 ([#1155](https://github.com/Orange-OpenSource/ouds-android/issues/1155))
- **deps** update dependency androidx.activity:activity-compose to v1.13.0 ([#1154](https://github.com/Orange-OpenSource/ouds-android/issues/1154))
- **deps** update dependency androidx.core:core to v1.18.0 ([#1156](https://github.com/Orange-OpenSource/ouds-android/issues/1156))
- **deps** update dependency org.mockito:mockito-android to v5.23.0 ([#1157](https://github.com/Orange-OpenSource/ouds-android/issues/1157))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.2.1 ([#1152](https://github.com/Orange-OpenSource/ouds-android/issues/1152))
- **deps** update gradle to v9.1.0 ([#1147](https://github.com/Orange-OpenSource/ouds-android/issues/1147))
- **deps** update dependency androidx.compose:compose-bom to v2026.02.01 ([#1143](https://github.com/Orange-OpenSource/ouds-android/issues/1143))
- **deps** update dependency org.mockito:mockito-android to v5.22.0 ([#1140](https://github.com/Orange-OpenSource/ouds-android/issues/1140))
- **deps** update dependency com.google.firebase:firebase-bom to v34.10.0 ([#1139](https://github.com/Orange-OpenSource/ouds-android/issues/1139))
- **deps** update hilt to v2.59.2 ([#1130](https://github.com/Orange-OpenSource/ouds-android/issues/1130))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.43.0 ([#1128](https://github.com/Orange-OpenSource/ouds-android/issues/1128))
- **link** chevrons are not oriented correctly in RTL ([#1124](https://github.com/Orange-OpenSource/ouds-android/issues/1124))
- **button** text in OudsButton should be centered ([#1116](https://github.com/Orange-OpenSource/ouds-android/issues/1116))
- **deps** update gradle to v9.0.1 ([#1113](https://github.com/Orange-OpenSource/ouds-android/issues/1113))
- **password-input** hide/show button in PasswordInput must be disabled in read only state and the API should allow to set password hidden or visible by default
  ([#1092](https://github.com/Orange-OpenSource/ouds-android/issues/1092))
- **deps** update dependency androidx.compose:compose-bom to v2026.02.00 ([#1106](https://github.com/Orange-OpenSource/ouds-android/issues/1106))
- **deps** update dependency androidx.activity:activity-compose to v1.12.4 ([#1105](https://github.com/Orange-OpenSource/ouds-android/issues/1105))
- **deps** update dependency dev.chrisbanes.haze:haze to v1.7.2 ([#1104](https://github.com/Orange-OpenSource/ouds-android/issues/1104))

## [1.2.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.1.0...1.2.0) (2026-02-13)

### Features

- add ExperimentalOudsApi annotation to OudsPasswordInput ([#1101](https://github.com/Orange-OpenSource/ouds-android/issues/1101))
- create component - FAB ([#1082](https://github.com/Orange-OpenSource/ouds-android/issues/1082))
- create component - bullet list ([#852](https://github.com/Orange-OpenSource/ouds-android/issues/852))
- create component - password input ([#1071](https://github.com/Orange-OpenSource/ouds-android/issues/1071))

### Bug Fixes

- **button** OudsButton modifier applied twice ([#1099](https://github.com/Orange-OpenSource/ouds-android/issues/1099))
- **deps** update hilt to v2.59.1 ([#1056](https://github.com/Orange-OpenSource/ouds-android/issues/1056))
- **deps** update gradle to v9 (major) ([#1040](https://github.com/Orange-OpenSource/ouds-android/issues/1040))
- **deps** update kotlin monorepo to v2.3.10 ([#1087](https://github.com/Orange-OpenSource/ouds-android/issues/1087))
- **deps** update firebaseappdistribution to v5.2.1 ([#1088](https://github.com/Orange-OpenSource/ouds-android/issues/1088))
- **deps** update dependency com.google.firebase:firebase-bom to v34.9.0 ([#1089](https://github.com/Orange-OpenSource/ouds-android/issues/1089))
- **deps** update grpc-java monorepo to v1.79.0 ([#1085](https://github.com/Orange-OpenSource/ouds-android/issues/1085))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.1.2
  ([#1084](https://github.com/Orange-OpenSource/ouds-android/issues/1084))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.7 ([#1077](https://github.com/Orange-OpenSource/ouds-android/issues/1077))
- **deps** update dependency androidx.activity:activity-compose to v1.12.3 ([#1078](https://github.com/Orange-OpenSource/ouds-android/issues/1078))
- **deps** update dependency androidx.compose:compose-bom to v2026.01.01 ([#1079](https://github.com/Orange-OpenSource/ouds-android/issues/1079))
- **deps** update paparazzi to v2.0.0-alpha04 ([#1055](https://github.com/Orange-OpenSource/ouds-android/issues/1055))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.2.3 ([#1075](https://github.com/Orange-OpenSource/ouds-android/issues/1075))
- **OudsInputTag** wrong accessible hint ([#1069](https://github.com/Orange-OpenSource/ouds-android/issues/1069))

## [1.1.0](https://github.com/Orange-OpenSource/ouds-android/compare/1.0.0...1.1.0) (2026-01-27)

### Features

- **navigation-bar** manage display of items with a start icon position for large screens
  ([#1032](https://github.com/Orange-OpenSource/ouds-android/issues/1032))
- **navigation-bar** Use ShortNavigationBar of Material 3 Expressive for a more compact display
  ([#1018](https://github.com/Orange-OpenSource/ouds-android/issues/1018))
- **a11y** text input placeholder is now read by TalkBack if there is no helper text ([#1044](https://github.com/Orange-OpenSource/ouds-android/issues/1044))
- management of Helvetica Neue 75 font for Orange themes ([#1017](https://github.com/Orange-OpenSource/ouds-android/issues/1017))

### Bug Fixes

- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.42.1 ([#1060](https://github.com/Orange-OpenSource/ouds-android/issues/1060))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.2.2 ([#1058](https://github.com/Orange-OpenSource/ouds-android/issues/1058))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.2.1 ([#1047](https://github.com/Orange-OpenSource/ouds-android/issues/1047))
- **a11y** OudsFilterChip role is now button instead of checkbox ([#1031](https://github.com/Orange-OpenSource/ouds-android/issues/1031))
- **a11y** remove button role for OudsLink ([#1030](https://github.com/Orange-OpenSource/ouds-android/issues/1030))
- **deps** update hilt to v2.58 ([#1034](https://github.com/Orange-OpenSource/ouds-android/issues/1034))
- **deps** update dependency androidx.compose:compose-bom to v2026 ([#1038](https://github.com/Orange-OpenSource/ouds-android/issues/1038))
- **deps** update dependency com.google.firebase:firebase-bom to v34.8.0 ([#1039](https://github.com/Orange-OpenSource/ouds-android/issues/1039))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.2.0 ([#1037](https://github.com/Orange-OpenSource/ouds-android/issues/1037))
- **deps** update dependency com.google.firebase:firebase-bom to v34 ([#1035](https://github.com/Orange-OpenSource/ouds-android/issues/1035))
- **deps** update grpc-java monorepo to v1.78.0 ([#1015](https://github.com/Orange-OpenSource/ouds-android/issues/1015))
- **deps** update kotlin monorepo to v2.3.0 ([#1003](https://github.com/Orange-OpenSource/ouds-android/issues/1003))
- **deps** update dependency androidx.compose:compose-bom to v2025.12.01 ([#1011](https://github.com/Orange-OpenSource/ouds-android/issues/1011))
- **deps** update dependency androidx.activity:activity-compose to v1.12.2 ([#1010](https://github.com/Orange-OpenSource/ouds-android/issues/1010))
- **text-input** text input takes up the entire width even if it has width constraint ([#1001](https://github.com/Orange-OpenSource/ouds-android/issues/1001))

## [1.0.0](https://github.com/Orange-OpenSource/ouds-android/compare/0.4.0...1.0.0) (2025-12-18)

### Features

- **button** remove background for minimal buttons in loading state ([#995](https://github.com/Orange-OpenSource/ouds-android/issues/995))
- **checkbox-item** **radio-button-item** **switch-item** **text-input** add a constrained max width parameter to these components
  ([#985](https://github.com/Orange-OpenSource/ouds-android/issues/985))
- create component - top app bar ([#954](https://github.com/Orange-OpenSource/ouds-android/issues/954))
- update OUDS icons to 1.4 and change the structure to access to icons drawable resources ([#974](https://github.com/Orange-OpenSource/ouds-android/issues/974))
- **checkbox-item** **radio-button-item** **switch-item** Update edge-to-edge padding management on control items
  ([#939](https://github.com/Orange-OpenSource/ouds-android/issues/939))
- **checkbox-item** **radio-button-item** **switch-item** update to switch 1.5, checkbox v2.4 and radio button 1.4
  ([#922](https://github.com/Orange-OpenSource/ouds-android/issues/922))
- **checkbox-item** **radio-button-item** **switch-item** update design of OudsCheckboxItem to 2.3, OudsRadioButtonItem to 1.3 and OudsSwitchItem to 1.4
  ([#896](https://github.com/Orange-OpenSource/ouds-android/issues/896))
- create component - navigation bar ([#631](https://github.com/Orange-OpenSource/ouds-android/issues/631))

### Bug Fixes

- **deps** update dependency org.mockito:mockito-android to v5.21.0 ([#988](https://github.com/Orange-OpenSource/ouds-android/issues/988))
- **deps** update gradle to v8.13.2 ([#989](https://github.com/Orange-OpenSource/ouds-android/issues/989))
- **tag** scale functional icons and loader for a11y reasons ([#960](https://github.com/Orange-OpenSource/ouds-android/issues/960))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.41.0 ([#972](https://github.com/Orange-OpenSource/ouds-android/issues/972))
- **deps** update dependency androidx.compose:compose-bom to v2025.12.00 ([#971](https://github.com/Orange-OpenSource/ouds-android/issues/971))
- **deps** update dependency androidx.activity:activity-compose to v1.12.1 ([#970](https://github.com/Orange-OpenSource/ouds-android/issues/970))
- apply missing tokens to control item component
- **deps** update dependency dev.chrisbanes.haze:haze to v1.7.1 ([#956](https://github.com/Orange-OpenSource/ouds-android/issues/956))
- demo app crashes when scrolling through color tokens with orange theme ([#953](https://github.com/Orange-OpenSource/ouds-android/issues/953))
- **deps** update dependency dev.chrisbanes.haze:haze to v1.7.0 ([#949](https://github.com/Orange-OpenSource/ouds-android/issues/949))
- **deps** update dependency androidx.compose:compose-bom to v2025.11.01 ([#941](https://github.com/Orange-OpenSource/ouds-android/issues/941))
- **deps** update dependency androidx.activity:activity-compose to v1.12.0 ([#942](https://github.com/Orange-OpenSource/ouds-android/issues/942))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.2.0 ([#943](https://github.com/Orange-OpenSource/ouds-android/issues/943))
- **deps** update grpc-java monorepo to v1.77.0 ([#936](https://github.com/Orange-OpenSource/ouds-android/issues/936))
- **deps** update zxing to v3.5.4 ([#927](https://github.com/Orange-OpenSource/ouds-android/issues/927))
- **deps** update gradle to v8.13.1 ([#919](https://github.com/Orange-OpenSource/ouds-android/issues/919))
- **a11y** **text-input** error description is heard twice with Talkback ([#913](https://github.com/Orange-OpenSource/ouds-android/issues/913))
- **deps** update dependency androidx.compose:compose-bom to v2025.11.00 ([#906](https://github.com/Orange-OpenSource/ouds-android/issues/906))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.6 ([#905](https://github.com/Orange-OpenSource/ouds-android/issues/905))

## [0.4.0](https://github.com/Orange-OpenSource/ouds-android/compare/0.3.0...0.4.0) (2025-11-06)

### Features

- **badge** update to version 1.2.0 ([#867](https://github.com/Orange-OpenSource/ouds-android/issues/867))
- **typography** manage the new medium font weight ([#862](https://github.com/Orange-OpenSource/ouds-android/issues/862))
- create component - text input ([#729](https://github.com/Orange-OpenSource/ouds-android/issues/729))
- **tag** update to version 1.4.0 ([#789](https://github.com/Orange-OpenSource/ouds-android/issues/789))
- rename component objects to avoid confusion with composables ([#818](https://github.com/Orange-OpenSource/ouds-android/issues/818))
- update README file to add a QR code to download Design Toolbox app ([#824](https://github.com/Orange-OpenSource/ouds-android/issues/824))
- **checkbox-item** **radio-button-item** **switch-item** set divider to false by default ([#792](https://github.com/Orange-OpenSource/ouds-android/issues/792))
- add an OudsInputChip alias to OudsInputTag ([#767](https://github.com/Orange-OpenSource/ouds-android/issues/767))
- **button** change api signature by renaming hierarchy parameter into appearance ([#772](https://github.com/Orange-OpenSource/ouds-android/issues/772))
- **tag** update to version 1.2.0 ([#754](https://github.com/Orange-OpenSource/ouds-android/issues/754))
- create component - input tag ([#701](https://github.com/Orange-OpenSource/ouds-android/issues/701))
- refactor theme settings ([#734](https://github.com/Orange-OpenSource/ouds-android/issues/734))

### Bug Fixes

- standalone checkbox and radio button should have rounded corners with sosh and wireframe themes
  ([#875](https://github.com/Orange-OpenSource/ouds-android/issues/875))
- **deps** update dependency androidx.compose:compose-bom to v2025.10.01 ([#878](https://github.com/Orange-OpenSource/ouds-android/issues/878))
- **deps** update firebaseappdistribution to v5.2.0 ([#886](https://github.com/Orange-OpenSource/ouds-android/issues/886))
- **deps** update kotlin monorepo to v2.2.21 ([#879](https://github.com/Orange-OpenSource/ouds-android/issues/879))
- rename components multi theme icons ([#870](https://github.com/Orange-OpenSource/ouds-android/issues/870))
- border token of 0 should not show any border ([#861](https://github.com/Orange-OpenSource/ouds-android/issues/861))
- **deps** update dokka to v2.1.0 ([#858](https://github.com/Orange-OpenSource/ouds-android/issues/858))
- **link** flip back and next chevron to support RTL ([#848](https://github.com/Orange-OpenSource/ouds-android/issues/848))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.40.0 ([#857](https://github.com/Orange-OpenSource/ouds-android/issues/857))
- crash with an OudsComponentIcon without any extra parameters ([#856](https://github.com/Orange-OpenSource/ouds-android/issues/856))
- **deps** update dependency androidx.compose:compose-bom to v2025.10.00 ([#835](https://github.com/Orange-OpenSource/ouds-android/issues/835))
- **deps** update grpc-java monorepo to v1.76.0 ([#833](https://github.com/Orange-OpenSource/ouds-android/issues/833))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6.1.0 ([#822](https://github.com/Orange-OpenSource/ouds-android/issues/822))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v2.6.3 ([#819](https://github.com/Orange-OpenSource/ouds-android/issues/819))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v2.6.2 ([#809](https://github.com/Orange-OpenSource/ouds-android/issues/809))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.1.1 ([#808](https://github.com/Orange-OpenSource/ouds-android/issues/808))
- **deps** update dependency androidx.compose:compose-bom to v2025.09.01 ([#794](https://github.com/Orange-OpenSource/ouds-android/issues/794))
- **deps** update hilt to v2.57.2 ([#796](https://github.com/Orange-OpenSource/ouds-android/issues/796))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.5 ([#795](https://github.com/Orange-OpenSource/ouds-android/issues/795))
- adjust talkback frames so that they fit to the entire component ([#778](https://github.com/Orange-OpenSource/ouds-android/issues/778))
- **deps** update dependency org.mockito:mockito-android to v5.20.0 ([#784](https://github.com/Orange-OpenSource/ouds-android/issues/784))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.1.0 ([#783](https://github.com/Orange-OpenSource/ouds-android/issues/783))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.39.1 ([#766](https://github.com/Orange-OpenSource/ouds-android/issues/766))
- **checkbox** **radio-button** [a11y] error status and description not returned by talkback
  ([#760](https://github.com/Orange-OpenSource/ouds-android/issues/760))
- **checkbox** **radio-button** **switch** [bug][a11y] error status not returned by TalkBack
  ([#727](https://github.com/Orange-OpenSource/ouds-android/issues/727))
- **deps** update dependency androidx.hilt:hilt-navigation-compose to v1.3.0 ([#748](https://github.com/Orange-OpenSource/ouds-android/issues/748))
- **deps** update kotlin to v2.2.20 ([#744](https://github.com/Orange-OpenSource/ouds-android/issues/744))
- **deps** update dependency androidx.activity:activity-compose to v1.11.0 ([#746](https://github.com/Orange-OpenSource/ouds-android/issues/746))
- **deps** update dependency androidx.compose:compose-bom to v2025.09.00 ([#747](https://github.com/Orange-OpenSource/ouds-android/issues/747))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.4 ([#745](https://github.com/Orange-OpenSource/ouds-android/issues/745))
- **tag** tag bullet icon should not be overridable in a theme ([#731](https://github.com/Orange-OpenSource/ouds-android/issues/731))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.39.0 ([#732](https://github.com/Orange-OpenSource/ouds-android/issues/732))
- **deps** update dependency com.google.android.material:material to v1.13.0 ([#725](https://github.com/Orange-OpenSource/ouds-android/issues/725))
- **badge** icon doesn&#x27;t resize when system font size is increased ([#720](https://github.com/Orange-OpenSource/ouds-android/issues/720))
- **tag** unlabelled image vocalized by talkback ([#719](https://github.com/Orange-OpenSource/ouds-android/issues/719))
- **deps** update gradle to v8.13.0 ([#721](https://github.com/Orange-OpenSource/ouds-android/issues/721))

## [0.3.0](https://github.com/Orange-OpenSource/ouds-android/compare/0.2.0...0.3.0) (2025-09-03)

### Features

- **button** change apis by replacing the style parameter by a loading parameter ([#696](https://github.com/Orange-OpenSource/ouds-android/issues/696))
- upgrade button component to v3.0 with tokens 1.5.0 ([#685](https://github.com/Orange-OpenSource/ouds-android/issues/685))
- create component - tag ([#654](https://github.com/Orange-OpenSource/ouds-android/issues/654))
- each theme can provide their own components drawable resources ([#641](https://github.com/Orange-OpenSource/ouds-android/issues/641))
- use color mode for colored background behavior ([#377](https://github.com/Orange-OpenSource/ouds-android/issues/377))
- create component - chips ([#585](https://github.com/Orange-OpenSource/ouds-android/issues/585))
- create component - badge ([#601](https://github.com/Orange-OpenSource/ouds-android/issues/601))
- add Sosh theme ([#616](https://github.com/Orange-OpenSource/ouds-android/issues/616))

### Bug Fixes

- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.38.0 ([#712](https://github.com/Orange-OpenSource/ouds-android/issues/712))
- **deps** update grpc-java monorepo to v1.75.0 ([#711](https://github.com/Orange-OpenSource/ouds-android/issues/711))
- **deps** update hilt to v2.57.1 ([#709](https://github.com/Orange-OpenSource/ouds-android/issues/709))
- **deps** update gradle to v8.12.2 ([#708](https://github.com/Orange-OpenSource/ouds-android/issues/708))
- **deps** update dependency androidx.core:core-ktx to v1.17.0 ([#705](https://github.com/Orange-OpenSource/ouds-android/issues/705))
- **deps** update dependency org.mockito:mockito-android to v5.19.0 ([#707](https://github.com/Orange-OpenSource/ouds-android/issues/707))
- **deps** update kotlin to v2.2.10 ([#706](https://github.com/Orange-OpenSource/ouds-android/issues/706))
- **deps** update dependency androidx.compose:compose-bom to v2025.08.01 ([#704](https://github.com/Orange-OpenSource/ouds-android/issues/704))
- **tag** update muted tag display with colored bullets and icons ([#694](https://github.com/Orange-OpenSource/ouds-android/issues/694))
- **tag** manage the bullet as an icon ([#695](https://github.com/Orange-OpenSource/ouds-android/issues/695))
- **deps** update dependency androidx.browser:browser to v1.9.0 ([#682](https://github.com/Orange-OpenSource/ouds-android/issues/682))
- **deps** update gradle to v8.12.0 ([#683](https://github.com/Orange-OpenSource/ouds-android/issues/683))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.3 ([#681](https://github.com/Orange-OpenSource/ouds-android/issues/681))
- **deps** update gitchangelog ([#677](https://github.com/Orange-OpenSource/ouds-android/issues/677))
- **deps** update grpc-java monorepo to v1.74.0 ([#676](https://github.com/Orange-OpenSource/ouds-android/issues/676))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v6 ([#648](https://github.com/Orange-OpenSource/ouds-android/issues/648))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.2 ([#649](https://github.com/Orange-OpenSource/ouds-android/issues/649))
- **deps** update dependency androidx.compose:compose-bom to v2025.07.00 ([#651](https://github.com/Orange-OpenSource/ouds-android/issues/651))
- **deps** update hilt to v2.57 ([#652](https://github.com/Orange-OpenSource/ouds-android/issues/652))
- **deps** update gradle to v8.11.1 ([#632](https://github.com/Orange-OpenSource/ouds-android/issues/632))
- switch focus border should have corner radius ([#627](https://github.com/Orange-OpenSource/ouds-android/issues/627))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.1 ([#619](https://github.com/Orange-OpenSource/ouds-android/issues/619))
- OudsButton and OudsLink are not described as buttons by TalkBack ([#612](https://github.com/Orange-OpenSource/ouds-android/issues/612))
- **deps** update kotlin to v2.2.0 ([#592](https://github.com/Orange-OpenSource/ouds-android/issues/592))
- **deps** update dependency com.google.firebase:firebase-bom to v33.16.0 ([#602](https://github.com/Orange-OpenSource/ouds-android/issues/602))
- divider implement ordered display of color options ([#598](https://github.com/Orange-OpenSource/ouds-android/issues/598))
- **deps** update gradle to v8.11.0 ([#596](https://github.com/Orange-OpenSource/ouds-android/issues/596))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.37.1 ([#590](https://github.com/Orange-OpenSource/ouds-android/issues/590))
- OudsLink content horizontal alignment ([#584](https://github.com/Orange-OpenSource/ouds-android/issues/584))
- **deps** update dependency androidx.compose:compose-bom to v2025.06.01 ([#587](https://github.com/Orange-OpenSource/ouds-android/issues/587))
- update components initial settings to be in accordance with Figma ([#537](https://github.com/Orange-OpenSource/ouds-android/issues/537))
- **deps** update dependency com.google.firebase:firebase-bom to v33.15.0 ([#557](https://github.com/Orange-OpenSource/ouds-android/issues/557))
- **deps** update dependency androidx.appcompat:appcompat to v1.7.1 ([#550](https://github.com/Orange-OpenSource/ouds-android/issues/550))
- **deps** update dependency androidx.compose:compose-bom to v2025.06.00 ([#551](https://github.com/Orange-OpenSource/ouds-android/issues/551))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.37.0 ([#552](https://github.com/Orange-OpenSource/ouds-android/issues/552))
- **deps** update gradle to v8.10.1 ([#546](https://github.com/Orange-OpenSource/ouds-android/issues/546))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.36.0 ([#547](https://github.com/Orange-OpenSource/ouds-android/issues/547))
- **deps** update grpc-java monorepo to v1.73.0 ([#544](https://github.com/Orange-OpenSource/ouds-android/issues/544))

## [0.2.0](https://github.com/Orange-OpenSource/ouds-android/compare/0.1.0...0.2.0) (2025-05-27)

### Features

- handle tap feedback on components ([#477](https://github.com/Orange-OpenSource/ouds-android/issues/477))
- handle high contrast mode in checkbox and radio button components ([#523](https://github.com/Orange-OpenSource/ouds-android/issues/523))
- **design toolbox** Update components illustrations ([#520](https://github.com/Orange-OpenSource/ouds-android/issues/520))
- **design toolbox** add Arabic translations and language change option ([#485](https://github.com/Orange-OpenSource/ouds-android/issues/485))
- create component switch item ([#482](https://github.com/Orange-OpenSource/ouds-android/issues/482))
- rename APIs parameters for homogenization purpose ([#479](https://github.com/Orange-OpenSource/ouds-android/issues/479))
- create divider component ([#449](https://github.com/Orange-OpenSource/ouds-android/issues/449))
- create component switch ([#445](https://github.com/Orange-OpenSource/ouds-android/issues/445))
- create radio button item component ([#409](https://github.com/Orange-OpenSource/ouds-android/issues/409))
- create radio button component ([#385](https://github.com/Orange-OpenSource/ouds-android/issues/385))
- **design toolbox** display two checkboxes instead of one in each demo ([#436](https://github.com/Orange-OpenSource/ouds-android/issues/436))
- **design toolbox** set maximum bottom sheet height to half screen ([#381](https://github.com/Orange-OpenSource/ouds-android/issues/381))
- create checkbox item component ([#367](https://github.com/Orange-OpenSource/ouds-android/issues/367))
- **checkbox** use new selector assets and remove usage of obsolete tokens ([#380](https://github.com/Orange-OpenSource/ouds-android/issues/380))
- **design toolbox** add the token file version in the about page and the corresponding documentation
  ([#350](https://github.com/Orange-OpenSource/ouds-android/issues/350))
- **design toolbox** display code implementation for each component ([#343](https://github.com/Orange-OpenSource/ouds-android/issues/343))
- create checkbox component ([#337](https://github.com/Orange-OpenSource/ouds-android/issues/337))
- **design toolbox** use Material color tokens generated by Tokenator ([#354](https://github.com/Orange-OpenSource/ouds-android/issues/354))
- **design toolbox** add text value customization for link and button ([#342](https://github.com/Orange-OpenSource/ouds-android/issues/342))
- **design toolbox** add the app version number in the about page ([#305](https://github.com/Orange-OpenSource/ouds-android/issues/305))

### Bug Fixes

- **deps** update dependency com.google.firebase:firebase-bom to v33.14.0 ([#529](https://github.com/Orange-OpenSource/ouds-android/issues/529))
- **deps** update dependency androidx.compose:compose-bom to v2025.05.01 ([#530](https://github.com/Orange-OpenSource/ouds-android/issues/530))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.1.7 ([#531](https://github.com/Orange-OpenSource/ouds-android/issues/531))
- **deps** update dependency org.mockito:mockito-android to v5.18.0 ([#532](https://github.com/Orange-OpenSource/ouds-android/issues/532))
- **deps** update dependency org.json:json to v20250517 ([#526](https://github.com/Orange-OpenSource/ouds-android/issues/526))
- **design toolbox** correct color tokens values in Arabic and adapt wording to change language in about screen
  ([#519](https://github.com/Orange-OpenSource/ouds-android/issues/519))
- divider in a control item increases the height of the component ([#502](https://github.com/Orange-OpenSource/ouds-android/issues/502))
- **deps** update gradle to v8.10.0 ([#508](https://github.com/Orange-OpenSource/ouds-android/issues/508))
- visual aspect of focused or hovered components does not change when pressed ([#506](https://github.com/Orange-OpenSource/ouds-android/issues/506))
- **deps** update kotlin to v2.1.21 ([#516](https://github.com/Orange-OpenSource/ouds-android/issues/516))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.35.0 ([#515](https://github.com/Orange-OpenSource/ouds-android/issues/515))
- **deps** update dependency androidx.compose:compose-bom to v2025.05.00 ([#511](https://github.com/Orange-OpenSource/ouds-android/issues/511))
- **deps** update dependency androidx.navigation:navigation-compose to v2.9.0 ([#512](https://github.com/Orange-OpenSource/ouds-android/issues/512))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.1.6 ([#510](https://github.com/Orange-OpenSource/ouds-android/issues/510))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.34.0 ([#503](https://github.com/Orange-OpenSource/ouds-android/issues/503))
- **deps** update dependency androidx.compose:compose-bom to v2025.04.01 ([#489](https://github.com/Orange-OpenSource/ouds-android/issues/489))
- **deps** update dependency com.google.firebase:firebase-bom to v33.13.0 ([#493](https://github.com/Orange-OpenSource/ouds-android/issues/493))
- **deps** update gradle to v8.9.2 ([#486](https://github.com/Orange-OpenSource/ouds-android/issues/486))
- **deps** update hilt to v2.56.2 ([#483](https://github.com/Orange-OpenSource/ouds-android/issues/483))
- **deps** update grpc-java monorepo to v1.72.0 ([#480](https://github.com/Orange-OpenSource/ouds-android/issues/480))
- **radio button** handle high contrast mode accessibility setting ([#474](https://github.com/Orange-OpenSource/ouds-android/issues/474))
- **deps** update dependency androidx.compose:compose-bom to v2025.04.00 ([#475](https://github.com/Orange-OpenSource/ouds-android/issues/475))
- **deps** update dependency androidx.core:core-ktx to v1.16.0 ([#476](https://github.com/Orange-OpenSource/ouds-android/issues/476))
- **design toolbox** content obscured by display cutout in landscape ([#462](https://github.com/Orange-OpenSource/ouds-android/issues/462))
- **deps** update dependency org.mockito:mockito-android to v5.17.0 ([#460](https://github.com/Orange-OpenSource/ouds-android/issues/460))
- **deps** update dependency com.google.firebase:firebase-bom to v33.12.0 ([#446](https://github.com/Orange-OpenSource/ouds-android/issues/446))
- **deps** update dependency androidx.compose:compose-bom to v2025.03.01 ([#438](https://github.com/Orange-OpenSource/ouds-android/issues/438))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.1.4 ([#439](https://github.com/Orange-OpenSource/ouds-android/issues/439))
- **deps** update hilt to v2.56.1 ([#435](https://github.com/Orange-OpenSource/ouds-android/issues/435))
- **deps** update gradle to v8.9.1 ([#427](https://github.com/Orange-OpenSource/ouds-android/issues/427))
- **design toolbox** use `grids.margin` token for horizontal screen margins ([#395](https://github.com/Orange-OpenSource/ouds-android/issues/395))
- **checkbox** handle high contrast mode to reach a11y AAA requirements ([#391](https://github.com/Orange-OpenSource/ouds-android/issues/391))
- **deps** update dependency com.google.firebase:firebase-bom to v33.11.0 ([#407](https://github.com/Orange-OpenSource/ouds-android/issues/407))
- **deps** update kotlin to v2.1.20 ([#405](https://github.com/Orange-OpenSource/ouds-android/issues/405))
- **deps** update hilt to v2.56 ([#404](https://github.com/Orange-OpenSource/ouds-android/issues/404))
- **deps** update gitchangelog ([#398](https://github.com/Orange-OpenSource/ouds-android/issues/398))
- **deps** update dependency org.mockito:mockito-android to v5.16.1 ([#397](https://github.com/Orange-OpenSource/ouds-android/issues/397))
- **deps** update dependency androidx.compose:compose-bom to v2025.03.00 ([#394](https://github.com/Orange-OpenSource/ouds-android/issues/394))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.9 ([#393](https://github.com/Orange-OpenSource/ouds-android/issues/393))
- instrumented tests do not work on recent Android versions ([#387](https://github.com/Orange-OpenSource/ouds-android/issues/387))
- customization bottom sheet bugs ([#349](https://github.com/Orange-OpenSource/ouds-android/issues/349))
- **deps** update gradle to v8.9.0 ([#373](https://github.com/Orange-OpenSource/ouds-android/issues/373))
- **deps** update grpc-java monorepo to v1.71.0 ([#374](https://github.com/Orange-OpenSource/ouds-android/issues/374))
- **deps** update dependency org.mockito:mockito-android to v5.16.0 ([#369](https://github.com/Orange-OpenSource/ouds-android/issues/369))
- **deps** update dependency com.google.firebase:firebase-bom to v33.10.0 ([#366](https://github.com/Orange-OpenSource/ouds-android/issues/366))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.8 ([#365](https://github.com/Orange-OpenSource/ouds-android/issues/365))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.1.3 ([#364](https://github.com/Orange-OpenSource/ouds-android/issues/364))
- **deps** update dependency androidx.activity:activity-compose to v1.10.1 ([#363](https://github.com/Orange-OpenSource/ouds-android/issues/363))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.33.1 ([#360](https://github.com/Orange-OpenSource/ouds-android/issues/360))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.33.0 ([#358](https://github.com/Orange-OpenSource/ouds-android/issues/358))
- **deps** update gradle to v8.8.1 ([#348](https://github.com/Orange-OpenSource/ouds-android/issues/348))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.7 ([#345](https://github.com/Orange-OpenSource/ouds-android/issues/345))
- **deps** update dependency androidx.compose:compose-bom to v2025.02.00 ([#346](https://github.com/Orange-OpenSource/ouds-android/issues/346))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3.0.5 ([#339](https://github.com/Orange-OpenSource/ouds-android/issues/339))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.32.1 ([#338](https://github.com/Orange-OpenSource/ouds-android/issues/338))
- **deps** update dependency com.google.firebase:firebase-bom to v33.9.0 ([#334](https://github.com/Orange-OpenSource/ouds-android/issues/334))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.32.0 ([#324](https://github.com/Orange-OpenSource/ouds-android/issues/324))

## [0.1.0](https://github.com/Orange-OpenSource/ouds-android/tree/0.1.0) (2025-02-03)

### Features

- add a native components screen to test Material colors coming from Figma ([#201](https://github.com/Orange-OpenSource/ouds-android/issues/201))
- create link component ([#222](https://github.com/Orange-OpenSource/ouds-android/issues/222))
- finalize button v1 ([#246](https://github.com/Orange-OpenSource/ouds-android/issues/246))
- propose a different way to use tokens in code ([#256](https://github.com/Orange-OpenSource/ouds-android/issues/256))
- force light or dark mode in OudsColoredBox ([#260](https://github.com/Orange-OpenSource/ouds-android/issues/260))
- update demo app colors in light mode and size tokens presentation ([#247](https://github.com/Orange-OpenSource/ouds-android/issues/247))
- create colored box component ([#242](https://github.com/Orange-OpenSource/ouds-android/issues/242))
- create button component ([#213](https://github.com/Orange-OpenSource/ouds-android/issues/213))
- rename demo app ([#237](https://github.com/Orange-OpenSource/ouds-android/issues/237))
- add code example for tokens use ([#208](https://github.com/Orange-OpenSource/ouds-android/issues/208))
- implement sticky section titles in tokens screens ([#207](https://github.com/Orange-OpenSource/ouds-android/issues/207))
- add headers for tokens in space screen ([#192](https://github.com/Orange-OpenSource/ouds-android/issues/192))
- update the app icon with the new launch icon ([#175](https://github.com/Orange-OpenSource/ouds-android/issues/175))
- add color tokens in the demo app ([#158](https://github.com/Orange-OpenSource/ouds-android/issues/158))
- add color tokens ([#152](https://github.com/Orange-OpenSource/ouds-android/issues/152))
- add grid tokens in the demo app ([#149](https://github.com/Orange-OpenSource/ouds-android/issues/149))
- add dimension tokens in the demo app ([#147](https://github.com/Orange-OpenSource/ouds-android/issues/147))
- **opacity** update opacity token illustration in demo app ([#140](https://github.com/Orange-OpenSource/ouds-android/issues/140))
- add typography tokens in the demo app ([#131](https://github.com/Orange-OpenSource/ouds-android/issues/131))
- add border tokens in the demo app ([#129](https://github.com/Orange-OpenSource/ouds-android/issues/129))
- add opacity and elevation tokens in the demo app ([#123](https://github.com/Orange-OpenSource/ouds-android/issues/123))
- add dimension tokens ([#68](https://github.com/Orange-OpenSource/ouds-android/issues/68))
- update semantic tokens architecture ([#104](https://github.com/Orange-OpenSource/ouds-android/issues/104))
- update font tokens to match with Tokenator generated files ([#107](https://github.com/Orange-OpenSource/ouds-android/issues/107))
- add font tokens and theme typography ([#97](https://github.com/Orange-OpenSource/ouds-android/issues/97))
- **border** change semantic tokens for border width ([#69](https://github.com/Orange-OpenSource/ouds-android/issues/69))
- add grid tokens ([#65](https://github.com/Orange-OpenSource/ouds-android/issues/65))
- **opacity** rename opacity-emphasis to opacity-strong ([#63](https://github.com/Orange-OpenSource/ouds-android/issues/63))
- add elevation tokens ([#62](https://github.com/Orange-OpenSource/ouds-android/issues/62))
- **opacity** update `opacity800` from `0.88f` to `0.80f` ([#60](https://github.com/Orange-OpenSource/ouds-android/issues/60))
- add border tokens ([#54](https://github.com/Orange-OpenSource/ouds-android/issues/54))
- add opacity tokens ([#53](https://github.com/Orange-OpenSource/ouds-android/issues/53))
- implement tokens architecture ([#52](https://github.com/Orange-OpenSource/ouds-android/issues/52))
- create the basic architecture of the library ([#32](https://github.com/Orange-OpenSource/ouds-android/issues/32))
- create the basic architecture of the demo application ([#31](https://github.com/Orange-OpenSource/ouds-android/issues/31))

### Bug Fixes

- **deps** update dependency androidx.compose:compose-bom to v2025.01.01 ([#316](https://github.com/Orange-OpenSource/ouds-android/issues/316))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.6 ([#317](https://github.com/Orange-OpenSource/ouds-android/issues/317))
- use standard types instead of MutableState in constructor parameters of custom states ([#309](https://github.com/Orange-OpenSource/ouds-android/issues/309))
- some Paparazzi snapshots are different from the previews ([#282](https://github.com/Orange-OpenSource/ouds-android/issues/282))
- **deps** update gitchangelog ([#311](https://github.com/Orange-OpenSource/ouds-android/issues/311))
- **deps** update kotlin to v2.1.10 ([#312](https://github.com/Orange-OpenSource/ouds-android/issues/312))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.31.0 ([#297](https://github.com/Orange-OpenSource/ouds-android/issues/297))
- **deps** update grpc-java monorepo to v1.70.0 ([#289](https://github.com/Orange-OpenSource/ouds-android/issues/289))
- **deps** update dependency androidx.activity:activity-compose to v1.10.0 ([#266](https://github.com/Orange-OpenSource/ouds-android/issues/266))
- use PNG instead of SVG when path is long ([#273](https://github.com/Orange-OpenSource/ouds-android/issues/273))
- **deps** update gitchangelog ([#275](https://github.com/Orange-OpenSource/ouds-android/issues/275))
- **deps** update dependency com.google.firebase:firebase-bom to v33.8.0 ([#270](https://github.com/Orange-OpenSource/ouds-android/issues/270))
- **deps** update grpc-java monorepo to v1.69.1 ([#269](https://github.com/Orange-OpenSource/ouds-android/issues/269))
- **deps** update dependency androidx.compose:compose-bom to v2025 ([#267](https://github.com/Orange-OpenSource/ouds-android/issues/267))
- **deps** update dependency androidx.datastore:datastore-preferences to v1.1.2 ([#265](https://github.com/Orange-OpenSource/ouds-android/issues/265))
- **deps** update gradle to v8.8.0 ([#257](https://github.com/Orange-OpenSource/ouds-android/issues/257))
- **deps** update hilt to v2.55 ([#258](https://github.com/Orange-OpenSource/ouds-android/issues/258))
- **deps** update dependency org.json:json to v20250107 ([#255](https://github.com/Orange-OpenSource/ouds-android/issues/255))
- **deps** update dependency org.mockito:mockito-android to v5.15.2 ([#250](https://github.com/Orange-OpenSource/ouds-android/issues/250))
- **deps** update dependency org.json:json to v20241224 ([#249](https://github.com/Orange-OpenSource/ouds-android/issues/249))
- **deps** update hilt to v2.54 ([#245](https://github.com/Orange-OpenSource/ouds-android/issues/245))
- **deps** update dependency androidx.compose:compose-bom to v2024.12.01 ([#231](https://github.com/Orange-OpenSource/ouds-android/issues/231))
- **deps** update grpc-java monorepo to v1.69.0 ([#227](https://github.com/Orange-OpenSource/ouds-android/issues/227))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.30.1 ([#232](https://github.com/Orange-OpenSource/ouds-android/issues/232))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.5 ([#230](https://github.com/Orange-OpenSource/ouds-android/issues/230))
- **deps** update dependency com.google.firebase:firebase-bom to v33.7.0 ([#223](https://github.com/Orange-OpenSource/ouds-android/issues/223))
- **deps** update grpc-java monorepo to v1.68.2 ([#212](https://github.com/Orange-OpenSource/ouds-android/issues/212))
- draw a border around color token illustration when accessibility is poor ([#193](https://github.com/Orange-OpenSource/ouds-android/issues/193))
- **deps** update dependency com.google.firebase:firebase-bom to v33.6.0 ([#197](https://github.com/Orange-OpenSource/ouds-android/issues/197))
- **deps** update dependency androidx.compose:compose-bom to v2024.11.00 ([#195](https://github.com/Orange-OpenSource/ouds-android/issues/195))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.4 ([#194](https://github.com/Orange-OpenSource/ouds-android/issues/194))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.30.0 ([#189](https://github.com/Orange-OpenSource/ouds-android/issues/189))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v3 ([#186](https://github.com/Orange-OpenSource/ouds-android/issues/186))
- **deps** update dependency androidx.compose:compose-bom to v2024.10.01 ([#176](https://github.com/Orange-OpenSource/ouds-android/issues/176))
- **deps** update dependency androidx.core:core-ktx to v1.15.0 ([#169](https://github.com/Orange-OpenSource/ouds-android/issues/169))
- **deps** update grpc-java monorepo to v1.68.1 ([#165](https://github.com/Orange-OpenSource/ouds-android/issues/165))
- **deps** update dependency com.google.firebase:firebase-bom to v33.5.1 ([#153](https://github.com/Orange-OpenSource/ouds-android/issues/153))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.29.0 ([#151](https://github.com/Orange-OpenSource/ouds-android/issues/151))
- **deps** update dependency com.google.firebase:firebase-bom to v33.5.0 ([#148](https://github.com/Orange-OpenSource/ouds-android/issues/148))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-gradle-plugin to v2.5.2 ([#144](https://github.com/Orange-OpenSource/ouds-android/issues/144))
- **deps** update dependency se.bjurr.gitchangelog:git-changelog-lib to v2.4.1 ([#138](https://github.com/Orange-OpenSource/ouds-android/issues/138))
- **deps** update dependency androidx.compose:compose-bom to v2024.10.00 ([#136](https://github.com/Orange-OpenSource/ouds-android/issues/136))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.3 ([#135](https://github.com/Orange-OpenSource/ouds-android/issues/135))
- **deps** update dependency androidx.activity:activity-compose to v1.9.3 ([#134](https://github.com/Orange-OpenSource/ouds-android/issues/134))
- **deps** update dependency org.mockito:mockito-android to v5.14.2 ([#128](https://github.com/Orange-OpenSource/ouds-android/issues/128))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.28.0 ([#102](https://github.com/Orange-OpenSource/ouds-android/issues/102))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.2 ([#101](https://github.com/Orange-OpenSource/ouds-android/issues/101))
- **deps** update dependency androidx.compose:compose-bom to v2024.09.03 ([#100](https://github.com/Orange-OpenSource/ouds-android/issues/100))
- **deps** update dependency com.google.firebase:firebase-bom to v33.4.0 ([#99](https://github.com/Orange-OpenSource/ouds-android/issues/99))
- **deps** update dependency org.mockito:mockito-android to v5.14.1 ([#94](https://github.com/Orange-OpenSource/ouds-android/issues/94))
- **deps** update grpc-java monorepo to v1.68.0 ([#93](https://github.com/Orange-OpenSource/ouds-android/issues/93))
- **deps** update dependency com.google.auth:google-auth-library-oauth2-http to v1.27.0 ([#86](https://github.com/Orange-OpenSource/ouds-android/issues/86))
- **deps** update dependency androidx.navigation:navigation-compose to v2.8.1 ([#85](https://github.com/Orange-OpenSource/ouds-android/issues/85))
- **deps** update dependency androidx.compose:compose-bom to v2024.09.02 ([#80](https://github.com/Orange-OpenSource/ouds-android/issues/80))
- **deps** update dependency com.google.firebase:firebase-bom to v33.3.0 ([#87](https://github.com/Orange-OpenSource/ouds-android/issues/87))
- **deps** update dependency org.mockito.kotlin:mockito-kotlin to v5.4.0 ([#88](https://github.com/Orange-OpenSource/ouds-android/issues/88))
- **deps** update dependency org.mockito:mockito-android to v5.13.0 ([#89](https://github.com/Orange-OpenSource/ouds-android/issues/89))
- **deps** update dependency androidx.activity:activity-compose to v1.9.2 ([#79](https://github.com/Orange-OpenSource/ouds-android/issues/79))
- **deps** update zxing to v3.5.3 ([#81](https://github.com/Orange-OpenSource/ouds-android/issues/81))
- apply naming rules ([#28](https://github.com/Orange-OpenSource/ouds-android/issues/28))
- change product name in README.md
- change product name in CONTRIBUTING.md
- typo in CONTRIBUTING.md
- update Renovate to target the main branch
- set up 2 assignees in the issues templates
- set up 2 assignees in the issues templates
- set up 2 assignees in the issues templates