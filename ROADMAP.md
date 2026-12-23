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
