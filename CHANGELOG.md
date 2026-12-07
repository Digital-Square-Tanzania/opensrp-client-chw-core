
# Changelog
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](http://keepachangelog.com/en/1.0.0/)
and this project adheres to [Semantic Versioning](http://semver.org/spec/v2.0.0.html).

## Unreleased

- Export KVP `2.0.9-KITUONI-UCSW-452-SNAPSHOT` from Core `2.2.8-KITUONI-UCSW-452-SNAPSHOT` for the PrEP Screening Save-to-Submit correction (UCSW-452).

- Export KVP `2.0.9-KITUONI-UCSW-407-BIOMEDICAL-SNAPSHOT` from Core `2.2.8-KITUONI-UCSW-407-BIOMEDICAL-SNAPSHOT` for Kituoni Biomedical completion (UCSW-407).


- Export KVP `2.0.8-KITUONI-UCSW-401-DIABETES-TIMESTAMPS-SNAPSHOT` from Core `2.2.7-KITUONI-UCSW-401-DIABETES-TIMESTAMPS-SNAPSHOT` for PrEP draft timestamp compatibility (UCSW-401).

- Export KVP `2.0.8-KITUONI-UCSW-401-PROFILE-SNAPSHOT` from Core `2.2.7-KITUONI-UCSW-401-PROFILE-SNAPSHOT` for the PrEP profile lifecycle repair (UCSW-401).

- Export KVP `2.0.8-KITUONI-UCSW-366-COMBINED-SNAPSHOT` from Core `2.2.7-KITUONI-UCSW-366-COMBINED-SNAPSHOT` for the Kituoni PrEP combined delivery (UCSW-366).

### Fixed

- Record a failed local MARP projection attempt only after checking the exact service-card event against persisted service data. Export KVP `2.0.5-KITUONI-UCSW-200-VISIT-23-SNAPSHOT` for this stack. Select Core `2.2.4-KITUONI-UCSW-200-VISIT-23-SNAPSHOT` (code 194) with the existing `-PVERSION_NAME` and `-PVERSION_CODE` build properties for the Kituoni candidate. The existing Mother Mentor alpha retains its landed release revision (UCSW-200).

## 2.2.2-KITUONI-UCSW-186-VISIT-14-SNAPSHOT — 2026-11-25

### Changed

- Export KVP `2.0.4-KITUONI-UCSW-186-VISIT-14-SNAPSHOT` for Kituoni MARP Behavioral completion. Set the Core version code to 192 (UCSW-186).

## 2.2.1-KITUONI-UCSW-47-VISIT-10-SNAPSHOT — 2026-11-25

### Changed

- Export KVP `2.0.3-KITUONI-UCSW-47-VISIT-10-SNAPSHOT` for the Kituoni Cervical Cancer Screening completion rule (UCSW-47). Set the Core version code to 191.

## 2.2.0-KITUONI-UCSW-48-VISIT-9-SNAPSHOT — 2026-11-24

### Changed

- Resolve the existing JarJar Gradle plugin from a checkout-local Maven repository scoped to its exact snapshot, with upstream Apache-2.0 and MIT notices (UCSW-48).
- Resolve the existing OpenSRP Plan Evaluator `0.0.19-SNAPSHOT` from a repository restricted to that exact coordinate, with the upstream Apache-2.0 attribution and license (UCSW-48).
- Export KVP `2.0.2-KITUONI-UCSW-48-VISIT-9-RECOVERY1-SNAPSHOT` for the Kituoni Biomedical completion repair and set the Core version code to 190 (UCSW-48).

## 2.2.0-MOTHER-MENTOR-ALPHA-53-UCSW-92-ENTRY-INTEGRATION-MOH-SNAPSHOT — 2026-11-22

### Changed

- Export Mother Mentor `0.1.53-UCSW-92-ENTRY-INTEGRATION-SNAPSHOT` for the visit-entry crash fix and the first-visit delivery count. Set the Core version code to 189 (UCSW-91 and UCSW-92).

## 2.2.0-MOTHER-MENTOR-ALPHA-51-UCSW-92-LOCAL-MOH-SNAPSHOT — 2026-11-22

### Changed

- Export Mother Mentor `0.1.51-UCSW-92-LOCAL-SNAPSHOT` for the first-visit delivery count after breastfeeding enrollment. Set the Core library version code to 187 (UCSW-92).

## 2.2.0-MOTHER-MENTOR-ALPHA-50-MOH-SNAPSHOT — 2026-11-22

### Changed

- Export Mother Mentor `0.1.50-SNAPSHOT` for the first-visit delivery count and set the Core library version code to 186 (UCSW-92).

## 2.2.0-MOTHER-MENTOR-ALPHA-49-MOH-SNAPSHOT — 2026-11-22

### Changed

- Export Mother Mentor `0.1.49-SNAPSHOT` through Core for the Mama Kadi follow-up questions about awaited HEI results. [CHW #1209](https://github.com/Digital-Square-Tanzania/opensrp-client-chw/issues/1209)

## 2.2.0-MOTHER-MENTOR-ALPHA-27-MOH-SNAPSHOT — 2026-11-11

### Changed

- Export Mother Mentor `0.1.27-SNAPSHOT` with the simplified Child EID profile.
- Set the Core library version code to 164.

## 2.2.0-MOTHER-MENTOR-ALPHA-26-MOH-SNAPSHOT — 2026-11-11

### Changed

- Export Mother Mentor `0.1.26-SNAPSHOT` for the updated visit forms and date displays.
- Set the Core library version code to 163.

## 2.2.0-MOTHER-MENTOR-ALPHA-25-MOH-SNAPSHOT — 2026-11-08

### Changed

- Export Mother Mentor `0.1.25-SNAPSHOT` for the Kaya enrollment cutoff
  and breastfeeding status after a completed delivery (CHW #1129 and #1137).
- Set the Core library version code to 162.

## 2.2.0-MOTHER-MENTOR-ALPHA-24-MOH-SNAPSHOT — 2026-11-08

### Changed

- Export Mother Mentor `0.1.24-SNAPSHOT` for Child EID return visits,
  reporting, and episode closure (CHW #1155 and #1156).
- Set the Core library version code to 161.

## 2.2.0-MOTHER-MENTOR-ALPHA-23-MOH-SNAPSHOT — 2026-11-06

### Changed

- Export Mother Mentor `0.1.23-SNAPSHOT` to restore the Child EID register
  cursor ID.
- Set the Core library version code to 160.

## 2.2.0-MOTHER-MENTOR-ALPHA-22-MOH-SNAPSHOT — 2026-11-06

### Changed

- Export Mother Mentor `0.1.22-SNAPSHOT` for the Mama IIT tracing register,
  return to facility, and linked card closure (CHW #1160, #1161 and #1162).
- Set the Core library version code to 159.

## 2.2.0-MOTHER-MENTOR-ALPHA-21-MOH-SNAPSHOT — 2026-11-06

### Changed

- Export Mother Mentor `0.1.21-SNAPSHOT` for bilingual Child EID status and
  first HEI referral (CHW #1146 and #1147).
- Set the Core library version code to 158.

## 2.2.0-MOTHER-MENTOR-ALPHA-20-MOH-SNAPSHOT — 2026-11-05

### Changed

- Export Mother Mentor `0.1.20-SNAPSHOT` for missed-test Child EID entry and register details (CHW #1145).
- Set the Core library version code to 157.

## 2.2.0-MOTHER-MENTOR-ALPHA-19-MOH-SNAPSHOT — 2026-11-05

### Changed

- Export Mother Mentor `0.1.19-SNAPSHOT` for the single routine visit schema,
  pregnancy and child assessments, and Mother card closure.
- Set the Core library version code to 156.

## 2.2.0-MOTHER-MENTOR-ALPHA-17-MOH-SNAPSHOT — 2026-11-05

### Changed

- Upgrade Mother Mentor to `0.1.17-SNAPSHOT` for the updated household
  visit purposes and localized history labels.
- Increment the Core library version code from 153 to 154.

## 2.2.0-MOTHER-MENTOR-ALPHA-16-MOH-SNAPSHOT — 2026-11-05

### Changed

- Upgrade Mother Mentor to `0.1.16-SNAPSHOT` so CHW can resolve the current
  workflows through Core's published dependency.
- Increment the Core library version code from 152 to 153.

## 2.2.0-MOTHER-MENTOR-ALPHA-15-MOH-SNAPSHOT — 2026-10-30

### Changed

- Upgrade Mother Mentor to `0.1.13-SNAPSHOT` for library-owned workflow
  resources and the Child EID returned-results question.
- Increment the Core library version code from 151 to 152.

## 2.2.0-MOTHER-MENTOR-ALPHA-13-MOH-SNAPSHOT — 2026-10-26

### Changed

- Upgrade Mother Mentor to `0.1.10-SNAPSHOT` for the merged daily-visit,
  optional-comment, HEI identifier and infant-age fixes.
- Increment the Core library version code from 149 to 150.

### Fixed

- Open Mother Mentor client and location information using persisted client
  relationships and prepopulated registration details. Preserve the client's
  identifier, caregiver status and update event metadata without duplicate form
  launches or session-interrupting missing-record errors (CHW issue #1093).

## 2.2.0-MOTHER-MENTOR-ALPHA-12-MOH-SNAPSHOT — 2026-10-25

### Changed

- Upgrade HPS to `2.0.7-SNAPSHOT` for the two-row iCCHW client list, colored
  sex values, and profile opening from a client row tap.
- Preserve the latest FOLLOW-UP / UFUATILIAJI navigation section from Alpha 11.
- Increment the Core library version code from 148 to 149.

## 2.2.0-MOTHER-MENTOR-ALPHA-11-MOH-SNAPSHOT — 2026-10-25

### Changed

- Add an opt-in, always-visible FOLLOW-UP / UFUATILIAJI navigation section
  below Other Modules, preserving role visibility, register counts, and the
  flat-menu configuration.
- Increment the Core library version code from 147 to 148.

## 2.2.0-MOTHER-MENTOR-ALPHA-10-MOH-SNAPSHOT — 2026-10-24

### Changed

- Upgrade Mother Mentor to `0.1.9-SNAPSHOT` to prevent saved or cancelled
  enrollment forms reopening after language changes or activity restoration,
  while preserving enrollment details and allowing new requests.
- Increment the Core library version code from 146 to 147.

## 2.2.0-MOTHER-MENTOR-ALPHA-9-MOH-SNAPSHOT — 2026-10-24

### Changed

- Upgrade Mother Mentor to `0.1.8-SNAPSHOT` for previous-visit psychosocial and
  income-generating group defaults and read-only Repeat attendance.
- Increment the Core library version code from 145 to 146.

## 2.2.0-MOTHER-MENTOR-ALPHA-8-MOH-SNAPSHOT — 2026-10-24

### Changed

- Upgrade FP and ASRH to `2.0.1-SNAPSHOT` for their household count and
  membership query fixes.
- Increment the Core library version code from 144 to 145.

### Fixed

- Rebind the shared navigation drawer to the active Activity after register
  transitions and language changes.

- Bound linked-client sync retries and report exhausted attempts as failed without
  recursively overflowing the background service stack when requests fail.
- Apply flavor-specific navigation table mappings before the initial count requests.
- Load single-object and array service configurations without an exception-driven
  format fallback, while preserving named table lookup and caching.

## 2.2.0-MOTHER-MENTOR-ALPHA-7-MOH-SNAPSHOT — 2026-10-23

### Changed

- Upgrade Mother Mentor to `0.1.7-SNAPSHOT`, including the merged register UI,
  navigation icons, English/Swahili action headings, and profile referral fixes.
- Increment the Core publication version to
  `2.2.0-MOTHER-MENTOR-ALPHA-7-MOH-SNAPSHOT` and `VERSION_CODE` from 143 to 144.
- Read the Android library version name and code from the release properties.

## 2.2.0-MOTHER-MENTOR-ALPHA-6-MOH-SNAPSHOT — 2026-10-23

### Changed

- Add opt-in collapsible Other Modules navigation with localized labels,
  accessibility actions, and correct iCCM drawer selection.
- Preserve Mother Mentor workflows and the `0.1.5-SNAPSHOT` library dependency.
- Increment the Core publication version to
  `2.2.0-MOTHER-MENTOR-ALPHA-6-MOH-SNAPSHOT` and `VERSION_CODE` from 142 to 143.

## 2.2.0-MOTHER-MENTOR-ALPHA-5-MOH-SNAPSHOT — 2026-10-20

### Changed

- Upgrade Mother Mentor to `0.1.5-SNAPSHOT` for the Swahili partner terminology
  corrections.
- Increment the Core publication version to
  `2.2.0-MOTHER-MENTOR-ALPHA-5-MOH-SNAPSHOT` and `VERSION_CODE` from 141 to 142.

## 2.2.0-MOTHER-MENTOR-ALPHA-4-MOH-SNAPSHOT — 2026-10-20

### Changed

- Upgrade Mother Mentor to `0.1.4-SNAPSHOT`, including attendance and ART-history
  handling and corrected English and Swahili terminology.
- Increment the Core publication version from
  `2.2.0-MOTHER-MENTOR-ALPHA-3-MOH-SNAPSHOT` to
  `2.2.0-MOTHER-MENTOR-ALPHA-4-MOH-SNAPSHOT` and `VERSION_CODE` from 140 to 141.
