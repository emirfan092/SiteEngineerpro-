# v3.0.5 additions (24 Dec, voice and screenshots) - wanted for use by Thu 31 Dec
1. ✅ Filter by category, designation and wage; totals follow the filter (attendance, weekly, monthly).
2. ✅ Sheets: Staff, Skilled (masons), Labour, Monthly salary, Sub-contractor, Lumpsum; higher wage first; All sheets total.
3. ✅ Drag order button in attendance; empty category chips hidden.
4. ✅ Stock ledger: filter by material and arrival / used (confirm this is the screen meant).
ON HOLD until the developer says "new version release karo". Phone test pending.

# ROADMAP v3.0.5 bug fixes (24 Dec) - built before v3.0.4
Includes everything in v3.0.3. Tested in browser. Phone test. ON HOLD: release later, do not upload yet.
1. ✅ Worker pay type: Lumpsum (fixed amount) with payments and balance.
2. ✅ Sub-contractor box: only for sub-contractor labour; if none exists, type the name and it is added.
3. ✅ Site activities: "By date / By site" buttons removed, one Sort box.
4. ✅ Exit button at the top was blank on the phone.
5. ✅ Separate attendance sheets and pay records: Staff, Labour, Skilled, each Sub-contractor; All shows them in that order.
6. 📌 Other leftovers, failed runs and pending phone tests.
Note: v3.0.4 items will be numbered v3.0.6, so the update check keeps working.

# ROADMAP v3.0.3 (23 Dec)
Tested in browser. Phone test for all.
1. ✅ Salary ledger and labour payment history (paid / partial / unpaid, share).
2. ✅ Attendance: tick workers, Select all / Unselect all, mark together.
3. ✅ Roznamcha / Khata: cash in, cash out, balance, party khata, share (More menu).
4. ✅ Search in lists; own order by hold and drag (workers, materials, suppliers, activities, site visits, contacts, deliveries, projects).
5. ✅ My Projects: expanding list, separate Add button, status filters.

# ROADMAP v3.0.4 (next)
1. 📌 Project amount, billing number, scope of work, progress ribbon.
2. 📌 More menu slides in / hides.
3. 📌 Auto backup including photos.
4. 📌 Username login, two-step verification, company email (needs a decision).
5. 📌 Meet restart bug (needs details from the phone).

# ROADMAP v3.0.5 (after that)
1. 📌 All bug fixes, everything left over, failed runs and pending phone tests from earlier versions.

# ROADMAP v3.0.2 (23 Dec) - Meeting feature
Built. Screen tested in browser; the Android part (opening other apps) is not tested yet. Phone test.
1. ✅ Meeting screen, 5 buttons in order: WhatsApp (first, big), Google Meet, Jitsi, Zoom, MS Teams.
2. ✅ Jitsi makes the link itself and fills the link box.
3. ⁉️ Jitsi without login: not possible on meet.jit.si, the person who starts the room must sign in.
4. 📌 WhatsApp, Google Meet, Zoom, MS Teams buttons open their apps. Code done. Phone test.
5. ✅ Link box "Meeting link yahan lagayein" and Share button with the HAITech message.
6. ✅ Link saved inside the project.
7. ✅ Old data, projects and pictures are not touched.

# ROADMAP v3.0.1 (23 Dec)
1. Backup names: SEP-backup01_231226_AM0409.json (number, DDMMYY, AM/PM, time). Drive file: SEP-backup-drive_date_time, set when it is chosen. Folder keeps the newest file of each day, 7 days. Tested in browser with a simulated folder. Phone test.
2. Direct APK download (update button and shared link). Phone test.
Roadmap parts that were planned as v3.0.1 onwards now start at v3.0.2.

# ROADMAP v3.0 (23 Dec) - version name 3.0.0
1. Auto backup: you choose the phone folder, plus an optional file in your own cloud drive. Last success time shown. Asks again if access is lost. Built; screen logic tested in browser; Android part compile-checked only. Phone test.
2. "Restoring..." no longer shown while only checking the account. Tested in browser.
3. Daily report: only materials with opening stock or stock entries. Tested in browser.
4. Update button and shared app link download the APK directly (no release page). The browser's "harmful file" warning cannot be removed outside an app store.
Not changed: Meet restart (open), weekly report and Stock Record, daily archive folders. Requested features below are not built.

# ROADMAP v2.13 (bug fixes only)
Only unfinished items are listed. Delete a line when it passes its test.

4. Deleted project must not come back from the cloud. Code done. Phone test.
5. Pick contacts from phone. Code done. Phone test.
6. Restart on Google Meet / Zoom / video / audio. Links now open outside the app. Cause not proven. Phone test.
7. AI assistant. Code done. Phone test with own Gemini key.
10. Choose Google account for backup: use Share > Drive. No in-app Drive option built.
11. Build fails without keystore. Code done. Check GitHub Actions.
12. Build prints and checks the real APK SHA-1. Code done. Check GitHub Actions.
Update-over test: the release after 2.13.0 must install without uninstall. Do not build it until the user says.

## Bug fix (22 Dec)
Photo from gallery or camera did not appear (broken in 2.13.0). Code fixed and tested in browser. Phone test.

## Bug fixes 2 (22 Dec, 4:54 pm)
1. Worker form showed both Daily rate and Monthly salary. Now one amount field by Pay type. Code tested in browser. Phone test.
2. AI assistant "high demand" error. Now tries backup Gemini models. Tested with a fake server only. Phone test with real key.
3. Phone backup FILE_NOTCREATED (likely files left by the old app). Now tries a new file name / folder, then the app folder. Tested with a fake file system only. Phone test.
4. App restarts after Google Meet. NOT fixed. Cause not proven. Need details from phone.

## Requested features (planned after bug fixes, not built yet)
- Staff monthly salary: data and ledger kept, with paid / unpaid / partial history.
- Labour: payment history.
- Labour "All" filter: select / unselect.
- Hold and drag to set own numbering / ranking: labour, material, suppliers, activities, site visits, contact list, deliveries, projects.
- My projects: filters for Completed, Running, Hold, Delayed etc.
- Project amount entry, and by amount which billing number is running.
- Scope of work as bullet list; per component: physical progress %, work done, work remaining, ToC status. Project progress is built from these.
- Project progress % in one ribbon, tap to switch: by work (total, completed, running, hold) or by billing / total amount.

## v3.0.5 labour payment changes (24 Dec, 4:45 pm)
1. Pay tabs: Weekly, Monthly, Lumpsum, Sub-contractor ✅
2. Paid person leaves the list and goes to "Paid" below ✅
3. Every money entry kept in History (from this version on) ✅
4. No work and no advance: not listed in the pay list ✅
Browser tested with sample data. Phone test pending. Not released.

## v3.0.5 side menu (25 Dec)
Help and about, About and Users of the app also shown in the side menu. Browser tested. Phone test pending. Not released.

## v3.0.5 side menu 2 (25 Dec)
Signed-in user with short User ID at the top of the side menu. HAITech Apps entry shows Coming soon (store and its interface later). Browser tested. Not released.

## v3.0.5 splash animation (25 Dec)
Splash logo glides into the dashboard logo, shrinking on the way. Browser tested. Phone test pending. Not released.

## v3.0.5 amount and receipts (25 Dec)
Project amount accepts K, Lakh, M, Cr, B. Receipts with receiver and giver finger signature, list by receiver name, print/PDF/share, cancel keeps the record. Signature pictures stay on the phone (in backup when photos are on), not cloud sync. Demanded early from PVR v3.6 (sign). Browser tested. Phone test pending. Not released.

## Added 25 Dec 2026 (in 3.0.5, browser-tested, not phone-tested)
- Exit asks "backup done?"; No backs up all projects, then exits
- Only chosen materials shown; new projects start with none chosen
- Arrival = inspection (pass/fail) = delivery = challan with two signatures
- QR code on shared PDF, pictures, Word and PowerPoint; code number in Excel and text; Verify document page
- HD pictures (2400 px wide), long documents split into pages; photos saved at 1920 px
- One calculator: material, custom items with saved results, scientific, units, currency; S.I / MKS / FPS
- How to use guide, first-start rules/account/tour, What's new screen
- Wellness and focus, privacy settings, app lock PIN with recovery code

## Added 25 Dec 2026, part 2 (browser-tested, not phone-tested)
- Guest mode, "Continue as" popup, suggested username (user can change it)
- HAITech ID and account record (other HAITech apps do not use it yet)
- Online QR verification: verify.html + new Firestore rules needed; off until switched on in Settings
- Four video lessons inside How to use
- Android home screen widget (4 shortcuts): build-apk.yml + widget-on.txt; APK build not yet run

## v3.0.5 urgent fixes from P1R (29 Dec) - browser-tested, not phone-tested, not released
1. ✅ Projects no longer mix during sync (mock-cloud test earlier in P1R; phone test pending).
2. ⏳ Camera ID scanner (native) and QR on cards: needs APK build and phone test.
3. ✅ Short worker ID (L-001), type only the number.
4. ✅ Full backup file saved and checked before sign out.
5. ✅ A much smaller backup never replaces or prunes good backups.
6. ✅ Clearer password reset message.
7. ✅ Automatic backup every 30 minutes, daily copy with photos (browser-tested with a mock phone). Drive option and a true lock: later.

## Release order (29 Dec 2026, 16:12)
Developer ordered the v3.0.5 release. The version after this comes after Play Store publishing, unless a big crash needs a fix earlier.

## 30 Dec: P1R hotfix points merged into v3.0.5 (browser-tested only, release on hold)
Restore is safe from old cloud deletions and wrong names; drive file kept after sign out; smaller data goes to a "check" file; failed cloud backup retried; sign-out copy always has photos; left-over cloud parts removed; Projects/Profile/Contact kept after restart. After comparing with the v3.0.3 zip: old or undated backups need "Force restore"; each project is guarded on its own.

## v3.0.6 (started 31 Dec 2026, not released)
- ✅ Arabic/Urdu: reversed ratio, logo over project name, header name cut (browser-tested only)
- ✅ First-run tutorial: user presses the buttons, step by step (browser-tested only)
